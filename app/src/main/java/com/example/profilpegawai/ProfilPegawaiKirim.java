package com.example.profilpegawai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class ProfilPegawaiKirim extends AppCompatActivity {

    EditText ed_namapegawai, ed_alamat, ed_umur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil_pegawai_kirim);

        ed_namapegawai = findViewById(R.id.ed_namapegawai);
        ed_alamat = findViewById(R.id.ed_alamat);
        ed_umur = findViewById(R.id.ed_umur);

        Intent x = getIntent();
        String vnama = x.getStringExtra("nama");
        String valamat = x.getStringExtra("alamat");
        float vumur = x.getFloatExtra("umur", 0);

        ed_namapegawai.setText(vnama);
        ed_alamat.setText(valamat);
        ed_umur.setText(String.valueOf(vumur));
    }
}