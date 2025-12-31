package myweb.ssm.member.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import myweb.ssm.base.ComBaseVO;

import java.time.LocalDateTime;

@Setter
@Getter
@ToString
public class Member extends ComBaseVO {

    private Long id;
    private String userId;
    private String password;

    private String postcode;
    private String address;
    private String detailAddress;

    private String phone;
    private int phoneVerified; // 핸드폰 인증 여부
    private String provider;
    private String providerId;
    private LocalDateTime createAt;

}
