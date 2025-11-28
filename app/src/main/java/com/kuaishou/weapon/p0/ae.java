package com.kuaishou.weapon.p0;

import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ae {
    public JSONObject a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", a("/data", true) ? 1 : 0);
            jSONObject.put("1", a("/system/bin", true) ? 1 : 0);
            jSONObject.put("2", a("/system/lib", true) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject b() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", a("/sys", true) ? 1 : 0);
            jSONObject.put("1", a("/sbin", true) ? 1 : 0);
            jSONObject.put("2", a("/etc", true) ? 1 : 0);
            jSONObject.put("3", a("/dev", true) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean a(String str) {
        StringBuilder sb = new StringBuilder();
        String str2 = File.separator;
        sb.append(str2);
        sb.append("proc");
        sb.append(str2);
        sb.append(str);
        return new File(sb.toString()).canWrite();
    }

    public boolean b(String str) {
        return a(str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(java.lang.String r5, boolean r6) throws java.io.IOException {
        /*
            r4 = this;
            java.lang.String r0 = ""
            if (r6 == 0) goto L2f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53
            r1.<init>()     // Catch: java.lang.Throwable -> L53
            r1.append(r5)     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "/-"
            r1.append(r5)     // Catch: java.lang.Throwable -> L53
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L53
            r1.append(r2)     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L53
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53
            r1.<init>()     // Catch: java.lang.Throwable -> L53
            r1.append(r0)     // Catch: java.lang.Throwable -> L53
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L53
            r1.append(r2)     // Catch: java.lang.Throwable -> L53
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L53
        L2f:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L53
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L53
            r1.exists()     // Catch: java.lang.Throwable -> L53
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L53
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L53
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> L54
            r5.write(r0)     // Catch: java.lang.Throwable -> L54
            r5.flush()     // Catch: java.lang.Throwable -> L54
            r5.close()     // Catch: java.lang.Throwable -> L54
            if (r6 == 0) goto L4e
            r1.delete()     // Catch: java.lang.Throwable -> L54
        L4e:
            r6 = 1
            r5.close()     // Catch: java.lang.Exception -> L52
        L52:
            return r6
        L53:
            r5 = 0
        L54:
            if (r5 == 0) goto L59
            r5.close()     // Catch: java.lang.Exception -> L59
        L59:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.ae.a(java.lang.String, boolean):boolean");
    }
}
