package com.deguzman.dsas_backend.repository;

import com.deguzman.dsas_backend.domain.Camera;
import com.deguzman.dsas_backend.domain.CameraMapper;
import com.deguzman.dsas_backend.domain.SQLStringConstants;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CameraRepositoryImpl implements CameraRepository {
    private JdbcClient jdbcClient;
    private CameraMapper cameraMapper;

    @Autowired
    public CameraRepositoryImpl(CameraMapper cameraMapper,JdbcClient jdbcClient) {
        this.cameraMapper = cameraMapper;
        this.jdbcClient = jdbcClient;
    }
    @Override
    public List<Camera> retrievAllCameras() {
        List<Camera> list = jdbcClient.sql(SQLStringConstants.RETRIEVE_ALL_CAMERAS_SQL)
                .query(cameraMapper)
                .list();

        return list;
    }

    @Override
    public Optional<Camera> searchCamera(Long cameraId) throws Exception {

        return jdbcClient.sql(SQLStringConstants.SEARCH_CAMERA_SQL)
                .param("cameraId",cameraId)
                .query(cameraMapper).optional();
    }

    @Override
    public Camera addCamera(Camera Camera) {
        return jdbcClient.sql(SQLStringConstants.ADD_CAMERA_SQL)
                .paramSource(Camera)
                .query(cameraMapper)
                .single();
    }
}
