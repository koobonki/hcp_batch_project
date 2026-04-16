package com.example.batchproject.config;

import com.example.batchproject.mapper.SystemMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
public class BatchJobConfig {

    private static final Logger log = LoggerFactory.getLogger(BatchJobConfig.class);

    @Bean
    public Job sampleJob(JobRepository jobRepository, Step sampleStep) {
        // Job은 여러 Step을 묶은 단위입니다.
        return new JobBuilder("sampleJob", jobRepository)
                // 같은 Job을 다시 실행할 수 있도록 실행 번호를 자동 증가시킵니다.
                .incrementer(new RunIdIncrementer())
                .start(sampleStep)
                .build();
    }

    @Bean
    public Step sampleStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            SystemMapper systemMapper
    ) {
        // Step 안에서 실제 배치 로직(여기서는 Tasklet)을 실행합니다.
        return new StepBuilder("sampleStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    // MyBatis Mapper를 이용해 Oracle DB 시간을 조회합니다.
                    String dbNow = systemMapper.selectCurrentTime();
                    log.info("[BATCH] Oracle DB 현재 시간: {}", dbNow);
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }
}
