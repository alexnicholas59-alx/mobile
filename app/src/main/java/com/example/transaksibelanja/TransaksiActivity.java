package com.example.transaksibelanja;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

public class TransaksiActivity extends AppCompatActivity {

    EditText etNama, etJudul, etJumlah, etHarga, etUangBayar;
    Button btnProses, btnReset, btnKeluar;
    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaksi);

        etNama = findViewById(R.id.etNama);
        etJudul = findViewById(R.id.etJudul);
        etJumlah = findViewById(R.id.etJumlah);
        etHarga = findViewById(R.id.etHarga);
        etUangBayar = findViewById(R.id.etUangBayar);
        tvHasil = findViewById(R.id.tvHasil);
        btnProses = findViewById(R.id.btnProses);
        btnReset = findViewById(R.id.btnReset);
        btnKeluar = findViewById(R.id.btnKeluar);

        btnProses.setOnClickListener(v -> {
            double jumlah = Double.parseDouble(etJumlah.getText().toString());
            double harga = Double.parseDouble(etHarga.getText().toString());
            double total = jumlah * harga;
            double uangBayar = Double.parseDouble(etUangBayar.getText().toString());
            double kembali = uangBayar - total;

            // Hitung bonus
            String bonus;
            if (total > 100000) bonus = "Mouse";
            else if (total > 70000) bonus = "Keyboard";
            else if (total > 50000) bonus = "Pulpen";
            else bonus = "Tidak ada bonus";

            // Keterangan
            String ket;
            if (kembali > 0) ket = "Tunggu Kembalian";
            else if (kembali == 0) ket = "Silahkan Ambil Barang";
            else ket = "Uang Anda Kurang";

            String hasil = "Total Belanja : " + total +
                    "\nUang Kembali : " + kembali +
                    "\nBonus : " + bonus +
                    "\nKeterangan : " + ket;

            tvHasil.setText(hasil);
        });

        btnReset.setOnClickListener(v -> {
            etNama.setText("");
            etJudul.setText("");
            etJumlah.setText("");
            etHarga.setText("");
            etUangBayar.setText("");
            tvHasil.setText("");
        });

        btnKeluar.setOnClickListener(v -> finish());
    }
}