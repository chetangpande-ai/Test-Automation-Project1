package com.chetanpande.automation.tests.api;

import com.chetanpande.automation.api.UserRoutes;
import com.chetanpande.automation.base.BaseApiTest;
import com.chetanpande.automation.utils.TestDataReader;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * User Management CRUD API automation tests.
 */
public class UserManagementCrudTest extends BaseApiTest {

    private static final String USER_TEST_DATA = "testdata/user-management-test-data.json";

    /**
     * Verifies all users can be retrieved.
     */
    @Test(
            groups = {"api", "crud", "user-management"},
            description = "GET /users should return available users."
    )
    public void getUsersReturnsAvailableUsers() {
        Response response = apiClient.get(UserRoutes.USERS);

        Assert.assertEquals(response.statusCode(), 200);
        List<Integer> userIds = response.jsonPath().getList("id");
        Assert.assertFalse(userIds.isEmpty(), "User list should not be empty.");
        Assert.assertTrue(userIds.contains(1), "User list should include user id 1.");
    }

    /**
     * Verifies a user can be read by identifier.
     */
    @Test(
            groups = {"api", "crud", "user-management"},
            description = "GET /users/{id} should return the expected user."
    )
    public void getUserByIdReturnsExpectedUser() {
        Map<String, Object> expectedUser = TestDataReader.readObject(USER_TEST_DATA, "existingUser");
        int userId = (int) expectedUser.get("id");

        Response response = apiClient.get(UserRoutes.userById(userId));

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), userId);
        Assert.assertEquals(response.jsonPath().getString("username"), expectedUser.get("username"));
        Assert.assertEquals(response.jsonPath().getString("email"), expectedUser.get("email"));
    }

    /**
     * Verifies a new user can be created.
     */
    @Test(
            groups = {"api", "crud", "user-management"},
            description = "POST /users should create a user resource."
    )
    public void createUserReturnsCreatedUser() {
        Map<String, Object> newUser = TestDataReader.readObject(USER_TEST_DATA, "newUser");

        Response response = apiClient.post(UserRoutes.USERS, newUser);

        Assert.assertEquals(response.statusCode(), 201);
        Assert.assertNotNull(response.jsonPath().get("id"), "Created user response should include id.");
        Assert.assertEquals(response.jsonPath().getString("name"), newUser.get("name"));
        Assert.assertEquals(response.jsonPath().getString("username"), newUser.get("username"));
        Assert.assertEquals(response.jsonPath().getString("email"), newUser.get("email"));
    }

    /**
     * Verifies an existing user can be fully updated.
     */
    @Test(
            groups = {"api", "crud", "user-management"},
            description = "PUT /users/{id} should update a complete user resource."
    )
    public void updateUserReturnsUpdatedUser() {
        Map<String, Object> updatedUser = TestDataReader.readObject(USER_TEST_DATA, "updatedUser");
        int userId = (int) updatedUser.get("id");

        Response response = apiClient.put(UserRoutes.userById(userId), updatedUser);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), userId);
        Assert.assertEquals(response.jsonPath().getString("name"), updatedUser.get("name"));
        Assert.assertEquals(response.jsonPath().getString("username"), updatedUser.get("username"));
        Assert.assertEquals(response.jsonPath().getString("email"), updatedUser.get("email"));
    }

    /**
     * Verifies a user can be partially updated.
     */
    @Test(
            groups = {"api", "crud", "user-management"},
            description = "PATCH /users/{id} should partially update a user resource."
    )
    public void patchUserEmailReturnsUpdatedEmail() {
        Map<String, Object> emailUpdate = TestDataReader.readObject(USER_TEST_DATA, "emailPatch");
        int userId = (int) emailUpdate.get("id");

        Response response = apiClient.patch(UserRoutes.userById(userId), emailUpdate);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), userId);
        Assert.assertEquals(response.jsonPath().getString("email"), emailUpdate.get("email"));
    }

    /**
     * Verifies a user can be deleted.
     */
    @Test(
            groups = {"api", "crud", "user-management"},
            description = "DELETE /users/{id} should delete a user resource."
    )
    public void deleteUserReturnsSuccess() {
        Map<String, Object> userToDelete = TestDataReader.readObject(USER_TEST_DATA, "deleteUser");
        int userId = (int) userToDelete.get("id");

        Response response = apiClient.delete(UserRoutes.userById(userId));

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.body().asString().isBlank() || response.body().asString().equals("{}"));
    }
}
