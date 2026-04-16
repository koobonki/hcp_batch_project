package com.example.batchproject.service;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameter;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BatchJobService {

    private final JobLauncher jobLauncher;
    private final Job sampleJob;

    public BatchJobService(JobLauncher jobLauncher, Job sampleJob) {
        this.jobLauncher = jobLauncher;
        this.sampleJob = sampleJob;
    }

    public Map<String, Object> runSampleJob() throws Exception {
        // 실행 시각을 파라미터로 넣어 매번 다른 Job 실행으로 인식되게 만듭니다.
        Map<String, JobParameter<?>> params = new HashMap<>();
        params.put("requestedAt", new JobParameter<>(System.currentTimeMillis(), Long.class));

        JobExecution execution = jobLauncher.run(sampleJob, new JobParameters(params));

        Map<String, Object> result = new HashMap<>();
        result.put("jobName", execution.getJobInstance().getJobName());
        result.put("executionId", execution.getId());
        result.put("status", execution.getStatus().toString());
        return result;
    }
}
