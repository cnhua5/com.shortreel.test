package p232o0ooo0oo;

import android.os.Looper;

/* renamed from: o0ooɜo0ooșɜ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC6442O0o0oO0o0o {

    /* renamed from: o0ooɜo0ooșɜ.O0o0oůO0o0oͻů$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void sendToTarget();
    }

    Looper getLooper();

    boolean hasMessages(int i);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    boolean mo17391oOooOoOooO(oOooOoOooO oooooooooo);

    oOooOoOooO obtainMessage(int i);

    oOooOoOooO obtainMessage(int i, int i2, int i3);

    oOooOoOooO obtainMessage(int i, int i2, int i3, Object obj);

    oOooOoOooO obtainMessage(int i, Object obj);

    boolean post(Runnable runnable);

    void removeCallbacksAndMessages(Object obj);

    void removeMessages(int i);

    boolean sendEmptyMessage(int i);

    boolean sendEmptyMessageAtTime(int i, long j);
}
