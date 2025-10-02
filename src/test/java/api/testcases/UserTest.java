package api.testcases;

import api.endpoints.UserEndPoints;
import api.payload.UserPayload;
import api.utilities.DataProviders;
import api.utilities.ReadExcelFile;
import io.restassured.response.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.PriorityQueue;

public class UserTest {


    @Test(priority = 1, dataProvider="AllData", dataProviderClass = DataProviders.class)
    public void testCreateUser(String id, String username, String firstName, String lastName, String email, String password, String phone) {

        UserPayload userPayload= new UserPayload();
        userPayload.setId(id);
        userPayload.setUsername(username);
        userPayload.setFirstName(firstName);
        userPayload.setLastName(lastName);
        userPayload.setEmail(email);
        userPayload.setPassword(password);
        userPayload.setPhone(phone);

        Response response = UserEndPoints.createUser(userPayload);

        // Log response.
        response.then().log().all();
        System.out.println(response.getBody().asString());
        // Validate statuscode.
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 2, dataProvider="UserDatsProvider", dataProviderClass = DataProviders.class)
    public void testGetUser(String username) {
        Response response = UserEndPoints.getUser(username);

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

}
