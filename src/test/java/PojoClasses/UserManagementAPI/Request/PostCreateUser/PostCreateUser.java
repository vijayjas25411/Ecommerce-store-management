package PojoClasses.UserManagementAPI.Request.PostCreateUser;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostCreateUser {

    private String email;
    private String username;
    private String password;
}
