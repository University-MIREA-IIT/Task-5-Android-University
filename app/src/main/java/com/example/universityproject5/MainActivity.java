package com.example.universityproject5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void openTask1Activity(View view) {
        Intent intent = new Intent(this, Task1Activity.class);
        startActivity(intent);
    }

    public void openTask2Activity(View view) {
        Intent intent = new Intent(this, Task2Activity.class);
        startActivity(intent);
    }

    public void openTask3Activity(View view) {
        Intent intent = new Intent(this, Task3Activity.class);
        startActivity(intent);
    }

    public void openTask4Activity(View view) {
        Intent intent = new Intent(this, Task4Activity.class);
        startActivity(intent);
    }
}