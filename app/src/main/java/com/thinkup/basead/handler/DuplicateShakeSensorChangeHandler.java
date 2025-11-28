package com.thinkup.basead.handler;

import android.hardware.SensorEvent;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.oo0.oo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class DuplicateShakeSensorChangeHandler extends BaseShakeSensorChangeHandlerImp {
    float nm;
    float nn;
    TUShackSensorListener no;
    List<Double> o0;
    float o00;
    long oo;
    public long lastCallBackTimeMs = 0;
    private long o0n = 0;
    String o0o = "";
    List<Double> mm = new ArrayList();
    List<Double> mn = new ArrayList();
    List<Double> n0 = new ArrayList();
    long om = 0;
    int on = 0;
    int m0 = 0;
    int mo = 0;
    boolean o0m = false;

    private void n() {
        this.om = 0L;
        this.on = 0;
        this.mm.clear();
        this.m0 = 0;
        this.mn.clear();
        this.mo = 0;
        this.n0.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long o(float r12, float r13, float r14) {
        /*
            r11 = this;
            r0 = 0
            double r1 = r11.o(r0)
            int r3 = r11.on
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L25
            float r3 = java.lang.Math.abs(r12)
            double r7 = (double) r3
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 < 0) goto L25
            r11.o(r0, r12)
            r11.on = r4
            long r7 = r11.om
            int r12 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r12 != 0) goto L25
            long r7 = java.lang.System.currentTimeMillis()
            goto L26
        L25:
            r7 = r5
        L26:
            int r12 = r11.m0
            if (r12 != 0) goto L42
            float r12 = java.lang.Math.abs(r13)
            double r9 = (double) r12
            int r12 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r12 < 0) goto L42
            r11.o(r4, r13)
            r11.m0 = r4
            long r12 = r11.om
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 != 0) goto L42
            long r7 = java.lang.System.currentTimeMillis()
        L42:
            int r12 = r11.mo
            if (r12 != 0) goto L60
            float r12 = java.lang.Math.abs(r14)
            double r12 = (double) r12
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 < 0) goto L60
            r12 = 2
            r11.o(r12, r14)
            r11.mo = r4
            long r12 = r11.om
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 != 0) goto L60
            long r12 = java.lang.System.currentTimeMillis()
            return r12
        L60:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.handler.DuplicateShakeSensorChangeHandler.o(float, float, float):long");
    }

    private boolean o0() {
        if (this.no == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastCallBackTimeMs <= this.o0n) {
            return false;
        }
        m();
        if (!this.no.onShakeTrigger()) {
            return false;
        }
        this.lastCallBackTimeMs = jCurrentTimeMillis;
        o();
        return true;
    }

    @Override // com.thinkup.basead.handler.IShackSensorChangeHandler
    public boolean handleSensorData(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.no != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            try {
                float f = this.nm;
                if (f == 0.0f) {
                    this.nm = -fArr[0];
                    this.nn = -fArr[1];
                    this.o00 = -fArr[2];
                    return false;
                }
                float f2 = (-fArr[0]) - f;
                float f3 = (-fArr[1]) - this.nn;
                float f4 = (-fArr[2]) - this.o00;
                o(sensorEvent);
                if (this.om == 0) {
                    this.om = o(f2, f3, f4);
                } else if (System.currentTimeMillis() - this.om > this.oo) {
                    n();
                } else {
                    if (this.on > 0 && this.mm.size() > 0) {
                        if (this.on >= this.mm.size()) {
                            n();
                            return o0();
                        }
                        double dDoubleValue = this.mm.get(this.on).doubleValue();
                        if (f2 * dDoubleValue > AudioStats.AUDIO_AMPLITUDE_NONE && Math.abs(f2) > Math.abs(dDoubleValue)) {
                            this.on++;
                        }
                    }
                    if (this.m0 > 0 && this.mn.size() > 0) {
                        if (this.m0 >= this.mn.size()) {
                            n();
                            return o0();
                        }
                        double dDoubleValue2 = this.mn.get(this.m0).doubleValue();
                        if (f3 * dDoubleValue2 > AudioStats.AUDIO_AMPLITUDE_NONE && Math.abs(f3) > Math.abs(dDoubleValue2)) {
                            this.m0++;
                        }
                    }
                    if (this.mo > 0 && this.n0.size() > 0) {
                        if (this.mo >= this.n0.size()) {
                            n();
                            return o0();
                        }
                        double dDoubleValue3 = this.n0.get(this.mo).doubleValue();
                        if (f4 * dDoubleValue3 > AudioStats.AUDIO_AMPLITUDE_NONE && Math.abs(f4) > Math.abs(dDoubleValue3)) {
                            this.mo++;
                        }
                    }
                    o(f2, f3, f4);
                }
            } catch (Throwable th) {
                if (!this.o0m) {
                    oo.m("ShakeHandler", "Throwable:" + th.getMessage() + ",params:" + this.o0o, o0n.m().o0m());
                    this.o0m = true;
                }
            }
        }
        return false;
    }

    @Override // com.thinkup.basead.handler.IShackSensorChangeHandler
    public void initSetting(ShakeSensorSetting shakeSensorSetting) {
        if (shakeSensorSetting != null) {
            this.o0n = shakeSensorSetting.getShakeTimeMs();
            this.o0 = shakeSensorSetting.getShakeStrengthList();
            this.oo = shakeSensorSetting.getShakeDetectDurationTime();
            this.o0o = shakeSensorSetting.toString();
        }
    }

    @Override // com.thinkup.basead.handler.IShackSensorChangeHandler
    public void setListener(TUShackSensorListener tUShackSensorListener) {
        this.no = tUShackSensorListener;
    }

    private void o(int i, float f) {
        List<Double> list;
        if (i == 1) {
            list = this.mn;
        } else if (i != 2) {
            list = this.mm;
        } else {
            list = this.n0;
        }
        list.clear();
        for (int i2 = 0; i2 < this.o0.size() - 1; i2++) {
            double dO = o(i2);
            if (f < 0.0f) {
                list.add(Double.valueOf((-1.0d) * dO));
                list.add(Double.valueOf(dO * 1.0d));
            } else {
                list.add(Double.valueOf(1.0d * dO));
                list.add(Double.valueOf(dO * (-1.0d)));
            }
        }
        double dO2 = o(this.o0.size() - 1);
        if (f < 0.0f) {
            list.add(Double.valueOf(dO2 * (-1.0d)));
        } else {
            list.add(Double.valueOf(dO2 * 1.0d));
        }
    }

    private double o(int i) {
        List<Double> list = this.o0;
        if (list == null || list.size() <= i) {
            return Double.MAX_VALUE;
        }
        return this.o0.get(i).doubleValue();
    }

    @Override // com.thinkup.basead.handler.BaseShakeSensorChangeHandlerImp
    public final void o() {
        super.o();
        n();
    }
}
