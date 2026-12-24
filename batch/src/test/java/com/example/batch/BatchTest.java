package com.example.batch;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class BatchTest {

    @Autowired JobOperator operator;
    @Autowired Job job;
    @Autowired JdbcTemplate jdbc;

    @Test
    void jobRunsAndMetadataIsStoredInTheDatabase() throws Exception {
        JobExecution execution = operator.start(job, new JobParameters());
        assertThat(execution.getExitStatus().getExitCode()).isEqualTo("COMPLETED");
        assertThat(JobConfig.OUTPUT).containsExactly("A", "B", "C");
        Integer rows = jdbc.queryForObject("select count(*) from BATCH_JOB_INSTANCE", Integer.class);
        assertThat(rows).isGreaterThanOrEqualTo(1);
    }
}
