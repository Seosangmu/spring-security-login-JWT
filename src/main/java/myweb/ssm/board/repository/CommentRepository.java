package myweb.ssm.board.repository;

import myweb.ssm.board.domain.Comment;
import myweb.ssm.board.dto.BoardSearchDTO;

import java.util.List;

public interface CommentRepository {
    public List<Comment> findByBoardId(Long boardId);       // 전체 목록
    public Comment findById(Long id);     // 단건 조회
    public void save(Comment board);      // 저장
    public void update(Comment board);    // 게시글 수정
    public void delete(Long id);
}
