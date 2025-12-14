package com.example.blog1.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id;
    private String userName;
    private String passWord;
    private String photo;
    private String githubUrl;
    private String role; // 用户角色：ADMIN、USER
    private Byte deleteFlag;
    private Date createTime;
}
