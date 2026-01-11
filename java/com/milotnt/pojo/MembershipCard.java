package com.milotnt.pojo;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 会籍卡实体
 */
@Data
public class MembershipCard implements Serializable {
    private Integer cardId;          // 卡ID
    private Integer memberAccount;   // 关联会员账号
    private String cardType;         // 卡类型
    private Integer cardStatus;      // 卡状态 0-正常 1-挂失 2-冻结 3-过期
    private Date startTime;          // 生效时间
    private Date endTime;            // 过期时间
    private Date renewTime;          // 最后续费时间
    private String upgradeRecord;    // 升级记录
    private String transferRecord;   // 转让记录
    private Date lossTime;           // 挂失时间
    private String lossHandle;       // 挂失处理结果
}