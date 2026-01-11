package com.milotnt.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis配置：扫描所有Mapper接口
 */
@Configuration
@MapperScan("com.milotnt.mapper") // 扫描所有Mapper包
public class MyBatisConfig {
}