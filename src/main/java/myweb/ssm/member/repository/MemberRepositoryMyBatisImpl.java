package myweb.ssm.member.repository;

import lombok.RequiredArgsConstructor;
import myweb.ssm.member.domain.Member;
import myweb.ssm.member.dto.MemberDTO;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MemberRepositoryMyBatisImpl implements MemberRepository {

    private final SqlSessionTemplate sqlSession;
    private static final String NAMESPACE = "myweb.ssm.member.mapper.MemberMapper.";

    @Override
    public List<Member> findAll(MemberDTO memberDTO) {
        return List.of();
    }

    @Override
    public Member findById(Long id) {
        return null;
    }

    @Override
    public void save(Member member) {
        sqlSession.insert(NAMESPACE + "insertMember", member);
    }

    @Override
    public void update(Member member) {

    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public int totalCount(MemberDTO memberDTO) {
        return 0;
    }

    @Override
    public Boolean existsByUsername(String userId) {
        return sqlSession.selectOne(NAMESPACE + "existsByUsername" , userId);
    }
}
