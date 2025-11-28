package p186o00o0o00o0;

import com.bytedance.applog.profile.UserProfileCallback;

/* renamed from: o00o0Ʃo00o0శƩ.oOOoǤoOOoʬǤ */
/* loaded from: classes3.dex */
public class RunnableC6286oOOooOOo implements Runnable {

    /* renamed from: oOOooşoOOooವş */
    public final /* synthetic */ oo00oo00 f16790oOOoooOOoo;

    public RunnableC6286oOOooOOo(oo00oo00 oo00oo00Var) {
        this.f16790oOOoooOOoo = oo00oo00Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        UserProfileCallback userProfileCallback = this.f16790oOOoooOOoo.f16831O0O0oO0O0o;
        if (userProfileCallback != null) {
            userProfileCallback.onSuccess();
        }
    }
}
