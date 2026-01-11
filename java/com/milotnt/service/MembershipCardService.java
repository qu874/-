package com.milotnt.service;

import com.milotnt.pojo.MembershipCard;

import java.util.List;

public interface MembershipCardService {
    Boolean insertCard(MembershipCard card);          // 办卡
    Boolean renewCard(MembershipCard card);           // 续费
    Boolean upgradeCard(MembershipCard card);         // 升级
    Boolean transferCard(MembershipCard card);        // 转让
    Boolean lossCard(Integer cardId, String lossHandle); // 挂失
    Boolean unLossCard(Integer cardId, String lossHandle); // 解挂
    List<MembershipCard> selectByMemberAccount(Integer account); // 按会员查卡
    List<MembershipCard> findAll();                  // 查所有卡
    MembershipCard selectByCardId(Integer id);        // 按ID查卡
}