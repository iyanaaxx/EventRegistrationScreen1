package com.banania.EventRegistrationScreen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_event_relative);

        EditText emailField = findViewById(R.id.emailField);
        TextView statusLabel = findViewById(R.id.statusLabel);
        Button registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(v ->{
            String email = emailField.getText().toString().trim();

            if (email.isEmpty()){
                statusLabel.setText("Enter your Student Email First.");

            } else{
                statusLabel.setText("Registered: " + email);
            }


        });
    }
}