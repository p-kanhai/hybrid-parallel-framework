package com.hybrid.model.config.web;

import lombok.Data;

import java.io.Serializable;

@Data
public class WebEnvDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String url;
    private String username;
    private String password;
}
