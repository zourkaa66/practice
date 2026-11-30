BEGIN;

CREATE TABLE books
(
    book_id      UUID        NOT NULL DEFAULT gen_random_uuid(),
    isbn         VARCHAR(13) NOT NULL,
    title        TEXT        NOT NULL,
    author       TEXT        NOT NULL,
    total_copies INTEGER     NOT NULL,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at   TIMESTAMPTZ NOT NULL DEFAULT now(),

    -- better to always rename constraints , else they get auto generated names
    CONSTRAINT books_pk PRIMARY KEY (book_id),
    CONSTRAINT books_isbn_unique UNIQUE (isbn),
    CONSTRAINT books_isbn_format CHECK (isbn ~ '^[0-9]{13}$'),
    CONSTRAINT books_title_not_blank CHECK (btrim(title) <> ''),
    CONSTRAINT books_author_not_blank CHECK (btrim(author) <> ''),
    CONSTRAINT books_total_copies_positive CHECK (total_copies > 0)
);


COMMIT ;

