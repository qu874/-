package com.milotnt.mapper;

import com.milotnt.pojo.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 会员Mapper接口（无重复方法，参数类型统一，语义化参数名）
 */
@Mapper
public interface MemberMapper {
    // 1. 查询所有会员
    List<Member> findAll();

    // 2. 查询会员总数
    Integer selectTotalCount();

    // 3. 新增会员
    Boolean insertMember(Member member);

    // 4. 根据会员账号修改会员信息
    Boolean updateMemberByMemberAccount(Member member);

    // 5. 根据会员账号删除会员
    Boolean deleteByMemberAccount(Integer memberAccount);

    // 6. 根据会员账号查询会员
    List<Member> selectByMemberAccount(Integer memberAccount);

    // 7. 登录验证（核心：独立参数+@Param，account为Integer匹配实体类）
    Member selectByAccountAndPassword(
            @Param("account") Integer account,
            @Param("password") String password
    );

    // 8. 归档会员（语义化参数名：memberAccount）
    Boolean archiveMember(@Param("memberAccount") Integer memberAccount);

    // 9. 条件查询会员
    List<Member> selectMemberByCondition(Map<String, Object> condition);
}