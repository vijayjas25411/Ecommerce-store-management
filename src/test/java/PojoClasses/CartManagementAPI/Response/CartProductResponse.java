package PojoClasses.CartManagementAPI.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartProductResponse {

    private int productId;
    private int quantity;
}