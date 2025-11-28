package p091OOoOOOoO;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: OOoOΏOOoOဤΏ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC1125oOooooOooo implements oOoOoOoO {
    DISPOSED;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m1893O0O0oO0O0o() {
        oOooOoOooO.m2817O0oOoO0oOo(new ProtocolViolationException("Disposable already set!"));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m1894O0OOoO0OOo(AtomicReference atomicReference, oOoOoOoO oooooooo) {
        oOoOoOoO oooooooo2;
        do {
            oooooooo2 = (oOoOoOoO) atomicReference.get();
            if (oooooooo2 == DISPOSED) {
                if (oooooooo == null) {
                    return false;
                }
                oooooooo.dispose();
                return false;
            }
        } while (!AbstractC1783O0oooO0ooo.m4742oOooOoOooO(atomicReference, oooooooo2, oooooooo));
        if (oooooooo2 == null) {
            return true;
        }
        oooooooo2.dispose();
        return true;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m1895O0Oo0O0Oo0(AtomicReference atomicReference, oOoOoOoO oooooooo) {
        Objects.requireNonNull(oooooooo, "d is null");
        if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(atomicReference, null, oooooooo)) {
            return true;
        }
        oooooooo.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        m1893O0O0oO0O0o();
        return false;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m1896O0OooO0Ooo(oOoOoOoO oooooooo, oOoOoOoO oooooooo2) {
        if (oooooooo2 == null) {
            oOooOoOooO.m2817O0oOoO0oOo(new NullPointerException("next is null"));
            return false;
        }
        if (oooooooo == null) {
            return true;
        }
        oooooooo2.dispose();
        m1893O0O0oO0O0o();
        return false;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m1897oOoOoOoO(AtomicReference atomicReference, oOoOoOoO oooooooo) {
        oOoOoOoO oooooooo2;
        do {
            oooooooo2 = (oOoOoOoO) atomicReference.get();
            if (oooooooo2 == DISPOSED) {
                if (oooooooo == null) {
                    return false;
                }
                oooooooo.dispose();
                return false;
            }
        } while (!AbstractC1783O0oooO0ooo.m4742oOooOoOooO(atomicReference, oooooooo2, oooooooo));
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m1898oOooOoOooO(AtomicReference atomicReference) {
        oOoOoOoO oooooooo;
        oOoOoOoO oooooooo2 = (oOoOoOoO) atomicReference.get();
        EnumC1125oOooooOooo enumC1125oOooooOooo = DISPOSED;
        if (oooooooo2 == enumC1125oOooooOooo || (oooooooo = (oOoOoOoO) atomicReference.getAndSet(enumC1125oOooooOooo)) == enumC1125oOooooOooo) {
            return false;
        }
        if (oooooooo == null) {
            return true;
        }
        oooooooo.dispose();
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m1899oOooooOooo(oOoOoOoO oooooooo) {
        return oooooooo == DISPOSED;
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return true;
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
    }
}
