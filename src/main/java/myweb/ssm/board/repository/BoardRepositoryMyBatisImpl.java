package myweb.ssm.board.repository;

import lombok.RequiredArgsConstructor;
import myweb.ssm.board.domain.Board;
import myweb.ssm.board.dto.BoardSearchDTO;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BoardRepositoryMyBatisImpl implements BoardRepository {

    private final SqlSessionTemplate sqlSession;
    private static final String NAMESPACE = "myweb.ssm.board.mapper.BoardMapper.";

    @Override
    public List<Board> findAll(BoardSearchDTO search) {
        return sqlSession.selectList(NAMESPACE + "selectAll", search);
    }

    @Override
    public Board findById(Long id) {
        return sqlSession.selectOne(NAMESPACE + "selectOne", id);
    }

    @Override
    public void save(Board board) {
        sqlSession.insert(NAMESPACE + "insertBoard", board);
    }

    @Override
    public void update(Board board) {

    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public int totalCount(BoardSearchDTO search) {
       return sqlSession.selectOne(NAMESPACE + "selectCountAll", search);
    }

    @Override
    public void updateHits(Long id) {
        sqlSession.update(NAMESPACE + "updateHits", id);
    }

    @Override
    public int boardPageCount(BoardSearchDTO search) {
        return 0;
    }

    @Override
    public List<Board> searchAndPageList(BoardSearchDTO search) {
        return List.of();
    }
}
