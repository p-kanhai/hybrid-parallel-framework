package com.hybrid.model.config.web;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

@Data
public class WebConfigDto  implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<String, Map<String, WebEnvDto>> applications;

}
