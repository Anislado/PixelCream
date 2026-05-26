package com.example.pixelcream;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        root.setPadding(24, 150, 24, 24);
        root.setBackgroundResource(R.drawable.fondo_degradado);

        // TITULO
        TextView titulo = new TextView(this);

        titulo.setText("POSTRES");
        titulo.setTextSize(
                TypedValue.COMPLEX_UNIT_SP,
                34
        );

        titulo.setTextColor(0xFF7B2CBF);
        titulo.setGravity(Gravity.CENTER);

        Typeface pixelFont =
                ResourcesCompat.getFont(
                        this,
                        R.font.pressstart2pregular
                );

        titulo.setTypeface(pixelFont);

        LinearLayout.LayoutParams tituloParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        tituloParams.topMargin = 60;
        tituloParams.bottomMargin = 60;

        titulo.setLayoutParams(tituloParams);

        // GRID
        GridLayout grid = new GridLayout(this);

        grid.setColumnCount(2);

        LinearLayout.LayoutParams gridParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        gridParams.gravity = Gravity.CENTER;
        gridParams.topMargin = 120;

        grid.setLayoutParams(gridParams);

        // POSTRES
        grid.addView(
                crearTarjetaPostre(
                        R.drawable.paletas,
                        "Paletas",
                        PaletasActivity.class
                )
        );

        grid.addView(
                crearTarjetaPostre(
                        R.drawable.conos,
                        "Conos",
                        ConosActivity.class
                )
        );

        grid.addView(
                crearTarjetaPostre(
                        R.drawable.smot,
                        "Smoothies",
                        SmoothiesActivity.class
                )
        );

        grid.addView(
                crearTarjetaPostre(
                        R.drawable.frap,
                        "Frappé",
                        FrappeActivity.class
                )
        );

        root.addView(titulo);
        root.addView(grid);

        // IMAGEN CARRITO
        ImageView carritoImg = new ImageView(this);

        LinearLayout.LayoutParams carritoParams =
                new LinearLayout.LayoutParams(
                        140,
                        140
                );

        carritoParams.topMargin = 80;

        carritoImg.setLayoutParams(carritoParams);

        carritoImg.setImageResource(R.drawable.carrito1);

        carritoImg.setScaleType(
                ImageView.ScaleType.FIT_CENTER
        );

        carritoImg.setBackgroundColor(0x00000000);

        carritoImg.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MenuActivity.this,
                            CarritoActivity.class
                    );

            startActivity(intent);
        });

        root.addView(carritoImg);

        setContentView(root);
    }

    // TARJETA POSTRE
    private LinearLayout crearTarjetaPostre(
            int drawableId,
            String nombre,
            Class<?> actividad
    ) {

        LinearLayout contenedor =
                new LinearLayout(this);

        contenedor.setOrientation(
                LinearLayout.VERTICAL
        );

        contenedor.setGravity(Gravity.CENTER);

        GridLayout.LayoutParams params =
                new GridLayout.LayoutParams();

        params.setMargins(
                20,
                20,
                20,
                20
        );

        contenedor.setLayoutParams(params);

        ImageView img =
                crearImagen(drawableId);

        TextView texto =
                new TextView(this);

        texto.setText(nombre);

        texto.setTextColor(0xFFFFFFFF);

        texto.setTextSize(18);

        texto.setGravity(Gravity.CENTER);

        contenedor.addView(img);
        contenedor.addView(texto);

        // CLICK → ABRIR ACTIVITY
        contenedor.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MenuActivity.this,
                            actividad
                    );

            startActivity(intent);
        });

        return contenedor;
    }

    // CREAR IMAGEN
    private ImageView crearImagen(int drawableId) {

        ImageView img =
                new ImageView(this);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        380,
                        380
                );

        params.setMargins(
                16,
                16,
                16,
                10
        );

        img.setLayoutParams(params);

        img.setImageResource(drawableId);

        img.setScaleType(
                ImageView.ScaleType.CENTER_CROP
        );

        return img;
    }
}