package myweb.ssm.member.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MemberDTO {

    @NotEmpty
    private String userId;

    @NotEmpty
    private String password;

    @NotEmpty
    private String postcode;

    @NotEmpty
    private String address;

    @NotEmpty
    private String detailAddress;

    @NotEmpty
    private String phone;
}
