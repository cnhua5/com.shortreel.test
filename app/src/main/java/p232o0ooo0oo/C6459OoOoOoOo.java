package p232o0ooo0oo;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: o0ooɜo0ooșɜ.OoOoƒOoOoतƒ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6459OoOoOoOo implements O000oO000o {
    @Override // p232o0ooo0oo.O000oO000o
    public InterfaceC6442O0o0oO0o0o createHandler(Looper looper, Handler.Callback callback) {
        return new OoOoOOoOoO(new Handler(looper, callback));
    }

    @Override // p232o0ooo0oo.O000oO000o
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p232o0ooo0oo.O000oO000o
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }

    @Override // p232o0ooo0oo.O000oO000o
    public void onThreadBlocked() {
    }
}
