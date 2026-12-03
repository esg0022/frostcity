package com.example.frostcity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Game extends AppCompatActivity {
    //botones
    Button construir;
    Button casa;
    Button pasar;
    Button guardar;
    Button x;

    //recursos
    int madera = Recursos.madera;
    int carbon = Recursos.carbon;
    int hierro = Recursos.hierro;
    int poblacion = Recursos.poblacion;

    //edificios
    int casa = Recursos.casa;
    int aserradero = Recursos.aserradero;
    int mina = Recursos.mina;
    int fundicion = Recursos.fundicion;

    // medidores
    int descontento = Recursos.descontento;
    int dia = Recursos.dia;
    int nivelTemp = Recursos.nivelTemperatura;
    int contador = Recursos.contadorTemperatura;
    int limiteTemp = Recursos.limiteTemp;
    int diaCambio = Recursos.diaCambio;

    //text view
    TextView txtDia;
    TextView txtTemp;
    TextView txtPoblacion;
    TextView txtCasas;
    TextView txtMadera;
    TextView txtHierro;
    TextView txtCarbon;
    TextView txtAserraderos;
    TextView txtFundiciones;
    TextView txtMinas;
    TextView txtDescontento;


    @Override
    protected void onCreate(Bundle savedInstanceState){
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_game);

            //declaraciones y vinculaciones
            //botones
            construir = findViewById(R.id.construir);
            pasar = findViewById(R.id.pasar_dia);
            guardar = findViewById(R.id.guardar);
            x = findViewById(R.id.boton_x);

            //textos
            txtDia = findViewById(R.id.dia);
            txtTemp = findViewById(R.id.temp);
            txtPoblacion = findViewById(R.id.poblacion);
            txtCasas = findViewById(R.id.casas);
            txtMadera = findViewById(R.id.madera);
            txtHierro = findViewById(R.id.hierro);
            txtCarbon = findViewById(R.id.carbon);
            txtAserraderos = findViewById(R.id.aserraderos);
            txtFundiciones = findViewById(R.id.fundiciones);
            txtMinas = findViewById(R.id.minas);
            txtDescontento = findViewById(R.id.descontento);


            //ventanas
            FrameLayout ventanaConst = findViewById(R.id.panel_cons);


            //acciones
            actualizarUI();
            construir.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    pasar.setEnabled(false);
                    guardar.setEnabled(false);

                    ventanaConst.setVisibility(View.VISIBLE);
                }

            });
            //construcción






            x.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ventanaConst.setVisibility(View.GONE);
                    pasar.setEnabled(true);
                    guardar.setEnabled(true);
                }
            });


            pasar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dia++;
                    actualizarUI();
                    

                }
            });


    }


    private void actualizarUI() {
        txtDia.setText("    Día: " + dia);
        txtTemp.setText("Temperatura: " + nivelTemp);
        txtPoblacion.setText("Población: " + poblacion);
        txtCasas.setText("casas: " + casa);
        txtMadera.setText("madera: " + madera);
        txtHierro.setText("hierro: " + hierro);
        txtCarbon.setText("carbon: " + carbon);
        txtAserraderos.setText("Aserraderos: " + aserradero);
        txtFundiciones.setText("fundiciones: " + fundicion);
        txtMinas.setText("minas: " + mina);
        txtDescontento.setText("descontento: " + descontento );

    }


}