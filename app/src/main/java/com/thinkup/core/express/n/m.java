package com.thinkup.core.express.n;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;

/* loaded from: classes7.dex */
public abstract class m implements SensorEventListener {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    private int m0;
    private int mo;
    public float o0 = 0.0f;
    public float oo = 0.0f;
    public float om = 0.0f;
    public long on = 0;

    public m(int i, int i2) {
        this.m0 = i;
        this.mo = i2;
    }

    public abstract void o();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSensorChanged(android.hardware.SensorEvent r9) {
        /*
            r8 = this;
            float[] r9 = r9.values
            r0 = 0
            r0 = r9[r0]
            float r0 = -r0
            r1 = 1
            r1 = r9[r1]
            float r1 = -r1
            r2 = 2
            r9 = r9[r2]
            float r9 = -r9
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = (int) r1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = (int) r9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.lang.String r3 = "mtg handleSensorData lastx:%d,lasty:%d,lastz:%d"
            java.lang.String.format(r3, r2)
            float r2 = r8.o0
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 == 0) goto L3a
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            int r4 = r8.m0
            float r4 = (float) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L60
        L3a:
            float r2 = r8.oo
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 == 0) goto L4d
            float r2 = r1 - r2
            float r2 = java.lang.Math.abs(r2)
            int r4 = r8.m0
            float r4 = (float) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L60
        L4d:
            float r2 = r8.om
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 == 0) goto L74
            float r2 = r9 - r2
            float r2 = java.lang.Math.abs(r2)
            int r3 = r8.m0
            float r3 = (float) r3
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L74
        L60:
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r8.on
            long r4 = r2 - r4
            int r6 = r8.mo
            long r6 = (long) r6
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L74
            r8.on = r2
            r8.o()
        L74:
            r8.o0 = r0
            r8.oo = r1
            r8.om = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.express.n.m.onSensorChanged(android.hardware.SensorEvent):void");
    }
}
