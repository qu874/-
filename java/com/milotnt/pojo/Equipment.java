package com.milotnt.pojo;

import lombok.Data;

import java.util.Date;
@Data
public class Equipment {
    // 原有字段
    private Integer equipmentId;
    private String equipmentName;
    private String equipmentType;
    private Date buyTime;
    private String maintainRecord;
    private Integer useCount;
    private Date lastMaintainTime;

    // 新增：模板中需要的三个字段
    private String equipmentLocation; // 器材位置
    private String equipmentStatus;   // 器材状态
    private String equipmentMessage;  // 备注信息

    // 原有字段的getter/setter（保留）
    public Integer getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(Integer equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(String equipmentType) {
        this.equipmentType = equipmentType;
    }

    public Date getBuyTime() {
        return buyTime;
    }

    public void setBuyTime(Date buyTime) {
        this.buyTime = buyTime;
    }

    public String getMaintainRecord() {
        return maintainRecord;
    }

    public void setMaintainRecord(String maintainRecord) {
        this.maintainRecord = maintainRecord;
    }

    public Integer getUseCount() {
        return useCount;
    }

    public void setUseCount(Integer useCount) {
        this.useCount = useCount;
    }

    public Date getLastMaintainTime() {
        return lastMaintainTime;
    }

    public void setLastMaintainTime(Date lastMaintainTime) {
        this.lastMaintainTime = lastMaintainTime;
    }

    // 新增字段的getter/setter（核心）
    public String getEquipmentLocation() {
        return equipmentLocation;
    }

    public void setEquipmentLocation(String equipmentLocation) {
        this.equipmentLocation = equipmentLocation;
    }

    public String getEquipmentStatus() {
        return equipmentStatus;
    }

    public void setEquipmentStatus(String equipmentStatus) {
        this.equipmentStatus = equipmentStatus;
    }

    public String getEquipmentMessage() {
        return equipmentMessage;
    }

    public void setEquipmentMessage(String equipmentMessage) {
        this.equipmentMessage = equipmentMessage;
    }
}