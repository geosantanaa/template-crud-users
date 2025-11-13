package com.example.users.user;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class UserResponseDTO {

    private Long id;
    private String name;
    private String email;
    private boolean loggedIn;
}
