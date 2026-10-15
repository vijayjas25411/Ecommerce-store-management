package PojoClasses.JSONPlaceHolderAPI.Request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostNewPostRequestPayloads {

    private String title;
    private String body;
    private int userId;
}