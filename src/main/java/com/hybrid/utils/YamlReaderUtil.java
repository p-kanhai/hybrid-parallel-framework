package com.hybrid.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.hybrid.exception.TestExecutionException;


import java.io.IOException;
import java.io.InputStream;

public class YamlReaderUtil {
    private static final ThreadLocal<YamlReaderUtil> instance = ThreadLocal.withInitial(YamlReaderUtil::new);

    private YamlReaderUtil() {
    }

    public static YamlReaderUtil getInstance() {
        return instance.get();
    }

    public <T> T readYaml(String filepath, Class<T> clazz) {

        try {
            InputStream input = clazz.getClassLoader().getResourceAsStream(filepath);
            if (input == null) {
                throw new TestExecutionException("Incorrect path: \n(" + filepath + ")");
            }
            ObjectMapper yamlMapper = new ObjectMapper(new YAMLFactory());
            return yamlMapper.readValue(input, clazz);
        } catch (IOException e) {
            throw new TestExecutionException(String.format("Issue while reading YAML file with path (%s)", filepath));

        }


    }


}
