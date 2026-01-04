package com.example.trabajoandroid20;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.SharedPreferences;

public class MainActivity extends AppCompatActivity {

    EditText txtValor;
    TextView txtResultado;
    RadioGroup grupoOpciones;
    RadioButton rbMetrosKm, rbGramosKilos, rbCelsiusFahrenheit;
    Button btnCalcular, btnMostrar, btnBorrar, btnGuardar;
    SharedPreferences sharedPreferences;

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
        txtResultado = findViewById(R.id.txtResultado);

        sharedPreferences = getSharedPreferences("ConversionPrefs", MODE_PRIVATE);

        grupoOpciones = findViewById(R.id.grupoOpciones);
        rbMetrosKm = findViewById(R.id.rbMetrosKm);
        rbGramosKilos = findViewById(R.id.rbGramosKilos);
        rbCelsiusFahrenheit = findViewById(R.id.rbCelsiusFahrenheit);

        btnCalcular = findViewById(R.id.btnCalcular);
        btnMostrar = findViewById(R.id.btnMostrar);
        btnBorrar = findViewById(R.id.btnBorrar);
        btnGuardar = findViewById(R.id.btnGuardar);


        btnCalcular.setOnClickListener(v -> calcular(v));

        btnGuardar.setOnClickListener(v -> {
            getSharedPreferences("datos", MODE_PRIVATE)
                    .edit()
                    .putString("resultado", txtResultado.getText().toString())
                    .apply();

            Toast.makeText(this, "Guardado correctamente", Toast.LENGTH_SHORT).show();
        });

        btnMostrar.setOnClickListener(v -> {
            String valor = getSharedPreferences("datos", MODE_PRIVATE)
                    .getString("resultado", "No hay datos guardados");

            txtResultado.setText(valor);
        });

        btnBorrar.setOnClickListener(v -> {
            txtValor.setText("");
            txtResultado.setText("");
            grupoOpciones.clearCheck();
        });
    }


    public void calcular(View view) {

        if (txtValor.getText().toString().isEmpty()) {
            Toast.makeText(this, "Ingrese un valor", Toast.LENGTH_SHORT).show();
            return;
        }

        double valor = Double.parseDouble(txtValor.getText().toString());
        double resultado;

        int id = grupoOpciones.getCheckedRadioButtonId();

        if (id == -1) {
            Toast.makeText(this, "Seleccione una opción", Toast.LENGTH_SHORT).show();
            return;
        }

        if (id == rbMetrosKm.getId()) {
            resultado = valor / 1000;

        } else if (id == rbGramosKilos.getId()) {
            resultado = valor / 1000;

        } else {
            resultado = (valor * 9 / 5) + 32;
        }

        txtResultado.setText("Resultado: " + resultado);
    }

    public void mostrar(View view) {
        btnMostrar.setOnClickListener(v  -> {
            String valorGuardado = getSharedPreferences("datos", MODE_PRIVATE)
                    .getString("resultado", "No hay datos guardados");

            txtResultado.setText(valorGuardado);
        });
    }

    public void borrar(View view) {
        txtValor.setText(" ");
        txtResultado.setText(" ");
        grupoOpciones.clearCheck();
    }

    public void guardar(View view) {
        String currentResult = txtResultado.getText().toString();
        if (!currentResult.isEmpty()) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("lastConversion", currentResult);
            editor.apply();
            txtResultado.setText("Resultado guardado");
        } else {
            txtResultado.setText("No hay resultado para guardar");
        }


    }

}



