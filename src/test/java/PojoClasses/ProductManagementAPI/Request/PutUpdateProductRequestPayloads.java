package PojoClasses.ProductManagementAPI.Request;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PutUpdateProductRequestPayloads {


    private String title;
    private double price;
    private String description;
    private String image;
    private String category;
    }


