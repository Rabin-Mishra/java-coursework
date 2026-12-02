-- demo table for the login programs (plain text passwords
-- only for this lesson - real apps store salted hashes)
USE cosmos;
CREATE TABLE users (
    username VARCHAR(30) PRIMARY KEY,
    password VARCHAR(30)
);
INSERT INTO users VALUES ('admin', 'secret');
