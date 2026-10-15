package PojoClasses.UserManagementAPI.Response.GetAllUserPaneQuote;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Geolocation {

    private String lat;

    @JsonProperty("long")
    private String mylong;
}
