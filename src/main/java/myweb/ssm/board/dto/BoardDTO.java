package myweb.ssm.board.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@ToString
public class BoardDTO {

    private String boardTitle;
    private String boardWriter;
    private String boardPass;
    private String boardContents;
    private int boardHits;
    private String notice; // 공지글 여부
    private String secret; // 비밀글 여부
    private LocalDateTime createdAt;

    private MultipartFile attachFile;
    private List<MultipartFile> uploadFiles;

}
