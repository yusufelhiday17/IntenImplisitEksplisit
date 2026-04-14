package com.example.insideact;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity3 extends AppCompatActivity {
    TextView tvData;
    Button btnBrowser, btnNomer, btnMaps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_3);

        tvData = findViewById(R.id.tvData);
        btnBrowser = findViewById(R.id.btnBrowser);
        btnNomer = findViewById(R.id.btnNomer);
        btnMaps = findViewById(R.id.btnMaps);


        String pesan = getIntent(). getStringExtra("pesan");
        tvData.setText(pesan);

        btnBrowser.setOnClickListener(v ->{
            Intent intent = new Intent(Intent.ACTION_VIEW,
            Uri.parse("https://www.google.com"));
            startActivity(intent);
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}