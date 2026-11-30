package com.example.loginapp;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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
        setContentView(R.layout.activity_main);

        EditText emailInput = findViewById(R.id.emailInput);
        Button registerButton = findViewById(R.id.register_Button);
        TextView statusText = findViewById(R.id.statusText);
        Button openRelativeButton = findViewById(R.id.open_relative_button);
        openRelativeButton.setOnClickListener(v ->
                startActivity(new Intent(this, EventRelativeActivity.class)));
        registerButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            if (email.isEmpty()) {
                statusText.setText("Please enter your email address.");
            } else {
                statusText.setText("Registered: " + email);
            }
        });
    }

    @Override protected void onStart()   {
        super.onStart();   Log.d(TAG, "onStart"); }

    @Override protected void onResume()  {
        super.onResume();  Log.d(TAG, "onResume"); }

    @Override protected void onPause()   {
        super.onPause();   Log.d(TAG, "onPause"); }

    @Override protected void onStop()    {
        super.onStop();    Log.d(TAG, "onStop"); }
    @Override protected void onRestart() {
        super.onRestart(); Log.d(TAG, "onRestart"); }

    }