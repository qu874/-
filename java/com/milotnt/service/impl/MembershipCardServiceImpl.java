package com.milotnt.service.impl;

import com.milotnt.mapper.MembershipCardMapper;
import com.milotnt.pojo.MembershipCard;
import com.milotnt.service.MembershipCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipCardServiceImpl implements MembershipCardService {

    @Autowired
    private MembershipCardMapper membershipCardMapper;

    @Override
    public Boolean insertCard(MembershipCard card) {
        return membershipCardMapper.insertCard(card);
    }

    @Override
    public Boolean renewCard(MembershipCard card) {
        return membershipCardMapper.renewCard(card);
    }

    @Override
    public Boolean upgradeCard(MembershipCard card) {
        return membershipCardMapper.upgradeCard(card);
    }

    @Override
    public Boolean transferCard(MembershipCard card) {
        return membershipCardMapper.transferCard(card);
    }

    @Override
    public Boolean lossCard(Integer cardId, String lossHandle) {
        return membershipCardMapper.lossCard(cardId, lossHandle);
    }

    @Override
    public Boolean unLossCard(Integer cardId, String lossHandle) {
        return membershipCardMapper.unLossCard(cardId, lossHandle);
    }

    @Override
    public List<MembershipCard> selectByMemberAccount(Integer account) {
        return membershipCardMapper.selectByMemberAccount(account);
    }

    @Override
    public List<MembershipCard> findAll() {
        return membershipCardMapper.findAll();
    }

    @Override
    public MembershipCard selectByCardId(Integer id) {
        return membershipCardMapper.selectByCardId(id);
    }
}