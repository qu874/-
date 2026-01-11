package com.milotnt.controller;

import com.milotnt.pojo.CheckInRecord;
import com.milotnt.service.CheckInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/checkin")
public class CheckInController {

    @Autowired
    private CheckInService checkInService;

    // 签到页面
    @RequestMapping("/toCheckIn")
    public String toCheckIn() {
        return "checkIn";
    }

    // 执行签到
    @RequestMapping("/doCheckIn")
    public String doCheckIn(CheckInRecord record) {
        // 校验会员卡状态（需关联会籍卡服务）
        record.setCheckStatus(0); // 默认签到成功
        checkInService.checkIn(record);
        return "redirect:selAllRecord";
    }

    // 签退
    @RequestMapping("/doCheckOut")
    public String doCheckOut(Integer checkId) {
        checkInService.checkOut(checkId);
        return "redirect:selAllRecord";
    }

    // 按会员查签到记录
    @RequestMapping("/selRecordByMember")
    public String selectRecordByMember(Integer memberAccount, Model model) {
        List<CheckInRecord> recordList = checkInService.selectByMemberAccount(memberAccount);
        model.addAttribute("recordList", recordList);
        return "selectCheckInRecord";
    }

    // 查所有签到记录
    @RequestMapping("/selAllRecord")
    public String selectAllRecord(Model model) {
        List<CheckInRecord> recordList = checkInService.findAll();
        model.addAttribute("recordList", recordList);
        return "selectCheckInRecord";
    }
}