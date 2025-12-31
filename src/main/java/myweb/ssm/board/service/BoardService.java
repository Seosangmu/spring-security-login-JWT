package myweb.ssm.board.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import myweb.ssm.board.domain.Board;
import myweb.ssm.board.dto.BoardDTO;
import myweb.ssm.board.dto.BoardSearchDTO;

import java.util.List;

public interface BoardService {
    public List<Board> getBoardList(BoardSearchDTO boardSearchDTO);
    public int getTotalCount(BoardSearchDTO boardSearchDTO);
    public Board getBoard(Long id);
    public Board write(BoardDTO boardDTO);
    public void increaseViewCount(Long boardId, HttpServletRequest request, HttpServletResponse response);
}
