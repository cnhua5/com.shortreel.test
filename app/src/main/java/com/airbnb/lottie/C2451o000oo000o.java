package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.offline.ExecutorC2177oOooOoOooO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p081OOo0OOo0.O000oO000o;
import p081OOo0OOo0.O00ooO00oo;

/* renamed from: com.airbnb.lottie.o000oƣo000o০ƣ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2451o000oo000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Executor f7168O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile o000o000 f7169oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Handler f7170oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Set f7171oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Set f7172oOooooOooo;

    /* renamed from: com.airbnb.lottie.o000oƣo000o০ƣ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends FutureTask {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public C2451o000oo000o f7173oOOoooOOoo;

        public oOooOoOooO(C2451o000oo000o c2451o000oo000o, Callable callable) {
            super(callable);
            this.f7173oOOoooOOoo = c2451o000oo000o;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f7173oOOoooOOoo.m6125O0o0OO0o0O((o000o000) get());
                } catch (InterruptedException | ExecutionException e) {
                    this.f7173oOOoooOOoo.m6125O0o0OO0o0O(new o000o000(e));
                }
            } finally {
                this.f7173oOOoooOOoo = null;
            }
        }
    }

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f7168O000oO000o = new ExecutorC2177oOooOoOooO();
        } else {
            f7168O000oO000o = Executors.newCachedThreadPool(new O00ooO00oo());
        }
    }

    public C2451o000oo000o(Callable callable) {
        this(callable, false);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public o000o000 m6118O000oO000o() {
        return this.f7169oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final synchronized void m6119O00ooO00oo(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f7172oOooooOooo);
        if (arrayList.isEmpty()) {
            O000oO000o.m1625oOOoooOOoo("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2449OoooOooo) it.next()).onResult(th);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m6120O0O0oO0O0o() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m6121O0OOoO0OOo();
        } else {
            this.f7170oOoOoOoO.post(new Runnable() { // from class: com.airbnb.lottie.o000OƢo000OཱƢ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7167oOOoooOOoo.m6121O0OOoO0OOo();
                }
            });
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m6121O0OOoO0OOo() {
        o000o000 o000o000Var = this.f7169oOOoooOOoo;
        if (o000o000Var == null) {
            return;
        }
        if (o000o000Var.m6129oOooooOooo() != null) {
            m6122O0Oo0O0Oo0(o000o000Var.m6129oOooooOooo());
        } else {
            m6119O00ooO00oo(o000o000Var.m6128oOooOoOooO());
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final synchronized void m6122O0Oo0O0Oo0(Object obj) {
        Iterator it = new ArrayList(this.f7171oOooOoOooO).iterator();
        while (it.hasNext()) {
            ((InterfaceC2449OoooOooo) it.next()).onResult(obj);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized C2451o000oo000o m6123O0OooO0Ooo(InterfaceC2449OoooOooo interfaceC2449OoooOooo) {
        this.f7172oOooooOooo.remove(interfaceC2449OoooOooo);
        return this;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public synchronized C2451o000oo000o m6124O0o00O0o00(InterfaceC2449OoooOooo interfaceC2449OoooOooo) {
        this.f7171oOooOoOooO.remove(interfaceC2449OoooOooo);
        return this;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m6125O0o0OO0o0O(o000o000 o000o000Var) {
        if (this.f7169oOOoooOOoo != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f7169oOOoooOOoo = o000o000Var;
        m6120O0O0oO0O0o();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized C2451o000oo000o m6126oOOoooOOoo(InterfaceC2449OoooOooo interfaceC2449OoooOooo) {
        try {
            o000o000 o000o000Var = this.f7169oOOoooOOoo;
            if (o000o000Var != null && o000o000Var.m6129oOooooOooo() != null) {
                interfaceC2449OoooOooo.onResult(o000o000Var.m6129oOooooOooo());
            }
            this.f7171oOooOoOooO.add(interfaceC2449OoooOooo);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized C2451o000oo000o m6127oOoOoOoO(InterfaceC2449OoooOooo interfaceC2449OoooOooo) {
        try {
            o000o000 o000o000Var = this.f7169oOOoooOOoo;
            if (o000o000Var != null && o000o000Var.m6128oOooOoOooO() != null) {
                interfaceC2449OoooOooo.onResult(o000o000Var.m6128oOooOoOooO());
            }
            this.f7172oOooooOooo.add(interfaceC2449OoooOooo);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public C2451o000oo000o(Object obj) {
        this.f7171oOooOoOooO = new LinkedHashSet(1);
        this.f7172oOooooOooo = new LinkedHashSet(1);
        this.f7170oOoOoOoO = new Handler(Looper.getMainLooper());
        this.f7169oOOoooOOoo = null;
        m6125O0o0OO0o0O(new o000o000(obj));
    }

    public C2451o000oo000o(Callable callable, boolean z) {
        this.f7171oOooOoOooO = new LinkedHashSet(1);
        this.f7172oOooooOooo = new LinkedHashSet(1);
        this.f7170oOoOoOoO = new Handler(Looper.getMainLooper());
        this.f7169oOOoooOOoo = null;
        if (z) {
            try {
                m6125O0o0OO0o0O((o000o000) callable.call());
                return;
            } catch (Throwable th) {
                m6125O0o0OO0o0O(new o000o000(th));
                return;
            }
        }
        f7168O000oO000o.execute(new oOooOoOooO(this, callable));
    }
}
