package com.example.apmissensores0810;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorViewHolder> {
    private List<Sensor> sensorList;

    public SensorAdapter(List<Sensor> sensorList) {
        this.sensorList = sensorList;
    }

    @NonNull
    @Override
    public SensorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sensor, parent, false);
        return new SensorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorViewHolder holder, int position) {
        Sensor sensor = sensorList.get(position);
        holder.bind(sensor);
    }

    @Override
    public int getItemCount() {
        return sensorList.size();
    }

    static class SensorViewHolder extends RecyclerView.ViewHolder {
        private TextView tvSensorName, tvSensorType, tvSensorVendor, tvSensorPower;
        private TextView tvSensorRange, tvSensorResolution;
        private CardView cardView;

        public SensorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSensorName = itemView.findViewById(R.id.tvSensorName);
            tvSensorType = itemView.findViewById(R.id.tvSensorType);
            tvSensorVendor = itemView.findViewById(R.id.tvSensorVendor);
            tvSensorPower = itemView.findViewById(R.id.tvSensorPower);
            tvSensorRange = itemView.findViewById(R.id.tvSensorRange);
            tvSensorResolution = itemView.findViewById(R.id.tvSensorResolution);
            cardView = itemView.findViewById(R.id.cardView);
        }

        public void bind(Sensor sensor) {
            // Nombre del sensor
            tvSensorName.setText(sensor.getName());

            // Tipo de sensor
            String sensorType = getSensorTypeString(sensor.getType());
            tvSensorType.setText("Tipo: " + sensorType);

            // Vendor
            String vendor = sensor.getVendor().isEmpty() ? "Desconocido" : sensor.getVendor();
            tvSensorVendor.setText("Fabricante: " + vendor);

            // Consumo de energía
            tvSensorPower.setText(String.format("Consumo: %.2f mA", sensor.getPower()));

            // Rango máximo
            tvSensorRange.setText(String.format("Rango: %.2f", sensor.getMaximumRange()));

            // Resolución
            tvSensorResolution.setText(String.format("Resolución: %.4f", sensor.getResolution()));
        }

        private String getSensorTypeString(int type) {
            switch (type) {
                case Sensor.TYPE_ACCELEROMETER: return "Acelerómetro";
                case Sensor.TYPE_GYROSCOPE: return "Giroscopio";
                case Sensor.TYPE_MAGNETIC_FIELD: return "Campo Magnético";
                case Sensor.TYPE_LIGHT: return "Sensor de Luz";
                case Sensor.TYPE_PROXIMITY: return "Sensor de Proximidad";
                case Sensor.TYPE_PRESSURE: return "Sensor de Presión";
                case Sensor.TYPE_AMBIENT_TEMPERATURE: return "Temperatura Ambiente";
                case Sensor.TYPE_RELATIVE_HUMIDITY: return "Humedad Relativa"; // Use this instead of TYPE_HUMIDITY
                case Sensor.TYPE_HEART_RATE: return "Ritmo Cardíaco";
                case Sensor.TYPE_STEP_COUNTER: return "Contador de Pasos";
                case Sensor.TYPE_STEP_DETECTOR: return "Detector de Pasos";
                case Sensor.TYPE_ROTATION_VECTOR: return "Vector de Rotación";
                case Sensor.TYPE_GRAVITY: return "Gravedad";
                case Sensor.TYPE_LINEAR_ACCELERATION: return "Aceleración Lineal";
                case Sensor.TYPE_ORIENTATION: return "Orientación";
                default: return "Tipo: " + type;
            }
        }
    }
}