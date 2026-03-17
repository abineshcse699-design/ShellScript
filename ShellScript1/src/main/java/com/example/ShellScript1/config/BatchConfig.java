package com.example.ShellScript1.config;
import com.example.ShellScript1.model.Employee;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
@Configuration
public class BatchConfig {


    @Bean
    public Step step1(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager,
                      ItemReader<Employee> reader,
                      ItemProcessor<Employee,Employee> processor,
                      ItemWriter<Employee> writer) {


        return new StepBuilder("step1", jobRepository)
                .<Employee,Employee>chunk(10, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }


    @Bean
    public Job employeeJob(JobRepository jobRepository, Step step1) {

        return new JobBuilder("employeeJob", jobRepository)
                .start(step1)
                .incrementer(new org.springframework.batch.core.launch.support.RunIdIncrementer())
                .build();
    }
}