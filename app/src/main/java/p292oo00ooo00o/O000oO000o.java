package p292oo00ooo00o;

import android.content.Context;
import com.facebook.soloader.AbstractC4672O0o0oO0o0o;
import com.facebook.soloader.O0ooO0oo;
import com.facebook.soloader.Oo0o0Oo0o0;
import java.io.File;

/* renamed from: oo00oǰoo00o݂ǰ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public class O000oO000o implements O00ooO00oo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f18515oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f18516oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6587oOooOoOooO f18517oOooooOooo;

    public O000oO000o(Context context, C6587oOooOoOooO c6587oOooOoOooO) {
        this.f18516oOooOoOooO = context;
        this.f18517oOooooOooo = c6587oOooOoOooO;
        this.f18515oOoOoOoO = c6587oOooOoOooO.m18551oOoOoOoO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m18547oOOoooOOoo(Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        for (int i = 0; i < oo0o0Oo0o0Arr.length; i++) {
            Object[] objArr = oo0o0Oo0o0Arr[i];
            if (objArr instanceof O0ooO0oo) {
                oo0o0Oo0o0Arr[i] = ((O0ooO0oo) objArr).mo7946oOooooOooo(this.f18516oOooOoOooO);
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String m18548oOoOoOoO() {
        return this.f18516oOooOoOooO.getApplicationInfo().sourceDir;
    }

    @Override // p292oo00ooo00o.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean mo18549oOooOoOooO(UnsatisfiedLinkError unsatisfiedLinkError, Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        if (m18550oOooooOooo()) {
            m18547oOOoooOOoo(oo0o0Oo0o0Arr);
            return true;
        }
        if (this.f18515oOoOoOoO == this.f18517oOooooOooo.m18551oOoOoOoO()) {
            return false;
        }
        AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m18550oOooooOooo() {
        String strM18548oOoOoOoO = m18548oOoOoOoO();
        return new File(strM18548oOoOoOoO).exists() && this.f18517oOooooOooo.m18552oOooOoOooO(strM18548oOoOoOoO);
    }
}
