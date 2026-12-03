package com.deguzman.dsas_backend.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@CrossOrigin
public class CameraListResponse {
    List<Camera> list;

    public List<Camera> getList() {
        return list;
    }

    public void setList(List<Camera> list) {
        this.list = list;
    }
}
