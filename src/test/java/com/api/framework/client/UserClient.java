package com.api.framework.client;

import com.api.framework.pojo.User;
import com.api.framework.pojo.UserResponse;
import io.restassured.response.Response;

public class UserClient {
	ApiClient apiClient = new ApiClient();
	public UserResponse getUserById(int id) {
		Response response = apiClient.get("/api/users/"+id);
		return response.as(UserResponse.class);
		}
	
	public UserResponse createUser(User user) {
	    Response response = apiClient.post("/api/users", user);
	    return response.as(UserResponse.class);
	    }

}