package com.example.reservatalleres;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etCorreo;
    private EditText etTelefono;
    private Switch swNotificaciones;
    private CheckBox cbInformacion;
    private Button btnContinuar;
    private Button btnLimpiar;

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

        /*bloque conexión XML*/
        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        cbInformacion = findViewById(R.id.cbInformacion);
        btnContinuar = findViewById(R.id.btnContinuar);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        SharedPreferences prefs = getSharedPreferences("reserva", MODE_PRIVATE);
        etNombre.setText(prefs.getString("nombre", ""));
        etCorreo.setText(prefs.getString("correo", ""));
        etTelefono.setText(prefs.getString("telefono", ""));
        swNotificaciones.setChecked(prefs.getBoolean("notificaciones", false));
        cbInformacion.setChecked(prefs.getBoolean("informacion", false));

        btnContinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombre.getText().toString().trim();
                String correo = etCorreo.getText().toString().trim();
                String telefono = etTelefono.getText().toString().trim();

                if (nombre.equals("")) {
                    Toast.makeText(MainActivity.this, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show();
                } else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                    Toast.makeText(MainActivity.this, "El correo no tiene un formato válido", Toast.LENGTH_SHORT).show();
                } else if (telefono.equals("")) {
                    Toast.makeText(MainActivity.this, "Introduce un teléfono de contacto", Toast.LENGTH_SHORT).show();
                } else {
                    SharedPreferences prefs = getSharedPreferences("reserva", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.putString("nombre", nombre);
                    editor.putString("correo", correo);
                    editor.putString("telefono", telefono);
                    editor.putBoolean("notificaciones", swNotificaciones.isChecked());
                    editor.putBoolean("informacion", cbInformacion.isChecked());
                    editor.apply();

                    Intent i = new Intent(MainActivity.this, ReservaActivity.class);
                    startActivity(i);
                }
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etNombre.setText("");
                etCorreo.setText("");
                etTelefono.setText("");
                swNotificaciones.setChecked(false);
                cbInformacion.setChecked(false);
            }
        });
    }
}
