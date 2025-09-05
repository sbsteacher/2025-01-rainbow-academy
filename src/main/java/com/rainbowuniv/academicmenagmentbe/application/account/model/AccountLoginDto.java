package com.rainbowuniv.academicmenagmentbe.application.account.model;

import com.rainbowuniv.academicmenagmentbe.common.model.JwtUser;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AccountLoginDto {
    private AccountLoginRes accountLoginRes;
    private JwtUser jwtUser;
}
