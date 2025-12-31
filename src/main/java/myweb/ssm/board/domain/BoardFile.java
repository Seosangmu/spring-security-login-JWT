package myweb.ssm.board.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import myweb.ssm.base.ComBaseVO;

@Getter
@Setter
@ToString
public class BoardFile extends ComBaseVO {

    private Long id;                // 파일 pk (PK)
    private Long boardId;           // 게시글 ID (FK)

    private String originalFileName; // 업로드 원본 이름
    private String storedFileName;   // 서버에 저장된 UUID 파일명

}
