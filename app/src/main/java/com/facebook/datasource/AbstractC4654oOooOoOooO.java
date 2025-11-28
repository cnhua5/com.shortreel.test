package com.facebook.datasource;

import android.util.Pair;
import com.airbnb.lottie.O0ooO0oo;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* renamed from: com.facebook.datasource.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4654oOooOoOooO implements InterfaceC4656oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Map f8537oOooOoOooO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Object f8535oOOoooOOoo = null;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Throwable f8532O000oO000o = null;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f8533O00ooO00oo = 0.0f;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f8536oOoOoOoO = false;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOOoooOOoo f8538oOooooOooo = oOOoooOOoo.IN_PROGRESS;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final ConcurrentLinkedQueue f8534O0O0oO0O0o = new ConcurrentLinkedQueue();

    /* renamed from: com.facebook.datasource.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public enum oOOoooOOoo {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    /* renamed from: com.facebook.datasource.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
    }

    /* renamed from: com.facebook.datasource.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class RunnableC0256oOooOoOooO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ boolean f8543O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ boolean f8545oOOoooOOoo;

        public RunnableC0256oOooOoOooO(boolean z, com.facebook.datasource.oOOoooOOoo oooooooooo, boolean z2) {
            this.f8545oOOoooOOoo = z;
            this.f8543O000oO000o = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f8545oOOoooOOoo && !this.f8543O000oO000o) {
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: com.facebook.datasource.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC4655oOooooOooo implements Runnable {
        public RunnableC4655oOooooOooo(com.facebook.datasource.oOOoooOOoo oooooooooo) {
        }

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOoOoOoO m7201oOooooOooo() {
        return null;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized boolean m7202O000oO000o() {
        return this.f8538oOooooOooo != oOOoooOOoo.IN_PROGRESS;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m7203O00ooO00oo(com.facebook.datasource.oOOoooOOoo oooooooooo, Executor executor, boolean z, boolean z2) {
        RunnableC0256oOooOoOooO runnableC0256oOooOoOooO = new RunnableC0256oOooOoOooO(z, oooooooooo, z2);
        m7201oOooooOooo();
        executor.execute(runnableC0256oOooOoOooO);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m7204O0O0oO0O0o() {
        boolean zM7215oOoOoOoO = m7215oOoOoOoO();
        boolean zM7213O0ooO0oo = m7213O0ooO0oo();
        Iterator it = this.f8534O0O0oO0O0o.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            O0ooO0oo.m6003oOooOoOooO(pair.first);
            m7203O00ooO00oo(null, (Executor) pair.second, zM7215oOoOoOoO, zM7213O0ooO0oo);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m7205O0OOoO0OOo() {
        Iterator it = this.f8534O0O0oO0O0o.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            O0ooO0oo.m6003oOooOoOooO(pair.first);
            ((Executor) pair.second).execute(new RunnableC4655oOooooOooo(null));
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m7206O0Oo0O0Oo0(Map map) {
        this.f8537oOooOoOooO = map;
    }

    /* renamed from: O0OooūO0Oooېū */
    public boolean mo7198O0OooO0Ooo(Throwable th) {
        return m7207O0o00O0o00(th, null);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m7207O0o00O0o00(Throwable th, Map map) {
        boolean zM7208O0o0OO0o0O = m7208O0o0OO0o0O(th, map);
        if (zM7208O0o0OO0o0O) {
            m7204O0O0oO0O0o();
        }
        return zM7208O0o0OO0o0O;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final synchronized boolean m7208O0o0OO0o0O(Throwable th, Map map) {
        if (!this.f8536oOoOoOoO && this.f8538oOooooOooo == oOOoooOOoo.IN_PROGRESS) {
            this.f8538oOooooOooo = oOOoooOOoo.FAILURE;
            this.f8532O000oO000o = th;
            this.f8537oOooOoOooO = map;
            return true;
        }
        return false;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean m7209O0o0oO0o0o(float f) {
        boolean zM7210O0oO0O0oO0 = m7210O0oO0O0oO0(f);
        if (zM7210O0oO0O0oO0) {
            m7205O0OOoO0OOo();
        }
        return zM7210O0oO0O0oO0;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final synchronized boolean m7210O0oO0O0oO0(float f) {
        if (!this.f8536oOoOoOoO && this.f8538oOooooOooo == oOOoooOOoo.IN_PROGRESS) {
            if (f < this.f8533O00ooO00oo) {
                return false;
            }
            this.f8533O00ooO00oo = f;
            return true;
        }
        return false;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean m7211O0oOOO0oOO(Object obj, boolean z) {
        return mo7199O0oOoO0oOo(obj, z, null);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public boolean mo7199O0oOoO0oOo(Object obj, boolean z, Map map) {
        m7206O0Oo0O0Oo0(map);
        boolean zM7212O0oo0O0oo0 = m7212O0oo0O0oo0(obj, z);
        if (zM7212O0oo0O0oo0) {
            m7204O0O0oO0O0o();
        }
        return zM7212O0oo0O0oo0;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0019 -> B:32:0x003a). Please report as a decompilation issue!!! */
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m7212O0oo0O0oo0(Object obj, boolean z) {
        Object obj2;
        Object obj3 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (!this.f8536oOoOoOoO && this.f8538oOooooOooo == oOOoooOOoo.IN_PROGRESS) {
                            if (z) {
                                this.f8538oOooooOooo = oOOoooOOoo.SUCCESS;
                                this.f8533O00ooO00oo = 1.0f;
                            }
                            Object obj4 = this.f8535oOOoooOOoo;
                            if (obj4 != obj) {
                                try {
                                    this.f8535oOOoooOOoo = obj;
                                    obj2 = obj4;
                                } catch (Throwable th) {
                                    th = th;
                                    obj3 = obj4;
                                    throw th;
                                }
                            } else {
                                obj2 = null;
                            }
                            return true;
                        }
                        if (obj != null) {
                            mo7216oOooOoOooO(obj);
                        }
                        return false;
                    } catch (Throwable th2) {
                        obj3 = obj;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } finally {
            if (obj3 != null) {
                mo7216oOooOoOooO(obj3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean m7213O0ooO0oo() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.m7214oOOoooOOoo()     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L11
            boolean r0 = r1.m7202O000oO000o()     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        Lf:
            r0 = move-exception
            goto L14
        L11:
            r0 = 0
        L12:
            monitor-exit(r1)
            return r0
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.AbstractC4654oOooOoOooO.m7213O0ooO0oo():boolean");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized boolean m7214oOOoooOOoo() {
        return this.f8536oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized boolean m7215oOoOoOoO() {
        return this.f8538oOooooOooo == oOOoooOOoo.FAILURE;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7216oOooOoOooO(Object obj) {
    }
}
