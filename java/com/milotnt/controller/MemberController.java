package com.milotnt.controller;

import com.milotnt.pojo.Member;
import com.milotnt.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/member")
public class MemberController {

    @Autowired
    private MemberService memberService;

    // 原有方法（保留）
    @RequestMapping("/selMember")
    public String selectMember(Model model) {
        List<Member> memberList = memberService.findAll();
        model.addAttribute("memberList", memberList);
        return "selectMember";
    }

    @RequestMapping("/toAddMember")
    public String toAddMember() {
        return "addMember";
    }

    @RequestMapping("/addMember")
    public String addMember(Member member) {
        // 原有逻辑（保留）
        return "redirect:selMember";
    }

    @RequestMapping("/delMember")
    public String deleteMember(Integer memberAccount) {
        memberService.deleteByMemberAccount(memberAccount);
        return "redirect:selMember";
    }

    @RequestMapping("/toUpdateMember")
    public String toUpdateMember(Integer memberAccount, Model model) {
        List<Member> memberList = memberService.selectByMemberAccount(memberAccount);
        model.addAttribute("memberList", memberList);
        return "updateMember";
    }

    @RequestMapping("/updateMember")
    public String updateMember(Member member) {
        memberService.updateMemberByMemberAccount(member);
        return "redirect:selMember";
    }

    @RequestMapping("/toSelByCard")
    public String toSelectByCardId() {
        return "selectByMemberAccount";
    }

    @RequestMapping("/selByCard")
    public String selectByCardId(Model model, Integer memberAccount) {
        List<Member> memberList = memberService.selectByMemberAccount(memberAccount);
        if (memberList != null) {
            model.addAttribute("memberList", memberList);
        } else {
            String message = "会员卡号不存在！";
            model.addAttribute("noMessage", message);
        }
        return "selectByMemberAccount";
    }

    // 新增：会员归档接口
    @RequestMapping("/archiveMember")
    public String archiveMember(Integer memberAccount) {
        memberService.archiveMember(memberAccount);
        return "redirect:selMember";
    }

    // 新增：高级查询接口
    @PostMapping("/advancedQuery")
    public String advancedQuery(@RequestParam Map<String, Object> condition, Model model) {
        List<Member> memberList = memberService.selectMemberByCondition(condition);
        model.addAttribute("memberList", memberList);
        return "selectMember"; // 复用原有列表页面
    }
}