package com.example.ShellScript1.reader;

import com.example.ShellScript1.model.Employee;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class OracleItemReader {
    @Bean
    @StepScope
    public JdbcCursorItemReader<Employee> reader(DataSource dataSource,
                                                 @Value("#{jobParameters['processDate']}") String processDate) {

        JdbcCursorItemReader<Employee> reader = new JdbcCursorItemReader<>();

        reader.setDataSource(dataSource);

        String sql = "SELECT ID, NAME, SALARY FROM EMP_SOURCE";

        reader.setSql(sql);

        reader.setRowMapper((rs, rowNum) -> {
            Employee e = new Employee();
            e.setId((int) rs.getLong("ID"));
            e.setName(rs.getString("NAME"));
            e.setSalary(rs.getDouble("SALARY"));
            return e;
        });

        return reader;
    }
}
