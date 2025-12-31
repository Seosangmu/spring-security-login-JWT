package myweb.ssm.board.repository;

import myweb.ssm.board.domain.Board;
import myweb.ssm.board.dto.BoardSearchDTO;

import java.util.List;

public interface BoardRepository {
    public List<Board> findAll(BoardSearchDTO search);       // 전체 목록
    public Board findById(Long id);     // 단건 조회
    public void save(Board board);      // 저장
    public void update(Board board);    // 게시글 수정
    public void delete(Long id);        // 게시글 삭제

    public int totalCount(BoardSearchDTO search);            // 게시글 총 개수
    public void updateHits(Long id);                    // 조회수 증가
    public int boardPageCount(BoardSearchDTO search);   // 검색 조건에 맞는 전체 개수
    public List<Board> searchAndPageList(BoardSearchDTO search); // 검색 + 페이징 목록 조회
}
