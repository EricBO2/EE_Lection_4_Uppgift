

CREATE TABLE users (
    id SERIAL PRIMARY KEY ,
    username VARCHAR(255) NOT NULL,
    password VARCHAR(225) NOT NULL  --CHECK ( CHAR_LENGTH(password) > 4 )
)