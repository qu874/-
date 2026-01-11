package com.milotnt.pojo;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 入场签到记录
 */
@Data
public class CheckInRecord implements Serializable {
    private Integer checkId;          // 签到ID
    private Integer memberAccount;   // 会员账号
    private Date checkTime;          // 签到时间
    private String verifyType;       // 验证方式
    private Integer checkStatus;     // 签到状态
    private Integer fitnessDuration; // 健身时长
    private Date checkOutTime;       // 签退时间
}