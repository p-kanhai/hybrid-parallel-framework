package com.hybrid.exception;

public class TestExecutionException extends RuntimeException {

    public TestExecutionException() {
        new RuntimeException();
    }

    public TestExecutionException(Object object) {
        throw new RuntimeException(String.valueOf(object));
    }
}
