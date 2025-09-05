package com.rainbowuniv.academicmenagmentbe.application.account;

import com.rainbowuniv.academicmenagmentbe.application.account.model.*;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface AccountMapper {
    AccountLoginRes findByLoginId(AccountLoginReq req);

    AccountFindIdRes findIdByEmailAndPhone(AccountFindIdReq req);

    String findDeptCodeByUserId(int userId);
}