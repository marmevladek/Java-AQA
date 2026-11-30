package com.javaaqa;

import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ParallelTestRunner runner = new ParallelTestRunner();
        runner.runTests();
    }
}
