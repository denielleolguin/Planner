package com.example.planner;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/** The first screen users see (req 4.1). */
public class LoginActivity extends AppCompatActivity {

    private EditText etIdentifier, etPassword;
    private TextView tvError;
    private UserDatabase db;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        session = new SessionManager(this);

        // Already signed in from last time? Skip straight to the app.
        if (session.isLoggedIn()) {
            goToMain();
            return;
        }

        setContentView(R.layout.activity_login);
        db = new UserDatabase(this);

        etIdentifier = findViewById(R.id.et_identifier);
        etPassword = findViewById(R.id.et_password);
        tvError = findViewById(R.id.tv_error);

        Button btnLogin = findViewById(R.id.btn_login);
        Button btnCreate = findViewById(R.id.btn_create_account);

        btnLogin.setOnClickListener(v -> attemptLogin());
        // Req 4.2 - "Create Account" button
        btnCreate.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, CreateAccountActivity.class)));
    }

    private void attemptLogin() {
        String identifier = etIdentifier.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (identifier.isEmpty() || password.isEmpty()) {
            showError();
            return;
        }

        UserDatabase.Account account = db.authenticate(identifier, password);
        if (account == null) {
            showError();
            return;
        }

        session.login(account.id, account.username);
        goToMain();
    }

    private void showError() {
        tvError.setText("Invalid login, please try again");
    }

    private void goToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        // Clear the back stack so Back from the app doesn't return to the login screen
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
