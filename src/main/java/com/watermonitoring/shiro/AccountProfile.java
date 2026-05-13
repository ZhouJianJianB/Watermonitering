package com.watermonitoring.shiro;

import lombok.Data;

import java.io.Serializable;

@Data
public class AccountProfile implements Serializable {
    private int id;
    private String username;
}
