package com.deguzman.dsas_backend.controller;

import com.deguzman.dsas_backend.domain.*;
import com.deguzman.dsas_backend.service.CameraService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CameraControllerTest {
    @Mock
    private CameraService cameraService;
    @InjectMocks
    private CameraController cameraController;

    @Test
    public void retrieveAllCameras_successTest() {
        CameraListResponse expected = new CameraListResponse();
        Camera camera = new Camera();
        List<Camera> list = List.of(camera);
        expected.setList(list);

        when(cameraService.retrieveAllCameras()).thenReturn(expected);

        CameraListResponse result = cameraController.retrieveAllCameras();

        assertNotNull(result);
        assertEquals(expected,result);
    }

    @Test
    public void retrieveCamera_successTest() throws Exception {
        CameraSearchResponse expected = new CameraSearchResponse();
        Camera camera = new Camera();
        camera.setCameraId(500L);
        expected.setCamera(camera);

        CameraSearchRequest request = new CameraSearchRequest();
        request.setCameraId(500L);

        when(cameraService.retrieveCamera(request)).thenReturn(expected);

        CameraSearchResponse result = cameraController.retrieveCamera(request);

        assertNotNull(result);
        assertEquals(expected,result);
    }

    @Test
    public void addNewCamera_successTest() {
        CameraAddUpdateRequest request = new CameraAddUpdateRequest();
        CameraAddUpdateResponse expected = new CameraAddUpdateResponse();

        Camera camera = new Camera();
        camera.setName("camera01test");
        camera.setCameraCode("DSAS-CAM-01-TEST");
        camera.setDescription("Test description for DSAS-CAM-01-TEST");

        expected.setCamera(camera);

        when(cameraService.addNewCamera(request)).thenReturn(expected);

        CameraAddUpdateResponse result = cameraController.addNewCamera(request);

        assertNotNull(result);
        assertEquals(expected.getCamera(),result.getCamera());
    }
}
