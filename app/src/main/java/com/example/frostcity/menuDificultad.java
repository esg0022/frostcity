package com.example.frostcity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class menuDificultad extends AppCompatActivity {
    Button facil;
    Button normal;
    Button dificil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        facil = findViewById(R.id.facil);
        normal = findViewById(R.id.normal);
        dificil = findViewById(R.id.dificil);

        facil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Recursos.madera = 75;
                Recursos.carbon = 100;
                Recursos.hierro = 70;
                Recursos.descontento = 25;
                Intent game = new Intent(menuDificultad.this, Game.class);
                startActivity(game);

            }
        });
        normal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Recursos.madera = 50;
                Recursos.carbon = 100;
                Recursos.hierro = 50;
                Recursos.descontento = 50;
                Intent game = new Intent(menuDificultad.this, Game.class);
                startActivity(game);
            }
        });
        dificil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Recursos.madera = 50;
                Recursos.carbon = 100;
                Recursos.hierro = 20;
                Recursos.descontento = 75;

                Intent game = new Intent(menuDificultad.this, Game.class);
                startActivity(game);
            }
        });
    }
}