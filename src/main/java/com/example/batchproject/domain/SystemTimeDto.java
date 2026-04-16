package com.example.batchproject.domain;

public class SystemTimeDto {

    // 애플리케이션 이름(예: batch-project)을 내려주기 위한 필드
    private String appName;

    // DB에서 조회한 현재 시간을 담는 필드
    private String dbNow;

    public SystemTimeDto() {
    }

    public SystemTimeDto(String appName, String dbNow) {
        this.appName = appName;
        this.dbNow = dbNow;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getDbNow() {
        return dbNow;
    }

    public void setDbNow(String dbNow) {
        this.dbNow = dbNow;
    }
}
