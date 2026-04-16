package com.example.batchproject.controller;

import com.example.batchproject.domain.SystemTimeDto;
import com.example.batchproject.mapper.SystemMapper;
import com.example.batchproject.service.BatchJobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Tag(name = "Batch API", description = "배치 실행 및 DB 연결 확인 API")
@RestController
@RequestMapping("/api/batch")
public class BatchController {

    private final BatchJobService batchJobService;
    private final SystemMapper systemMapper;

    public BatchController(BatchJobService batchJobService, SystemMapper systemMapper) {
        this.batchJobService = batchJobService;
        this.systemMapper = systemMapper;
    }

    @Operation(summary = "Oracle DB 연결 확인", description = "Oracle DB에서 현재 시간을 조회해 연결 상태를 확인합니다.")
    @GetMapping("/db-time")
    public ResponseEntity<SystemTimeDto> getDbTime() {
        // Mapper를 호출해서 DB 현재 시간을 조회합니다.
        String dbNow = systemMapper.selectCurrentTime();
        return ResponseEntity.ok(new SystemTimeDto("batch-project", dbNow));
    }

    @Operation(summary = "배치 Job 수동 실행", description = "sampleJob을 즉시 1회 실행합니다.")
    @PostMapping("/run")
    public ResponseEntity<Map<String, Object>> runBatchJob() throws Exception {
        // 서비스에서 JobLauncher를 이용해 배치를 실행합니다.
        Map<String, Object> result = batchJobService.runSampleJob();
        return ResponseEntity.ok(result);
    }
}
