package com.example.transaksibelanja;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    ImageButton btnMasukTransaksi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMasukTransaksi = findViewById(R.id.btnMasukTransaksi);

        btnMasukTransaksi.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TransaksiActivity.class);
            startActivity(intent);
        });
    }
}