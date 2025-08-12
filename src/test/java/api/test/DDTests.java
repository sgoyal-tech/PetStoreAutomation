package api.test;

import api.endpoints.UserEndPoints;
import api.payloads.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DDTests {
    @Test(priority = 1,dataProvider= "Data",dataProviderClass = DataProviders.class)
    public void testPostUser(String UserId,String UserName, String UserFirstName, String UserLastName, String UserEmail, String UserPassword, String UserPhone)
    {
        User userPayLoad = new User();
        userPayLoad.setId(Integer.parseInt(UserId));
        userPayLoad.setUsername(UserName);
        userPayLoad.setFirstName(UserFirstName);
        userPayLoad.setLastName(UserLastName);
        userPayLoad.setEmail(UserEmail);
        userPayLoad.setPassword(UserPassword);
        userPayLoad.setPhone(UserPhone);

        Response response = UserEndPoints.createUser(userPayLoad);
        Assert.assertEquals(response.getStatusCode(), 200);
    }
    @Test(priority = 2,dataProvider= "UserNames",dataProviderClass = DataProviders.class)
    public void testDeleteByUserName(String UserName){

        Response response = UserEndPoints.DeleteUser(UserName);
        Assert.assertEquals(response.getStatusCode(), 200);

    }
}

