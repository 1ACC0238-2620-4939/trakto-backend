-- Apply only after backup and explicit deployment approval; no existing account is altered.
CREATE TABLE IF NOT EXISTS terms_acceptances (
  user_id VARCHAR(36) NOT NULL PRIMARY KEY,
  version VARCHAR(32) NOT NULL,
  language VARCHAR(16) NOT NULL,
  accepted_at DATETIME(6) NOT NULL
);
