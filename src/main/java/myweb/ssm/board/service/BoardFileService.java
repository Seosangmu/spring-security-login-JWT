package myweb.ssm.board.service;

import myweb.ssm.board.domain.Board;
import myweb.ssm.board.domain.BoardFile;

import java.io.IOException;
import java.util.List;

public interface BoardFileService {
    public void write(Board board) throws IOException;
    public List<BoardFile> getUploadFiles(Long boardId);
    public BoardFile getUploadFile(Long fileId);
}
