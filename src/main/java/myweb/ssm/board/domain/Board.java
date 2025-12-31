package myweb.ssm.board.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import myweb.ssm.base.ComBaseVO;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@ToString
public class Board extends ComBaseVO {

    private Long id;                // pk
    private String boardTitle;      // 제목
    private String boardWriter;     // 작성자
    private String boardPass;       // 비밀번호
    private String boardContents;   // 내용
    private int boardHits;          // 조회수
    private int fileAttached;       // 파일 업로드 유무
    private LocalDateTime createdAt;    // 등록일
    private LocalDateTime updateAt;     // 수정일

    private List<MultipartFile> uploadFiles;

    private String useYn; // 사용 여부
    private String delYn; // 삭제 여부

    private int replyCount; // 댓글 개수
    private String notice; // 공지글 여부
    private String secret; // 비밀글 여부

}
