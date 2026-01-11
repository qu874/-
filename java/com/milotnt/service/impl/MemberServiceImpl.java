package com.milotnt.service.impl;

import com.milotnt.mapper.MemberMapper;
import com.milotnt.pojo.Member;
import com.milotnt.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 会员Service实现类（适配修改后的Mapper接口）
 */
@Service
public class MemberServiceImpl implements MemberService {

    // 自动注入Mapper（确保Spring能扫描到Mapper接口）
    @Autowired
    private MemberMapper memberMapper;

    @Override
    public List<Member> findAll() {
        return memberMapper.findAll();
    }

    @Override
    public Integer selectTotalCount() {
        return memberMapper.selectTotalCount();
    }

    @Override
    public Boolean insertMember(Member member) {
        return memberMapper.insertMember(member);
    }

    @Override
    public Boolean updateMemberByMemberAccount(Member member) {
        return memberMapper.updateMemberByMemberAccount(member);
    }

    @Override
    public Boolean deleteByMemberAccount(Integer memberAccount) {
        return memberMapper.deleteByMemberAccount(memberAccount);
    }

    @Override
    public List<Member> selectByMemberAccount(Integer memberAccount) {
        return memberMapper.selectByMemberAccount(memberAccount);
    }

    // 登录方法：参数类型改为Integer（匹配实体类memberAccount）
    @Override
    public Member userLogin(Integer account, String password) {
        return memberMapper.selectByAccountAndPassword(account, password);
    }

    @Override
    public Boolean archiveMember(Integer memberAccount) {
        return memberMapper.archiveMember(memberAccount);
    }

    @Override
    public List<Member> selectMemberByCondition(Map<String, Object> condition) {
        return memberMapper.selectMemberByCondition(condition);
    }
}