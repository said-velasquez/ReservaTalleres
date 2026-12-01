package com.example.reservatalleres;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class ReservaActivity extends AppCompatActivity {

    private Spinner spTaller;
    private RadioGroup rgModalidad;
    private RadioButton rbPresencial;
    private RadioButton rbOnline;
    private EditText etPlazas;
    private CheckBox cbMaterial;
    private CheckBox cbCertificado;
    private CheckBox cbCondiciones;
    private DatePicker dpFecha;
    private TimePicker tpHora;
    private Button btnAnterior;
    private Button btnLimpiar;
    private Button btnRevisar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reserva);
        /*bloque conexión XML*/
        spTaller = findViewById(R.id.spTaller);
        rgModalidad = findViewById(R.id.rgModalidad);
        rbPresencial = findViewById(R.id.rbPresencial);
        rbOnline = findViewById(R.id.rbOnline);
        etPlazas = findViewById(R.id.etPlazas);
        cbMaterial = findViewById(R.id.cbMaterial);
        cbCertificado = findViewById(R.id.cbCertificado);
        cbCondiciones = findViewById(R.id.cbCondiciones);
        dpFecha = findViewById(R.id.dpFecha);
        tpHora = findViewById(R.id.tpHora);
        btnAnterior = findViewById(R.id.btnAnterior);
        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnRevisar = findViewById(R.id.btnRevisar);

        tpHora.setIs24HourView(true);

        SharedPreferences prefs = getSharedPreferences("reserva", MODE_PRIVATE);
        spTaller.setSelection(prefs.getInt("tallerPosicion", 0));
        String modalidad = prefs.getString("modalidad", "");
        if (modalidad.equals("Presencial")) {
            rbPresencial.setChecked(true);
        } else if (modalidad.equals("Online")) {
            rbOnline.setChecked(true);
        }
        etPlazas.setText(prefs.getString("plazas", ""));
        cbMaterial.setChecked(prefs.getBoolean("material", false));
        cbCertificado.setChecked(prefs.getBoolean("certificado", false));
        cbCondiciones.setChecked(prefs.getBoolean("condiciones", false));

        int anio = prefs.getInt("anio", 0);
        if (anio != 0) {
            int mes = prefs.getInt("mes", 0);
            int dia = prefs.getInt("dia", 0);
            dpFecha.updateDate(anio, mes, dia);
        }
        int horas = prefs.getInt("horas", -1);
        if (horas != -1) {
            int minutos = prefs.getInt("minutos", -1);
            tpHora.setHour(horas);
            tpHora.setMinute(minutos);
        }

        btnRevisar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textoPlazas = etPlazas.getText().toString().trim();
                int plazas = 0;
                if (!textoPlazas.equals("")) {
                    plazas = Integer.parseInt(textoPlazas);
                }

                if (spTaller.getSelectedItemPosition() == 0) {
                    Toast.makeText(ReservaActivity.this, "Selecciona un taller", Toast.LENGTH_SHORT).show();
                } else if (rgModalidad.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(ReservaActivity.this, "Selecciona una modalidad", Toast.LENGTH_SHORT).show();
                } else if (plazas < 1 || plazas > 10) {
                    Toast.makeText(ReservaActivity.this, "El número de plazas debe estar entre 1 y 10", Toast.LENGTH_SHORT).show();
                } else if (!cbCondiciones.isChecked()) {
                    Toast.makeText(ReservaActivity.this, "Tienes que aceptar las condiciones de inscripción", Toast.LENGTH_SHORT).show();
                } else {
                    guardarReserva();
                    Intent i = new Intent(ReservaActivity.this, ResumenActivity.class);
                    startActivity(i);
                }
            }
        });

        btnAnterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarReserva();
                Intent i = new Intent(ReservaActivity.this, MainActivity.class);
                startActivity(i);
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spTaller.setSelection(0);
                rgModalidad.clearCheck();
                etPlazas.setText("");
                cbMaterial.setChecked(false);
                cbCertificado.setChecked(false);
                cbCondiciones.setChecked(false);

                Calendar hoy = Calendar.getInstance();
                dpFecha.updateDate(hoy.get(Calendar.YEAR), hoy.get(Calendar.MONTH), hoy.get(Calendar.DAY_OF_MONTH));
                tpHora.setHour(hoy.get(Calendar.HOUR_OF_DAY));
                tpHora.setMinute(hoy.get(Calendar.MINUTE));
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void guardarReserva() {
        String taller = spTaller.getSelectedItem().toString();
        int tallerPosicion = spTaller.getSelectedItemPosition();
        String modalidad = "";
        if (rbPresencial.isChecked()) {
            modalidad = "Presencial";
        } else if (rbOnline.isChecked()) {
            modalidad = "Online";
        }
        String plazas = etPlazas.getText().toString().trim();

        int dia = dpFecha.getDayOfMonth();
        int mes = dpFecha.getMonth();
        int anio = dpFecha.getYear();
        int mesReal = mes + 1;

        String textoDia = "" + dia;
        if (dia < 10) {
            textoDia = "0" + dia;
        }
        String textoMes = "" + mesReal;
        if (mesReal < 10) {
            textoMes = "0" + mesReal;
        }
        String fecha = textoDia + "/" + textoMes + "/" + anio;

        int horas = tpHora.getHour();
        int minutos = tpHora.getMinute();
        String textoHoras = "" + horas;
        if (horas < 10) {
            textoHoras = "0" + horas;
        }
        String textoMinutos = "" + minutos;
        if (minutos < 10) {
            textoMinutos = "0" + minutos;
        }
        String hora = textoHoras + ":" + textoMinutos;

        SharedPreferences prefs = getSharedPreferences("reserva", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("taller", taller);
        editor.putInt("tallerPosicion", tallerPosicion);
        editor.putString("modalidad", modalidad);
        editor.putString("plazas", plazas);
        editor.putBoolean("material", cbMaterial.isChecked());
        editor.putBoolean("certificado", cbCertificado.isChecked());
        editor.putBoolean("condiciones", cbCondiciones.isChecked());
        editor.putString("fecha", fecha);
        editor.putInt("dia", dia);
        editor.putInt("mes", mes);
        editor.putInt("anio", anio);
        editor.putString("hora", hora);
        editor.putInt("horas", horas);
        editor.putInt("minutos", minutos);
        editor.apply();
    }
}
