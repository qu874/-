package com.milotnt.mapper;

import com.milotnt.pojo.MembershipCard;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MembershipCardMapper {
    // 新增卡
    @Insert("INSERT INTO membership_card(member_account, card_type, card_status, start_time, end_time) " +
            "VALUES(#{memberAccount}, #{cardType}, #{cardStatus}, #{startTime}, #{endTime})")
    Boolean insertCard(MembershipCard card);

    // 续费
    @Update("UPDATE membership_card SET end_time=#{endTime}, renew_time=NOW() WHERE card_id=#{cardId}")
    Boolean renewCard(MembershipCard card);

    // 升级
    @Update("UPDATE membership_card SET card_type=#{cardType}, upgrade_record=#{upgradeRecord} WHERE card_id=#{cardId}")
    Boolean upgradeCard(MembershipCard card);

    // 转让
    @Update("UPDATE membership_card SET member_account=#{memberAccount}, transfer_record=#{transferRecord} WHERE card_id=#{cardId}")
    Boolean transferCard(MembershipCard card);

    // 挂失
    @Update("UPDATE membership_card SET card_status=1, loss_time=NOW(), loss_handle=#{lossHandle} WHERE card_id=#{cardId}")
    Boolean lossCard(@Param("cardId") Integer cardId, @Param("lossHandle") String lossHandle);

    // 解除挂失
    @Update("UPDATE membership_card SET card_status=0, loss_handle=#{lossHandle} WHERE card_id=#{cardId}")
    Boolean unLossCard(@Param("cardId") Integer cardId, @Param("lossHandle") String lossHandle);

    // 按会员查卡
    @Select("SELECT * FROM membership_card WHERE member_account=#{account}")
    List<MembershipCard> selectByMemberAccount(Integer account);

    // 查所有卡
    @Select("SELECT * FROM membership_card")
    List<MembershipCard> findAll();

    // 按ID查卡
    @Select("SELECT * FROM membership_card WHERE card_id=#{id}")
    MembershipCard selectByCardId(Integer id);
}