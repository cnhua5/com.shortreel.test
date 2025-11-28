package com.thinkup.core.common.n;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.ooo.m00;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class om implements Application.ActivityLifecycleCallbacks {
    public static final String m = "end_time";
    public static final String n = "psid";
    public static final String o = "start_time";
    public static final String o0 = "launch_mode";
    public static final int om = 1;
    public static final int oo = 0;
    JSONObject mo;
    long on;
    private final String mn = om.class.getSimpleName();
    Runnable mm = new Runnable() { // from class: com.thinkup.core.common.n.om.1
        @Override // java.lang.Runnable
        public final void run() {
            om.o(om.this);
        }
    };
    int m0 = 0;
    private final Handler n0 = com.thinkup.core.common.ooo.m.m.o().o(14);

    public om(long j) {
        this.on = j;
    }

    private void m(long j) throws JSONException {
        String strO00 = o0n.m().o00();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(n, o0n.m().o0m());
            jSONObject.put("start_time", this.on);
            jSONObject.put("end_time", System.currentTimeMillis());
            jSONObject.put(o0, this.m0);
            this.mo = jSONObject;
            m00.m(o0n.m().on(), oo0.m.o, strO00 + "playRecord", jSONObject.toString());
            jSONObject.toString();
        } catch (Exception unused) {
        }
        if (com.thinkup.core.o0.o0.o(o0n.m().on()).m(strO00).mmm() == 1) {
            this.n0.postDelayed(this.mm, r5.mm0());
        }
        System.currentTimeMillis();
    }

    private void o() {
        if (this.mo != null) {
            m00.m(o0n.m().on(), oo0.m.o, o0n.m().o00() + "playRecord", "");
            this.on = 0L;
            JSONObject jSONObject = this.mo;
            long jOptLong = jSONObject.optLong("start_time");
            long jOptLong2 = jSONObject.optLong("end_time");
            String strOptString = jSONObject.optString(n);
            int iOptInt = jSONObject.optInt(o0);
            this.mo = null;
            com.thinkup.core.common.oo0.oo.o(iOptInt == 1 ? 3 : 1, jOptLong, jOptLong2, strOptString);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Handler handler = this.n0;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.thinkup.core.common.n.om.3
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    om.m(om.this, jCurrentTimeMillis);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        activity.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Handler handler = this.n0;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.thinkup.core.common.n.om.2
                @Override // java.lang.Runnable
                public final void run() {
                    om.o(om.this, jCurrentTimeMillis);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(long r17) {
        /*
            r16 = this;
            r0 = r16
            android.os.Handler r1 = r0.n0
            if (r1 == 0) goto Lb
            java.lang.Runnable r2 = r0.mm
            r1.removeCallbacks(r2)
        Lb:
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r1 = r1.on()
            com.thinkup.core.o0.o0 r1 = com.thinkup.core.o0.o0.o(r1)
            com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()
            java.lang.String r2 = r2.o00()
            com.thinkup.core.o0.m r1 = r1.m(r2)
            org.json.JSONObject r2 = r0.mo
            java.lang.String r3 = ""
            java.lang.String r4 = "playRecord"
            java.lang.String r5 = "thinkup_sdk"
            r8 = 1
            if (r2 == 0) goto L84
            java.lang.String r9 = "start_time"
            long r11 = r2.optLong(r9)
            java.lang.String r9 = "end_time"
            long r13 = r2.optLong(r9)
            java.lang.String r9 = "psid"
            java.lang.String r15 = r2.optString(r9)
            java.lang.String r9 = "launch_mode"
            int r2 = r2.optInt(r9)
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r13
            int r1 = r1.mm0()
            long r6 = (long) r1
            int r1 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r1 <= 0) goto L84
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r1 = r1.on()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            com.thinkup.core.common.n.o0n r7 = com.thinkup.core.common.n.o0n.m()
            java.lang.String r7 = r7.o00()
            r6.append(r7)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            com.thinkup.core.common.ooo.m00.m(r1, r5, r6, r3)
            if (r2 != r8) goto L7b
            r1 = 3
            r10 = r1
            goto L7c
        L7b:
            r10 = r8
        L7c:
            com.thinkup.core.common.oo0.oo.o(r10, r11, r13, r15)
            r1 = 0
            r0.on = r1
            goto L86
        L84:
            r1 = 0
        L86:
            r6 = 0
            r0.mo = r6
            long r6 = r0.on
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto Lac
            r0.m0 = r8
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Exception -> Lce
            com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Exception -> Lce
            android.content.Context r2 = r2.on()     // Catch: java.lang.Exception -> Lce
            com.thinkup.core.common.n.o0n r3 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Exception -> Lce
            java.lang.String r3 = r3.o00()     // Catch: java.lang.Exception -> Lce
            long r1 = r1.o(r2, r3, r8)     // Catch: java.lang.Exception -> Lce
            r0.on = r1     // Catch: java.lang.Exception -> Lce
            goto Lce
        Lac:
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            java.lang.String r1 = r1.o00()
            com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r2 = r2.on()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r6.append(r4)
            java.lang.String r1 = r6.toString()
            com.thinkup.core.common.ooo.m00.m(r2, r5, r1, r3)
        Lce:
            long r1 = r0.on
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto Ldc
            long r1 = java.lang.System.currentTimeMillis()
            r0.on = r1
        Ldc:
            java.lang.System.currentTimeMillis()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n.om.o(long):void");
    }

    public static /* synthetic */ void m(om omVar, long j) throws JSONException {
        String strO00 = o0n.m().o00();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(n, o0n.m().o0m());
            jSONObject.put("start_time", omVar.on);
            jSONObject.put("end_time", System.currentTimeMillis());
            jSONObject.put(o0, omVar.m0);
            omVar.mo = jSONObject;
            m00.m(o0n.m().on(), oo0.m.o, strO00 + "playRecord", jSONObject.toString());
            jSONObject.toString();
        } catch (Exception unused) {
        }
        if (com.thinkup.core.o0.o0.o(o0n.m().on()).m(strO00).mmm() == 1) {
            omVar.n0.postDelayed(omVar.mm, r5.mm0());
        }
        System.currentTimeMillis();
    }

    public static /* synthetic */ void o(om omVar) {
        if (omVar.mo != null) {
            m00.m(o0n.m().on(), oo0.m.o, o0n.m().o00() + "playRecord", "");
            omVar.on = 0L;
            JSONObject jSONObject = omVar.mo;
            long jOptLong = jSONObject.optLong("start_time");
            long jOptLong2 = jSONObject.optLong("end_time");
            String strOptString = jSONObject.optString(n);
            int iOptInt = jSONObject.optInt(o0);
            omVar.mo = null;
            com.thinkup.core.common.oo0.oo.o(iOptInt == 1 ? 3 : 1, jOptLong, jOptLong2, strOptString);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.core.common.n.om r16, long r17) {
        /*
            r0 = r16
            android.os.Handler r1 = r0.n0
            if (r1 == 0) goto Lb
            java.lang.Runnable r2 = r0.mm
            r1.removeCallbacks(r2)
        Lb:
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r1 = r1.on()
            com.thinkup.core.o0.o0 r1 = com.thinkup.core.o0.o0.o(r1)
            com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()
            java.lang.String r2 = r2.o00()
            com.thinkup.core.o0.m r1 = r1.m(r2)
            org.json.JSONObject r2 = r0.mo
            java.lang.String r3 = ""
            java.lang.String r4 = "playRecord"
            java.lang.String r5 = "thinkup_sdk"
            r8 = 1
            if (r2 == 0) goto L84
            java.lang.String r9 = "start_time"
            long r11 = r2.optLong(r9)
            java.lang.String r9 = "end_time"
            long r13 = r2.optLong(r9)
            java.lang.String r9 = "psid"
            java.lang.String r15 = r2.optString(r9)
            java.lang.String r9 = "launch_mode"
            int r2 = r2.optInt(r9)
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r13
            int r1 = r1.mm0()
            long r6 = (long) r1
            int r1 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r1 <= 0) goto L84
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r1 = r1.on()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            com.thinkup.core.common.n.o0n r7 = com.thinkup.core.common.n.o0n.m()
            java.lang.String r7 = r7.o00()
            r6.append(r7)
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            com.thinkup.core.common.ooo.m00.m(r1, r5, r6, r3)
            if (r2 != r8) goto L7b
            r1 = 3
            r10 = r1
            goto L7c
        L7b:
            r10 = r8
        L7c:
            com.thinkup.core.common.oo0.oo.o(r10, r11, r13, r15)
            r1 = 0
            r0.on = r1
            goto L86
        L84:
            r1 = 0
        L86:
            r6 = 0
            r0.mo = r6
            long r6 = r0.on
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto Lac
            r0.m0 = r8
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Exception -> Lce
            com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Exception -> Lce
            android.content.Context r2 = r2.on()     // Catch: java.lang.Exception -> Lce
            com.thinkup.core.common.n.o0n r3 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Exception -> Lce
            java.lang.String r3 = r3.o00()     // Catch: java.lang.Exception -> Lce
            long r1 = r1.o(r2, r3, r8)     // Catch: java.lang.Exception -> Lce
            r0.on = r1     // Catch: java.lang.Exception -> Lce
            goto Lce
        Lac:
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()
            java.lang.String r1 = r1.o00()
            com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()
            android.content.Context r2 = r2.on()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r6.append(r4)
            java.lang.String r1 = r6.toString()
            com.thinkup.core.common.ooo.m00.m(r2, r5, r1, r3)
        Lce:
            long r1 = r0.on
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto Ldc
            long r1 = java.lang.System.currentTimeMillis()
            r0.on = r1
        Ldc:
            java.lang.System.currentTimeMillis()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n.om.o(com.thinkup.core.common.n.om, long):void");
    }
}
