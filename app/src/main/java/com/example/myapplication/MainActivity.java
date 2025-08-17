package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    EditText edtNumero;
    Button btnCalcular;
    TextView txtResultado, txtHistorial;
    Switch switchModo;
    ConstraintLayout mainLayout;
    boolean esOscuro = false;

    StringBuilder historial = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNumero = findViewById(R.id.edtNumero);
        btnCalcular = findViewById(R.id.btnCalcular);
        txtResultado = findViewById(R.id.txtResultado);
        txtHistorial = findViewById(R.id.txtHistorial);
        switchModo = findViewById(R.id.switchModo);
        mainLayout = findViewById(R.id.main);


        switchModo.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {

                mainLayout.setBackgroundColor(Color.parseColor("#2C3E50"));

                txtResultado.setTextColor(Color.parseColor("#2C3E50"));
                txtHistorial.setTextColor(Color.parseColor("#2C3E50"));
                switchModo.setTextColor(Color.parseColor("#ECF0F1"));

                edtNumero.setTextColor(Color.parseColor("#FFFFFF"));
                edtNumero.setHintTextColor(Color.parseColor("#BDC3C7"));

                btnCalcular.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#1ABC9C")));
                esOscuro = true;
            } else {

                mainLayout.setBackgroundColor(Color.parseColor("#F5F7FA"));

                txtResultado.setTextColor(Color.parseColor("#2C3E50"));
                txtHistorial.setTextColor(Color.parseColor("#2C3E50"));
                switchModo.setTextColor(Color.parseColor("#2C3E50"));

                edtNumero.setTextColor(Color.parseColor("#2C3E50"));
                edtNumero.setHintTextColor(Color.parseColor("#95A5A6"));

                btnCalcular.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#3498DB")));
                esOscuro = false;
            }
        });


        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input = edtNumero.getText().toString().trim();

                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Ingrese un número", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double numero = Double.parseDouble(input);

                    if (numero < 0) {
                        Toast.makeText(MainActivity.this, "No se puede calcular raíz de negativos", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double raiz = Math.sqrt(numero);
                    String resultado = String.format("√%.2f = %.2f", numero, raiz);

                    txtResultado.setText("Resultado: " + String.format("%.2f", raiz));


                    historial.insert(0, resultado + "\n");
                    String[] lineas = historial.toString().split("\n");
                    if (lineas.length > 5) {
                        historial = new StringBuilder();
                        for (int i = 0; i < 5; i++) {
                            historial.append(lineas[i]).append("\n");
                        }
                    }

                    txtHistorial.setText("Historial de cálculos:\n" + historial.toString());

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Entrada no válida", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
