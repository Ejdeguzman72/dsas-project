package com.deguzman.dsas_backend.controller;

import com.deguzman.dsas_backend.domain.*;
import com.deguzman.dsas_backend.service.CameraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CameraController {
    @Autowired
    private CameraService cameraService;

    @GetMapping(UriConstants.RETRIEVE_ALL_CAMERAS)
    public CameraListResponse retrieveAllCameras() {
        return cameraService.retrieveAllCameras();
    }
    @GetMapping(UriConstants.RETRIEVE_CAMERA)
    public CameraSearchResponse retrieveCamera(@RequestBody CameraSearchRequest request) throws Exception {
        return cameraService.retrieveCamera(request);
    }
    @PostMapping(UriConstants.ADD_NEW_CAMERA)
    public CameraAddUpdateResponse addNewCamera(@RequestBody CameraAddUpdateRequest request) {
        return cameraService.addNewCamera(request);
    }
}
