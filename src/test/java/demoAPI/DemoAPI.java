package demoAPI;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import api.payload.Payload;

public class DemoAPI {
	public static void main(String[] args) {
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		// add place API
		String response = given().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body(Payload.addPlace()).when().post("maps/api/place/add/json").then().assertThat().statusCode(200)
				.body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response()
				.asString();
		System.out.println(response);
		JsonPath js = new JsonPath(response);
		String place_id = js.getString("place_id");
		System.out.println("------" + place_id);
		// update place API
		given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body(Payload.updatePlace(place_id)).when().put("/maps/api/place/update/json").then().log().all()
				.assertThat().statusCode(200);

		// get place API
		String getPlaceResponse = given().log().all().queryParam("key", "qaclick123")
				.queryParam("place_id", place_id).header("Content-Type", "application/json")
				.body(Payload.updatePlace(place_id)).when().get("/maps/api/place/get/json").then().log().all()
				.assertThat().statusCode(200).extract().response().asString();

		JsonPath js1 = new JsonPath(getPlaceResponse);
		String actualAddress=js1.getString("address");
		System.out.println(actualAddress);
	}

}
