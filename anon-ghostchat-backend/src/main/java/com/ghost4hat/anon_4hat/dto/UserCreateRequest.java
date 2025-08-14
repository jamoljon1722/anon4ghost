package com.ghost4hat.anon_4hat.dto;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class UserCreateRequest {
    private String username;
    private String password;
}
