package com.deguzman.dsas_backend.repository;

import com.deguzman.dsas_backend.domain.Camera;
import com.deguzman.dsas_backend.domain.CameraMapper;
import com.deguzman.dsas_backend.domain.SQLStringConstants;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.simple.JdbcClient;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CameraRepositoryImplTest {
    @Mock
    private JdbcClient jdbcClient;
    @Mock
    private CameraMapper cameraMapper;
    @InjectMocks
    private CameraRepositoryImpl cameraRepository;

    public void retrievAllCamerasTest() {
        Camera camera1 = new Camera();
        Camera camera2 = new Camera();
        List<Camera> expected = List.of(camera1,camera2);

        when(jdbcClient.sql(eq(SQLStringConstants.RETRIEVE_ALL_CAMERAS_SQL);
    }
}
