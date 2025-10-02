package api.endpoints;

import api.payload.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.*;
import static io.restassured.RestAssured.*;

public class UserEndPoints {

    public static Response createUser (UserPayload userPayload) {
        Response response;
        response = given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .body(userPayload)
                .when()
                .post(Routes.post_url);
        return response;
    }

    public static Response getUser (String userName) {
        Response response;
        response= given()
                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .when()
                .get(Routes.get_url);

        return response;
    }

    public static Response updateUser (String userName, UserPayload userPayLoad) {
        Response response;
        response = given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .pathParam("username", userName)
                .body(userPayLoad)
                .when()
                .put(Routes.update_url);

        return response;
    }

    public static Response deleteUser (String userName){
        Response response;
        response = given()
                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .when()
                .delete(Routes.delete_url);

        return  response;
    }
}
