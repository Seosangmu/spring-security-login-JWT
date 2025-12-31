package myweb.ssm.member.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import myweb.ssm.member.domain.Member;
import myweb.ssm.member.dto.MemberDTO;
import myweb.ssm.member.repository.MemberRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public List<Member> getMemberList(MemberDTO memberDTO) {
        return List.of();
    }

    @Override
    public int getTotalCount(MemberDTO memberDTO) {
        return 0;
    }

    @Override
    public Member getMember(Long id) {
        return null;
    }

    @Override
    public Member write(MemberDTO memberDTO) {

        // 비밀번호 인코드
        String encodePassword = bCryptPasswordEncoder.encode(memberDTO.getPassword());

        // 게시물VO 세팅
        Member member = new Member();
        member.setUserId(memberDTO.getUserId());
        member.setPassword(encodePassword);
        member.setPostcode(memberDTO.getPostcode());
        member.setAddress(memberDTO.getAddress());
        member.setDetailAddress(memberDTO.getDetailAddress());
        member.setPhone(memberDTO.getPhone());
        member.setPhoneVerified(0);
        member.setProvider("ROLE_ADMIN");
        member.setProviderId("test");
        member.setCreateAt(LocalDateTime.now());

        // 레포지토리 호출
        memberRepository.save(member);

        return member;
    }

    @Override
    public Boolean existsByUsername(String userId) {
        return memberRepository.existsByUsername(userId);
    }
}
