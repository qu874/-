package com.milotnt.mapper;

import com.milotnt.pojo.CheckInRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CheckInRecordMapper {
    // 签到
    @Insert("INSERT INTO check_in_record(member_account, check_time, verify_type, check_status) " +
            "VALUES(#{memberAccount}, NOW(), #{verifyType}, #{checkStatus})")
    Boolean checkIn(CheckInRecord record);

    // 签退（更新时长）
    @Update("UPDATE check_in_record SET check_out_time=NOW(), fitness_duration=TIMESTAMPDIFF(MINUTE, check_time, NOW()) " +
            "WHERE check_id=#{checkId}")
    Boolean checkOut(Integer checkId);

    // 按会员查签到记录
    @Select("SELECT * FROM check_in_record WHERE member_account=#{account} ORDER BY check_time DESC")
    List<CheckInRecord> selectByMemberAccount(Integer account);

    // 查所有签到记录
    @Select("SELECT * FROM check_in_record ORDER BY check_time DESC")
    List<CheckInRecord> findAll();
}