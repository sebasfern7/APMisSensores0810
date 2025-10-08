package com.example.apmissensores0810;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Button btnActualizar;
    private SensorManager sensorManager;
    private SensorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar vistas
        recyclerView = findViewById(R.id.recyclerView);
        btnActualizar = findViewById(R.id.btnActualizar);

        // Configurar RecyclerView con 2 columnas
        GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(layoutManager);

        // Inicializar SensorManager
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        // Cargar sensores al iniciar
        loadSensors();

        // Configurar listener del botón
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadSensors();
                Toast.makeText(MainActivity.this,
                        "Lista de sensores actualizada", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadSensors() {
        if (sensorManager != null) {
            List<Sensor> sensorList = sensorManager.getSensorList(Sensor.TYPE_ALL);

            // Mostrar información en Toast
            String message = "Se encontraron " + sensorList.size() + " sensores";
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

            // Configurar adapter
            adapter = new SensorAdapter(sensorList);
            recyclerView.setAdapter(adapter);
        }
    }
}