package p114Oo0OOo0O;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: Oo0OΒOo0O̝Β.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public enum oOoOoOoO implements p119Oo0oOOo0oO.oOoOoOoO {
    CANCELLED;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m2539O000oO000o(AtomicReference atomicReference, p119Oo0oOOo0oO.oOoOoOoO oooooooo) {
        Objects.requireNonNull(oooooooo, "s is null");
        if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(atomicReference, null, oooooooo)) {
            return true;
        }
        oooooooo.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        m2542oOOoooOOoo();
        return false;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m2540O00ooO00oo(long j) {
        if (j > 0) {
            return true;
        }
        oOooOoOooO.m2817O0oOoO0oOo(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m2541O0O0oO0O0o(p119Oo0oOOo0oO.oOoOoOoO oooooooo, p119Oo0oOOo0oO.oOoOoOoO oooooooo2) {
        if (oooooooo2 == null) {
            oOooOoOooO.m2817O0oOoO0oOo(new NullPointerException("next is null"));
            return false;
        }
        if (oooooooo == null) {
            return true;
        }
        oooooooo2.cancel();
        m2542oOOoooOOoo();
        return false;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m2542oOOoooOOoo() {
        oOooOoOooO.m2817O0oOoO0oOo(new ProtocolViolationException("Subscription already set!"));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m2543oOoOoOoO(AtomicReference atomicReference, AtomicLong atomicLong, p119Oo0oOOo0oO.oOoOoOoO oooooooo) {
        if (!m2539O000oO000o(atomicReference, oooooooo)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        oooooooo.request(andSet);
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m2544oOooOoOooO(AtomicReference atomicReference) {
        p119Oo0oOOo0oO.oOoOoOoO oooooooo;
        p119Oo0oOOo0oO.oOoOoOoO oooooooo2 = (p119Oo0oOOo0oO.oOoOoOoO) atomicReference.get();
        oOoOoOoO oooooooo3 = CANCELLED;
        if (oooooooo2 == oooooooo3 || (oooooooo = (p119Oo0oOOo0oO.oOoOoOoO) atomicReference.getAndSet(oooooooo3)) == oooooooo3) {
            return false;
        }
        if (oooooooo == null) {
            return true;
        }
        oooooooo.cancel();
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m2545oOooooOooo(AtomicReference atomicReference, AtomicLong atomicLong, long j) {
        p119Oo0oOOo0oO.oOoOoOoO oooooooo = (p119Oo0oOOo0oO.oOoOoOoO) atomicReference.get();
        if (oooooooo != null) {
            oooooooo.request(j);
            return;
        }
        if (m2540O00ooO00oo(j)) {
            io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(atomicLong, j);
            p119Oo0oOOo0oO.oOoOoOoO oooooooo2 = (p119Oo0oOOo0oO.oOoOoOoO) atomicReference.get();
            if (oooooooo2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    oooooooo2.request(andSet);
                }
            }
        }
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void cancel() {
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void request(long j) {
    }
}
