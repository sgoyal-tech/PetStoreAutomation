package api.endpoints;
import api.payloads.User;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;

// Created this class to perform Create, Read, Update, Delete (CRUD) operations on User data.
public class UserEndPoints {
    // This class will contain methods to interact with the User API endpoints.
    // For example:
    // - createUser()
    // - getUserById()
    // - updateUser()
    // - deleteUser()

    // Each method will handle the HTTP requests and responses for the respective operations.

    // Example method signature:
    public static Response createUser(User user) {
        Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(user)
                .when().post(Routes.CREATE_USER);
        return response;
    }

    public static Response ReadUser(String userName) {
        Response response = given().pathParam("username", userName).when().get(Routes.GET_USER);
        return response;
    }

    public static Response UpdateUser(String userName, User user) {
        Response response = given().contentType(ContentType.JSON)
                .accept(ContentType.JSON).pathParam("username", userName)
                .body(user)
                .when().put(Routes.UPDATE_USER);
        return response;
    }

    public static Response DeleteUser(String userName) {
        Response response = given().pathParam("username", userName).when().delete(Routes.DELETE_USER);
        return response;

    }
}