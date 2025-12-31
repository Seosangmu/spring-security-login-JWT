package myweb.ssm.board.domain;

public enum SearchTypeCategory {
    TITLE("제목"),
    CONTENT("내용"),
    WRITER("작성자");

    private final String label;

    SearchTypeCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
       return label;
    }
}
