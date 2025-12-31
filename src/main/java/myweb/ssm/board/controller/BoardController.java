package myweb.ssm.board.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import myweb.ssm.board.domain.Board;
import myweb.ssm.board.domain.BoardFile;
import myweb.ssm.board.domain.Comment;
import myweb.ssm.board.domain.SearchTypeCategory;
import myweb.ssm.board.dto.BoardDTO;
import myweb.ssm.board.dto.BoardSearchDTO;
import myweb.ssm.board.service.BoardFileService;
import myweb.ssm.board.service.BoardService;
import myweb.ssm.board.service.CommentService;
import myweb.ssm.file.FileStore;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.util.UriUtils;


import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board")
@Slf4j
public class BoardController {

    private final BoardService boardService;
    private final BoardFileService boardFileService;
    private final CommentService commentService;
    private final FileStore fileStore;

    @RequestMapping("/list")
    public String listForm(@ModelAttribute BoardSearchDTO search, Model model) {
        List<Board> boardList = boardService.getBoardList(search);
        int totalCount = boardService.getTotalCount(search);

        model.addAttribute("boardList", boardList);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("page", search.getPage());
        model.addAttribute("size", search.getSize());
        model.addAttribute("searchType", search.getSearchType());
        model.addAttribute("types", SearchTypeCategory.values());
        model.addAttribute("keyword", search.getKeyword());

        return "board/list";
    }

    @GetMapping("/save")
    public String writeForm(Model model) {
        model.addAttribute("boardDTO", new BoardDTO());
        return "board/addForm";
    }

    @PostMapping("/save")
    public String write(@ModelAttribute BoardDTO boardDTO, RedirectAttributes redirectAttributes) throws IOException {
        Board board = boardService.write(boardDTO);
        boardFileService.write(board);

        redirectAttributes.addAttribute("boardId", board.getId());

        return "redirect:/board/view/{boardId}";
    }

    @GetMapping("/view/{boardId}")
    public String view(@PathVariable Long boardId, Model model, HttpServletRequest request, HttpServletResponse response) {
        // 조회수 증가
        boardService.increaseViewCount(boardId, request, response);

        Board board = boardService.getBoard(boardId); // 게시물 조회
        List<BoardFile> fileList = boardFileService.getUploadFiles(boardId); // 첨부파일 조회

        List<Comment> commentList = commentService.getComments(boardId);

        model.addAttribute("board", board);
        model.addAttribute("fileList", fileList);
        model.addAttribute("commentList",commentList);
        return "board/board-view";
    }

    @PostMapping("/comment/save/{boardId}")
    public String commentSave(@ModelAttribute Comment comment, @PathVariable Long boardId, RedirectAttributes redirectAttributes) {
        commentService.write(comment, boardId);

        return "redirect:/board/view/{boardId}";
    }

    @GetMapping("/download/{fileId}")
    public ResponseEntity<Resource> downLoadFile(@PathVariable Long fileId) throws MalformedURLException {
        BoardFile uploadFile = boardFileService.getUploadFile(fileId);

        String storedFileName = uploadFile.getStoredFileName();
        String originalFileName = uploadFile.getOriginalFileName();

        UrlResource resource = new UrlResource("file:" + fileStore.getFullPath(storedFileName));

        String encodedUploadFileName = UriUtils.encode(originalFileName, StandardCharsets.UTF_8);
        String contentDisposition = "attachment; filename=\"" + encodedUploadFileName + "\"";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition)
                .body(resource);
    }
}
