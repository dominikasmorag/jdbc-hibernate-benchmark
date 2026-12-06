package com.smorag.jdbc_hibernate_benchmark.utils;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BenchmarkChartGenerator {

    private static final String CHART_DIR = "benchmark-results/charts";

    /**
     * Generates chart based on list of benchmark results
     *
     * @param results List of BenchmarkResult objects
     */
    public static void generateAll(List<BenchmarkResult> results) throws IOException {
        System.out.println("GENERATE CHART");
        Map<String, List<BenchmarkResult>> map = new LinkedHashMap<>();

        for (BenchmarkResult r : results) {
            String key = r.getEntity() + "|" + r.getOperation();

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(r);
        }

        System.out.println("Results count: " + results.size());
        System.out.println("<Map> count: " + map.size());

        File dir = new File(CHART_DIR);
        System.out.println("dir name: " + dir.getName());


        if(!dir.exists() && !dir.mkdirs()) {
            throw new IOException("Can nott create the directory");
        }

        for (List<BenchmarkResult> group : map.values()) {
            generateOperationChart(group, dir);
        }
    }

    private static void generateOperationChart(List<BenchmarkResult> results, File dir) throws IOException {
        BenchmarkResult r1 = results.get(0);
        System.out.println("Results size: " + results.size());
        System.out.println("generateOperationChart");

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (BenchmarkResult r : results) {
            String series = String.format("%s -%dk", r.getFramework(), r.getRecords() / 1000);
            List<Long> times = r.getTimes();

            for (int i = 0; i < times.size(); i++) {
                dataset.addValue(times.get(i), series, String.valueOf(i+1));
            }
        }

        String title = String.format("%s - %s", r1.getOperation(), r1.getEntity());

        JFreeChart chart = ChartFactory.createBarChart(
                title, "Iteration", "Time [ms]", dataset, PlotOrientation.VERTICAL, true, true, false
        );

        String filename = String.format("%s_%s.png", r1.getOperation().toLowerCase(),r1.getEntity().toLowerCase());

        ChartUtilities.saveChartAsPNG(new File(dir, filename), chart, 1200, 700);
    }
}
