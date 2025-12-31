package myweb.ssm.board.service;

import lombok.AllArgsConstructor;
import myweb.ssm.board.domain.BoardFile;
import myweb.ssm.board.domain.Comment;
import myweb.ssm.board.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    @Override
    public void write(Comment comment, Long boardId) {
        comment.setCreatedAt(LocalDateTime.now());
        commentRepository.save(comment);
    }

    @Override
    public List<Comment> getComments(Long boardId) {
        return commentRepository.findByBoardId(boardId);
    }

    @Override
    public Comment getComment(Long id) {
        return null;
    }
}
