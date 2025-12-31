package myweb.ssm.board.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import myweb.ssm.base.ComBaseVO;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class Comment extends ComBaseVO {

    private Long id;
    private Long boardId;
    private Long parentCommentId;
    private String commentWriter;
    private String commentContents;
    private LocalDateTime createdAt;    // 등록일
    private LocalDateTime updateAt;     // 수정일

}
