package com.example.batchproject.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemMapper {

    // Oracle DB의 현재 시간을 문자열로 조회합니다.
    String selectCurrentTime();
}
