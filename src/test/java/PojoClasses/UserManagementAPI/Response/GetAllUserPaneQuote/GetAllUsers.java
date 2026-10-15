package PojoClasses.UserManagementAPI.Response.GetAllUserPaneQuote;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetAllUsers {

    private Address address;
    private int id;
    private String email;
    private String username;
    private String password;
    @JsonProperty("name")
    private Name name;
    private String phone;
    @JsonProperty("__v")
    private int __v;
}
