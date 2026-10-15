package PojoClasses.CartManagementAPI.Request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateCartRequestPayloads {

    private int userId;
    private String date;
    private List<CartProduct> products;
}