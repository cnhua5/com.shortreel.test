package p186o00o0o00o0;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.applog.IOaidObserver;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.store.kv.IKVStore;
import com.bytedance.bdtracker.C2763oOooooOooo;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oO0OOǎoO0OOĚǎ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6271oO0OOoO0OO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static AbstractC6255o0Oooo0Ooo f16744oOooOoOooO = new oOooOoOooO();

    /* renamed from: o00o0Ʃo00o0శƩ.oO0OOǎoO0OOĚǎ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends AbstractC6255o0Oooo0Ooo {
        @Override // p186o00o0o00o0.AbstractC6255o0Oooo0Ooo
        /* renamed from: oOooOęoOooOၑę */
        public Object mo16545oOooOoOooO(Object[] objArr) {
            return new C6283oOOOoOOO((Context) objArr[0]);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m16566O000oO000o(InterfaceC6240o000Oo000O interfaceC6240o000Oo000O) {
        InterfaceC6240o000Oo000O interfaceC6240o000Oo000O2;
        C6283oOOOoOOO.f16778O0o00O0o00 = interfaceC6240o000Oo000O;
        Map map = C6283oOOOoOOO.f16780O0o0oO0o0o;
        if (map == null || (interfaceC6240o000Oo000O2 = C6283oOOOoOOO.f16778O0o00O0o00) == null) {
            return;
        }
        ((C2763oOooooOooo.C0145oOooooOooo) interfaceC6240o000Oo000O2).m6976oOooOoOooO(map);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m16567O00ooO00oo(Context context) {
        LoggerImpl.global().debug(1, "Oaid#initOaidEarly", new Object[0]);
        ((C6283oOOOoOOO) f16744oOooOoOooO.m16546oOooooOooo(context)).m16600oOooOoOooO();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m16568O0O0oO0O0o(IOaidObserver iOaidObserver) {
        C6283oOOOoOOO.m16594O0OOoO0OOo(iOaidObserver);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m16569oOOoooOOoo(IOaidObserver iOaidObserver) {
        C6283oOOOoOOO.m16597oOoOoOoO(iOaidObserver);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0 A[DONT_GENERATE] */
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map m16570oOoOoOoO(android.content.Context r13) {
        /*
            long r0 = android.os.SystemClock.elapsedRealtime()
            o00o0Ʃo00o0శƩ.o0Oooƻo0OooԹƻ r2 = p186o00o0o00o0.AbstractC6271oO0OOoO0OO.f16744oOooOoOooO
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.Object r13 = r2.m16546oOooooOooo(r13)
            o00o0Ʃo00o0శƩ.oOOOǠoOOOྺǠ r13 = (p186o00o0o00o0.C6283oOOOoOOO) r13
            int r2 = com.bytedance.applog.OaidHelper.oadiTimeout
            long r2 = (long) r2
            boolean r4 = r13.f16785oOoOoOoO
            java.lang.String r5 = " ms"
            r6 = 1
            r7 = 0
            if (r4 != 0) goto L1e
            r13 = 0
            goto Lc0
        L1e:
            r13.m16600oOooOoOooO()
            com.bytedance.applog.log.IAppLogLogger r4 = com.bytedance.applog.log.LoggerImpl.global()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Oaid#getOaid timeoutMills="
            r8.append(r9)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.Object[] r9 = new java.lang.Object[r7]
            r4.debug(r6, r8, r9)
            java.util.Map r4 = p186o00o0o00o0.C6283oOOOoOOO.f16780O0o0oO0o0o
            if (r4 != 0) goto Laf
            long r8 = android.os.SystemClock.elapsedRealtime()
            o00ooƬo00ooญƬ.oOooOęoOooOၑę r4 = r13.f16787oOooooOooo     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L5a
            java.lang.String r10 = "HONOR"
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L57
            boolean r4 = r10.equalsIgnoreCase(r4)     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L5a
            r10 = 100
            long r2 = r2 + r10
            goto L5a
        L57:
            r2 = move-exception
            r3 = r7
            goto L93
        L5a:
            java.util.concurrent.locks.ReentrantLock r4 = r13.f16786oOooOoOooO     // Catch: java.lang.Throwable -> L57
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L57
            boolean r2 = r4.tryLock(r2, r10)     // Catch: java.lang.Throwable -> L57
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L8f
            long r3 = r3 - r8
            com.bytedance.applog.log.IAppLogLogger r8 = com.bytedance.applog.log.LoggerImpl.global()     // Catch: java.lang.Throwable -> L8f
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f
            r9.<init>()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r10 = "Oaid#getOaid locked="
            r9.append(r10)     // Catch: java.lang.Throwable -> L8f
            r9.append(r2)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r10 = ", took "
            r9.append(r10)     // Catch: java.lang.Throwable -> L8f
            r9.append(r3)     // Catch: java.lang.Throwable -> L8f
            r9.append(r5)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = r9.toString()     // Catch: java.lang.Throwable -> L8f
            java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L8f
            r8.debug(r6, r3, r4)     // Catch: java.lang.Throwable -> L8f
            if (r2 == 0) goto Laf
            goto La0
        L8f:
            r3 = move-exception
            r12 = r3
            r3 = r2
            r2 = r12
        L93:
            com.bytedance.applog.log.IAppLogLogger r4 = com.bytedance.applog.log.LoggerImpl.global()     // Catch: java.lang.Throwable -> La6
            java.lang.String r8 = "Oaid#Get oaid failed"
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> La6
            r4.error(r6, r8, r2, r9)     // Catch: java.lang.Throwable -> La6
            if (r3 == 0) goto Laf
        La0:
            java.util.concurrent.locks.ReentrantLock r13 = r13.f16786oOooOoOooO
            r13.unlock()
            goto Laf
        La6:
            r0 = move-exception
            if (r3 == 0) goto Lae
            java.util.concurrent.locks.ReentrantLock r13 = r13.f16786oOooOoOooO
            r13.unlock()
        Lae:
            throw r0
        Laf:
            com.bytedance.applog.log.IAppLogLogger r13 = com.bytedance.applog.log.LoggerImpl.global()
            java.util.Map r2 = p186o00o0o00o0.C6283oOOOoOOO.f16780O0o0oO0o0o
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "Oaid#getOaid return apiMap={}"
            r13.debug(r6, r3, r2)
            java.util.Map r13 = p186o00o0o00o0.C6283oOOOoOOO.f16780O0o0oO0o0o
        Lc0:
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r0
            com.bytedance.applog.log.IAppLogLogger r0 = com.bytedance.applog.log.LoggerImpl.global()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Oaid#getOaid takes "
            r1.append(r4)
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r2 = new java.lang.Object[r7]
            r0.debug(r6, r1, r2)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.AbstractC6271oO0OOoO0OO.m16570oOoOoOoO(android.content.Context):java.util.Map");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16571oOooOoOooO(IKVStore iKVStore) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = (String) AbstractC6263o0oo0o0oo0.f16726oOooOoOooO.m16546oOooooOooo(iKVStore);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        LoggerImpl.global().debug(1, "getCdid takes " + jElapsedRealtime2 + " ms", new Object[0]);
        return str;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m16572oOooooOooo(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }
}
