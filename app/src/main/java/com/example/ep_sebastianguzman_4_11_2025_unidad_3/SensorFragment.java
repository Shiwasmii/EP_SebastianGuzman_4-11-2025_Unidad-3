package com.example.ep_sebastianguzman_4_11_2025_unidad_3;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SensorFragment extends Fragment implements SensorEventListener {

    private TextView textViewX, textViewY, textViewZ, textViewMovementType, textViewGyroX, textViewGyroY, textViewGyroZ;
    private SensorManager sensorManager;
    private Sensor accelerometer, gyroscope;
    private float lastX = 0, lastY = 0, lastZ = 0;

    public interface OnMovementDetectedListener {
        void onMovementDetected(boolean isMoving);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sensor, container, false);

        textViewX = view.findViewById(R.id.textViewX);
        textViewY = view.findViewById(R.id.textViewY);
        textViewZ = view.findViewById(R.id.textViewZ);
        textViewMovementType = view.findViewById(R.id.textViewMovementType);
        textViewGyroX = view.findViewById(R.id.textViewGyroX);
        textViewGyroY = view.findViewById(R.id.textViewGyroY);
        textViewGyroZ = view.findViewById(R.id.textViewGyroZ);

        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            gyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        }
        if (gyroscope != null) {
            sensorManager.registerListener(this, gyroscope, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            textViewX.setText(String.format("Eje X: %.2f", x));
            textViewY.setText(String.format("Eje Y: %.2f", y));
            textViewZ.setText(String.format("Eje Z: %.2f", z));

            String movementType = classifyMovement(x, y, z);
            textViewMovementType.setText("Tipo de Movimiento: " + movementType);
        }

        if (event.sensor.getType() == Sensor.TYPE_GYROSCOPE) {
            float gyroX = event.values[0];
            float gyroY = event.values[1];
            float gyroZ = event.values[2];

            textViewGyroX.setText(String.format("Giro X: %.2f rad/s", gyroX));
            textViewGyroY.setText(String.format("Giro Y: %.2f rad/s", gyroY));
            textViewGyroZ.setText(String.format("Giro Z: %.2f rad/s", gyroZ));
        }
    }


    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }


    private String classifyMovement(float x, float y, float z) {

        if (Math.abs(x) > 5 || Math.abs(y) > 5 || Math.abs(z) > 5) {
            return "Brusco";
        } else if (Math.abs(x) > 2 || Math.abs(y) > 2 || Math.abs(z) > 2) {
            return "Moderado";
        } else if (Math.abs(x) <= 2 && Math.abs(y) <= 2 && Math.abs(z) <= 2) {
            return "Suave";
        } else {
            return "Reposo";
        }
    }

}
