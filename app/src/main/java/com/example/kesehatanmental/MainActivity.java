package com.example.kesehatanmental;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Deklarasi variabel view
    private LinearLayout layoutRegistration;
    private ScrollView layoutContent;
    private EditText etNama, etKelas;
    private Button btnDaftar, btnBack;
    private TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi view berdasarkan ID di XML
        layoutRegistration = findViewById(R.id.layoutRegistration);
        layoutContent = findViewById(R.id.layoutContent);
        etNama = findViewById(R.id.etNama);
        etKelas = findViewById(R.id.etKelas);
        btnDaftar = findViewById(R.id.btnDaftar);
        btnBack = findViewById(R.id.btnBack);
        tvWelcome = findViewById(R.id.tvWelcome);

        // Aksi ketika tombol daftar diklik
        btnDaftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = etNama.getText().toString().trim();
                String kelas = etKelas.getText().toString().trim();

                // Validasi sederhana
                if (nama.isEmpty() || kelas.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Mohon lengkapi data diri Anda", Toast.LENGTH_SHORT).show();
                } else {
                    // Berpindah tampilan dari registrasi ke konten
                    layoutRegistration.setVisibility(View.GONE);
                    layoutContent.setVisibility(View.VISIBLE);

                    // Menampilkan pesan selamat datang dengan nama user
                    tvWelcome.setText("Halo " + nama + ", Selamat Datang di Layanan BK");
                }
            }
        });

        // Aksi ketika tombol keluar diklik
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Kembali ke tampilan registrasi
                layoutContent.setVisibility(View.GONE);
                layoutRegistration.setVisibility(View.VISIBLE);
                
                // Opsional: Reset form
                etNama.setText("");
                etKelas.setText("");
            }
        });
    }
}
