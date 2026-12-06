package com.smorag.jdbc_hibernate_benchmark.utils;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class BenchmarkResultCollector {
    private final List<BenchmarkResult> results = new ArrayList<>();

    public void add(String framework, String entity, String operation, long records, List<Long> times) {
        results.add(new BenchmarkResult(framework, entity, operation, records, times));
    }

    public List<BenchmarkResult> getResults() {
        return Collections.unmodifiableList(results);
    }

    public void clear() {
        results.clear();
    }
}
