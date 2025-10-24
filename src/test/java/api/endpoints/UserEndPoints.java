package api.endpoints;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//This is created to perform the CURD operations

public class UserEndPoints {

	public static Response createUser(User payload) {
		Response resp = given().contentType(ContentType.JSON).when().post(Routes.postUrl);
		return resp;
	}
	

	public static Response getUser(String username) {
		Response resp = given().pathParam("username",username).when().get(Routes.getUrl);
		return resp;
	}

}
