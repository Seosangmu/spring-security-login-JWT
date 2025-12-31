package myweb.ssm.board.repository;

import lombok.AllArgsConstructor;
import myweb.ssm.board.domain.Comment;
import myweb.ssm.board.dto.BoardSearchDTO;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class CommentRepositoryMyBatisImpl implements CommentRepository {

    private final SqlSessionTemplate sqlSession;
    private static final String NAMESPACE = "myweb.ssm.board.mapper.CommentMapper.";

    @Override
    public List<Comment> findByBoardId(Long boardId) {
        return sqlSession.selectList(NAMESPACE + "selectBoardComments", boardId);
    }

    @Override
    public Comment findById(Long id) {
        return null;
    }

    @Override
    public void save(Comment comment) {
        sqlSession.insert(NAMESPACE + "insertComment", comment);
    }

    @Override
    public void update(Comment comment) {

    }

    @Override
    public void delete(Long id) {

    }
}
