package PojoClasses.CartManagementAPI.Response;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateCartResponsePayloads {

    private int id;
    private int userId;
    private String date;
    private List<CartProductResponse> products;
}