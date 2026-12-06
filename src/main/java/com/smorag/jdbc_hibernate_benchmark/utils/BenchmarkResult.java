package com.smorag.jdbc_hibernate_benchmark.utils;

import java.util.List;

public class BenchmarkResult {
    private final String framework;
    private final String entity;
    private final String operation;
    private final long records;
    private final List<Long> times;

    public BenchmarkResult(String framework, String entity, String operation, long records, List<Long> times) {
        this.framework = framework;
        this.entity = entity;
        this.operation = operation;
        this.records = records;
        this.times = times;
    }

    public String getFramework() {
        return framework;
    }

    public String getEntity() {
        return entity;
    }

    public String getOperation() {
        return operation;
    }

    public long getRecords() {
        return records;
    }

    public List<Long> getTimes() {
        return times;
    }


}
