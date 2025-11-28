package com.thinkup.basead.om.oo.o;

import android.net.Uri;

/* loaded from: classes7.dex */
public final class o {
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0045: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:11:0x0044 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.basead.o0.oo o(com.thinkup.core.common.on.oom r9, com.thinkup.core.common.on.ooo r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            r1 = 0
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            r0.<init>(r11)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.net.URLConnection r0 = r0.openConnection()     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            r2 = r0
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L97
            java.lang.String r0 = "GET"
            r2.setRequestMethod(r0)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r0 = 0
            r2.setInstanceFollowRedirects(r0)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r0 = 30000(0x7530, float:4.2039E-41)
            r2.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r2.connect()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            int r0 = r2.getResponseCode()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 != r3) goto L7e
            java.io.InputStream r0 = r2.getInputStream()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r5.<init>()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
        L39:
            java.lang.String r6 = r4.readLine()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            if (r6 == 0) goto L4d
            r5.append(r6)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            goto L39
        L43:
            r0 = move-exception
            r9 = r0
            r1 = r2
            goto Lad
        L48:
            r0 = move-exception
            r3 = r9
            r4 = r10
            r6 = r11
            goto L9c
        L4d:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.String r5 = "data"
            org.json.JSONObject r5 = r6.optJSONObject(r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.String r6 = "dstlink"
            java.lang.String r6 = r5.optString(r6)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.String r7 = "clickid"
            java.lang.String r5 = r5.optString(r7)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            com.thinkup.basead.o0.oo r7 = new com.thinkup.basead.o0.oo     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.String r8 = ""
            r7.<init>(r6, r8, r5)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r4.close()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            r3.close()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            if (r0 == 0) goto L7a
            r0.close()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
        L7a:
            r2.disconnect()
            return r7
        L7e:
            java.lang.String r5 = r10.m0m()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.String r7 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L48
            java.lang.String r8 = ""
            r3 = r9
            r4 = r10
            r6 = r11
            com.thinkup.core.common.oo0.oo.o(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L92
        L8e:
            r2.disconnect()
            goto Lac
        L92:
            r0 = move-exception
            goto L9c
        L94:
            r0 = move-exception
            r9 = r0
            goto Lad
        L97:
            r0 = move-exception
            r3 = r9
            r4 = r10
            r6 = r11
            r2 = r1
        L9c:
            java.lang.String r5 = r4.m0m()     // Catch: java.lang.Throwable -> L43
            java.lang.String r7 = ""
            java.lang.String r8 = r0.getMessage()     // Catch: java.lang.Throwable -> L43
            com.thinkup.core.common.oo0.oo.o(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto Lac
            goto L8e
        Lac:
            return r1
        Lad:
            if (r1 == 0) goto Lb2
            r1.disconnect()
        Lb2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.om.oo.o.o.o(com.thinkup.core.common.on.oom, com.thinkup.core.common.on.ooo, java.lang.String):com.thinkup.basead.o0.oo");
    }

    public static String o(String str) {
        try {
            return Uri.parse(str).getQueryParameter("qz_gdt");
        } catch (Throwable unused) {
            return null;
        }
    }
}
