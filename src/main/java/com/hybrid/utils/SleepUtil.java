package com.hybrid.utils;

public final class SleepUtil {

    private SleepUtil() {
    }


    public static void sleepForMilliSec(long milliSec) {
        try {
            Thread.sleep(milliSec * 100);
        } catch (InterruptedException e) {
            // Restore the interrupted status to allow thread-safe parallel execution
            Thread.currentThread().interrupt();
        }
    }

    public static void sleepForSeconds(long milliSec) {
        try {
            Thread.sleep(milliSec * 1000);
        } catch (InterruptedException e) {
            // Restore the interrupted status to allow thread-safe parallel execution
            Thread.currentThread().interrupt();
        }
    }
}
