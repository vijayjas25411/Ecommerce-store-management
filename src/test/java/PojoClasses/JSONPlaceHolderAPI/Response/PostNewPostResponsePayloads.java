package PojoClasses.JSONPlaceHolderAPI.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostNewPostResponsePayloads {

    private String title;
    private String body;
    private int userId;
    private int id;
}