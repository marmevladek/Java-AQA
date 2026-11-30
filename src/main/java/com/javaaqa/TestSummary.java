package com.javaaqa;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestSummary {


    public void printSummary(List<TestResult> run) {
        Map<Status, List<String>> testsByStatus = run.stream()
                .collect(Collectors.groupingBy(
                        TestResult::status,
                        Collectors.mapping(
                                TestResult::name,
                                Collectors.toList()
                        )
                ));

        List<String> top3 = run.stream()
                .sorted((a, b) -> Long.compare(b.duration(), a.duration()))
                .limit(3)
                .map(TestResult::name)
                .toList();

        double averagePassed = run.stream()
                .filter(test -> test.status() == Status.PASSED)
                .collect(Collectors.averagingLong(TestResult::duration));

        System.out.println("=== Сводка прогона ===");

        List.of(Status.PASSED, Status.FAILED, Status.SKIPPED)
                .forEach(status -> {
                    List<String> names = testsByStatus.getOrDefault(status, List.of());

                    System.out.println(
                            status + " (" + names.size() + "): "
                                    + String.join(", ", names)
                    );
                });

        System.out.println("Топ-3 долгих: " + String.join(", ", top3));
        System.out.println("Среднее время прошедших: " + averagePassed + " ms");
    }
}
