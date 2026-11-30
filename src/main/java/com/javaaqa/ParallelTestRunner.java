package com.javaaqa;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ParallelTestRunner {

    private static Callable<TestResult> fakeTest(
            String name,
            long duration,
            Status status
    ) {
        return () -> {
            Thread.sleep(duration);

            return new TestResult(
                    name,
                    status,
                    duration
            );
        };
    }

    public void runTests() throws InterruptedException, ExecutionException {

        List<Callable<TestResult>> tests = List.of(
                fakeTest("LoginTest", 400, Status.PASSED),
                fakeTest("CreateTaskTest", 500, Status.FAILED),
                fakeTest("CommentTest", 300, Status.PASSED),
                fakeTest("LogoutTest", 450, Status.PASSED),
                fakeTest("ProfileTest", 350, Status.FAILED),
                fakeTest("SearchTest", 400, Status.PASSED),
                fakeTest("SettingsTest", 300, Status.PASSED),
                fakeTest("NotificationTest", 500, Status.PASSED)
        );

        ExecutorService executor = Executors.newFixedThreadPool(4);

        long startTime = System.nanoTime();

        try {

            List<Future<TestResult>> futures =
                    executor.invokeAll(tests);

            List<TestResult> results = new ArrayList<>();

            for (Future<TestResult> future : futures) {
                results.add(future.get());
            }

            long endTime = System.nanoTime();

            long passed = results.stream()
                    .filter(result ->
                            result.status() == Status.PASSED)
                    .count();

            long failed = results.stream()
                    .filter(result ->
                            result.status() == Status.FAILED)
                    .count();

            long totalTestDuration = results.stream()
                    .mapToLong(TestResult::duration)
                    .sum();

            long realDuration = (endTime - startTime) / 1_000_000;

            long savedTime = totalTestDuration - realDuration;

            System.out.printf("Прошло: %d, упало: %d%n", passed, failed);
            System.out.printf(
                    "Суммарное время тестов: %d ms%n",
                    totalTestDuration
            );
            System.out.printf(
                    "Реальное время прогона: %d ms%n",
                    realDuration
            );
            System.out.printf(
                    "Параллельность сэкономила: %d ms%n",
                    savedTime
            );

        } finally {
            executor.shutdown();
        }
    }
}