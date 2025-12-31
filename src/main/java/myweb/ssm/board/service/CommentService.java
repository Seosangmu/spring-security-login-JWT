package myweb.ssm.board.service;

import myweb.ssm.board.domain.Comment;

import java.util.List;

public interface CommentService {
    public void write(Comment comment, Long boardId);
    public List<Comment> getComments(Long boardId);
    public Comment getComment(Long id);
}
