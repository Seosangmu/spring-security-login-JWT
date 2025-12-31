package myweb.ssm.board.service;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import myweb.ssm.board.domain.Board;
import myweb.ssm.board.dto.BoardDTO;
import myweb.ssm.board.dto.BoardSearchDTO;
import myweb.ssm.board.repository.BoardRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public List<Board> getBoardList(BoardSearchDTO boardSearchDTO) {
        return boardRepository.findAll(boardSearchDTO);
    }

    @Override
    public int getTotalCount(BoardSearchDTO boardSearchDTO) {
        return boardRepository.totalCount(boardSearchDTO);
    }

    @Override
    public Board getBoard(Long id) {
        return boardRepository.findById(id);
    }

    @Override
    public Board write(BoardDTO boardDTO) {

        // 비밀번호 인코드
        String encodePassword = bCryptPasswordEncoder.encode(boardDTO.getBoardPass());

        // 게시물VO 세팅
        Board board = new Board();
        board.setBoardTitle(boardDTO.getBoardTitle());
        board.setBoardWriter(boardDTO.getBoardWriter());
        board.setBoardPass(encodePassword);
        board.setBoardContents(boardDTO.getBoardContents());
        board.setFileAttached(boardDTO.getUploadFiles().get(0).getOriginalFilename().equals("") ? 0 : 1);
        board.setBoardHits(0);
        board.setCreatedAt(LocalDateTime.now());
        board.setUseYn("Y");
        board.setDelYn("N");
        board.setReplyCount(0);
        board.setNotice(boardDTO.getNotice());
        board.setSecret(boardDTO.getSecret());
        board.setUploadFiles(boardDTO.getUploadFiles());

        // 레포지토리 호출
        boardRepository.save(board);

        return board;
    }

    @Override
    public void increaseViewCount(Long boardId, HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        String viewCookieName = "viewed_" + boardId;
        boolean hasViewed = true;

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(viewCookieName)) {
                    hasViewed = false;
                    break;
                }
            }
        }

        if (hasViewed) {
            boardRepository.updateHits(boardId);

            Cookie cookie = new Cookie(viewCookieName, "true");
            cookie.setMaxAge(60 * 60);
            cookie.setPath("/");
            response.addCookie(cookie);
        }
    }
}
