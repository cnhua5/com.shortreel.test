package p221o0o0o0o0;

import android.os.Looper;
import p212o0Ooo0Oo.O000oO000o;
import p212o0Ooo0Oo.O0O0oO0O0o;
import p212o0Ooo0Oo.O0o00O0o00;
import p212o0Ooo0Oo.oOoOoOoO;

/* renamed from: o0o0Φo0o0߂Φ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes8.dex */
public class oOOoooOOoo implements O0O0oO0O0o {
    @Override // p212o0Ooo0Oo.O0O0oO0O0o
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo16966oOooOoOooO() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    @Override // p212o0Ooo0Oo.O0O0oO0O0o
    /* renamed from: oOoooĚoOoooюĚ */
    public O0o00O0o00 mo16967oOooooOooo(oOoOoOoO oooooooo) {
        return new O000oO000o(oooooooo, Looper.getMainLooper(), 10);
    }
}
