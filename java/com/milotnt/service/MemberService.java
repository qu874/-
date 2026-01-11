package com.milotnt.service;

import com.milotnt.pojo.Member;

import java.util.List;
import java.util.Map;

public interface MemberService {
    // 原有方法（保留）
    List<Member> findAll();
    Boolean insertMember(Member member);
    Boolean updateMemberByMemberAccount(Member member);
    Member userLogin(Member member);
    Boolean deleteByMemberAccount(Integer memberAccount);
    Integer selectTotalCount();
    List<Member> selectByMemberAccount(Integer memberAccount);

    // 新增方法
    Boolean archiveMember(Integer account); // 会员归档
    List<Member> selectMemberByCondition(Map<String, Object> condition); // 高级查询
}