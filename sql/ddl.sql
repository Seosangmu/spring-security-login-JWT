create table board_table
(
    id bigint primary key auto_increment,
    boardTitle varchar(50),
    boardWriter varchar(20),
    boardPass varchar(20),
    boardContents varchar(500),
    boardHits int default 0,
    createdAt datetime default now(),
    fileAttached int default 0,
    adhocItm1 varchar(500) null,
    adhocItm2 varchar(500) null,
    adhocItm3 varchar(500) null
);

create table board_file_table
(
    id	bigint auto_increment primary key,
    originalFileName varchar(100),
    storedFileName varchar(100),
    boardId bigint,
    constraint fk_board_file foreign key(boardId) references board_table(id) on delete cascade,
    adhocItm1 varchar(500) null,
    adhocItm2 varchar(500) null,
    adhocItm3 varchar(500) null
);

create table comment_table (
    id bigint auto_increment primary key,   -- 댓글 PK
    boardId bigint not null,                -- 어떤 게시글의 댓글인지
    parentCommentId bigint null,            -- 대댓글 기능까지 고려할 경우 상위 댓글 ID
    commentWriter varchar(50) not null,     -- 작성자
    commentContents varchar(500) not null,  -- 댓글 내용
    createdAt datetime default now(),       -- 작성 시간
    updatedAt datetime null,                -- 수정 시간
    adhocItm1 varchar(500) null,
    adhocItm2 varchar(500) null,
    adhocItm3 varchar(500) null,
    constraint fk_comment_board foreign key (boardId)
       references board_table(id) on delete cascade,
    constraint fk_comment_parent foreign key (parentCommentId)
       references comment_table(id) on delete cascade
);

CREATE TABLE member_table (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(20) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    address VARCHAR(255),
    phone VARCHAR(20),
    provider VARCHAR(20) DEFAULT 'local',
    provider_id VARCHAR(50),
    phone_verified TINYINT(1) DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    adhocItm1 varchar(500) null,
    adhocItm2 varchar(500) null,
    adhocItm3 varchar(500) null
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;