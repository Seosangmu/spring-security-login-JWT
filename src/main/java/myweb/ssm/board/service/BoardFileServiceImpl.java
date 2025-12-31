package myweb.ssm.board.service;

import lombok.RequiredArgsConstructor;
import myweb.ssm.board.domain.Board;
import myweb.ssm.board.domain.BoardFile;
import myweb.ssm.board.dto.BoardFileDTO;
import myweb.ssm.file.FileStore;
import myweb.ssm.board.repository.BoardFileRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardFileServiceImpl implements BoardFileService {

    private final BoardFileRepository boardFileRepository;
    private final FileStore fileStore;

    @Override
    public void write(Board board) throws IOException {

        // 파일업로드VO 세팅
        List<BoardFileDTO> uploadFiles = fileStore.storeFiles(board.getUploadFiles());

        for (BoardFileDTO uploadFile : uploadFiles) {
            BoardFile boardFile = new BoardFile();
            boardFile.setOriginalFileName(uploadFile.getOriginalFileName());
            boardFile.setStoredFileName(uploadFile.getStoredFileName());
            boardFile.setBoardId(board.getId());

            boardFileRepository.save(boardFile);
        }
    }

    @Override
    public List<BoardFile> getUploadFiles(Long boardId) {
        return boardFileRepository.findByBoardId(boardId);
    }

    @Override
    public BoardFile getUploadFile(Long fileId) {
        return boardFileRepository.findById(fileId);
    }
}
