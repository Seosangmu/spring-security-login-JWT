package myweb.ssm.member.service;

import myweb.ssm.member.domain.Member;
import myweb.ssm.member.dto.MemberDTO;

import java.util.List;

public interface MemberService {
    public List<Member> getMemberList(MemberDTO memberDTO);
    public int getTotalCount(MemberDTO memberDTO);
    public Member getMember(Long id);
    public Member write(MemberDTO memberDTO);
    public Boolean existsByUsername(String userId);
}
