package PojoClasses.JSONPlaceHolderAPI.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetAllUsersResponsePayloads {

    private int id;
    private String name;
    private String username;
    private String email;

    private Address address;

    private String phone;
    private String website;

    private Company company;
}
