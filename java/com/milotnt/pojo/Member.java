package com.milotnt.pojo;

import lombok.Data; // 引入Lombok简化代码（需pom已加依赖）
import java.io.Serializable;

/**
 * 会员实体（扩展归档字段）
 */
@Data // 自动生成get/set/toString等
public class Member implements Serializable {
    private Integer memberAccount;      // 会员账号
    private String memberPassword;      // 密码
    private String memberName;          // 姓名
    private String memberGender;        // 性别
    private Integer memberAge;          // 年龄
    private Integer memberHeight;       // 身高
    private Integer memberWeight;       // 体重
    private Long memberPhone;           // 电话
    private String cardTime;            // 办卡时间
    private Integer cardClass;          // 购买课时
    private Integer cardNextClass;      // 剩余课时
    private Integer archiveStatus;      // 归档状态 0-未归档 1-已归档
    private String archiveTime;         // 归档时间
}