package com.example.planner;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.security.MessageDigest;

/**
 * Stores user accounts in a small database on the phone (req 4.2, 4.3).
 * Uses Android's built-in SQLite, so no extra libraries are needed.
 */
public class UserDatabase extends SQLiteOpenHelper {

    private static final String DB_NAME = "planner_users.db";
    private static final int DB_VERSION = 1;

    /** What the rest of the app needs to know about a signed-in user. */
    public static class Account {
        public final long id;
        public final String username;

        Account(long id, String username) {
            this.id = id;
            this.username = username;
        }
    }

    public UserDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // UNIQUE + NOCASE: "Sam" and "sam" count as the same username/email
        db.execSQL("CREATE TABLE users ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "username TEXT NOT NULL UNIQUE COLLATE NOCASE, "
                + "email TEXT NOT NULL UNIQUE COLLATE NOCASE, "
                + "salt TEXT NOT NULL, "
                + "password_hash TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Only runs if DB_VERSION is raised later. Dropping is fine while developing;
        // a finished app would migrate the data instead.
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    public boolean isUsernameTaken(String username) {
        return exists("username", username);
    }

    public boolean isEmailTaken(String email) {
        return exists("email", email);
    }

    private boolean exists(String column, String value) {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT 1 FROM users WHERE " + column + " = ? COLLATE NOCASE",
                new String[]{value});
        try {
            return c.moveToFirst();
        } finally {
            c.close();
        }
    }

    /**
     * Creates a new account. Returns the Account, or null if it could not be
     * saved (for example the username or email was taken a moment ago).
     */
    public Account createAccount(String username, String email, String password) {
        String salt = PasswordUtil.generateSalt();

        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("email", email);
        values.put("salt", salt);
        values.put("password_hash", PasswordUtil.hash(password, salt));

        long id = getWritableDatabase().insert("users", null, values);
        if (id == -1) {
            return null;
        }
        return new Account(id, username);
    }

    /**
     * Req 4.3 - checks a login. "identifier" can be a username OR an email.
     * Returns the Account if the password matches, otherwise null.
     */
    public Account authenticate(String identifier, String password) {
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT id, username, salt, password_hash FROM users "
                        + "WHERE username = ? COLLATE NOCASE OR email = ? COLLATE NOCASE",
                new String[]{identifier, identifier});
        try {
            if (!c.moveToFirst()) {
                return null; // no such user
            }
            long id = c.getLong(0);
            String username = c.getString(1);
            String salt = c.getString(2);
            String storedHash = c.getString(3);

            String attempt = PasswordUtil.hash(password, salt);
            boolean matches = MessageDigest.isEqual(attempt.getBytes(), storedHash.getBytes());
            return matches ? new Account(id, username) : null;
        } finally {
            c.close();
        }
    }
}
