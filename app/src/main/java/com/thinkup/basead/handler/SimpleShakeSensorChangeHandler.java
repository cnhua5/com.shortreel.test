package com.thinkup.basead.handler;

/* loaded from: classes7.dex */
public class SimpleShakeSensorChangeHandler extends BaseShakeSensorChangeHandlerImp {
    TUShackSensorListener o0;
    public float lastX = 0.0f;
    public float lastY = 0.0f;
    public float lastZ = 0.0f;
    public long lastCallBackTimeMs = 0;
    private int oo = 10;
    private long om = 5000;

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    @Override // com.thinkup.basead.handler.IShackSensorChangeHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleSensorData(android.hardware.SensorEvent r12) {
        /*
            r11 = this;
            com.thinkup.basead.handler.TUShackSensorListener r0 = r11.o0
            r1 = 0
            if (r0 == 0) goto L92
            float[] r0 = r12.values
            if (r0 == 0) goto L92
            int r2 = r0.length
            r3 = 3
            if (r2 < r3) goto L92
            r2 = r0[r1]
            float r2 = -r2
            r3 = 1
            r4 = r0[r3]
            float r4 = -r4
            r5 = 2
            r0 = r0[r5]
            float r0 = -r0
            r11.o(r12)
            int r12 = (int) r2
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            int r5 = (int) r4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r6 = (int) r0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r5, r6}
            java.lang.String r5 = "handleSensorData lastx:%d,lasty:%d,lastz:%d"
            java.lang.String.format(r5, r12)
            float r12 = r11.lastX
            r5 = 0
            int r6 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r6 == 0) goto L47
            float r12 = r2 - r12
            float r12 = java.lang.Math.abs(r12)
            int r6 = r11.oo
            float r6 = (float) r6
            int r12 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r12 > 0) goto L6d
        L47:
            float r12 = r11.lastY
            int r6 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r6 == 0) goto L5a
            float r12 = r4 - r12
            float r12 = java.lang.Math.abs(r12)
            int r6 = r11.oo
            float r6 = (float) r6
            int r12 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r12 > 0) goto L6d
        L5a:
            float r12 = r11.lastZ
            int r5 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r5 == 0) goto L8c
            float r12 = r0 - r12
            float r12 = java.lang.Math.abs(r12)
            int r5 = r11.oo
            float r5 = (float) r5
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 <= 0) goto L8c
        L6d:
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = r11.lastCallBackTimeMs
            long r7 = r5 - r7
            long r9 = r11.om
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 <= 0) goto L8c
            r11.m()
            com.thinkup.basead.handler.TUShackSensorListener r12 = r11.o0
            boolean r12 = r12.onShakeTrigger()
            if (r12 == 0) goto L8c
            r11.lastCallBackTimeMs = r5
            r11.o()
            return r3
        L8c:
            r11.lastX = r2
            r11.lastY = r4
            r11.lastZ = r0
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.handler.SimpleShakeSensorChangeHandler.handleSensorData(android.hardware.SensorEvent):boolean");
    }

    @Override // com.thinkup.basead.handler.IShackSensorChangeHandler
    public void initSetting(ShakeSensorSetting shakeSensorSetting) {
        if (shakeSensorSetting != null) {
            this.oo = shakeSensorSetting.getShakeStrength();
            this.om = shakeSensorSetting.getShakeTimeMs();
        }
    }

    @Override // com.thinkup.basead.handler.BaseShakeSensorChangeHandlerImp
    public final void o() {
        super.o();
        this.lastX = 0.0f;
        this.lastY = 0.0f;
        this.lastZ = 0.0f;
    }

    @Override // com.thinkup.basead.handler.IShackSensorChangeHandler
    public void setListener(TUShackSensorListener tUShackSensorListener) {
        this.o0 = tUShackSensorListener;
    }
}
