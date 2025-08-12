package api.endpoints;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.ResourceBundle;

import static io.restassured.RestAssured.given;

// Created this class to perform Create, Read, Update, Delete (CRUD) operations on User data.
public class UserEndPoints2 {
    // This class will contain methods to interact with the User API endpoints.
    // For example:
    // - createUser()
    // - getUserById()
    // - updateUser()
    // - deleteUser()

    static ResourceBundle getURL()
    {
        // Load the routes from a properties file
        //String baseUrl = routes.getString("baseUrl");
            return ResourceBundle.getBundle("routes");
    }

    // Each method will handle the HTTP requests and responses for the respective operations.

    // Example method signature:
    public static Response createUser(User user) {
        String CREATE_USER = getURL().getString("CREATE_USER");
        return given().contentType(ContentType.JSON).accept(ContentType.JSON).body(user)
                .when().post(CREATE_USER);
    }

    public static Response ReadUser(String userName) {
        String GET_USER = getURL().getString("GET_USER");
        return given().pathParam("username", userName).when().get(GET_USER);
    }

    public static Response UpdateUser(String userName, User user) {
        String UPDATE_USER = getURL().getString("UPDATE_USER");
        return given().contentType(ContentType.JSON)
                .accept(ContentType.JSON).pathParam("username", userName)
                .body(user)
                .when().put(UPDATE_USER);
    }

    public static Response DeleteUser(String userName) {
        String DELETE_USER = getURL().getString("DELETE_USER");
        return given().pathParam("username", userName).when().delete(DELETE_USER);

    }
}