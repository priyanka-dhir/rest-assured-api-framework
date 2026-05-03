package com.api.framework.tests;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.api.framework.base.BaseTest;
import com.api.framework.client.ApiClient;
import com.api.framework.client.UserClient;
import com.api.framework.pojo.User;
import com.api.framework.pojo.UserResponse;
import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.*;
import io.restassured.response.Response;

public class UserApiTest {
	UserClient userClient = new UserClient();

	@Test
	public void getUserTest() {
		UserResponse userResponse = userClient.getUserById(1);

		assertNotNull(userResponse.getData());
	}
	@Test
	public void CreateUserTest() {
		User user = new User("morpheus","leader");
		UserResponse userResponse = userClient.createUser(user);
        assertNotNull(userResponse.getData().getId());

	}
}