package com.example.pixelcream;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView logo;
    FrameLayout pantallaInicio;
    ImageButton btnCreditos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        logo = findViewById(R.id.logo);
        pantallaInicio = findViewById(R.id.pantallaInicio);
        btnCreditos = findViewById(R.id.btnCreditos);

        // Botón créditos
        btnCreditos.setOnClickListener(v -> {

            AlertDialog dialog = new AlertDialog.Builder(MainActivity.this)
                    .setMessage("CRÉDITOS\n\nGonzález Anislado Mauricio Martín\n\nCristobal Hernández Oscar")
                    .create();

            dialog.show();

            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawableResource(
                        R.drawable.dialog_creditos_fondo
                );

                dialog.getWindow().setLayout(
                        (int) (getResources().getDisplayMetrics().widthPixels * 0.75),
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
            }

            // Texto principal
            TextView texto = dialog.findViewById(android.R.id.message);
            if (texto != null) {
                texto.setTextColor(Color.BLACK);
                texto.setGravity(Gravity.CENTER);
                texto.setTextSize(18);
            }

            // Título "CRÉDITOS"
            int titleId = getResources().getIdentifier(
                    "alertTitle",
                    "id",
                    "android"
            );

            TextView titulo = dialog.findViewById(titleId);

            if (titulo != null) {
                titulo.setTextColor(Color.BLACK);
                titulo.setGravity(Gravity.CENTER);
                titulo.setTextAlignment(TextView.TEXT_ALIGNMENT_CENTER);
                titulo.setTextSize(22);
            }
        });

        pantallaInicio.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    MenuActivity.class
            );

            startActivity(intent);

            overridePendingTransition(
                    android.R.anim.fade_in,
                    android.R.anim.fade_out
            );
        });
    }
}