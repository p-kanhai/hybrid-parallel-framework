package com.hybrid.utils;

import com.hybrid.model.config.web.WebConfigDto;

import static com.hybrid.constant.FrameworkFileConstants.PATH_YAML_WEB;

public class YamlWebReaderUtil {

    public static void main(String[] args) {
        WebConfigDto yamlWebReaderUtil = YamlWebReaderUtil.getWebConfig();
        System.out.println(yamlWebReaderUtil);
    }
    private static final ThreadLocal<WebConfigDto> webData = new ThreadLocal<>();

    public static WebConfigDto getWebConfig() {
        if (webData.get() == null) {
            WebConfigDto config = YamlReaderUtil.getInstance().readYaml(PATH_YAML_WEB, WebConfigDto.class);
            webData.set(config);
        }
        return webData.get();
    }

    public static void clear() {
        webData.remove();
    }


}
