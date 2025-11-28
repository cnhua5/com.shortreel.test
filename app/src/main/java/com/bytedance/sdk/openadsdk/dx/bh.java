package com.bytedance.sdk.openadsdk.dx;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bh {
    private Context fxn;
    private WeakReference<tw> kg;
    private Map<String, fxn> gff = new HashMap();
    private SensorEventListener hm = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.dx.bh.1
        public AnonymousClass1() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tw twVarHm;
            if (sensorEvent.sensor.getType() != 1 || (twVarHm = bh.this.hm()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, f);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, f2);
                jSONObject.put("z", f3);
                twVarHm.fxn("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener rb = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.dx.bh.12
        public AnonymousClass12() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tw twVarHm;
            if (sensorEvent.sensor.getType() != 4 || (twVarHm = bh.this.hm()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, degrees);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, degrees2);
                jSONObject.put("z", degrees3);
                twVarHm.fxn("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener bh = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.dx.bh.23
        public AnonymousClass23() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tw twVarHm;
            if (sensorEvent.sensor.getType() != 10 || (twVarHm = bh.this.hm()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, f);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, f2);
                jSONObject.put("z", f3);
                twVarHm.fxn("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* renamed from: sg */
    private SensorEventListener f20180sg = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.dx.bh.34
        public AnonymousClass34() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = hie.kg;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = hie.gff;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = hie.hm;
            SensorManager.getRotationMatrix(fArr5, null, hie.kg, hie.gff);
            float[] fArr6 = hie.rb;
            SensorManager.getOrientation(fArr5, fArr6);
            tw twVarHm = bh.this.hm();
            if (twVarHm == null) {
                return;
            }
            float f = fArr6[0];
            float f2 = fArr6[1];
            float f3 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f);
                jSONObject.put("beta", f2);
                jSONObject.put("gamma", f3);
                twVarHm.fxn("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$1 */
    public class AnonymousClass1 implements SensorEventListener {
        public AnonymousClass1() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tw twVarHm;
            if (sensorEvent.sensor.getType() != 1 || (twVarHm = bh.this.hm()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, f);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, f2);
                jSONObject.put("z", f3);
                twVarHm.fxn("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$10 */
    public class AnonymousClass10 implements fxn {
        public AnonymousClass10() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            try {
                hie.fxn(bh.this.fxn, bh.this.bh);
                jSONObject2.put("code", 1);
                return jSONObject2;
            } catch (Throwable th) {
                sg.fxn("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                jSONObject2.put("code", -1);
                jSONObject2.put("codeMsg", th.toString());
                return jSONObject2;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$11 */
    public class AnonymousClass11 implements fxn {
        public AnonymousClass11() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            int iOptInt = 2;
            if (jSONObject != null) {
                try {
                    iOptInt = jSONObject.optInt("interval_android", 2);
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
            hie.hm(bh.this.fxn, bh.this.f20180sg, iOptInt);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$12 */
    public class AnonymousClass12 implements SensorEventListener {
        public AnonymousClass12() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tw twVarHm;
            if (sensorEvent.sensor.getType() != 4 || (twVarHm = bh.this.hm()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, degrees);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, degrees2);
                jSONObject.put("z", degrees3);
                twVarHm.fxn("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$13 */
    public class AnonymousClass13 implements fxn {
        public AnonymousClass13() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            try {
                hie.fxn(bh.this.fxn, bh.this.f20180sg);
                jSONObject2.put("code", 1);
                return jSONObject2;
            } catch (Throwable th) {
                sg.fxn("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                jSONObject2.put("code", -1);
                jSONObject2.put("codeMsg", th.toString());
                return jSONObject2;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$14 */
    public class AnonymousClass14 implements fxn {
        public AnonymousClass14() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            try {
                hie.fxn(bh.this.fxn, 300L);
                jSONObject2.put("code", 1);
                return jSONObject2;
            } catch (Throwable th) {
                sg.fxn("PlayableJsBridge", "invoke device_shake error", th);
                jSONObject2.put("code", -1);
                jSONObject2.put("codeMsg", th.toString());
                return jSONObject2;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$15 */
    public class AnonymousClass15 implements fxn {
        public AnonymousClass15() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            try {
                hie.fxn(bh.this.fxn, 150L);
                jSONObject2.put("code", 1);
                return jSONObject2;
            } catch (Throwable th) {
                sg.fxn("PlayableJsBridge", "invoke device_shake error", th);
                jSONObject2.put("code", -1);
                jSONObject2.put("codeMsg", th.toString());
                return jSONObject2;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$16 */
    public class AnonymousClass16 implements fxn {
        public AnonymousClass16() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectGff = twVarHm.gff();
            jSONObjectGff.put("code", 1);
            return jSONObjectGff;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$17 */
    public class AnonymousClass17 implements fxn {
        public AnonymousClass17() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.ums();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$18 */
    public class AnonymousClass18 implements fxn {
        public AnonymousClass18() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.iwp();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$19 */
    public class AnonymousClass19 implements fxn {
        public AnonymousClass19() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            return new JSONObject();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$2 */
    public class AnonymousClass2 implements fxn {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            if (twVarHm == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 1);
            jSONObject3.put("viewStatus", twVarHm.jq());
            return jSONObject3;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$20 */
    public class AnonymousClass20 implements fxn {
        public AnonymousClass20() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null || jSONObject == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.kg(jSONObject.optString("event", null), jSONObject.optJSONObject("params"));
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$21 */
    public class AnonymousClass21 implements fxn {
        public AnonymousClass21() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$22 */
    public class AnonymousClass22 implements fxn {
        public AnonymousClass22() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$23 */
    public class AnonymousClass23 implements SensorEventListener {
        public AnonymousClass23() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tw twVarHm;
            if (sensorEvent.sensor.getType() != 10 || (twVarHm = bh.this.hm()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TextureRenderKeys.KEY_IS_X, f);
                jSONObject.put(TextureRenderKeys.KEY_IS_Y, f2);
                jSONObject.put("z", f3);
                twVarHm.fxn("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$24 */
    public class AnonymousClass24 implements fxn {
        public AnonymousClass24() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$25 */
    public class AnonymousClass25 implements fxn {
        public AnonymousClass25() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectDx = twVarHm.dx();
            jSONObjectDx.put("code", 1);
            return jSONObjectDx;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$26 */
    public class AnonymousClass26 implements fxn {
        public AnonymousClass26() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.ci();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$27 */
    public class AnonymousClass27 implements fxn {
        public AnonymousClass27() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.jq(jSONObject);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$28 */
    public class AnonymousClass28 implements fxn {
        public AnonymousClass28() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectHie = twVarHm.hie();
            jSONObjectHie.put("code", 1);
            return jSONObjectHie;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$29 */
    public class AnonymousClass29 implements fxn {
        public AnonymousClass29() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectRlu = twVarHm.rlu();
            jSONObjectRlu.put("code", 1);
            return jSONObjectRlu;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$3 */
    public class AnonymousClass3 implements fxn {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            if (twVarHm == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 1);
            jSONObject3.put("endcard_mute", twVarHm.tw());
            return jSONObject3;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$30 */
    public class AnonymousClass30 implements fxn {
        public AnonymousClass30() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectZu = twVarHm.zu();
            if (jSONObjectZu.isNull("result")) {
                jSONObjectZu.put("code", -1);
                return jSONObjectZu;
            }
            jSONObjectZu.put("code", 1);
            return jSONObjectZu;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$31 */
    public class AnonymousClass31 implements fxn {
        public AnonymousClass31() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$32 */
    public class AnonymousClass32 implements fxn {
        public AnonymousClass32() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$33 */
    public class AnonymousClass33 implements fxn {
        public AnonymousClass33() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.fxn(jSONObject);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$34 */
    public class AnonymousClass34 implements SensorEventListener {
        public AnonymousClass34() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = hie.kg;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = hie.gff;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = hie.hm;
            SensorManager.getRotationMatrix(fArr5, null, hie.kg, hie.gff);
            float[] fArr6 = hie.rb;
            SensorManager.getOrientation(fArr5, fArr6);
            tw twVarHm = bh.this.hm();
            if (twVarHm == null) {
                return;
            }
            float f = fArr6[0];
            float f2 = fArr6[1];
            float f3 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f);
                jSONObject.put("beta", f2);
                jSONObject.put("gamma", f3);
                twVarHm.fxn("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$35 */
    public class AnonymousClass35 implements fxn {
        public AnonymousClass35() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.kg(jSONObject);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$36 */
    public class AnonymousClass36 implements fxn {
        public AnonymousClass36() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectCkl = twVarHm.ckl();
            jSONObjectCkl.put("code", 1);
            return jSONObjectCkl;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$37 */
    public class AnonymousClass37 implements fxn {
        public AnonymousClass37() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.jz();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$38 */
    public class AnonymousClass38 implements fxn {
        public AnonymousClass38() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.hm(jSONObject);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$39 */
    public class AnonymousClass39 implements fxn {
        public AnonymousClass39() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.bx();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$4 */
    public class AnonymousClass4 implements fxn {
        public AnonymousClass4() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            if (twVarHm == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectJe = twVarHm.je();
            jSONObjectJe.put("code", 1);
            return jSONObjectJe;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$40 */
    public class AnonymousClass40 implements fxn {
        public AnonymousClass40() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.uhw();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$41 */
    public class AnonymousClass41 implements fxn {
        public AnonymousClass41() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.ke();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$42 */
    public class AnonymousClass42 implements fxn {
        public AnonymousClass42() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.mve();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$43 */
    public class AnonymousClass43 implements fxn {
        public AnonymousClass43() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$44 */
    public class AnonymousClass44 implements fxn {
        public AnonymousClass44() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.rb(jSONObject);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$45 */
    public class AnonymousClass45 implements fxn {
        public AnonymousClass45() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            if (twVarHm == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectUd = twVarHm.ud();
            if (jSONObjectUd != null) {
                jSONObjectUd.put("code", 1);
                return jSONObjectUd;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", -1);
            return jSONObject3;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$46 */
    public class AnonymousClass46 implements fxn {
        public AnonymousClass46() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$47 */
    public class AnonymousClass47 implements fxn {
        public AnonymousClass47() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.zn();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$48 */
    public class AnonymousClass48 implements fxn {
        public AnonymousClass48() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.ggo();
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$49 */
    public class AnonymousClass49 implements fxn {
        public AnonymousClass49() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            twVarHm.bh(jSONObject);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$5 */
    public class AnonymousClass5 implements fxn {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            int iOptInt = 2;
            if (jSONObject != null) {
                try {
                    iOptInt = jSONObject.optInt("interval_android", 2);
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
            hie.fxn(bh.this.fxn, bh.this.hm, iOptInt);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$50 */
    public class AnonymousClass50 implements fxn {
        public AnonymousClass50() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$51 */
    public class AnonymousClass51 implements fxn {
        public AnonymousClass51() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$52 */
    public class AnonymousClass52 implements fxn {
        public AnonymousClass52() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$53 */
    public class AnonymousClass53 implements fxn {
        public AnonymousClass53() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$54 */
    public class AnonymousClass54 implements fxn {
        public AnonymousClass54() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectSg = twVarHm.sg(jSONObject);
            jSONObjectSg.put("code", 1);
            return jSONObjectSg;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$55 */
    public class AnonymousClass55 implements fxn {
        public AnonymousClass55() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            tw twVarHm = bh.this.hm();
            JSONObject jSONObject2 = new JSONObject();
            if (twVarHm == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            JSONObject jSONObjectTw = twVarHm.tw(jSONObject);
            jSONObjectTw.put("code", 1);
            return jSONObjectTw;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$56 */
    public class AnonymousClass56 implements fxn {
        public AnonymousClass56() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            jSONObject2.put("appName", "playable_sdk");
            jSONObject2.put("playableSdkEdition", "6.6.0");
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = bh.this.fxn().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject2.put("supportList", jSONArray);
            tw twVarHm = bh.this.hm();
            if (twVarHm != null) {
                jSONObject2.put("deviceId", twVarHm.sg());
                jSONObject2.put("netType", twVarHm.xdg());
                jSONObject2.put("innerAppName", twVarHm.hm());
                jSONObject2.put("appName", twVarHm.rb());
                jSONObject2.put("appVersion", twVarHm.bh());
                Map<String, String> mapKg = twVarHm.kg();
                for (String str : mapKg.keySet()) {
                    jSONObject2.put(str, mapKg.get(str));
                }
            }
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$57 */
    public class AnonymousClass57 implements fxn {
        public AnonymousClass57() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
            JSONObject jSONObject2 = new JSONObject();
            if (fxnVarRb == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$58 */
    public class AnonymousClass58 implements fxn {
        public AnonymousClass58() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
            JSONObject jSONObject2 = new JSONObject();
            if (fxnVarRb == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$59 */
    public class AnonymousClass59 implements fxn {
        public AnonymousClass59() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
            JSONObject jSONObject2 = new JSONObject();
            if (fxnVarRb == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$6 */
    public class AnonymousClass6 implements fxn {
        public AnonymousClass6() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            try {
                hie.fxn(bh.this.fxn, bh.this.hm);
                jSONObject2.put("code", 1);
                return jSONObject2;
            } catch (Throwable th) {
                sg.fxn("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                jSONObject2.put("code", -1);
                jSONObject2.put("codeMsg", th.toString());
                return jSONObject2;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$60 */
    public class AnonymousClass60 implements fxn {
        public AnonymousClass60() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
            JSONObject jSONObject2 = new JSONObject();
            if (fxnVarRb == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$61 */
    public class AnonymousClass61 implements fxn {
        public AnonymousClass61() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
            JSONObject jSONObject2 = new JSONObject();
            if (fxnVarRb == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$62 */
    public class AnonymousClass62 implements fxn {
        public AnonymousClass62() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            jSONObject2.put("appName", "playable_sdk");
            jSONObject2.put("playableSdkEdition", "6.6.0");
            jSONObject2.put("os", "android");
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$63 */
    public class AnonymousClass63 implements fxn {
        public AnonymousClass63() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
            JSONObject jSONObject2 = new JSONObject();
            if (fxnVarRb == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$64 */
    public class AnonymousClass64 implements fxn {
        public AnonymousClass64() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
            JSONObject jSONObject2 = new JSONObject();
            if (fxnVarRb == null) {
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$7 */
    public class AnonymousClass7 implements fxn {
        public AnonymousClass7() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            int iOptInt = 2;
            if (jSONObject != null) {
                try {
                    iOptInt = jSONObject.optInt("interval_android", 2);
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke start_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
            hie.kg(bh.this.fxn, bh.this.rb, iOptInt);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$8 */
    public class AnonymousClass8 implements fxn {
        public AnonymousClass8() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            try {
                hie.fxn(bh.this.fxn, bh.this.rb);
                jSONObject2.put("code", 1);
                return jSONObject2;
            } catch (Throwable th) {
                sg.fxn("PlayableJsBridge", "invoke close_gyro_observer error", th);
                jSONObject2.put("code", -1);
                jSONObject2.put("codeMsg", th.toString());
                return jSONObject2;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.dx.bh$9 */
    public class AnonymousClass9 implements fxn {
        public AnonymousClass9() {
        }

        @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
        public JSONObject fxn(JSONObject jSONObject) throws Throwable {
            JSONObject jSONObject2 = new JSONObject();
            int iOptInt = 2;
            if (jSONObject != null) {
                try {
                    iOptInt = jSONObject.optInt("interval_android", 2);
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
            hie.gff(bh.this.fxn, bh.this.bh, iOptInt);
            jSONObject2.put("code", 1);
            return jSONObject2;
        }
    }

    public interface fxn {
        JSONObject fxn(JSONObject jSONObject) throws Throwable;
    }

    public bh(tw twVar) {
        this.fxn = twVar.fxn();
        this.kg = new WeakReference<>(twVar);
        gff();
    }

    private void gff() {
        this.gff.put("adInfo", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.45
            public AnonymousClass45() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                if (twVarHm == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectUd = twVarHm.ud();
                if (jSONObjectUd != null) {
                    jSONObjectUd.put("code", 1);
                    return jSONObjectUd;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.gff.put("appInfo", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.56
            public AnonymousClass56() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = bh.this.fxn().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                tw twVarHm = bh.this.hm();
                if (twVarHm != null) {
                    jSONObject2.put("deviceId", twVarHm.sg());
                    jSONObject2.put("netType", twVarHm.xdg());
                    jSONObject2.put("innerAppName", twVarHm.hm());
                    jSONObject2.put("appName", twVarHm.rb());
                    jSONObject2.put("appVersion", twVarHm.bh());
                    Map<String, String> mapKg = twVarHm.kg();
                    for (String str : mapKg.keySet()) {
                        jSONObject2.put(str, mapKg.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.gff.put("playableSDKInfo", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.62
            public AnonymousClass62() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                jSONObject2.put("os", "android");
                return jSONObject2;
            }
        });
        this.gff.put("subscribe_app_ad", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.63
            public AnonymousClass63() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
                JSONObject jSONObject2 = new JSONObject();
                if (fxnVarRb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("download_app_ad", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.64
            public AnonymousClass64() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
                JSONObject jSONObject2 = new JSONObject();
                if (fxnVarRb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("isViewable", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                if (twVarHm == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", twVarHm.jq());
                return jSONObject3;
            }
        });
        this.gff.put("getVolume", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.3
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                if (twVarHm == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", twVarHm.tw());
                return jSONObject3;
            }
        });
        this.gff.put("getScreenSize", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.4
            public AnonymousClass4() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                if (twVarHm == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectJe = twVarHm.je();
                jSONObjectJe.put("code", 1);
                return jSONObjectJe;
            }
        });
        this.gff.put("start_accelerometer_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.5
            public AnonymousClass5() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        sg.fxn("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                hie.fxn(bh.this.fxn, bh.this.hm, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("close_accelerometer_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.6
            public AnonymousClass6() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    hie.fxn(bh.this.fxn, bh.this.hm);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.gff.put("start_gyro_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.7
            public AnonymousClass7() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        sg.fxn("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                hie.kg(bh.this.fxn, bh.this.rb, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("close_gyro_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.8
            public AnonymousClass8() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    hie.fxn(bh.this.fxn, bh.this.rb);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.gff.put("start_accelerometer_grativityless_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.9
            public AnonymousClass9() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        sg.fxn("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                hie.gff(bh.this.fxn, bh.this.bh, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("close_accelerometer_grativityless_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.10
            public AnonymousClass10() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    hie.fxn(bh.this.fxn, bh.this.bh);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.gff.put("start_rotation_vector_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.11
            public AnonymousClass11() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        sg.fxn("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                hie.hm(bh.this.fxn, bh.this.f20180sg, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("close_rotation_vector_observer", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.13
            public AnonymousClass13() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    hie.fxn(bh.this.fxn, bh.this.f20180sg);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.gff.put("device_shake", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.14
            public AnonymousClass14() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    hie.fxn(bh.this.fxn, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.gff.put("device_shake_short", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.15
            public AnonymousClass15() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    hie.fxn(bh.this.fxn, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    sg.fxn("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.gff.put("playable_style", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.16
            public AnonymousClass16() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectGff = twVarHm.gff();
                jSONObjectGff.put("code", 1);
                return jSONObjectGff;
            }
        });
        this.gff.put("sendReward", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.17
            public AnonymousClass17() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.ums();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playableInteractionTriggered", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.18
            public AnonymousClass18() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.iwp();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("webview_time_track", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.19
            public AnonymousClass19() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.gff.put("playable_event", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.20
            public AnonymousClass20() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.kg(jSONObject.optString("event", null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("reportAd", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.21
            public AnonymousClass21() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("close", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.22
            public AnonymousClass22() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("openAdLandPageLinks", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.24
            public AnonymousClass24() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("get_viewport", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.25
            public AnonymousClass25() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectDx = twVarHm.dx();
                jSONObjectDx.put("code", 1);
                return jSONObjectDx;
            }
        });
        this.gff.put("jssdk_load_finish", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.26
            public AnonymousClass26() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.ci();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_material_render_result", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.27
            public AnonymousClass27() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.jq(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("detect_change_playable_click", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.28
            public AnonymousClass28() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectHie = twVarHm.hie();
                jSONObjectHie.put("code", 1);
                return jSONObjectHie;
            }
        });
        this.gff.put("check_camera_permission", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.29
            public AnonymousClass29() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectRlu = twVarHm.rlu();
                jSONObjectRlu.put("code", 1);
                return jSONObjectRlu;
            }
        });
        this.gff.put("check_external_storage", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.30
            public AnonymousClass30() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectZu = twVarHm.zu();
                if (jSONObjectZu.isNull("result")) {
                    jSONObjectZu.put("code", -1);
                    return jSONObjectZu;
                }
                jSONObjectZu.put("code", 1);
                return jSONObjectZu;
            }
        });
        this.gff.put("playable_open_camera", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.31
            public AnonymousClass31() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_pick_photo", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.32
            public AnonymousClass32() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_download_media_in_photos", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.33
            public AnonymousClass33() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.fxn(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_preventTouchEvent", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.35
            public AnonymousClass35() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.kg(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_settings_info", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.36
            public AnonymousClass36() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectCkl = twVarHm.ckl();
                jSONObjectCkl.put("code", 1);
                return jSONObjectCkl;
            }
        });
        this.gff.put("playable_load_main_scene", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.37
            public AnonymousClass37() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.jz();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_enter_section", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.38
            public AnonymousClass38() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.hm(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_end", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.39
            public AnonymousClass39() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.bx();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_finish_play_playable", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.40
            public AnonymousClass40() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.uhw();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_transfrom_module_show", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.41
            public AnonymousClass41() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.ke();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_transfrom_module_change_color", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.42
            public AnonymousClass42() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.mve();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_set_scroll_rect", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.43
            public AnonymousClass43() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_click_area", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.44
            public AnonymousClass44() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.rb(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_real_play_start", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.46
            public AnonymousClass46() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_material_first_frame_show", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.47
            public AnonymousClass47() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.zn();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_stuck_check_pong", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.48
            public AnonymousClass48() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.ggo();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_material_adnormal_mask", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.49
            public AnonymousClass49() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                twVarHm.bh(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_long_press_panel", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.50
            public AnonymousClass50() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_alpha_player_play", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.51
            public AnonymousClass51() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_transfrom_module_highlight", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.52
            public AnonymousClass52() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_send_click_event", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.53
            public AnonymousClass53() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_query_media_permission_declare", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.54
            public AnonymousClass54() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectSg = twVarHm.sg(jSONObject);
                jSONObjectSg.put("code", 1);
                return jSONObjectSg;
            }
        });
        this.gff.put("playable_query_media_permission_enable", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.55
            public AnonymousClass55() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                tw twVarHm = bh.this.hm();
                JSONObject jSONObject2 = new JSONObject();
                if (twVarHm == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectTw = twVarHm.tw(jSONObject);
                jSONObjectTw.put("code", 1);
                return jSONObjectTw;
            }
        });
        this.gff.put("playable_apply_media_permission", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.57
            public AnonymousClass57() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
                JSONObject jSONObject2 = new JSONObject();
                if (fxnVarRb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_start_kws", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.58
            public AnonymousClass58() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
                JSONObject jSONObject2 = new JSONObject();
                if (fxnVarRb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_close_kws", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.59
            public AnonymousClass59() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
                JSONObject jSONObject2 = new JSONObject();
                if (fxnVarRb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_video_preload_task_add", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.60
            public AnonymousClass60() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
                JSONObject jSONObject2 = new JSONObject();
                if (fxnVarRb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.gff.put("playable_video_preload_task_cancel", new fxn() { // from class: com.bytedance.sdk.openadsdk.dx.bh.61
            public AnonymousClass61() {
            }

            @Override // com.bytedance.sdk.openadsdk.dx.bh.fxn
            public JSONObject fxn(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.dx.fxn fxnVarRb = bh.this.rb();
                JSONObject jSONObject2 = new JSONObject();
                if (fxnVarRb == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    public tw hm() {
        WeakReference<tw> weakReference = this.kg;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public com.bytedance.sdk.openadsdk.dx.fxn rb() {
        tw twVarHm = hm();
        if (twVarHm == null) {
            return null;
        }
        return twVarHm.rmu();
    }

    public Set<String> fxn() {
        return this.gff.keySet();
    }

    public void kg() {
        hie.fxn(this.fxn, this.hm);
        hie.fxn(this.fxn, this.rb);
        hie.fxn(this.fxn, this.bh);
        hie.fxn(this.fxn, this.f20180sg);
    }

    public JSONObject fxn(String str, JSONObject jSONObject) {
        try {
            fxn fxnVar = this.gff.get(str);
            if (fxnVar == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return fxnVar.fxn(jSONObject);
        } catch (Throwable th) {
            sg.fxn("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}
