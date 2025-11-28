package p186o00o0o00o0;

import com.bytedance.applog.log.LoggerImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: o00o0Ʃo00o0శƩ.oOO0ǛoOO0ĝǛ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6279oOO0oOO0 {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final void m16582O000oO000o(InterfaceC6260o0oO0o0oO0 interfaceC6260o0oO0o0oO0, Throwable th) {
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkExpressionValueIsNotNull(stackTrace, "e.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                String string = stackTraceElement.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "ele.toString()");
                if (StringsKt.startsWith$default(string, "com.bytedance.applog", false, 2, (Object) null) || StringsKt.startsWith$default(string, "com.bytedance.bdtracker", false, 2, (Object) null)) {
                    if (interfaceC6260o0oO0o0oO0 != null) {
                        ((C6294oOoooOoo) interfaceC6260o0oO0o0oO0).m16608oOooooOooo(new C6200O0ooO0oo(th));
                        return;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            LoggerImpl.global().error("TraceSDKError hasAppLog err", th2, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m16583oOOoooOOoo(p186o00o0o00o0.InterfaceC6260o0oO0o0oO0 r4, java.net.URL r5, long r6, int r8, java.lang.String r9) {
        /*
            if (r4 == 0) goto L6b
            r0 = 0
            if (r5 != 0) goto L6
            goto L10
        L6:
            java.lang.String r1 = r5.getPath()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L12
        L10:
            r1 = r0
            goto L1c
        L12:
            java.lang.String r1 = r5.getPath()
            java.lang.String r2 = "/simulator/"
            boolean r1 = r1.startsWith(r2)
        L1c:
            if (r1 != 0) goto L6b
            long r1 = android.os.SystemClock.elapsedRealtime()
            o00o0Ʃo00o0శƩ.O0o00ŬO0o00̹Ŭ r3 = new o00o0Ʃo00o0శƩ.O0o00ŬO0o00̹Ŭ
            r3.<init>()
            long r1 = r1 - r6
            r3.f16417O000oO000o = r1
            r6 = 1
            if (r5 != 0) goto L2e
            goto L38
        L2e:
            java.lang.String r7 = r5.getPath()
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 == 0) goto L3b
        L38:
            java.lang.String r7 = ""
            goto L54
        L3b:
            java.lang.String r1 = "/"
            boolean r2 = r7.contains(r1)
            if (r2 == 0) goto L54
            java.lang.String r5 = r5.getPath()
            java.lang.String[] r5 = r5.split(r1)
            if (r5 == 0) goto L54
            int r1 = r5.length
            if (r1 <= 0) goto L54
            int r7 = r5.length
            int r7 = r7 - r6
            r7 = r5[r7]
        L54:
            r3.f16418oOOoooOOoo = r7
            r5 = 200(0xc8, float:2.8E-43)
            if (r8 != r5) goto L5c
            r0 = r6
            goto L64
        L5c:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r3.f16421oOooooOooo = r5
            r3.f16419oOoOoOoO = r9
        L64:
            r3.f16420oOooOoOooO = r0
            o00o0Ʃo00o0శƩ.oOooǭoOooୢǭ r4 = (p186o00o0o00o0.C6294oOoooOoo) r4
            r4.m16608oOooooOooo(r3)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.AbstractC6279oOO0oOO0.m16583oOOoooOOoo(o00o0Ʃo00o0శƩ.o0oO0ǁo0oO0Ҋǁ, java.net.URL, long, int, java.lang.String):void");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final void m16584oOoOoOoO(InterfaceC6260o0oO0o0oO0 interfaceC6260o0oO0o0oO0, Throwable th) {
        if (interfaceC6260o0oO0o0oO0 != null) {
            ((C6294oOoooOoo) interfaceC6260o0oO0o0oO0).m16608oOooooOooo(new C6203OO00oOO00o(th));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final void m16585oOooOoOooO(InterfaceC6260o0oO0o0oO0 interfaceC6260o0oO0o0oO0, long j, String str, int i) {
        if (str == null) {
            str = "";
        }
        C6219OOooOOoo c6219OOooOOoo = new C6219OOooOOoo(j, str, 1L);
        c6219OOooOOoo.f16597oOooOoOooO = i;
        if (interfaceC6260o0oO0o0oO0 != null) {
            ((C6294oOoooOoo) interfaceC6260o0oO0o0oO0).m16608oOooooOooo(c6219OOooOOoo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m16586oOooooOooo(p186o00o0o00o0.InterfaceC6260o0oO0o0oO0 r4, java.lang.String r5, java.lang.String r6, long r7) {
        /*
            long r0 = android.os.SystemClock.elapsedRealtime()
            int r2 = r5.hashCode()
            r3 = -73212100(0xfffffffffba2df3c, float:-1.6913596E36)
            if (r2 == r3) goto L22
            r6 = 270071285(0x1018f5f5, float:3.0166193E-29)
            if (r2 == r6) goto L13
            goto L31
        L13:
            java.lang.String r6 = "sdk_init"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L31
            o00o0Ʃo00o0శƩ.Oo0OOƂOo0OOஐƂ r5 = new o00o0Ʃo00o0శƩ.Oo0OOƂOo0OOஐƂ
            long r0 = r0 - r7
            r5.<init>(r0)
            goto L32
        L22:
            java.lang.String r2 = "api_usage"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L31
            o00o0Ʃo00o0శƩ.oo0Ooǵoo0Ooũǵ r5 = new o00o0Ʃo00o0శƩ.oo0Ooǵoo0Ooũǵ
            long r0 = r0 - r7
            r5.<init>(r6, r0)
            goto L32
        L31:
            r5 = 0
        L32:
            if (r5 == 0) goto L3b
            if (r4 == 0) goto L3b
            o00o0Ʃo00o0శƩ.oOooǭoOooୢǭ r4 = (p186o00o0o00o0.C6294oOoooOoo) r4
            r4.m16608oOooooOooo(r5)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.AbstractC6279oOO0oOO0.m16586oOooooOooo(o00o0Ʃo00o0శƩ.o0oO0ǁo0oO0Ҋǁ, java.lang.String, java.lang.String, long):void");
    }
}
