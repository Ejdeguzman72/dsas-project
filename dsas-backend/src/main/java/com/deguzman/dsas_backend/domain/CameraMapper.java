package com.deguzman.dsas_backend.domain;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

@Component
public class CameraMapper implements RowMapper<Camera> {

    @Override
    public Camera mapRow(ResultSet rs, int rowNum) throws SQLException {

        Camera camera = new Camera();

        camera.setCameraId(rs.getLong("CAMERA_ID"));
        camera.setCameraCode(rs.getString("CAMERA_CODE"));
        camera.setName(rs.getString("NAME"));
        camera.setHostname(rs.getString("HOSTNAME"));
        camera.setStreamPath(rs.getString("STREAM_PATH"));

        camera.setWebrtcPort(rs.getInt("WEBRTC_PORT"));
        camera.setRtspPort(rs.getInt("RTSP_PORT"));
        camera.setHlsPort(rs.getInt("HLS_PORT"));
        camera.setApiPort(rs.getInt("API_PORT"));

        camera.setLocation(rs.getString("LOCATION"));
        camera.setDescription(rs.getString("DESCRIPTION"));
        camera.setHardwareType(rs.getString("HARDWARE_TYPE"));
        camera.setOrientation(rs.getShort("ORIENTATION"));
        camera.setEnabled(rs.getBoolean("ENABLED"));

        camera.setCreatedAt(rs.getObject("CREATED_AT", LocalDateTime.class));
        camera.setCreatedBy(rs.getString("CREATED_BY"));
        camera.setUpdatedAt(rs.getObject("UPDATED_AT", LocalDateTime.class));
        camera.setUpdatedBy(rs.getString("UPDATED_BY"));

        return camera;
    }
}