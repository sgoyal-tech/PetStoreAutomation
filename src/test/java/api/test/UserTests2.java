package api.test;

import api.endpoints.UserEndPoints2;
import api.payloads.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static java.lang.Thread.sleep;
import static org.testng.Assert.assertEquals;

public class UserTests2 {

    Faker faker;
    User userPayLoad;
    public Logger logger;
    /**
     * This method is used to set up the data before running the tests.
     * It initializes a Faker instance and creates a User object with random data.
     */
    @BeforeClass
    public void setupData() {

        faker = new Faker();
        userPayLoad = new User();
        userPayLoad.setId(faker.idNumber().hashCode());
        userPayLoad.setUsername(faker.name().username());
        userPayLoad.setFirstName(faker.name().firstName());
        userPayLoad.setLastName(faker.name().lastName());
        userPayLoad.setEmail(faker.internet().safeEmailAddress());
        userPayLoad.setPassword(faker.internet().password(5,10));
        userPayLoad.setPhone(faker.phoneNumber().cellPhone());

        logger = LogManager.getLogger(this.getClass().getName());
        logger.debug("debugging UserTests class");
    }

    @Test(priority = 1, description = "Create a new user")
    public void testPostUser() {
        logger.info("Creating a new user with username:" );
        Response response = UserEndPoints2.createUser(userPayLoad);
        response.then().log().all();
        assertEquals(response.getStatusCode(), 200);

        logger.info("User created successfully with username:");

    }
    @Test(priority = 2, description = "Get user by username")
    public void testGetUserByUsername() throws InterruptedException {

        logger.info("*********Retrieving user with username:***********");
        Response response = UserEndPoints2.ReadUser(this.userPayLoad.getUsername());
        response.then().log().all();
        sleep(1000);
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("*********User retrieved successfully with username:********" );
        //User userResponse = response.as(User.class);
        // Assert.assertEquals(userResponse.getUsername(), userPayLoad.getUsername());
    }
    @Test(priority = 3, description = "Update user by username")
    public void testUpdateUserByUsername() throws InterruptedException {

        logger.info("*********Updating user with username:***********");
        userPayLoad.setFirstName(faker.name().firstName());
        userPayLoad.setLastName(faker.name().lastName());
        userPayLoad.setEmail(faker.internet().safeEmailAddress());

        Response response = UserEndPoints2.UpdateUser(this.userPayLoad.getUsername(), userPayLoad);
        response.then().log().body();
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("*********User updated successfully with username:********");
        //checking if the user is updated
        sleep(500);
        Response getResponse = UserEndPoints2.ReadUser(this.userPayLoad.getUsername());
        getResponse.then().log().all();
        Assert.assertEquals(getResponse.getStatusCode(), 200);
        User userResponse = getResponse.as(User.class);
        Assert.assertEquals(userResponse.getFirstName(), userPayLoad.getFirstName());
        Assert.assertEquals(userResponse.getLastName(), userPayLoad.getLastName());
        Assert.assertEquals(userResponse.getEmail(), userPayLoad.getEmail());
    }

    @Test(priority = 4, description = "Delete user by username")
    public void testDeleteUserByUsername() throws InterruptedException {
        sleep(500);
        logger.info("*********Deleting user with username:***********" );
        Response response = UserEndPoints2.DeleteUser(this.userPayLoad.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("*********User deleted successfully with username:********" );
        // Verifying if the user is deleted
        Response getResponse = UserEndPoints2.ReadUser(this.userPayLoad.getUsername());
        getResponse.then().log().all();
        Assert.assertEquals(getResponse.getStatusCode(), 404);
        Assert.assertTrue(getResponse.body().asString().contains("User not found"));

    }
}
