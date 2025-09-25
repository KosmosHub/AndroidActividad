package com.example.androidactivities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button BTAceptar = findViewById(R.id.BTAceptar);
        BTAceptar.setOnClickListener(view -> {
            EditText ETNombre = findViewById(R.id.ETNombreFoto);
            String StNombre = ETNombre.getText().toString();

            Intent sIntent = new Intent(MainActivity.this, Resultado.class);
            sIntent.putExtra("STNombre", StNombre);
            startActivity(sIntent);
        });
    }
}
