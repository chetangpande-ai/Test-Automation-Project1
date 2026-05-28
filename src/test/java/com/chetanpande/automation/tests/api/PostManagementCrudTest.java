package com.chetanpande.automation.tests.api;

import com.chetanpande.automation.api.PostRoutes;
import com.chetanpande.automation.base.BaseApiTest;
import com.chetanpande.automation.utils.TestDataReader;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Post Management CRUD API automation tests.
 */
public class PostManagementCrudTest extends BaseApiTest {

    private static final String POST_TEST_DATA = "testdata/post-management-test-data.json";

    /**
     * Verifies all posts can be retrieved.
     */
    @Test(
            groups = {"api", "crud", "post-management"},
            description = "GET /posts should return available posts."
    )
    public void getPostsReturnsAvailablePosts() {
        Response response = apiClient.get(PostRoutes.POSTS);

        Assert.assertEquals(response.statusCode(), 200);
        List<Integer> postIds = response.jsonPath().getList("id");
        Assert.assertFalse(postIds.isEmpty(), "Post list should not be empty.");
        Assert.assertTrue(postIds.contains(1), "Post list should include post id 1.");
    }

    /**
     * Verifies a post can be read by identifier.
     */
    @Test(
            groups = {"api", "crud", "post-management"},
            description = "GET /posts/{id} should return the expected post."
    )
    public void getPostByIdReturnsExpectedPost() {
        Map<String, Object> expectedPost = TestDataReader.readObject(POST_TEST_DATA, "existingPost");
        int postId = (int) expectedPost.get("id");

        Response response = apiClient.get(PostRoutes.postById(postId));

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), postId);
        Assert.assertEquals(response.jsonPath().getString("title"), expectedPost.get("title"));
        Assert.assertEquals(response.jsonPath().getString("body"), expectedPost.get("body"));
    }

    /**
     * Verifies a new post can be created.
     */
    @Test(
            groups = {"api", "crud", "post-management"},
            description = "POST /posts should create a post resource."
    )
    public void createPostReturnsCreatedPost() {
        Map<String, Object> newPost = TestDataReader.readObject(POST_TEST_DATA, "newPost");

        Response response = apiClient.post(PostRoutes.POSTS, newPost);

        Assert.assertEquals(response.statusCode(), 201);
        Assert.assertNotNull(response.jsonPath().get("id"), "Created post response should include id.");
        Assert.assertEquals(response.jsonPath().getString("title"), newPost.get("title"));
        Assert.assertEquals(response.jsonPath().getString("body"), newPost.get("body"));
    }

    /**
     * Verifies an existing post can be fully updated.
     */
    @Test(
            groups = {"api", "crud", "post-management"},
            description = "PUT /posts/{id} should update a complete post resource."
    )
    public void updatePostReturnsUpdatedPost() {
        Map<String, Object> updatedPost = TestDataReader.readObject(POST_TEST_DATA, "updatedPost");
        int postId = (int) updatedPost.get("id");

        Response response = apiClient.put(PostRoutes.postById(postId), updatedPost);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), postId);
        Assert.assertEquals(response.jsonPath().getString("title"), updatedPost.get("title"));
        Assert.assertEquals(response.jsonPath().getString("body"), updatedPost.get("body"));
    }

    /**
     * Verifies a post can be partially updated.
     */
    @Test(
            groups = {"api", "crud", "post-management"},
            description = "PATCH /posts/{id} should partially update a post resource."
    )
    public void patchPostTitleReturnsUpdatedTitle() {
        Map<String, Object> titlePatch = TestDataReader.readObject(POST_TEST_DATA, "titlePatch");
        int postId = (int) titlePatch.get("id");

        Response response = apiClient.patch(PostRoutes.postById(postId), titlePatch);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), postId);
        Assert.assertEquals(response.jsonPath().getString("title"), titlePatch.get("title"));
    }

    /**
     * Verifies a post can be deleted.
     */
    @Test(
            groups = {"api", "crud", "post-management"},
            description = "DELETE /posts/{id} should delete a post resource."
    )
    public void deletePostReturnsSuccess() {
        Map<String, Object> postToDelete = TestDataReader.readObject(POST_TEST_DATA, "deletePost");
        int postId = (int) postToDelete.get("id");

        Response response = apiClient.delete(PostRoutes.postById(postId));

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.body().asString().isBlank() || response.body().asString().equals("{}"));
    }
}