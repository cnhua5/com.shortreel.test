package p221o0o0o0o0;

import android.util.Log;
import java.util.logging.Level;
import p212o0Ooo0Oo.O00ooO00oo;

/* renamed from: o0o0Φo0o0߂Φ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public class oOoOoOoO implements O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f17463oOooOoOooO;

    public oOoOoOoO(String str) {
        this.f17463oOooOoOooO = str;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int m17218oOoOoOoO(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // p212o0Ooo0Oo.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public void mo16963oOooOoOooO(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(m17218oOoOoOoO(level), this.f17463oOooOoOooO, str);
        }
    }

    @Override // p212o0Ooo0Oo.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16964oOooooOooo(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(m17218oOoOoOoO(level), this.f17463oOooOoOooO, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
