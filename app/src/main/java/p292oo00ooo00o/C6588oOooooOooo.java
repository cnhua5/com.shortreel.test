package p292oo00ooo00o;

import android.content.Context;
import com.facebook.soloader.AbstractC4672O0o0oO0o0o;
import com.facebook.soloader.NoBaseApkException;
import com.facebook.soloader.Oo0o0Oo0o0;
import java.io.File;

/* renamed from: oo00oǰoo00o݂ǰ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6588oOooooOooo implements O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f18524oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6587oOooOoOooO f18525oOooooOooo;

    public C6588oOooooOooo(Context context, C6587oOooOoOooO c6587oOooOoOooO) {
        this.f18524oOooOoOooO = context;
        this.f18525oOooooOooo = c6587oOooOoOooO;
    }

    @Override // p292oo00ooo00o.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo18549oOooOoOooO(UnsatisfiedLinkError unsatisfiedLinkError, Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        String str = this.f18524oOooOoOooO.getApplicationInfo().sourceDir;
        if (new File(str).exists()) {
            AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
            return false;
        }
        StringBuilder sb = new StringBuilder("Base apk does not exist: ");
        sb.append(str);
        sb.append(". ");
        this.f18525oOooooOooo.m18553oOooooOooo(sb);
        throw new NoBaseApkException(sb.toString(), unsatisfiedLinkError);
    }
}
