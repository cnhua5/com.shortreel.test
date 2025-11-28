package com.thinkup.basead.handler;

import android.hardware.SensorEvent;

/* loaded from: classes7.dex */
public interface IShackSensorChangeHandler {
    boolean handleSensorData(SensorEvent sensorEvent);

    void initSetting(ShakeSensorSetting shakeSensorSetting);

    void setListener(TUShackSensorListener tUShackSensorListener);
}
