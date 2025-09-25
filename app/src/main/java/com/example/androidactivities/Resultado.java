package com.example.androidactivities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Resultado extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        TextView resultadoTexto = findViewById(R.id.textViewResultado);
        String nombreFoto = getIntent().getStringExtra("STNombre");

        resultadoTexto.setText(getString(R.string.nombre_recibido) + nombreFoto);
    }
}
