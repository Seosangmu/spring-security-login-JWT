package myweb.ssm.member.repository;

import myweb.ssm.member.domain.Member;
import myweb.ssm.member.dto.MemberDTO;

import java.util.List;

public interface MemberRepository {
    public List<Member> findAll(MemberDTO memberDTO); // 전체 목록
    public Member findById(Long id);     // 단건 조회
    public void save(Member member);      // 저장
    public void update(Member member);    // 회원 수정
    public void delete(Long id);         // 회원 삭제

    public int totalCount(MemberDTO memberDTO);
    public Boolean existsByUsername(String userId);
}
