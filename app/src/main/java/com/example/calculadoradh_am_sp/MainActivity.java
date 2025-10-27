package com.example.calculadoradh_am_sp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtValor;
    TextView txtResultado;
    Switch swDecimal, swHexa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtValor = findViewById(R.id.txtValor);
        swDecimal = findViewById(R.id.swDecimal);
        swHexa = findViewById(R.id.swHexa);
        txtResultado = findViewById(R.id.txtResultado);
    }

    public void cmdTrans_onClick(View v) {
        if (swDecimal.isChecked() || swHexa.isChecked()) {
            String valor = txtValor.getText().toString().toUpperCase();
            if (valor.isEmpty()) {
                Toast.makeText(this, "Ingrese un valor", Toast.LENGTH_LONG).show();
                return;
            }
            if (!valor.matches("[0-9A-F]+")) {
                Toast.makeText(this, "Valor no válido.", Toast.LENGTH_LONG).show();
                return;
            }
            if (swDecimal.isChecked()) {
                try {
                    int res = 0;
                    int potencia = 0;
                    for (int index = valor.length() - 1; index > -1; index--) {
                        char caracter = valor.charAt(index);
                        int trans = 0;
                        if (caracter >= '0' && caracter <= '9') {
                            trans = caracter - '0';
                        } else if (caracter >= 'A' && caracter <= 'F') {
                            trans = 10 + (caracter - 'A');
                        }
                        res += trans * Math.pow(16, potencia);
                        potencia++;
                    }
                    txtResultado.setText(String.valueOf(res));
                    Toast.makeText(this, "Transformación a decimal completada", Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    Toast.makeText(this, "Sucedió un fallo vuelva a intentar", Toast.LENGTH_LONG).show();
                }
            }
            if (swHexa.isChecked()) {
                try {
                    int numero = Integer.parseInt(valor);
                    StringBuilder res = new StringBuilder();
                    int resto;
                    while (numero != 0) {
                        resto = numero % 16;
                        if (resto < 10) {
                            res.append(resto);
                        } else {
                            res.append((char) ('A' + (resto - 10)));
                        }
                        numero = numero / 16;
                    }
                    res.reverse();
                    txtResultado.setText(res.toString());
                    Toast.makeText(this, "Transformación a hexadecimal completada", Toast.LENGTH_LONG).show();
                } catch (Exception e) {
                    Toast.makeText(this, "Sucedió un fallo vuelva a intentar SIN LETRAS", Toast.LENGTH_LONG).show();
                }
            }
        } else {
            Toast.makeText(this, "Active un switch", Toast.LENGTH_LONG).show();
        }
    }

    public void swDecimal_onClick(View v) {
        if (swDecimal.isChecked()) {
            swHexa.setChecked(false);
        }
    }

    public void swHexa_onClick(View v) {
        if (swHexa.isChecked()) {
            swDecimal.setChecked(false);
        }
    }
}