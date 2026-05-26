package com.example.pixelcream;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CarritoActivity extends AppCompatActivity {

    TextView txtProductosCarrito;
    TextView txtTotal;

    Button btnPagar;
    Button btnVaciar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        txtProductosCarrito =
                findViewById(R.id.txtProductosCarrito);

        txtTotal =
                findViewById(R.id.txtTotal);

        btnPagar =
                findViewById(R.id.btnPagar);

        btnVaciar =
                findViewById(R.id.btnVaciar);

        actualizarCarrito();

        // BOTON PAGAR

        btnPagar.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            CarritoActivity.this,
                            PagoActivity.class
                    );

            startActivity(intent);

        });

        // BOTON VACIAR

        btnVaciar.setOnClickListener(v -> {

            Carrito.productos.clear();

            Carrito.total = 0;

            actualizarCarrito();

        });

    }

    private void actualizarCarrito() {

        StringBuilder productosTexto =
                new StringBuilder();

        if (Carrito.productos.isEmpty()) {

            txtProductosCarrito.setText(
                    "Tu carrito está vacío"
            );

        } else {

            for (String producto : Carrito.productos) {

                productosTexto
                        .append(producto)
                        .append("\n\n");
            }

            txtProductosCarrito.setText(
                    productosTexto.toString()
            );
        }

        txtTotal.setText(
                "TOTAL: $" + Carrito.total
        );
    }
}