package com.example.profilpegawai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class profilpegawai extends AppCompatActivity {

    EditText ed_namapegawai, ed_alamat, ed_umur;
    Button bt_kirim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profilpegawai);

        ed_namapegawai = findViewById(R.id.ed_namapegawai);
        ed_alamat = findViewById(R.id.ed_alamat);
        ed_umur = findViewById(R.id.ed_umur);
        bt_kirim = findViewById(R.id.bt_kirim);

        bt_kirim.setOnClickListener(v -> {
            String umurText = ed_umur.getText().toString().trim();
            if (umurText.isEmpty()) {
                Toast.makeText(this, "Umur wajib diisi angka", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent x = new Intent(profilpegawai.this, ProfilPegawaiKirim.class);
            x.putExtra("nama", ed_namapegawai.getText().toString());
            x.putExtra("alamat", ed_alamat.getText().toString());
            x.putExtra("umur", Float.parseFloat(umurText));
            startActivity(x);
        });
    }
}