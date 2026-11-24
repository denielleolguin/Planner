package com.example.planner;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Remembers which user is signed in, even after the app is closed.
 * Teammates: call getUserId() when saving assignments/tests so the
 * data is tied to the right account (req 4.4).
 */
public class SessionManager {

    private static final String PREFS_NAME = "planner_session";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USERNAME = "username";

    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void login(long userId, String username) {
        prefs.edit()
                .putLong(KEY_USER_ID, userId)
                .putString(KEY_USERNAME, username)
                .apply();
    }

    public boolean isLoggedIn() {
        return prefs.contains(KEY_USER_ID);
    }

    /** Returns -1 if nobody is signed in. */
    public long getUserId() {
        return prefs.getLong(KEY_USER_ID, -1);
    }

    public String getUsername() {
        return prefs.getString(KEY_USERNAME, "");
    }

    public void logout() {
        prefs.edit().clear().apply();
    }
}
