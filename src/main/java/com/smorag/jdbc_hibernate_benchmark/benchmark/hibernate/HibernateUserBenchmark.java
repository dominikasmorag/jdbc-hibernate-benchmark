package com.smorag.jdbc_hibernate_benchmark.benchmark.hibernate;

import com.smorag.jdbc_hibernate_benchmark.BenchmarkData;
import com.smorag.jdbc_hibernate_benchmark.entity.User;
import com.smorag.jdbc_hibernate_benchmark.repository.hibernate.UserJpaRepository;
import com.smorag.jdbc_hibernate_benchmark.utils.BenchmarkResultCollector;
import com.smorag.jdbc_hibernate_benchmark.utils.CsvWriter;
import com.smorag.jdbc_hibernate_benchmark.utils.DatabaseCleaner;
import enums.QueryType;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Service
public class HibernateUserBenchmark extends HibernateBaseBenchmark{
    private final UserJpaRepository userJpaRepository;
    private final static String ENTITY_NAME = "User";
    private final static String REPORT_FILE_NAME = ENTITY_NAME + DAY + MONTH + ".csv";
    private final CsvWriter csvWriter;
    private final BenchmarkResultCollector resultCollector;

    public HibernateUserBenchmark(UserJpaRepository userJpaRepository, DataSource dataSource, BenchmarkResultCollector resultCollector) {
        super(dataSource);
        this.userJpaRepository = userJpaRepository;
        this.csvWriter = new CsvWriter(REPORT_FILE_NAME);
        this.resultCollector = resultCollector;
    }

    public void saveAll(List<User> userList, int iterationQuantity, boolean measureTime) {

        String method = "saveAll()";

        List<Long> times = new ArrayList<>();

        if (measureTime) {
            System.out.println("=====================\nHIBERNATE\n=====================\nEntity: " + ENTITY_NAME + "\nIteration quantity: " + iterationQuantity + "\nList size: " + userList.size() + "\nMethod: " + method + "\n----------------------");
            csvWriter.initColumnNames(COLUMN_NAMES);
        for (int i = 0; i < iterationQuantity ; i++) {
            List<User> copyUsers = BenchmarkData.cloneUsers(userList);
            long start = System.currentTimeMillis();
            userJpaRepository.saveAll(copyUsers);
            long finish = System.currentTimeMillis() - start;
            System.out.print((i + 1) + ". " + finish + "ms |");
            csvWriter.appendRow((i+1), FRAMEWORK, ENTITY_NAME, QueryType.INSERT, userList.size(), finish, method);
            DatabaseCleaner.clearDatabase(dataSource);
            times.add(finish);
        }

            if (measureTime) {
                resultCollector.add(FRAMEWORK, ENTITY_NAME, "INSERT", userList.size(), times);
                System.out.println("Dodanp wunik. Collector size: " + resultCollector.getResults().size());
            }

            } else {
                DatabaseCleaner.clearDatabase(dataSource);
                List<User> copyUsers = BenchmarkData.cloneUsers(userList);
                userJpaRepository.saveAll(copyUsers);
            }
        }

        public List<User> findAll(List<User> userList, int iterationQuantity) {
            List<User> users = new ArrayList<>();
            saveAll(userList, 1, false);

            List<Long> times = new ArrayList<>();

            String method = "findAll()";
            System.out.println("=====================\nHIBERNATE\n=====================\nEntity: " + ENTITY_NAME + "\nIteration quantity: " + iterationQuantity + "\nList size: " + userList.size() + "\nMethod: " + method + "\n----------------------");

            csvWriter.initColumnNames(COLUMN_NAMES);
            for (int i = 0; i < iterationQuantity; i++) {

            long start = System.currentTimeMillis();
            users = userJpaRepository.findAll();
            long finish = System.currentTimeMillis() - start;

            System.out.print((i + 1) + ". " + finish + "ms |");
            csvWriter.appendRow((i+1), FRAMEWORK, ENTITY_NAME, QueryType.SELECT, userList.size(), finish, method);
            times.add(finish);
            }

            resultCollector.add(FRAMEWORK, ENTITY_NAME, "SELECT", userList.size(), times);

            DatabaseCleaner.clearDatabase(dataSource);

            return users;
        }

        public void deleteAll(List<User> userList, int iterationQuantity, boolean measureTime, boolean batch) {
            if(measureTime) {

                String method = batch ? "deleteAllInBatch()" : "deleteAll()";
                System.out.println("=====================\nHIBERNATE\n=====================\nEntity: " + ENTITY_NAME + "\nIteration quantity: " + iterationQuantity + "\nList size: " + userList.size() + "\nMethod: " + method + "\n----------------------");

                csvWriter.initColumnNames(COLUMN_NAMES);

                List<Long> times = new ArrayList<>();

                for (int i = 0; i < iterationQuantity; i++) {
                    List<User> copyUsers = BenchmarkData.cloneUsers(userList);
                    saveAll(copyUsers, 1, false);
                    long start = System.currentTimeMillis();
                    if(batch) {
                        userJpaRepository.deleteAllInBatch();
                    } else {
                        userJpaRepository.deleteAll();
                    }
                    long finish = System.currentTimeMillis() - start;
                    System.out.print((i + 1) + ". " + finish + "ms |");
                    csvWriter.appendRow((i+1), FRAMEWORK, ENTITY_NAME, QueryType.DELETE, userList.size(), finish, method);
                    times.add(finish);
                }
                if (batch) {
                    resultCollector.add(FRAMEWORK + " - BATCH", ENTITY_NAME, "DELETE", userList.size(), times);
                } else {
                    resultCollector.add(FRAMEWORK, ENTITY_NAME, "DELETE", userList.size(), times);
                }

            }
            DatabaseCleaner.clearDatabase((dataSource));
        }

        public void updateAllFirstNames(List<User> userList, int iterationQuantity) {
            String method = "updateAllFirstNames()";

            List<Long> times = new ArrayList<>();

            System.out.println("=====================\nHIBERNATE\n=====================\nEntity: " + ENTITY_NAME + "\nIteration quantity: " + iterationQuantity + "\nList size: " + userList.size() + "\nMethod: " + method + "\nQuery: UPDATE User u SET u.firstName = :firstName\n----------------------");

            csvWriter.initColumnNames(COLUMN_NAMES);

            saveAll(userList, 1, false);
            for (int i = 0; i < iterationQuantity; i++) {

                long start = System.currentTimeMillis();
                userJpaRepository.updateAllFirstNames("Updated_" + i);

                long finish = System.currentTimeMillis() - start;
                System.out.print((i + 1) + ". " + finish + "ms |");
                csvWriter.appendRow((i+1), FRAMEWORK, ENTITY_NAME, QueryType.UPDATE, userList.size(), finish, "UPDATE User u SET u.firstName = :firstName");
                times.add(finish);
            }
            resultCollector.add(FRAMEWORK, ENTITY_NAME, "UPDATE", userList.size(), times);

            DatabaseCleaner.clearDatabase(dataSource);
        }

}
