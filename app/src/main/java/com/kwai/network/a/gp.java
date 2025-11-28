package com.kwai.network.a;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public abstract class gp {

    @Nullable
    public SensorManager a;

    @Nullable
    public hp b;
    public final SensorEventListener c = new a();

    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            hp hpVar;
            int type = sensorEvent.sensor.getType();
            float[] fArr = sensorEvent.values;
            if (type != gp.this.a() || fArr == null || (hpVar = gp.this.b) == null) {
                return;
            }
            hpVar.a(type, fArr);
        }
    }

    public abstract int a();
}
