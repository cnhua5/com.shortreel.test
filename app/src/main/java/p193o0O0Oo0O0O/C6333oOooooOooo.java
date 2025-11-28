package p193o0O0Oo0O0O;

import android.content.Context;
import p186o00o0o00o0.AbstractC6218OOoOOOoO;
import p187o00ooo00oo.oOooOoOooO;

/* renamed from: o0O0OƱo0O0OĦƱ.oOoooĚoOoooюĚ */
/* loaded from: classes3.dex */
public final class C6333oOooooOooo implements p187o00ooo00oo.oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę */
    public String f17027oOooOoOooO;

    /* renamed from: o0O0OƱo0O0OĦƱ.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public static class oOooOoOooO extends oOooOoOooO.C0684oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public long f17028oOoOoOoO = 0;
    }

    @Override // p187o00ooo00oo.oOooOoOooO
    public String getName() {
        return "Huawei";
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00ac  */
    @Override // p187o00ooo00oo.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p187o00ooo00oo.oOooOoOooO.C0684oOooOoOooO mo16709oOooOoOooO(android.content.Context r11) {
        /*
            r10 = this;
            o0O0OƱo0O0OĦƱ.oOoooĚoOoooюĚ$oOooOęoOooOၑę r0 = new o0O0OƱo0O0OĦƱ.oOoooĚoOoooюĚ$oOooOęoOooOၑę
            r0.<init>()
            r1 = 1
            r2 = 0
            android.content.ContentResolver r3 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = "pps_oaid"
            java.lang.String r3 = android.provider.Settings.Global.getString(r3, r4)     // Catch: java.lang.Throwable -> L31
            android.content.ContentResolver r4 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = "pps_track_limit"
            java.lang.String r4 = android.provider.Settings.Global.getString(r4, r5)     // Catch: java.lang.Throwable -> L31
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto L3d
            r0.f16922oOooOoOooO = r3     // Catch: java.lang.Throwable -> L31
            boolean r3 = java.lang.Boolean.parseBoolean(r4)     // Catch: java.lang.Throwable -> L31
            r0.f16923oOooooOooo = r3     // Catch: java.lang.Throwable -> L31
            r3 = 202003021704(0x2f08517f88, double:9.980275338E-313)
            r0.f17028oOoOoOoO = r3     // Catch: java.lang.Throwable -> L31
            return r0
        L31:
            r3 = move-exception
            com.bytedance.applog.log.IAppLogLogger r4 = com.bytedance.applog.log.LoggerImpl.global()
            java.lang.Object[] r5 = new java.lang.Object[r2]
            java.lang.String r6 = "getOaid failed"
            r4.error(r1, r6, r3, r5)
        L3d:
            java.lang.String r3 = r10.f17027oOooOoOooO
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            r4 = 0
            if (r3 == 0) goto L47
            goto Laa
        L47:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r5 = "com.uodis.opendevice.OPENIDS_SERVICE"
            r3.<init>(r5)
            java.lang.String r5 = r10.f17027oOooOoOooO
            android.content.Intent r3 = r3.setPackage(r5)
            o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ r5 = new o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ
            o0O0OƱo0O0OĦƱ.oOooOęoOooOၑę r6 = new o0O0OƱo0O0OĦƱ.oOooOęoOooOၑę
            r6.<init>(r10)
            r5.<init>(r11, r3, r6)
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            android.os.Looper r6 = android.os.Looper.myLooper()
            if (r3 != r6) goto L74
            com.bytedance.applog.log.IAppLogLogger r3 = com.bytedance.applog.log.LoggerImpl.global()
            java.lang.Object[] r5 = new java.lang.Object[r2]
            java.lang.String r6 = "Oaid#can't run in ui thread"
            r3.warn(r1, r6, r5)
            goto La8
        L74:
            o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ$oOooOęoOooOၑę r3 = new o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ$oOooOęoOooOၑę     // Catch: java.lang.Throwable -> L99
            java.util.concurrent.CountDownLatch r6 = r5.f16869oOooOoOooO     // Catch: java.lang.Throwable -> L99
            o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ$oOoooĚoOoooюĚ r7 = r5.f16868oOoOoOoO     // Catch: java.lang.Throwable -> L99
            r3.<init>(r5, r6, r7)     // Catch: java.lang.Throwable -> L99
            android.content.Context r6 = r5.f16867oOOoooOOoo     // Catch: java.lang.Throwable -> L99
            android.content.Intent r7 = r5.f16870oOooooOooo     // Catch: java.lang.Throwable -> L99
            r6.bindService(r7, r3, r1)     // Catch: java.lang.Throwable -> L99
            java.util.concurrent.CountDownLatch r6 = r5.f16869oOooOoOooO     // Catch: java.lang.Throwable -> L99
            r6.await()     // Catch: java.lang.Throwable -> L99
            o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ$oOoooĚoOoooюĚ r6 = r5.f16868oOoOoOoO     // Catch: java.lang.Throwable -> L97
            java.lang.Object r7 = r3.f16872O00ooO00oo     // Catch: java.lang.Throwable -> L97
            o0O0OƱo0O0OĦƱ.oOooOęoOooOၑę r6 = (p193o0O0Oo0O0O.oOooOoOooO) r6
            java.lang.Object r4 = r6.m16817oOooooOooo(r7)     // Catch: java.lang.Throwable -> L97
        L93:
            r5.m16679oOooOoOooO(r3)
            goto La8
        L97:
            r6 = move-exception
            goto L9c
        L99:
            r3 = move-exception
            r6 = r3
            r3 = r4
        L9c:
            com.bytedance.applog.log.IAppLogLogger r7 = com.bytedance.applog.log.LoggerImpl.global()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r8 = "Oaid#blockFetchResult failed"
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Ld7
            r7.error(r1, r8, r6, r9)     // Catch: java.lang.Throwable -> Ld7
            goto L93
        La8:
            android.util.Pair r4 = (android.util.Pair) r4
        Laa:
            if (r4 == 0) goto Ld6
            java.lang.Object r3 = r4.first
            java.lang.String r3 = (java.lang.String) r3
            r0.f16922oOooOoOooO = r3
            java.lang.Object r3 = r4.second
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r0.f16923oOooooOooo = r3
            java.lang.String r3 = r10.f17027oOooOoOooO
            android.content.pm.PackageInfo r11 = p186o00o0o00o0.AbstractC6218OOoOOOoO.m16485oOooooOooo(r11, r3, r2)     // Catch: java.lang.Throwable -> Lc7
            if (r11 == 0) goto Ld3
            int r2 = r11.versionCode     // Catch: java.lang.Throwable -> Lc7
            goto Ld3
        Lc7:
            r11 = move-exception
            com.bytedance.applog.log.IAppLogLogger r3 = com.bytedance.applog.log.LoggerImpl.global()
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r5 = "getHwIdVersionCode failed"
            r3.error(r1, r5, r11, r4)
        Ld3:
            long r1 = (long) r2
            r0.f17028oOoOoOoO = r1
        Ld6:
            return r0
        Ld7:
            r11 = move-exception
            r5.m16679oOooOoOooO(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p193o0O0Oo0O0O.C6333oOooooOooo.mo16709oOooOoOooO(android.content.Context):o00ooƬo00ooญƬ.oOooOęoOooOၑę$oOooOęoOooOၑę");
    }

    @Override // p187o00ooo00oo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16710oOooooOooo(Context context) {
        if (context == null) {
            return false;
        }
        if (AbstractC6218OOoOOOoO.m16483oOoOoOoO(context, "com.huawei.hwid")) {
            this.f17027oOooOoOooO = "com.huawei.hwid";
            return true;
        }
        if (AbstractC6218OOoOOOoO.m16483oOoOoOoO(context, "com.huawei.hwid.tv")) {
            this.f17027oOooOoOooO = "com.huawei.hwid.tv";
            return true;
        }
        this.f17027oOooOoOooO = "com.huawei.hms";
        return AbstractC6218OOoOOOoO.m16483oOoOoOoO(context, "com.huawei.hms");
    }
}
