package p023O0OoO0Oo;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.unity3d.scar.adapter.common.C5813oOooooOooo;
import com.unity3d.scar.adapter.common.O0Oo0O0Oo0;
import com.unity3d.scar.adapter.common.oOOoooOOoo;
import p006O00o0O00o0.InterfaceC0848oOooOoOooO;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;
import p006O00o0O00o0.oOoOoOoO;
import p037O0oOO0oO.oOooOoOooO;

/* renamed from: O0OoͨO0Oo࣐ͨ.O0O0oŦO0O0oࢼŦ */
/* loaded from: classes7.dex */
public class O0O0oO0O0o extends AbstractC0878oOooOoOooO implements InterfaceC0848oOooOoOooO {
    public O0O0oO0O0o(Context context, oOooOoOooO oooooooooo, oOoOoOoO oooooooo, oOOoooOOoo oooooooooo2, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        super(context, oooooooo, oooooooooo, oooooooooo2);
        this.f313O000oO000o = new O0OOoO0OOo(o0Oo0O0Oo0, this);
    }

    @Override // p023O0OoO0Oo.AbstractC0878oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo193oOooooOooo(AdRequest adRequest, InterfaceC0849oOooooOooo interfaceC0849oOooooOooo) {
        RewardedAd.load(this.f318oOooooOooo, this.f316oOoOoOoO.m62oOooooOooo(), adRequest, ((O0OOoO0OOo) this.f313O000oO000o).m201O000oO000o());
    }

    @Override // p006O00o0O00o0.InterfaceC0848oOooOoOooO
    public void show(Activity activity) {
        Object obj = this.f317oOooOoOooO;
        if (obj != null) {
            ((RewardedAd) obj).show(activity, ((O0OOoO0OOo) this.f313O000oO000o).m202O00ooO00oo());
        } else {
            this.f314O00ooO00oo.handleError(C5813oOooooOooo.m13378oOooOoOooO(this.f316oOoOoOoO));
        }
    }
}
