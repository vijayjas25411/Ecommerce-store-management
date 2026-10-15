package PojoClasses.ProductManagementAPI.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class RootGETProductsByCategoryResponse {

    private int id;
    private String title;
    private double price;
    private String description;
    private String category;
    private String image;
    private RatingProduct rating;
}

