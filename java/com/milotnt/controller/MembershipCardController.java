package com.milotnt.controller;

import com.milotnt.pojo.MembershipCard;
import com.milotnt.service.MembershipCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/membership")
public class MembershipCardController {

    @Autowired
    private MembershipCardService membershipCardService;

    // 办卡页面
    @RequestMapping("/toAddCard")
    public String toAddCard() {
        return "addMembershipCard";
    }

    // 办理会员卡
    @RequestMapping("/addCard")
    public String addCard(MembershipCard card) {
        membershipCardService.insertCard(card);
        return "redirect:selAllCard";
    }

    // 查所有卡
    @RequestMapping("/selAllCard")
    public String selectAllCard(Model model) {
        List<MembershipCard> cardList = membershipCardService.findAll();
        model.addAttribute("cardList", cardList);
        return "selectMembershipCard";
    }

    // 按会员查卡
    @RequestMapping("/selCardByMember")
    public String selectCardByMember(Integer memberAccount, Model model) {
        List<MembershipCard> cardList = membershipCardService.selectByMemberAccount(memberAccount);
        model.addAttribute("cardList", cardList);
        return "selectMembershipCard";
    }

    // 续费页面
    @RequestMapping("/toRenewCard")
    public String toRenewCard(Integer cardId, Model model) {
        MembershipCard card = membershipCardService.selectByCardId(cardId);
        model.addAttribute("card", card);
        return "renewMembershipCard";
    }

    // 续费
    @RequestMapping("/renewCard")
    public String renewCard(MembershipCard card) {
        membershipCardService.renewCard(card);
        return "redirect:selAllCard";
    }

    // 升级页面
    @RequestMapping("/toUpgradeCard")
    public String toUpgradeCard(Integer cardId, Model model) {
        MembershipCard card = membershipCardService.selectByCardId(cardId);
        model.addAttribute("card", card);
        return "upgradeMembershipCard";
    }

    // 升级
    @RequestMapping("/upgradeCard")
    public String upgradeCard(MembershipCard card) {
        membershipCardService.upgradeCard(card);
        return "redirect:selAllCard";
    }

    // 转让页面
    @RequestMapping("/toTransferCard")
    public String toTransferCard(Integer cardId, Model model) {
        MembershipCard card = membershipCardService.selectByCardId(cardId);
        model.addAttribute("card", card);
        return "transferMembershipCard";
    }

    // 转让
    @RequestMapping("/transferCard")
    public String transferCard(MembershipCard card) {
        membershipCardService.transferCard(card);
        return "redirect:selAllCard";
    }

    // 挂失
    @RequestMapping("/lossCard")
    public String lossCard(Integer cardId, String lossHandle) {
        membershipCardService.lossCard(cardId, lossHandle);
        return "redirect:selAllCard";
    }

    // 解挂
    @RequestMapping("/unLossCard")
    public String unLossCard(Integer cardId, String lossHandle) {
        membershipCardService.unLossCard(cardId, lossHandle);
        return "redirect:selAllCard";
    }
}