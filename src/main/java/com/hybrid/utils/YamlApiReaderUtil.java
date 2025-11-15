package com.hybrid.utils;

import com.hybrid.model.config.api.ApiConfigDto;

public class YamlApiReaderUtil {

    private static final ThreadLocal<ApiConfigDto> apiData = new ThreadLocal<>();

    public static ApiConfigDto getApiConfig(String filepath, String env) {
        if (apiData.get() == null) {
            ApiConfigDto config = YamlReaderUtil.getInstance().readYaml(filepath, ApiConfigDto.class);
            apiData.set(config);
        }
        return apiData.get();
    }

    public static void clear() {
        apiData.remove();
    }
}
