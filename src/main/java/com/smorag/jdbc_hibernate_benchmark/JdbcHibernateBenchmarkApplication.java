package com.smorag.jdbc_hibernate_benchmark;

import com.smorag.jdbc_hibernate_benchmark.benchmark.hibernate.HibernateOrderBenchmark;
import com.smorag.jdbc_hibernate_benchmark.benchmark.hibernate.HibernateUserBenchmark;
import com.smorag.jdbc_hibernate_benchmark.benchmark.jdbc.JdbcOrderBenchmark;
import com.smorag.jdbc_hibernate_benchmark.benchmark.jdbc.JdbcUserBenchmark;
import com.smorag.jdbc_hibernate_benchmark.utils.BenchmarkResultCollector;
import com.smorag.jdbc_hibernate_benchmark.utils.DatabaseCleaner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.hibernate.Version;

import javax.sql.DataSource;
import java.sql.SQLException;

@SpringBootApplication
public class JdbcHibernateBenchmarkApplication implements CommandLineRunner {

	private final HibernateUserBenchmark hibernateUserBenchmark;
	private final JdbcUserBenchmark jdbcUserBenchmark;
	private final HibernateOrderBenchmark hibernateOrderBenchmark;
	private final JdbcOrderBenchmark jdbcOrderBenchmark;
	private final BenchmarkResultCollector resultCollector;
	DataSource dataSource;

	public JdbcHibernateBenchmarkApplication(
			HibernateUserBenchmark hibernateUserBenchmark,
			JdbcUserBenchmark jdbcUserBenchmark,
			HibernateOrderBenchmark hibernateOrderBenchmark,
			JdbcOrderBenchmark jdbcOrderBenchmark,
			DataSource dataSource,
			BenchmarkResultCollector resultCollector) {
		this.hibernateUserBenchmark = hibernateUserBenchmark;
		this.jdbcUserBenchmark = jdbcUserBenchmark;
		this.hibernateOrderBenchmark = hibernateOrderBenchmark;
		this.jdbcOrderBenchmark = jdbcOrderBenchmark;
		this.dataSource = dataSource;
		this.resultCollector = resultCollector;
	}

	public static void main(String[] args) {
		SpringApplication.run(JdbcHibernateBenchmarkApplication.class, args);

	}

	@Override
	public void run(String... args) {
        DatabaseCleaner.clearDatabase(dataSource);
		BenchmarkRunner benchmarkRunner = new BenchmarkRunner(resultCollector);

		benchmarkRunner.startUserBenchmark(jdbcUserBenchmark, hibernateUserBenchmark, 30, resultCollector);
//		benchmarkRunner.startOrderBenchmark(jdbcOrderBenchmark, hibernateOrderBenchmark, 30, resultCollector);

	}

}
