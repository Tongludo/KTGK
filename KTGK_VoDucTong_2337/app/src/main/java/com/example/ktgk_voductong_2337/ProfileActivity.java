package com.example.ktgk_voductong_2337;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {
    TextView txtProfileName;
    Button btnBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        txtProfileName=findViewById(R.id.txtProfileName);
        btnBack=findViewById(R.id.btnBack);
        String username=getIntent().getStringExtra("USERNAME");
        txtProfileName.setText(username!=null?username:"Guest");
        btnBack.setOnClickListener(v -> {
            Intent back=new Intent(ProfileActivity.this, MainActivity.class);
            startActivity(back);
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}