package com.example.blinking_torch;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CameraAccessException;
import android.widget.Toast;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    //private boolean isTorchON=false;
    private CameraManager cameraManager;
    private String cameraID;

    private Button btn;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btn = findViewById((R.id.b1));

        cameraManager = ((CameraManager) getSystemService(Context.CAMERA_SERVICE));

        try {
            if (cameraManager != null) {

                cameraID = cameraManager.getCameraIdList()[0];
            }
        } catch (CameraAccessException e) {
            //throw new RuntimeException(e);
            Toast.makeText(MainActivity.this, "Camera FAILED!", Toast.LENGTH_SHORT).show();

        }
        btn.setOnClickListener(v -> blinkTorch(10));
    }

    private void blinkTorch(int times) {
        final int delay = 100;
        for (int i = 0; i < times; i++) {
            int finali = i;
            handler.postDelayed(() -> {
                try {
                    boolean state = (finali % 2 == 0);
                    cameraManager.setTorchMode(cameraID, state);
                } catch (CameraAccessException e) {
                    Toast.makeText(MainActivity.this, "Camera FAILED!", Toast.LENGTH_SHORT).show();
                }
            }, i * delay);


        }
    }
}