package com.example.project6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    EditText inputNomor;
    Spinner spinnerJenis;
    Button btnCek;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNomor = findViewById(R.id.inputNomor);
        spinnerJenis = findViewById(R.id.spinnerJenis);
        btnCek = findViewById(R.id.btnCek);

        // ⬇⬇⬇ TAMBAHKAN KODE INI (bagian ADAPTER SPINNER)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.jenis_nomor,        // array kamu
                R.layout.spinner_item       // layout custom (pink coquette)
        );
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerJenis.setAdapter(adapter);
        // ⬆⬆⬆ SAMPAI SINI

        btnCek.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nomor = inputNomor.getText().toString();
                String jenis = spinnerJenis.getSelectedItem().toString();

                if(nomor.isEmpty()){
                    inputNomor.setError("Nomor telepon harus diisi");
                    return;
                }

                AlertDialog.Builder alert = new AlertDialog.Builder(MainActivity.this);
                alert.setTitle("Cek Nomor Anda");
                alert.setMessage("Nomor telepon (" + jenis + ") adalah " + nomor + ".\n" +
                        "Klik 'Ok' jika benar, atau klik 'Cancel' jika salah.");

                alert.setPositiveButton("Ok", null);
                alert.setNegativeButton("Cancel", null);

                alert.show();
            }
        });
    }
}
