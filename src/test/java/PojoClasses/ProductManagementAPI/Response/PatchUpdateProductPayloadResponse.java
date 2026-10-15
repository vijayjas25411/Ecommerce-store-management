package PojoClasses.ProductManagementAPI.Response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatchUpdateProductPayloadResponse {

    private double price;
    private int id;
}
