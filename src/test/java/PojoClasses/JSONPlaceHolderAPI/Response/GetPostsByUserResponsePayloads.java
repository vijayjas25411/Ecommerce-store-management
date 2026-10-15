package PojoClasses.JSONPlaceHolderAPI.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetPostsByUserResponsePayloads {

    private int userId;
    private int id;
    private String title;
    private String body;
}