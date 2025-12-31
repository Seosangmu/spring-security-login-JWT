package myweb.ssm.board.repository;

import lombok.RequiredArgsConstructor;
import myweb.ssm.board.domain.BoardFile;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BoardFileRepositoryMyBatisImpl implements BoardFileRepository {

    private final SqlSessionTemplate sqlSession;
    private static final String NAMESPACE = "myweb.ssm.board.mapper.BoardFileMapper.";

    @Override
    public void save(BoardFile boardFile) {
        sqlSession.insert(NAMESPACE + "insertBoardFile", boardFile);
    }

    @Override
    public List<BoardFile> findByBoardId(Long boardId) {
        return sqlSession.selectList(NAMESPACE + "selectBoardFiles", boardId);
    }

    @Override
    public BoardFile findById(Long id) {
        return sqlSession.selectOne(NAMESPACE + "selectBoardFile", id);
    }
}
