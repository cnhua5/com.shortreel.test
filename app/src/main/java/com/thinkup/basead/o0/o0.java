package com.thinkup.basead.o0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* loaded from: classes7.dex */
public abstract class o0 implements SensorEventListener {
    public long o = 0;
    private long m = 2000;

    public abstract boolean o(SensorEvent sensorEvent);

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.o <= this.m || !o(sensorEvent)) {
            return;
        }
        this.o = jCurrentTimeMillis;
    }
}
