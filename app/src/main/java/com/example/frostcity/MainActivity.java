package com.example.frostcity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button empezar;
    Button cargar;
    Button ajustes;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        empezar = findViewById(R.id.buttonNew);
        cargar = findViewById(R.id.buttonCharge);
        ajustes = findViewById(R.id.buttonCharge);

        //nueva partida
        empezar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, menuDificultad.class);
                startActivity(intent);
            }
        });

        //cargar partida
        cargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "en construcción", Toast.LENGTH_SHORT).show();
            }

        });

        //configuracion
        ajustes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "en construción ", Toast.LENGTH_SHORT).show();
            }
        });


    }
}