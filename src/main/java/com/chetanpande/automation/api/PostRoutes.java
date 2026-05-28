package com.chetanpande.automation.api;

/**
 * Post Management API route constants.
 */
public final class PostRoutes {

    public static final String POSTS = "/posts";

    private PostRoutes() {
        // Utility class.
    }

    /**
     * Builds the single-post endpoint.
     *
     * @param postId post identifier
     * @return post endpoint path
     */
    public static String postById(int postId) {
        return POSTS + "/" + postId;
    }
}