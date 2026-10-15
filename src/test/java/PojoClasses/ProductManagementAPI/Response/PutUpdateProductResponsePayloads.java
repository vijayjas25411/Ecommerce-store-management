package PojoClasses.ProductManagementAPI.Response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PutUpdateProductResponsePayloads {


        public int id;
        public String title;
        public double price;
        public String description;
        public String image;
        public String category;
    }

