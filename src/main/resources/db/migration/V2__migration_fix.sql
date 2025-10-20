CREATE TABLE message
(
    id         BIGSERIAL PRIMARY KEY,
    message    VARCHAR(255) NOT NULL,
    created_at TIMESTAMP    NOT NULL
);