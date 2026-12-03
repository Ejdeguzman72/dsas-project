package com.deguzman.dsas_backend.repository;

import com.deguzman.dsas_backend.domain.Camera;

import java.util.List;
import java.util.Optional;

public interface CameraRepository {
    List<Camera> retrievAllCameras();
    Optional<Camera> searchCamera(Long cameraId) throws Exception;
    Camera addCamera(Camera camera);
}
