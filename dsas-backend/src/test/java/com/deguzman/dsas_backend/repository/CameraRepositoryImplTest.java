package com.deguzman.dsas_backend.repository;

import com.deguzman.dsas_backend.domain.Camera;
import com.deguzman.dsas_backend.domain.CameraMapper;
import com.deguzman.dsas_backend.domain.SQLStringConstants;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.simple.JdbcClient;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CameraRepositoryImplTest {
    @Mock
    private JdbcClient jdbcClient;
    @Mock
    private JdbcClient.StatementSpec statementSpec;
    @Mock
    private JdbcClient.MappedQuerySpec<Camera> mappedQuerySpec;
    @Mock
    private CameraMapper cameraMapper;
    @InjectMocks
    private CameraRepositoryImpl cameraRepository;

    @Test
    public void retrieveAllCamerasTest() {
        Camera camera1 = new Camera();
        Camera camera2 = new Camera();
        List<Camera> expected = List.of(camera1,camera2);

        when(jdbcClient.sql(SQLStringConstants.RETRIEVE_ALL_CAMERAS_SQL)).thenReturn(statementSpec);
        when(statementSpec.query(cameraMapper)).thenReturn(mappedQuerySpec);
        when(mappedQuerySpec.list()).thenReturn(expected);

        List<Camera> result = cameraRepository.retrievAllCameras();

        assertEquals(expected,result);
    }

    @Test
    public void searchCameraTest() throws Exception {
        Camera expected = new Camera();
        Long cameraId = 1000L;
        expected.setCameraId(cameraId);

        when(jdbcClient.sql(SQLStringConstants.SEARCH_CAMERA_SQL)).thenReturn(statementSpec);
        when(statementSpec.param("cameraId", cameraId)).thenReturn(statementSpec);
        when(statementSpec.query(cameraMapper)).thenReturn(mappedQuerySpec);
        when(mappedQuerySpec.optional()).thenReturn(Optional.of(expected));

        Optional<Camera> result = cameraRepository.searchCamera(cameraId);

        assertNotNull(result);
        assertTrue(result.isPresent());
        assertEquals(expected,result.get());
    }

    @Test
    public void addCameraTest() {
        Camera request = new Camera();
        Camera expected = new Camera();

        when(jdbcClient.sql(SQLStringConstants.ADD_CAMERA_SQL)).thenReturn(statementSpec);
        when(statementSpec.paramSource(request)).thenReturn(statementSpec);
        when(statementSpec.query(cameraMapper)).thenReturn(mappedQuerySpec);
        when(mappedQuerySpec.single()).thenReturn(expected);

        Camera result = cameraRepository.addCamera(request);

        assertNotNull(result);
        assertEquals(expected,result);
    }

}
