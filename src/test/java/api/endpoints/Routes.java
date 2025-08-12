package api.endpoints;

// swagger uri --> https://petstore.swagger.io
// create user (post) --> https://petstore.swagger.io/v2/user
// get user (get) --> https://petstore.swagger.io/v2/user/{username}
// update user (put) --> https://petstore.swagger.io/v2/user/{username}
// delete user (delete) --> https://petstore.swagger.io/v2/user/{username}
public class Routes {
    public static final String BASE_URL = "https://petstore.swagger.io/v2";

    // User Model
    public static final String CREATE_USER = BASE_URL + "/user";
    public static final String GET_USER = BASE_URL + "/user/{username}";
    public static final String UPDATE_USER = BASE_URL + "/user/{username}";
    public static final String DELETE_USER = BASE_URL + "/user/{username}";
}