package org.example.BasicsAPI;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.example.Files.Payload;

import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class Basicss {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";

        String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
                .body(Payload.addAPI())
                .when().post("maps/api/place/add/json")    //resource.
                .then().assertThat().statusCode(200).body("scope",equalTo("APP")).header("server","Apache/2.4.52 (Ubuntu)").extract().response().asString();

        System.out.println(response);
        JsonPath js = new JsonPath(response);
        String place_id = js.getString("place_id");
        System.out.println(place_id);

        //update place
        given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
                .body( "{\n\"place_id\":\""+place_id+"\",\n\"address\":\"70 winter walk, USA\",\n\"key\":\"qaclick123\"\n}").when().put("maps/api/place/update/json")
                .then().assertThat().log().all().statusCode(200).body("msg",equalTo("Address successfully updated"));

        //getting the place
        given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json");
    }


}
