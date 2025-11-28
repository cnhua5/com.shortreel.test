package p180o00OOo00OO;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: o00OOƧo00OOਹƧ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f16189oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long f16190oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f16191oOooOoOooO = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f16192oOooooOooo;

    /* renamed from: o00OOƧo00OOਹƧ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Object f16193oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f16194oOooooOooo;

        public oOooOoOooO(Object obj, int i) {
            this.f16193oOooOoOooO = obj;
            this.f16194oOooooOooo = i;
        }
    }

    public O0O0oO0O0o(long j) {
        this.f16192oOooooOooo = j;
        this.f16190oOoOoOoO = j;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m16090O00ooO00oo() {
        m16095O0o0oO0o0o(this.f16190oOoOoOoO);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public synchronized Object m16091O0O0oO0O0o(Object obj) {
        oOooOoOooO oooooooooo;
        oooooooooo = (oOooOoOooO) this.f16191oOooOoOooO.get(obj);
        return oooooooooo != null ? oooooooooo.f16193oOooOoOooO : null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public synchronized long m16092O0OOoO0OOo() {
        return this.f16190oOoOoOoO;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int mo3090O0Oo0O0Oo0(Object obj) {
        return 1;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public synchronized Object m16093O0o00O0o00(Object obj, Object obj2) {
        int iMo3090O0Oo0O0Oo0 = mo3090O0Oo0O0Oo0(obj2);
        long j = iMo3090O0Oo0O0Oo0;
        if (j >= this.f16190oOoOoOoO) {
            mo3091O0OooO0Ooo(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f16189oOOoooOOoo += j;
        }
        oOooOoOooO oooooooooo = (oOooOoOooO) this.f16191oOooOoOooO.put(obj, obj2 == null ? null : new oOooOoOooO(obj2, iMo3090O0Oo0O0Oo0));
        if (oooooooooo != null) {
            this.f16189oOOoooOOoo -= oooooooooo.f16194oOooooOooo;
            if (!oooooooooo.f16193oOooOoOooO.equals(obj2)) {
                mo3091O0OooO0Ooo(obj, oooooooooo.f16193oOooOoOooO);
            }
        }
        m16090O00ooO00oo();
        return oooooooooo != null ? oooooooooo.f16193oOooOoOooO : null;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public synchronized Object m16094O0o0OO0o0O(Object obj) {
        oOooOoOooO oooooooooo = (oOooOoOooO) this.f16191oOooOoOooO.remove(obj);
        if (oooooooooo == null) {
            return null;
        }
        this.f16189oOOoooOOoo -= oooooooooo.f16194oOooooOooo;
        return oooooooooo.f16193oOooOoOooO;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public synchronized void m16095O0o0oO0o0o(long j) {
        while (this.f16189oOOoooOOoo > j) {
            Iterator it = this.f16191oOooOoOooO.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            oOooOoOooO oooooooooo = (oOooOoOooO) entry.getValue();
            this.f16189oOOoooOOoo -= oooooooooo.f16194oOooooOooo;
            Object key = entry.getKey();
            it.remove();
            mo3091O0OooO0Ooo(key, oooooooooo.f16193oOooOoOooO);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16096oOooooOooo() {
        m16095O0o0oO0o0o(0L);
    }

    /* renamed from: O0OooūO0Oooېū */
    public void mo3091O0OooO0Ooo(Object obj, Object obj2) {
    }
}
