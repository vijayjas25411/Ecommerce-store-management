package PojoClasses.JSONPlaceHolderAPI.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetCommentsResponsePayloads {

    private int postId;
    private int id;
    private String name;
    private String email;
    private String body;
}