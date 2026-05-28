package com.chetanpande.automation.api;

/**
 * User Management API route constants.
 */
public final class UserRoutes {

    public static final String USERS = "/users";

    private UserRoutes() {
        // Utility class.
    }

    /**
     * Builds the single-user endpoint.
     *
     * @param userId user identifier
     * @return user endpoint path
     */
    public static String userById(int userId) {
        return USERS + "/" + userId;
    }
}
