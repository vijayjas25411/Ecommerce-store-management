package PojoClasses.UserManagementAPI.Response.DeleteUser;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteUser {

    private Address address;
    private int id;
    private String email;
    private String username;
    private String password;
    private Name name;
    private String phone;
    @JsonProperty("__v")
    private int __v;
}
