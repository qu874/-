package com.milotnt.mapper;

import com.milotnt.pojo.Member;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface MemberMapper {
    // 1. findAll方法：删除@Select注解（如果有的话），只保留方法定义
    List<Member> findAll();

    // 2. selectTotalCount方法：删除@Select注解，只保留方法定义（关键！）
    Integer selectTotalCount();

    // 其他方法（保留，但如果有注解+XML重复，也按此规则删除注解）
    Boolean insertMember(Member member);
    Boolean updateMemberByMemberAccount(Member member);
    Boolean deleteByMemberAccount(Integer memberAccount);
    List<Member> selectByMemberAccount(Integer memberAccount);
    Member selectByAccountAndPassword(Member member);
    Boolean archiveMember(Integer account);
    List<Member> selectMemberByCondition(Map<String, Object> condition);

    Member selectByAccountAndPassword(
            @Param("account") String account,
            @Param("password") String password);
}