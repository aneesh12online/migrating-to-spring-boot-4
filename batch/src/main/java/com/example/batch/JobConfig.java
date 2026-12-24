package com.example.batch;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
class JobConfig {

    static final List<String> OUTPUT = new CopyOnWriteArrayList<>();

    @Bean
    Job uppercaseJob(JobRepository repository, Step uppercaseStep) {
        return new JobBuilder("uppercaseJob", repository).start(uppercaseStep).build();
    }

    @Bean
    Step uppercaseStep(JobRepository repository, PlatformTransactionManager tx) {
        return new StepBuilder("uppercaseStep", repository)
                .<String, String>chunk(2, tx)
                .reader(new ListItemReader<>(List.of("a", "b", "c")))
                .processor(String::toUpperCase)
                .writer(chunk -> OUTPUT.addAll(chunk.getItems()))
                .build();
    }
}
