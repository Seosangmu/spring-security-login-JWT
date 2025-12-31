package myweb.ssm.board.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class BoardFileDTO {

    private String originalFileName; // 업로드 원본 이름
    private String storedFileName;   // 서버에 저장된 UUID 파일명

}
