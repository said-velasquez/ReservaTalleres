package com.example.reservatalleres;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResumenActivity extends AppCompatActivity {

    private TextView tvNombre;
    private TextView tvCorreo;
    private TextView tvTelefono;
    private TextView tvNotificaciones;
    private TextView tvInformacion;
    private TextView tvTaller;
    private TextView tvModalidad;
    private TextView tvPlazas;
    private TextView tvMaterial;
    private TextView tvCertificado;
    private TextView tvFecha;
    private TextView tvHora;
    private Button btnVolver;
    private Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resumen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        /*bloque conexión XML*/
        tvNombre = findViewById(R.id.tvNombre);
        tvCorreo = findViewById(R.id.tvCorreo);
        tvTelefono = findViewById(R.id.tvTelefono);
        tvNotificaciones = findViewById(R.id.tvNotificaciones);
        tvInformacion = findViewById(R.id.tvInformacion);
        tvTaller = findViewById(R.id.tvTaller);
        tvModalidad = findViewById(R.id.tvModalidad);
        tvPlazas = findViewById(R.id.tvPlazas);
        tvMaterial = findViewById(R.id.tvMaterial);
        tvCertificado = findViewById(R.id.tvCertificado);
        tvFecha = findViewById(R.id.tvFecha);
        tvHora = findViewById(R.id.tvHora);
        btnVolver = findViewById(R.id.btnVolver);
        btnEnviar = findViewById(R.id.btnEnviar);

        SharedPreferences prefs = getSharedPreferences("reserva", MODE_PRIVATE);
        tvNombre.setText("Nombre: " + prefs.getString("nombre", ""));
        tvCorreo.setText("Correo: " + prefs.getString("correo", ""));
        tvTelefono.setText("Teléfono: " + prefs.getString("telefono", ""));

        if (prefs.getBoolean("notificaciones", false)) {
            tvNotificaciones.setText("Notificaciones: Activadas");
        } else {
            tvNotificaciones.setText("Notificaciones: Desactivadas");
        }

        if (prefs.getBoolean("informacion", false)) {
            tvInformacion.setText("Información de talleres: Sí");
        } else {
            tvInformacion.setText("Información de talleres: No");
        }

        tvTaller.setText("Taller: " + prefs.getString("taller", ""));
        tvModalidad.setText("Modalidad: " + prefs.getString("modalidad", ""));
        tvPlazas.setText("Plazas: " + prefs.getString("plazas", ""));

        if (prefs.getBoolean("material", false)) {
            tvMaterial.setText("Material: Sí");
        } else {
            tvMaterial.setText("Material: No");
        }

        if (prefs.getBoolean("certificado", false)) {
            tvCertificado.setText("Certificado: Sí");
        } else {
            tvCertificado.setText("Certificado: No");
        }

        tvFecha.setText("Fecha: " + prefs.getString("fecha", ""));
        tvHora.setText("Hora: " + prefs.getString("hora", ""));

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ResumenActivity.this, ReservaActivity.class);
                startActivity(i);
            }
        });

        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ResumenActivity.this, "Reserva enviada correctamente", Toast.LENGTH_LONG).show();
            }
        });
    }
}
