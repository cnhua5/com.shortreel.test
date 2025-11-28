package p081OOo0OOo0;

import android.util.Log;
import com.airbnb.lottie.InterfaceC2448OooooOoooo;
import com.airbnb.lottie.O000oO000o;
import java.util.HashSet;
import java.util.Set;

/* renamed from: OOo0ŻOOo0૭Ż.oOOooşoOOooವş */
/* loaded from: classes3.dex */
public class oOOoooOOoo implements InterfaceC2448OooooOoooo {

    /* renamed from: oOooOęoOooOၑę */
    public static final Set f2221oOooOoOooO = new HashSet();

    /* renamed from: O000oŠO000o͗Š */
    public void m1706O000oO000o(String str, Throwable th) {
        if (O000oO000o.f6989oOooOoOooO) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // com.airbnb.lottie.InterfaceC2448OooooOoooo
    /* renamed from: oOOooşoOOooವş */
    public void mo1707oOOoooOOoo(String str) {
        m1706O000oO000o(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC2448OooooOoooo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1708oOoOoOoO(String str, Throwable th) {
        Set set = f2221oOooOoOooO;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    @Override // com.airbnb.lottie.InterfaceC2448OooooOoooo
    /* renamed from: oOooOęoOooOၑę */
    public void mo1709oOooOoOooO(String str) {
        mo1708oOoOoOoO(str, null);
    }

    @Override // com.airbnb.lottie.InterfaceC2448OooooOoooo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1710oOooooOooo(String str, Throwable th) {
        if (O000oO000o.f6989oOooOoOooO) {
            Log.d("LOTTIE", str, th);
        }
    }
}
