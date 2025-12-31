package myweb.ssm.board.repository;

import myweb.ssm.board.domain.BoardFile;

import java.util.List;

public interface BoardFileRepository {
    public void save(BoardFile boardFile);
    public List<BoardFile> findByBoardId(Long boardId);
    public BoardFile findById(Long id);
}
