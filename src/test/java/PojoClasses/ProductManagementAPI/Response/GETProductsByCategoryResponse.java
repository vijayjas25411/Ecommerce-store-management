package PojoClasses.ProductManagementAPI.Response;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GETProductsByCategoryResponse {

    public List<RootGETProductsByCategoryResponse>  GETProductsByCategory;
}
