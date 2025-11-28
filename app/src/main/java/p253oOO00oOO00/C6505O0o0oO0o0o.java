package p253oOO00oOO00;

import android.util.Log;
import java.lang.reflect.Modifier;
import p257oOO0oOO0.InterfaceC6519oOooooOooo;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0o0oůO0o0oͻů */
/* loaded from: classes4.dex */
public class C6505O0o0oO0o0o implements InterfaceC6519oOooooOooo {
    /* renamed from: O000oŠO000o͗Š */
    public void m17965O000oO000o(CharSequence charSequence) {
        if (m17967oOoOoOoO()) {
            for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                int lineNumber = stackTraceElement.getLineNumber();
                if (lineNumber > 0) {
                    try {
                        if (!m17969oOooooOooo(Class.forName(stackTraceElement.getClassName()))) {
                            m17966oOOoooOOoo("(" + stackTraceElement.getFileName() + ":" + lineNumber + ") " + charSequence.toString());
                            return;
                        }
                        continue;
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public void m17966oOOoooOOoo(String str) {
        Log.i("Toaster", str);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean m17967oOoOoOoO() {
        return AbstractC6509O0oOoO0oOo.m17985O000oO000o();
    }

    @Override // p257oOO0oOO0.InterfaceC6519oOooooOooo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo17968oOooOoOooO(C6506O0oO0O0oO0 c6506O0oO0O0oO0) {
        m17965O000oO000o(c6506O0oO0O0oO0.f18058oOooOoOooO);
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public boolean m17969oOooooOooo(Class cls) {
        return InterfaceC6519oOooooOooo.class.isAssignableFrom(cls) || AbstractC6509O0oOoO0oOo.class.equals(cls) || cls.isInterface() || Modifier.isAbstract(cls.getModifiers());
    }
}
