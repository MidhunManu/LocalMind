CREATE TABLE document (
	id BIGSERIAL PRIMARY KEY,
	user_id INT REFERENCES users(id),
	filename VARCHAR(255) NOT NULL UNIQUE,
	storage_path VARCHAR(255) NOT NULL UNIQUE,
	file_size BIGINT NOT NULL,
	status VARCHAR(255),
	processing_error VARCHAR(255),
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	updated_at TIMESTAMPTZ
);
