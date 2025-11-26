package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Lab3Activity extends AppCompatActivity {

    private Button btnDemoTransition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab3);
        
        btnDemoTransition = findViewById(R.id.btn_demo_transition);
        
        btnDemoTransition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Lab3Activity.this, NewActivity.class);
                startActivity(intent);
                // Apply slide animation: NewActivity slides in from right, Lab3Activity slides out to left
                overridePendingTransition(R.anim.anim_slide_in_right, R.anim.anim_slide_out_left);
            }
        });
    }
}
