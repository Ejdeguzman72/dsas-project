package com.deguzman.dsas_backend.service;

import com.deguzman.dsas_backend.domain.*;
import com.deguzman.dsas_backend.repository.CameraRepositoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CameraService {
    @Autowired
    private CameraRepositoryImpl cameraRepository;

    public CameraListResponse retrieveAllCameras() {
        CameraListResponse response = new CameraListResponse();
        List<Camera> list = cameraRepository.retrievAllCameras();

        response.setList(list);
        return response;
    }

    public CameraSearchResponse retrieveCamera(CameraSearchRequest request) throws Exception {
        CameraSearchResponse response = new CameraSearchResponse();
        Optional<Camera> camera = cameraRepository.searchCamera(request.getCameraId());

        if (camera.isPresent()) {
            Camera result = new Camera();
            result.setCameraId(camera.get().getCameraId());
            result.setCameraCode(camera.get().getCameraCode());
            result.setName(camera.get().getName());
            result.setHostname(camera.get().getHostname());
            result.setStreamPath(camera.get().getStreamPath());
            result.setWebrtcPort(camera.get().getWebrtcPort());
            result.setRtspPort(camera.get().getRtspPort());
            result.setHlsPort(camera.get().getHlsPort());
            result.setApiPort(camera.get().getApiPort());
            result.setLocation(camera.get().getLocation());
            result.setDescription(camera.get().getDescription());
            result.setHardwareType(camera.get().getHardwareType());
            result.setOrientation(camera.get().getOrientation());
            result.setEnabled(camera.get().getEnabled());
            result.setCreatedAt(camera.get().getCreatedAt());
            result.setCreatedBy(camera.get().getCreatedBy());
            result.setUpdatedAt(camera.get().getUpdatedAt());
            result.setUpdatedBy(camera.get().getUpdatedBy());

            response.setCamera(result);
        }

        return response;
    }

    public CameraAddUpdateResponse addNewCamera(CameraAddUpdateRequest request) {
        CameraAddUpdateResponse response = new CameraAddUpdateResponse();
        Camera camera = cameraRepository.addCamera(request);

        response.setCamera(camera);
        return response;
    }
}
