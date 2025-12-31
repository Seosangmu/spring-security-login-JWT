package myweb.ssm.board.dto;

import lombok.Getter;
import lombok.Setter;
import myweb.ssm.board.domain.SearchTypeCategory;

@Getter
@Setter
public class BoardSearchDTO {
    private int page = 1;       // 현재 페이지 (기본값 1)
    private int size = 10;      // 한 페이지당 게시글 수 (기본값 10)

    // 검색 조건
    private SearchTypeCategory searchType;  // 검색 유형 (title, content, writer)
    private String keyword;     // 검색 키워드

    // 정렬
    private String sortBy = "createdAt"; // 정렬 기준
    private String sortDir = "DESC";    // 정렬 방향 (ASC/DESC)

    // DB 쿼리용 offset 계산 편의 메서드
    public int getOffset() {
        return (page - 1) * size;
    }
}
