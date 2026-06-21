package com.example.black_bird;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    // Deklarasi Variabel
    private TextInputEditText inputNama, inputNoHp, inputPlat, inputPassword;
    private MaterialButton btnDaftar;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Memanggil Class Database yang sudah dibuat
        dbHelper = new DatabaseHelper(this);

        // Menghubungkan variabel dengan ID di XML
        inputNama = findViewById(R.id.inputNama);
        inputNoHp = findViewById(R.id.inputNoHp);
        inputPlat = findViewById(R.id.inputPlat);
        inputPassword = findViewById(R.id.inputPassword);
        btnDaftar = findViewById(R.id.btnDaftar);

        // Aksi saat tombol diklik
        btnDaftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Mengambil teks dari form
                String nama = inputNama.getText().toString().trim();
                String noHp = inputNoHp.getText().toString().trim();
                String plat = inputPlat.getText().toString().trim();
                String password = inputPassword.getText().toString().trim();

                // Validasi: Cek apakah ada yang kosong
                if (nama.isEmpty() || noHp.isEmpty() || plat.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Gagal: Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show();
                } else {
                    // Masukkan ke Database
                    boolean isInserted = dbHelper.simpanDataMitra(nama, noHp, plat, password);

                    if (isInserted) {
                        Toast.makeText(MainActivity.this, "Berhasil! Selamat datang di Black_Bird, " + nama, Toast.LENGTH_LONG).show();

                        // BERPINDAH KE HALAMAN DASHBOARD
                        Intent pindah = new Intent(MainActivity.this, DashboardActivity.class);
                        // Membawa data nama untuk ditampilkan di Dashboard
                        pindah.putExtra("NAMA_MITRA", nama);
                        startActivity(pindah);

                        // Menutup halaman pendaftaran agar tidak bisa di-back
                        finish();
                    } else {
                        Toast.makeText(MainActivity.this, "Maaf, terjadi kesalahan pada sistem database.", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}