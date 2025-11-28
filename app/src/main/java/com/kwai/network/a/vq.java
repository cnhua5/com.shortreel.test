package com.kwai.network.a;

import android.content.Context;
import android.hardware.SensorManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes6.dex */
public class vq extends tq<b1> {

    @NonNull
    public final b1 e;

    @Nullable
    public gp f;

    public vq(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull b1 b1Var) {
        super(boVar, map, b1Var);
        this.e = b1Var;
        int i = b1Var.b;
        if (i == 1) {
            this.f = new jp();
            return;
        }
        if (i == 2) {
            this.f = new ip();
            return;
        }
        aa.d("不支持的设备类型 mDeviceMotionTrigger.motionType：" + b1Var.b);
    }

    @Override // com.kwai.network.a.zq
    public boolean a() {
        gp gpVar = this.f;
        if (gpVar == null) {
            nd.f("ADBrowserLogger", "execute mSensorMonitor为空");
            return false;
        }
        if (this.e.c == null) {
            nd.f("ADBrowserLogger", "execute condition为空");
            return false;
        }
        SensorManager sensorManager = gpVar.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(gpVar.c);
        }
        gpVar.b = null;
        gp gpVar2 = this.f;
        Context context = this.d.a;
        hp hpVar = new hp() { // from class: com.kwai.network.a.o00o0Ʃo00o0శƩ
            @Override // com.kwai.network.a.hp
            public final void a(int i, float[] fArr) {
                this.f13207oOooOoOooO.a(i, fArr);
            }
        };
        gpVar2.getClass();
        nd.d("startMonitor", "thread" + Thread.currentThread().getName());
        SensorManager sensorManager2 = gpVar2.a;
        if (sensorManager2 != null) {
            sensorManager2.unregisterListener(gpVar2.c);
        }
        SensorManager sensorManager3 = (SensorManager) context.getSystemService("sensor");
        gpVar2.a = sensorManager3;
        gpVar2.b = hpVar;
        if (sensorManager3 == null) {
            return true;
        }
        sensorManager3.registerListener(gpVar2.c, sensorManager3.getDefaultSensor(gpVar2.a()), 3);
        return true;
    }

    @Override // com.kwai.network.a.zq
    public void b() {
        gp gpVar = this.f;
        if (gpVar != null) {
            SensorManager sensorManager = gpVar.a;
            if (sensorManager != null) {
                sensorManager.unregisterListener(gpVar.c);
            }
            gpVar.b = null;
            nd.a("ADBrowserLogger", "mSensorMonitor 设备监听已取消, 触发器的key: " + e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, float[] fArr) {
        if (fArr.length < 3) {
            nd.f("ADBrowserLogger", "startMonitor 返回的值长度小于3");
        } else if (aa.a(fArr, this.e.c)) {
            d();
        }
    }
}
