package com.hybrid.model.config.api;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

@Data
public class ApiConfigDto  implements Serializable {
    private static final long serialVersionUID = 1L;

    private String env;
    private String baseUri;
    private Map<String, ApiDetailDto> apis;
}
