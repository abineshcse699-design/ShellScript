package com.example.ShellScript1.writer;

import com.example.ShellScript1.model.Employee;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import javax.sql.DataSource;

@Configuration
public class OracleItemWriter {

    @Bean
    @StepScope
    public JdbcBatchItemWriter<Employee> writer(
            DataSource dataSource,
            @Value("#{jobParameters['processDate']}") String processDate) {

        JdbcBatchItemWriter<Employee> writer = new JdbcBatchItemWriter<>();
        writer.setDataSource(dataSource);

        writer.setSql(
                "INSERT INTO EMP_TARGET (ID, NAME, SALARY, PROCESS_DATE) " +
                        "VALUES (:id, :name, :salary, TO_DATE('" + processDate + "', 'YYYY-MM-DD'))"
        );

        writer.setItemSqlParameterSourceProvider(item ->
                new MapSqlParameterSource()
                        .addValue("id", item.getId())
                        .addValue("name", item.getName())
                        .addValue("salary", item.getSalary())
        );

        return writer;
    }
}