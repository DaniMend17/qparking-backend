CREATE TABLE access_qr_codes
(
    access_qr_code_id BIGSERIAL NOT NULL,
    user_id           BIGINT    NOT NULL,
    access_uuid       UUID      NOT NULL,
    is_active         BOOLEAN   NOT NULL,
    created_at        TIMESTAMP NOT NULL,
    CONSTRAINT access_qr_codes_pk PRIMARY KEY (access_qr_code_id),
    CONSTRAINT uniq_access_qr_codes_user_id UNIQUE (user_id),
    CONSTRAINT fk_access_qr_codes_user_id FOREIGN KEY (user_id)
        REFERENCES users (user_id) ON DELETE CASCADE ON UPDATE NO ACTION
);