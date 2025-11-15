package com.hybrid.model.config.api;

import lombok.Data;

import java.io.Serializable;

@Data
class ApiDetailDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String endpoint;
    private String method;
}
