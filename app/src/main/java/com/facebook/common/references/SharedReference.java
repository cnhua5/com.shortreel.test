package com.facebook.common.references;

import java.util.IdentityHashMap;
import java.util.Map;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p222o0oO0o0oO0.oOooOoOooO;
import p229o0oo0o0oo0.O0O0oO0O0o;

/* loaded from: classes4.dex */
public class SharedReference {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Map f8526oOOoooOOoo = new IdentityHashMap();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0O0oO0O0o f8527oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object f8528oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f8529oOooooOooo = 1;

    public static class NullReferenceException extends RuntimeException {
        public NullReferenceException() {
            super("Null shared reference");
        }
    }

    public SharedReference(Object obj, O0O0oO0O0o o0O0oO0O0o, boolean z) {
        this.f8528oOooOoOooO = AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(obj);
        this.f8527oOoOoOoO = o0O0oO0O0o;
        if (z) {
            m7190oOooOoOooO(obj);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m7188O0OOoO0OOo(SharedReference sharedReference) {
        return sharedReference != null && sharedReference.m7193O0O0oO0O0o();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m7189O0Oo0O0Oo0(Object obj) {
        Map map = f8526oOOoooOOoo;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    oOooOoOooO.m17245OOoOOOoO("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                } else if (num.intValue() == 1) {
                    map.remove(obj);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m7190oOooOoOooO(Object obj) {
        Map map = f8526oOOoooOOoo;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    map.put(obj, 1);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m7191O000oO000o() {
        if (!m7188O0OOoO0OOo(this)) {
            throw new NullReferenceException();
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized Object m7192O00ooO00oo() {
        return this.f8528oOooOoOooO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public synchronized boolean m7193O0O0oO0O0o() {
        return this.f8529oOooooOooo > 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m7194oOOoooOOoo() {
        Object obj;
        if (m7195oOoOoOoO() == 0) {
            synchronized (this) {
                obj = this.f8528oOooOoOooO;
                this.f8528oOooOoOooO = null;
            }
            if (obj != null) {
                O0O0oO0O0o o0O0oO0O0o = this.f8527oOoOoOoO;
                if (o0O0oO0O0o != null) {
                    o0O0oO0O0o.release(obj);
                }
                m7189O0Oo0O0Oo0(obj);
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final synchronized int m7195oOoOoOoO() {
        int i;
        m7191O000oO000o();
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(this.f8529oOooooOooo > 0));
        i = this.f8529oOooooOooo - 1;
        this.f8529oOooooOooo = i;
        return i;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void m7196oOooooOooo() {
        m7191O000oO000o();
        this.f8529oOooooOooo++;
    }
}
