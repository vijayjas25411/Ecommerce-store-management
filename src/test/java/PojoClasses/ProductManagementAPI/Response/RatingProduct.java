package PojoClasses.ProductManagementAPI.Response;


import io.cucumber.java.eo.Se;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RatingProduct {
    private double rate;
    private int count;
}
