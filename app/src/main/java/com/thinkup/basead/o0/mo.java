package com.thinkup.basead.o0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.thinkup.basead.handler.DuplicateShakeSensorChangeHandler;
import com.thinkup.basead.handler.IShackSensorChangeHandler;
import com.thinkup.basead.handler.ShakeSensorSetting;
import com.thinkup.basead.handler.SimpleShakeSensorChangeHandler;
import com.thinkup.basead.handler.TUShackSensorListener;
import com.thinkup.core.common.on.oon;

/* loaded from: classes7.dex */
public abstract class mo implements SensorEventListener {
    IShackSensorChangeHandler m;
    final String o = "ShakeEventListenerImpl";

    public final void o(oon oonVar) {
        ShakeSensorSetting shakeSensorSetting = new ShakeSensorSetting(oonVar);
        if (shakeSensorSetting.getShakeWay() != 1 || shakeSensorSetting.getShakeStrengthList() == null || shakeSensorSetting.getShakeStrengthList().size() <= 0) {
            this.m = new SimpleShakeSensorChangeHandler();
        } else {
            this.m = new DuplicateShakeSensorChangeHandler();
        }
        shakeSensorSetting.toString();
        this.m.getClass();
        this.m.initSetting(new ShakeSensorSetting(oonVar));
        this.m.setListener(new TUShackSensorListener() { // from class: com.thinkup.basead.o0.mo.1
            @Override // com.thinkup.basead.handler.TUShackSensorListener
            public final boolean onShakeTrigger() {
                return mo.this.o();
            }
        });
    }

    public abstract boolean o();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        IShackSensorChangeHandler iShackSensorChangeHandler = this.m;
        if (iShackSensorChangeHandler != null) {
            iShackSensorChangeHandler.handleSensorData(sensorEvent);
        }
    }
}
