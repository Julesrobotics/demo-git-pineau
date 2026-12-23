package org.sebsy.compta.infra;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;

public class Db {

    private static final HikariDataSource DATA_SOURCE = createDataSource();

    private static HikariDataSource createDataSource() {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(Env.required("DB_URL"));
        config.setUsername(Env.required("DB_USER"));
        config.setPassword(Env.required("DB_PASSWORD"));

        config.setMaximumPoolSize(5);
        config.setConnectionTimeout(3000);
        config.setLeakDetectionThreshold(5000);

        return new HikariDataSource(config);
    }

    public static DataSource dataSource() {
        return DATA_SOURCE;
    }
}