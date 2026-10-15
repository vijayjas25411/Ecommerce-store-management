package PojoClasses.ProductManagementAPI.Response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostNewProductResponsePayloads {

        private int id;
    private String title;
    private double price;
    private String description;
    private String image;
    private String category;
    }

