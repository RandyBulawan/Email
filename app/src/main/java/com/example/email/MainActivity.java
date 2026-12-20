
package com.example.email;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText nameInput;
    private EditText emailInput;
    private Button registerButton;
    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        registerButton = findViewById(R.id.registerButton);
        statusText = findViewById(R.id.statusText);

        registerButton.setOnClickListener(v -> {

            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();

            if (name.isEmpty()) {
                statusText.setText("Enter your full name first.");
            } else if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
            } else {

                Intent intent = new Intent(
                        MainActivity.this,
                        RegistrationDetailsActivity.class
                );

                intent.putExtra(
                        RegistrationDetailsActivity.EXTRA_NAME, name
                );

                intent.putExtra(
                        RegistrationDetailsActivity.EXTRA_EMAIL, email
                );

                startActivity(intent);
            }
        });
    }
}
