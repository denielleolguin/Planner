package com.example.planner;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/** Lets a new user make an account (req 4.2). */
public class CreateAccountActivity extends AppCompatActivity {

    private EditText etUsername, etEmail, etPassword, etConfirm;
    private TextView tvError;
    private UserDatabase db;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);

        db = new UserDatabase(this);
        session = new SessionManager(this);

        etUsername = findViewById(R.id.et_new_username);
        etEmail = findViewById(R.id.et_new_email);
        etPassword = findViewById(R.id.et_new_password);
        etConfirm = findViewById(R.id.et_confirm_password);
        tvError = findViewById(R.id.tv_create_error);

        Button btnSubmit = findViewById(R.id.btn_submit_account);
        btnSubmit.setOnClickListener(v -> createAccount());
    }

    private void createAccount() {
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirm = etConfirm.getText().toString();

        // --- Check the input, show the first problem found ---
        if (username.length() < 3) {
            tvError.setText("Username must be at least 3 characters.");
            return;
        }
        if (username.contains(" ") || username.contains("@")) {
            tvError.setText("Username can't contain spaces or @.");
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tvError.setText("Please enter a valid email address.");
            return;
        }
        if (password.length() < 6) {
            tvError.setText("Password must be at least 6 characters.");
            return;
        }
        if (!password.equals(confirm)) {
            tvError.setText("Passwords don't match.");
            return;
        }
        if (db.isUsernameTaken(username)) {
            tvError.setText("That username is already taken.");
            return;
        }
        if (db.isEmailTaken(email)) {
            tvError.setText("An account with that email already exists.");
            return;
        }

        // --- Save it ---
        UserDatabase.Account account = db.createAccount(username, email, password);
        if (account == null) {
            tvError.setText("Could not create the account. Please try again.");
            return;
        }

        // TC-04 expected result: account created AND user is signed in
        session.login(account.id, account.username);
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
