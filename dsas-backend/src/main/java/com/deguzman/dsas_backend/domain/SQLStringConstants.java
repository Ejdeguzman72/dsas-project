package com.deguzman.dsas_backend.domain;

public final class SQLStringConstants {
    public static final String RETRIEVE_ALL_CAMERAS_SQL = """
            SELECT CAMERA_ID,
                   CAMERA_CODE,
                   NAME,
                   HOSTNAME,
                   STREAM_PATH,
                   WEBRTC_PORT,
                   RTSP_PORT,
                   HLS_PORT,
                   API_PORT,
                   LOCATION,
                   DESCRIPTION,
                   HARDWARE_TYPE,
                   ORIENTATION,
                   ENABLED,
                   CREATED_AT,
                   CREATED_BY,
                   UPDATED_AT,
                   UPDATED_BY
            FROM CAMERAS
            ORDER BY CAMERA_ID
            """;

    public static final String SEARCH_CAMERA_SQL = """
            SELECT CAMERA_ID,
                   CAMERA_CODE,
                   NAME,
                   HOSTNAME,
                   STREAM_PATH,
                   WEBRTC_PORT,
                   RTSP_PORT,
                   HLS_PORT,
                   API_PORT,
                   LOCATION,
                   DESCRIPTION,
                   HARDWARE_TYPE,
                   ORIENTATION,
                   ENABLED,
                   CREATED_AT,
                   CREATED_BY,
                   UPDATED_AT,
                   UPDATED_BY
            FROM CAMERAS
            WHERE CAMERA_ID = :cameraId
            """;

    public static final String ADD_CAMERA_SQL = """
            INSERT INTO CAMERAS (
                CAMERA_CODE,
                NAME,
                HOSTNAME,
                STREAM_PATH,
                WEBRTC_PORT,
                RTSP_PORT,
                HLS_PORT,
                API_PORT,
                LOCATION,
                DESCRIPTION,
                HARDWARE_TYPE,
                ORIENTATION,
                ENABLED
            )
            VALUES (
                :cameraCode,
                :name,
                :hostname,
                :streamPath,
                :webrtcPort,
                :rtspPort,
                :hlsPort,
                :apiPort,
                :location,
                :description,
                :hardwareType,
                :orientation,
                :enabled
            )
            RETURNING CAMERA_ID,
                      CAMERA_CODE,
                      NAME,
                      HOSTNAME,
                      STREAM_PATH,
                      WEBRTC_PORT,
                      RTSP_PORT,
                      HLS_PORT,
                      API_PORT,
                      LOCATION,
                      DESCRIPTION,
                      HARDWARE_TYPE,
                      ORIENTATION,
                      ENABLED,
                      CREATED_AT,
                      CREATED_BY,
                      UPDATED_AT,
                      UPDATED_BY
            """;
}