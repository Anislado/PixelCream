package com.example.pixelcream;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PagoActivity extends AppCompatActivity {

    TextView txtTotalPago;

    EditText edtNombre;
    EditText edtTarjeta;
    EditText edtFecha;
    EditText edtCVV;

    Button btnConfirmarPago;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago);

        txtTotalPago =
                findViewById(R.id.txtTotalPago);

        edtNombre =
                findViewById(R.id.edtNombre);

        edtTarjeta =
                findViewById(R.id.edtTarjeta);

        edtFecha =
                findViewById(R.id.edtFecha);

        edtCVV =
                findViewById(R.id.edtCVV);

        btnConfirmarPago =
                findViewById(R.id.btnConfirmarPago);

        txtTotalPago.setText(
                "TOTAL A PAGAR: $" + Carrito.total
        );

        btnConfirmarPago.setOnClickListener(v -> {

            String nombre =
                    edtNombre.getText().toString();

            String tarjeta =
                    edtTarjeta.getText().toString();

            String fecha =
                    edtFecha.getText().toString();

            String cvv =
                    edtCVV.getText().toString();

            if (nombre.isEmpty() ||
                    tarjeta.isEmpty() ||
                    fecha.isEmpty() ||
                    cvv.isEmpty()) {

                Toast.makeText(
                        this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Intent intent =
                        new Intent(
                                PagoActivity.this,
                                TicketActivity.class
                        );

                intent.putExtra(
                        "nombreCliente",
                        nombre
                );

                startActivity(intent);

            }

        });

    }

}