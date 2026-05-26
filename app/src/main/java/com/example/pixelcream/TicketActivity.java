package com.example.pixelcream;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;

import java.util.Random;

public class TicketActivity extends AppCompatActivity {

    TextView txtProductosTicket;
    TextView txtNumeroPedido;

    ImageView imgQR;

    Button btnVolverInicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket);

        txtProductosTicket =
                findViewById(R.id.txtProductosTicket);

        txtNumeroPedido =
                findViewById(R.id.txtNumeroPedido);

        imgQR =
                findViewById(R.id.imgQR);

        btnVolverInicio =
                findViewById(R.id.btnVolverInicio);

        String nombreCliente =
                getIntent().getStringExtra(
                        "nombreCliente"
                );

        int numeroPedido =
                new Random().nextInt(900000)
                        + 100000;

        txtNumeroPedido.setText(
                "Pedido #" + numeroPedido
        );

        StringBuilder ticket =
                new StringBuilder();

        ticket.append("Cliente:\n")
                .append(nombreCliente)
                .append("\n\n");

        ticket.append("PRODUCTOS:\n\n");

        for (String producto : Carrito.productos) {

            ticket.append("• ")
                    .append(producto)
                    .append("\n\n");
        }

        ticket.append("\nTOTAL: $")
                .append(Carrito.total);

        txtProductosTicket.setText(
                ticket.toString()
        );

        generarQR(
                "PEDIDO-" + numeroPedido
        );

        // BOTON VOLVER

        btnVolverInicio.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            TicketActivity.this,
                            MainActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
                            | Intent.FLAG_ACTIVITY_NEW_TASK
            );

            startActivity(intent);

            finish();

        });

        // LIMPIAR CARRITO

        Carrito.productos.clear();

        Carrito.total = 0;
    }

    private void generarQR(String texto) {

        QRCodeWriter writer =
                new QRCodeWriter();

        try {

            com.google.zxing.common.BitMatrix bitMatrix =
                    writer.encode(
                            texto,
                            BarcodeFormat.QR_CODE,
                            400,
                            400
                    );

            Bitmap bitmap =
                    Bitmap.createBitmap(
                            400,
                            400,
                            Bitmap.Config.RGB_565
                    );

            for (int x = 0; x < 400; x++) {

                for (int y = 0; y < 400; y++) {

                    bitmap.setPixel(
                            x,
                            y,
                            bitMatrix.get(x, y)
                                    ? Color.BLACK
                                    : Color.WHITE
                    );
                }
            }

            imgQR.setImageBitmap(bitmap);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}