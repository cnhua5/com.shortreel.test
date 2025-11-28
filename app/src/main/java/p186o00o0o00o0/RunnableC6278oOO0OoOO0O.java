package p186o00o0o00o0;

import com.bytedance.applog.profile.UserProfileCallback;

/* renamed from: o00o0Ʃo00o0శƩ.oOO0OǜoOO0Oβǜ */
/* loaded from: classes3.dex */
public class RunnableC6278oOO0OoOO0O implements Runnable {

    /* renamed from: O000oŠO000o͗Š */
    public final /* synthetic */ oo00oo00 f16765O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final /* synthetic */ int f16766oOOoooOOoo;

    public RunnableC6278oOO0OoOO0O(oo00oo00 oo00oo00Var, int i) {
        this.f16765O000oO000o = oo00oo00Var;
        this.f16766oOOoooOOoo = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        UserProfileCallback userProfileCallback = this.f16765O000oO000o.f16831O0O0oO0O0o;
        if (userProfileCallback != null) {
            userProfileCallback.onFail(this.f16766oOOoooOOoo);
        }
    }
}
