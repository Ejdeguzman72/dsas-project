CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    role VARCHAR(20) NOT NULL DEFAULT 'VIEWER',
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(25),
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(25),

    CONSTRAINT chk_user_role
        CHECK (role IN ('ADMIN', 'OPERATOR', 'VIEWER'))
);

CREATE TABLE IF NOT EXISTS cameras (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    camera_code VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    hostname VARCHAR(255) NOT NULL,
    stream_path VARCHAR(100) NOT NULL,
    webrtc_port INTEGER NOT NULL DEFAULT 8889,
    rtsp_port INTEGER NOT NULL DEFAULT 8554,
    hls_port INTEGER NOT NULL DEFAULT 8888,
    api_port INTEGER NOT NULL DEFAULT 9997,
    location VARCHAR(255),
    description TEXT,
    hardware_type VARCHAR(100),
    orientation SMALLINT NOT NULL DEFAULT 0,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(25),
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(25),

    CONSTRAINT chk_webrtc_port
        CHECK (webrtc_port BETWEEN 1 AND 65535),

    CONSTRAINT chk_rtsp_port
        CHECK (rtsp_port BETWEEN 1 AND 65535),

    CONSTRAINT chk_hls_port
        CHECK (hls_port BETWEEN 1 AND 65535),

    CONSTRAINT chk_api_port
        CHECK (api_port BETWEEN 1 AND 65535),

    CONSTRAINT chk_camera_orientation
        CHECK (orientation IN (0, 90, 180, 270)),

    CONSTRAINT uq_camera_stream
        UNIQUE (hostname, webrtc_port, stream_path)
);

CREATE TABLE IF NOT EXISTS user_camera_permissions (
    user_id BIGINT NOT NULL,
    camera_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(25),
    updated_at TIMESTAMP,
    updated_by VARCHAR(25),


    CONSTRAINT pk_user_camera_permissions
        PRIMARY KEY (user_id, camera_id),

    CONSTRAINT fk_permission_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_permission_camera
        FOREIGN KEY (camera_id)
        REFERENCES cameras(id)
        ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_permissions_camera_id
    ON user_camera_permissions(camera_id);