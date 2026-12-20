
package com.example.email;

import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_NAME =
            "com.example.email.EXTRA_NAME";

    public static final String EXTRA_EMAIL =
            "com.example.email.EXTRA_EMAIL";

    private TextView detailsNameText;
    private TextView detailsEmailText;
    private Button shareButton;

    private String studentName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_details);

        detailsNameText = findViewById(R.id.detailsNameText);
        detailsEmailText = findViewById(R.id.detailsEmailText);
        shareButton = findViewById(R.id.shareButton);

        Intent intent = getIntent();

        studentName = intent.getStringExtra(EXTRA_NAME);
        String studentEmail = intent.getStringExtra(EXTRA_EMAIL);

        if (studentName == null) {
            studentName = "Name not provided";
        }

        if (studentEmail == null) {
            studentEmail = "Email not provided";
        }

        detailsNameText.setText(studentName);
        detailsEmailText.setText(studentEmail);

        shareButton.setOnClickListener(v -> shareName());
    }

    private void shareName() {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                "Registered: " + studentName
        );

        try {
            startActivity(
                    Intent.createChooser(shareIntent, "Share registration")
            );
        } catch (ActivityNotFoundException e) {
            Toast.makeText(
                    this,
                    "No app available to share.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
