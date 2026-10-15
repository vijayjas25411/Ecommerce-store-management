package PojoClasses.AuthenticationManagementAPI.Request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestPojo {

    private String username;
    private String password;
}