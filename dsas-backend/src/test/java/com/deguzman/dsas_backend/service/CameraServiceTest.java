package com.deguzman.dsas_backend.service;

import com.deguzman.dsas_backend.domain.*;
import com.deguzman.dsas_backend.repository.CameraRepositoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CameraServiceTest {
    @Mock
    private CameraRepositoryImpl cameraRepository;
    @InjectMocks
    private CameraService cameraService;
    @Test
    public void retrieveAllCameras_successTest() {
        CameraListResponse expected = new CameraListResponse();
        Camera camera = new Camera();
        camera.setCameraId(1000L);
        camera.setName("camera01test");
        camera.setCameraCode("DSAS-CAM-01-TEST");
        camera.setDescription("Test description for DSAS-CAM-01-TEST");
        List<Camera> list = List.of(camera);

        expected.setList(list);

        when(cameraRepository.retrievAllCameras()).thenReturn(list);

        CameraListResponse result = cameraService.retrieveAllCameras();

        assertNotNull(result);
        assertEquals(expected.getList(),result.getList());
    }

    @Test
    public void retrieveCamera_successTest() throws Exception {
        CameraSearchResponse expected = new CameraSearchResponse();
        Camera camera = new Camera();
        camera.setCameraId(1000L);
        camera.setName("camera01test");
        camera.setCameraCode("DSAS-CAM-01-TEST");
        camera.setDescription("Test description for DSAS-CAM-01-TEST");
        expected.setCamera(camera);

        when(cameraRepository.searchCamera(1000L)).thenReturn(Optional.of(camera));

        CameraSearchRequest request = new CameraSearchRequest();
        request.setCameraId(1000L);
        CameraSearchResponse result = cameraService.retrieveCamera(request);

        assertNotNull(result);
        assertEquals(expected.getCamera().getCameraId(),result.getCamera().getCameraId());
        assertEquals(expected.getCamera().getCameraCode(),result.getCamera().getCameraCode());
    }

    @Test
    public void addNewCamera_successTest() {
        CameraAddUpdateResponse expected = new CameraAddUpdateResponse();
        Camera expectedCam = new Camera();
        expected.setCamera(expectedCam);

        CameraAddUpdateRequest request = new CameraAddUpdateRequest();

        when(cameraRepository.addCamera(request)).thenReturn(expectedCam);

        CameraAddUpdateResponse result = cameraService.addNewCamera(request);

        assertNotNull(result);
        assertEquals(expected.getCamera(),result.getCamera());
    }
}
