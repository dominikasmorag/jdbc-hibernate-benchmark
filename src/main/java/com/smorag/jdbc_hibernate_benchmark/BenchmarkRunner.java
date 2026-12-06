package com.smorag.jdbc_hibernate_benchmark;

import com.smorag.jdbc_hibernate_benchmark.benchmark.hibernate.HibernateOrderBenchmark;
import com.smorag.jdbc_hibernate_benchmark.benchmark.hibernate.HibernateUserBenchmark;
import com.smorag.jdbc_hibernate_benchmark.benchmark.jdbc.JdbcOrderBenchmark;
import com.smorag.jdbc_hibernate_benchmark.benchmark.jdbc.JdbcUserBenchmark;
import com.smorag.jdbc_hibernate_benchmark.entity.Order;
import com.smorag.jdbc_hibernate_benchmark.entity.User;
import com.smorag.jdbc_hibernate_benchmark.utils.BenchmarkChartGenerator;
import com.smorag.jdbc_hibernate_benchmark.utils.BenchmarkResultCollector;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

// wu - załączniki - badania, excel
// demo podczas obrony - filmik z zainicjalizowaniem funkcji pomiaru czasów -> wyniki rezultatów -> wykresy ->załączniki - w ramach załączników lin do zew. repozytorium  (drive)
@Component
public class BenchmarkRunner {
    private final BenchmarkResultCollector resultCollector;

    public BenchmarkRunner(BenchmarkResultCollector resultCollector) {
        this.resultCollector = resultCollector;
    }

    public void startUserBenchmark(JdbcUserBenchmark jdbcUserBenchmark, HibernateUserBenchmark hibernateUserBenchmark, int iterationQuantity, BenchmarkResultCollector resultCollector) {
//        insertUserData(BenchmarkData.USERS_10K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        insertUserData(BenchmarkData.USERS_50K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        insertUserData(BenchmarkData.USERS_100K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        generateChart();
//
//        selectUserData(BenchmarkData.USERS_10K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        selectUserData(BenchmarkData.USERS_50K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        selectUserData(BenchmarkData.USERS_100K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        generateChart();
//
//        deleteUserData(BenchmarkData.USERS_10K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        deleteUserData(BenchmarkData.USERS_50K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        deleteUserData(BenchmarkData.USERS_100K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        generateChart();
//
//        updateUserData(BenchmarkData.USERS_10K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        updateUserData(BenchmarkData.USERS_50K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        updateUserData(BenchmarkData.USERS_100K, jdbcUserBenchmark, hibernateUserBenchmark, iterationQuantity);
//        generateChart();
    }

    private void insertUserData(List<User> users, JdbcUserBenchmark jdbcUserBenchmark, HibernateUserBenchmark hibernateUserBenchmark, int iterationQuantity) {
        jdbcUserBenchmark.saveAll(users, iterationQuantity, true);
        hibernateUserBenchmark.saveAll(users, iterationQuantity, true);
    }

    private void selectUserData(List<User> users, JdbcUserBenchmark jdbcUserBenchmark, HibernateUserBenchmark hibernateUserBenchmark, int iterationQuantity) {
        jdbcUserBenchmark.findAll(users, iterationQuantity);
        hibernateUserBenchmark.findAll(users, iterationQuantity);
    }

    private void deleteUserData(List<User> users, JdbcUserBenchmark jdbcUserBenchmark, HibernateUserBenchmark hibernateUserBenchmark, int iterationQuantity) {
        jdbcUserBenchmark.deleteUsers(users, iterationQuantity, true);
        hibernateUserBenchmark.deleteAll(users, iterationQuantity, true, false);
        hibernateUserBenchmark.deleteAll(users, iterationQuantity, true, true);
    }

    private void updateUserData(List<User> users, JdbcUserBenchmark jdbcUserBenchmark, HibernateUserBenchmark hibernateUserBenchmark, int iterationQuantity) {
        jdbcUserBenchmark.updateAllFirstNames(users, iterationQuantity);
        hibernateUserBenchmark.updateAllFirstNames(users, iterationQuantity);
    }

//    private void startOrderBenchmarkWithData(List<Order> orders, JdbcOrderBenchmark jdbcOrderBenchmark, HibernateOrderBenchmark hibernateOrderBenchmark, int iterationQuantity) {
//        jdbcOrderBenchmark.saveAll(orders, iterationQuantity, true);
//        hibernateOrderBenchmark.saveAll(orders, iterationQuantity, true);

//        jdbcOrderBenchmark.findAll(orders, iterationQuantity, true);
//        hibernateOrderBenchmark.findAll(orders, iterationQuantity, true);
//
//        jdbcOrderBenchmark.updateAllStatuses(orders, iterationQuantity, true);
//        hibernateOrderBenchmark.updateAllStatuses(orders, iterationQuantity, true);
//
//        jdbcOrderBenchmark.deleteAll(orders, iterationQuantity, true);
//        hibernateOrderBenchmark.deleteAll(orders, iterationQuantity, true, false);
//}

        private void generateChart() {
            try {
                BenchmarkChartGenerator.generateAll(resultCollector.getResults());
            } catch (IOException ex) {
                ex.printStackTrace();
            } finally {
                resultCollector.clear();
            }
        }
}
//        jdbcUserBenchmark.findAll(users, iterationQuantity, true);
//        hibernateUserBenchmark.findAll(users, iterationQuantity, true);

//        jdbcUserBenchmark.updateAllFirstNames(users, iterationQuantity, true);
//        hibernateUserBenchmark.updateAllFirstNames(users, iterationQuantity, true);

//        jdbcUserBenchmark.deleteUsers(users, iterationQuantity, true);
//        hibernateUserBenchmark.deleteAll(users, iterationQuantity, true, false);


//        public void startOrderBenchmark(JdbcOrderBenchmark jdbcOrderBenchmark, HibernateOrderBenchmark hibernateOrderBenchmark, int iterationQuantity, BenchmarkResultCollector resultCollector) {
//        startOrderBenchmarkWithData(BenchmarkData.ORDERS_10K, jdbcOrderBenchmark, hibernateOrderBenchmark, iterationQuantity);
//        startOrderBenchmarkWithData(BenchmarkData.ORDERS_50K, jdbcOrderBenchmark, hibernateOrderBenchmark, iterationQuantity);
//        startOrderBenchmarkWithData(BenchmarkData.ORDERS_100K, jdbcOrderBenchmark, hibernateOrderBenchmark, iterationQuantity);
//

