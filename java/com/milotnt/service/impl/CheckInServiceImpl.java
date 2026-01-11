package com.milotnt.service.impl;

import com.milotnt.mapper.CheckInRecordMapper;
import com.milotnt.pojo.CheckInRecord;
import com.milotnt.service.CheckInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckInServiceImpl implements CheckInService {

    @Autowired
    private CheckInRecordMapper checkInRecordMapper;

    @Override
    public Boolean checkIn(CheckInRecord record) {
        return checkInRecordMapper.checkIn(record);
    }

    @Override
    public Boolean checkOut(Integer checkId) {
        return checkInRecordMapper.checkOut(checkId);
    }

    @Override
    public List<CheckInRecord> selectByMemberAccount(Integer account) {
        return checkInRecordMapper.selectByMemberAccount(account);
    }

    @Override
    public List<CheckInRecord> findAll() {
        return checkInRecordMapper.findAll();
    }
}