package com.example.black_bird;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class DashboardActivity extends AppCompatActivity {

    private SwitchMaterial switchStatus;
    private MaterialButton btnCariOrder, btnRiwayat;
    private TextView tvNamaMitra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Menghubungkan ID dari XML
        switchStatus = findViewById(R.id.switchStatus);
        btnCariOrder = findViewById(R.id.btnCariOrder);
        btnRiwayat = findViewById(R.id.btnRiwayat);
        tvNamaMitra = findViewById(R.id.tvNamaMitra);

        // Menerima nama mitra dari halaman pendaftaran/login
        String nama = getIntent().getStringExtra("NAMA_MITRA");
        if (nama != null) {
            tvNamaMitra.setText("Halo, " + nama + "!");
        }

        // Logika saat sakelar Online/Offline ditekan
        switchStatus.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    switchStatus.setText("Online");
                    switchStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                    Toast.makeText(DashboardActivity.this, "Anda sekarang ONLINE", Toast.LENGTH_SHORT).show();
                } else {
                    switchStatus.setText("Offline");
                    switchStatus.setTextColor(getResources().getColor(android.R.color.darker_gray));
                    Toast.makeText(DashboardActivity.this, "Anda sekarang OFFLINE", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Logika tombol Cari Order
        btnCariOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (switchStatus.isChecked()) {
                    Toast.makeText(DashboardActivity.this, "Mencari penumpang di sekitar...", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(DashboardActivity.this, "Aktifkan status Online terlebih dahulu!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Logika tombol Riwayat
        btnRiwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DashboardActivity.this, "Memuat riwayat perjalanan...", Toast.LENGTH_SHORT).show();
            }
        });
    }
}