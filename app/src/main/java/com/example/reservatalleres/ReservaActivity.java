package com.example.reservatalleres;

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
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
