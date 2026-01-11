package com.milotnt.service;

import com.milotnt.pojo.CheckInRecord;

import java.util.List;

public interface CheckInService {
    Boolean checkIn(CheckInRecord record);          // 签到
    Boolean checkOut(Integer checkId);              // 签退
    List<CheckInRecord> selectByMemberAccount(Integer account); // 按会员查记录
    List<CheckInRecord> findAll();                  // 查所有记录
}