package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import p239oO00oO00.oOoOoOoO;

/* renamed from: com.google.android.exoplayer2.video.spherical.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO implements SensorEventListener {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Display f12069O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC0279oOooOoOooO[] f12070O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f12071O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final float[] f12072oOOoooOOoo = new float[16];

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final float[] f12066O000oO000o = new float[16];

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final float[] f12067O00ooO00oo = new float[16];

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final float[] f12068O0O0oO0O0o = new float[3];

    /* renamed from: com.google.android.exoplayer2.video.spherical.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0279oOooOoOooO {
        void onOrientationChange(float[] fArr, float f);
    }

    public oOooOoOooO(Display display, InterfaceC0279oOooOoOooO... interfaceC0279oOooOoOooOArr) {
        this.f12069O0OOoO0OOo = display;
        this.f12070O0Oo0O0Oo0 = interfaceC0279oOooOoOooOArr;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m10177O000oO000o(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m10178oOOoooOOoo(float[] fArr, int i) {
        if (i != 0) {
            int i2 = 129;
            int i3 = 1;
            if (i == 1) {
                i3 = 129;
                i2 = 2;
            } else if (i == 2) {
                i3 = 130;
            } else {
                if (i != 3) {
                    throw new IllegalStateException();
                }
                i2 = 130;
            }
            float[] fArr2 = this.f12066O000oO000o;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f12066O000oO000o, i2, i3, fArr);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m10179oOoOoOoO(float[] fArr) {
        if (!this.f12071O0OooO0Ooo) {
            oOoOoOoO.m17816oOooOoOooO(this.f12067O00ooO00oo, fArr);
            this.f12071O0OooO0Ooo = true;
        }
        float[] fArr2 = this.f12066O000oO000o;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f12066O000oO000o, 0, this.f12067O00ooO00oo, 0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final float m10180oOooOoOooO(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f12066O000oO000o);
        SensorManager.getOrientation(this.f12066O000oO000o, this.f12068O0O0oO0O0o);
        return this.f12068O0O0oO0O0o[2];
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m10181oOooooOooo(float[] fArr, float f) {
        for (InterfaceC0279oOooOoOooO interfaceC0279oOooOoOooO : this.f12070O0Oo0O0Oo0) {
            interfaceC0279oOooOoOooO.onOrientationChange(fArr, f);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f12072oOOoooOOoo, sensorEvent.values);
        m10178oOOoooOOoo(this.f12072oOOoooOOoo, this.f12069O0OOoO0OOo.getRotation());
        float fM10180oOooOoOooO = m10180oOooOoOooO(this.f12072oOOoooOOoo);
        m10177O000oO000o(this.f12072oOOoooOOoo);
        m10179oOoOoOoO(this.f12072oOOoooOOoo);
        m10181oOooooOooo(this.f12072oOOoooOOoo, fM10180oOooOoOooO);
    }
}
