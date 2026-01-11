package com.milotnt.service;

import com.milotnt.pojo.Member;

import java.util.List;
import java.util.Map;

public interface MemberService {
    // 保留原有方法
    List<Member> findAll();
    Integer selectTotalCount();
    Boolean insertMember(Member member);
    Boolean updateMemberByMemberAccount(Member member);
    Boolean deleteByMemberAccount(Integer memberAccount);
    List<Member> selectByMemberAccount(Integer memberAccount);

    // 关键修改：参数改为Integer + String，匹配实现类
    Member userLogin(Integer account, String password);

    Boolean archiveMember(Integer memberAccount);
    List<Member> selectMemberByCondition(Map<String, Object> condition);
}