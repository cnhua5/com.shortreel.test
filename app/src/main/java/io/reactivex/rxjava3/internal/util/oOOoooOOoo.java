package io.reactivex.rxjava3.internal.util;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.rxjava3.internal.util.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Throwable f15674oOooOoOooO = new oOooOoOooO();

    /* renamed from: io.reactivex.rxjava3.internal.util.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        public oOooOoOooO() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Throwable m13947O000oO000o(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        Throwable th2 = f15674oOooOoOooO;
        return th != th2 ? (Throwable) atomicReference.getAndSet(th2) : th;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static RuntimeException m13948O00ooO00oo(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m13949oOOoooOOoo(String str) {
        return str + " Null values are generally not allowed in 3.x operators and sources.";
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Object m13950oOoOoOoO(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw m13952oOooooOooo(str);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m13951oOooOoOooO(AtomicReference atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = (Throwable) atomicReference.get();
            if (th2 == f15674oOooOoOooO) {
                return false;
            }
        } while (!AbstractC1783O0oooO0ooo.m4742oOooOoOooO(atomicReference, th2, th2 == null ? th : new CompositeException(th2, th)));
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static NullPointerException m13952oOooooOooo(String str) {
        return new NullPointerException(m13949oOOoooOOoo(str));
    }
}
