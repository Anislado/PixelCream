package com.example.pixelcream;

import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

public class PaletasActivity extends AppCompatActivity {

    int cantidad1 = 0;
    int cantidad2 = 0;
    int cantidad3 = 0;
    int cantidad4 = 0;
    int cantidad5 = 0;
    int cantidad6 = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paletas);

        // TITULO PIXEL
        TextView titulo =
                findViewById(R.id.txtTituloPaletas);

        Typeface pixelFont =
                ResourcesCompat.getFont(
                        this,
                        R.font.pressstart2pregular
                );

        titulo.setTypeface(pixelFont);

        // PALETA 1
        configurarContador(
                R.id.btnMas1,
                R.id.btnMenos1,
                R.id.txtCantidad1,
                1
        );

        // PALETA 2
        configurarContador(
                R.id.btnMas2,
                R.id.btnMenos2,
                R.id.txtCantidad2,
                2
        );

        // PALETA 3
        configurarContador(
                R.id.btnMas3,
                R.id.btnMenos3,
                R.id.txtCantidad3,
                3
        );

        // PALETA 4
        configurarContador(
                R.id.btnMas4,
                R.id.btnMenos4,
                R.id.txtCantidad4,
                4
        );

        // PALETA 5
        configurarContador(
                R.id.btnMas5,
                R.id.btnMenos5,
                R.id.txtCantidad5,
                5
        );

        // PALETA 6
        configurarContador(
                R.id.btnMas6,
                R.id.btnMenos6,
                R.id.txtCantidad6,
                6
        );

        // BOTONES CARRITO

        configurarCarrito(
                R.id.btnCarrito1,
                "Paleta de Limón",
                25,
                1
        );

        configurarCarrito(
                R.id.btnCarrito2,
                "Paleta de Fresa",
                30,
                2
        );

        configurarCarrito(
                R.id.btnCarrito3,
                "Paleta de Mango",
                30,
                3
        );

        configurarCarrito(
                R.id.btnCarrito4,
                "Paleta de Chocolate",
                30,
                4
        );

        configurarCarrito(
                R.id.btnCarrito5,
                "Paleta de Vainilla",
                30,
                5
        );

        configurarCarrito(
                R.id.btnCarrito6,
                "Paleta de Coco",
                30,
                6
        );
    }

    private void configurarContador(
            int btnMasId,
            int btnMenosId,
            int txtCantidadId,
            int numeroPaleta
    ) {

        TextView btnMas =
                findViewById(btnMasId);

        TextView btnMenos =
                findViewById(btnMenosId);

        TextView txtCantidad =
                findViewById(txtCantidadId);

        // BOTON +

        btnMas.setOnClickListener(v -> {

            switch (numeroPaleta) {

                case 1:
                    cantidad1++;
                    txtCantidad.setText(
                            String.valueOf(cantidad1)
                    );
                    break;

                case 2:
                    cantidad2++;
                    txtCantidad.setText(
                            String.valueOf(cantidad2)
                    );
                    break;

                case 3:
                    cantidad3++;
                    txtCantidad.setText(
                            String.valueOf(cantidad3)
                    );
                    break;

                case 4:
                    cantidad4++;
                    txtCantidad.setText(
                            String.valueOf(cantidad4)
                    );
                    break;

                case 5:
                    cantidad5++;
                    txtCantidad.setText(
                            String.valueOf(cantidad5)
                    );
                    break;

                case 6:
                    cantidad6++;
                    txtCantidad.setText(
                            String.valueOf(cantidad6)
                    );
                    break;
            }

        });

        // BOTON -

        btnMenos.setOnClickListener(v -> {

            switch (numeroPaleta) {

                case 1:

                    if (cantidad1 > 0) {
                        cantidad1--;
                    }

                    txtCantidad.setText(
                            String.valueOf(cantidad1)
                    );
                    break;

                case 2:

                    if (cantidad2 > 0) {
                        cantidad2--;
                    }

                    txtCantidad.setText(
                            String.valueOf(cantidad2)
                    );
                    break;

                case 3:

                    if (cantidad3 > 0) {
                        cantidad3--;
                    }

                    txtCantidad.setText(
                            String.valueOf(cantidad3)
                    );
                    break;

                case 4:

                    if (cantidad4 > 0) {
                        cantidad4--;
                    }

                    txtCantidad.setText(
                            String.valueOf(cantidad4)
                    );
                    break;

                case 5:

                    if (cantidad5 > 0) {
                        cantidad5--;
                    }

                    txtCantidad.setText(
                            String.valueOf(cantidad5)
                    );
                    break;

                case 6:

                    if (cantidad6 > 0) {
                        cantidad6--;
                    }

                    txtCantidad.setText(
                            String.valueOf(cantidad6)
                    );
                    break;
            }

        });
    }

    private void configurarCarrito(
            int btnId,
            String nombre,
            int precio,
            int numeroPaleta
    ) {

        Button btnCarrito =
                findViewById(btnId);

        btnCarrito.setOnClickListener(v -> {

            int cantidad = 0;

            switch (numeroPaleta) {

                case 1:
                    cantidad = cantidad1;
                    break;

                case 2:
                    cantidad = cantidad2;
                    break;

                case 3:
                    cantidad = cantidad3;
                    break;

                case 4:
                    cantidad = cantidad4;
                    break;

                case 5:
                    cantidad = cantidad5;
                    break;

                case 6:
                    cantidad = cantidad6;
                    break;
            }

            if (cantidad > 0) {

                Carrito.productos.add(
                        nombre + " x" + cantidad
                );

                Carrito.total +=
                        (precio * cantidad);

                Toast.makeText(
                        this,
                        cantidad + " " + nombre +
                                " agregado(s) al carrito",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        this,
                        "Selecciona al menos 1",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });
    }
}