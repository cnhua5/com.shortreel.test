package p016O0O0oO0O0o;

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
import p009O00ooO00oo.oOooOoOooO;

/* renamed from: O0O0o͠O0O0oੰ͠.O0O0oŦO0O0oࢼŦ */
/* loaded from: classes7.dex */
public class O0O0oO0O0o extends AbstractC0860oOooOoOooO implements InterfaceC0848oOooOoOooO {
    public O0O0oO0O0o(Context context, oOooOoOooO oooooooooo, oOoOoOoO oooooooo, oOOoooOOoo oooooooooo2, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        super(context, oooooooo, oooooooooo, oooooooooo2);
        this.f117O000oO000o = new O0OOoO0OOo(o0Oo0O0Oo0, this);
    }

    @Override // p016O0O0oO0O0o.AbstractC0860oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo114oOooooOooo(AdRequest adRequest, InterfaceC0849oOooooOooo interfaceC0849oOooooOooo) {
        RewardedAd.load(this.f122oOooooOooo, this.f120oOoOoOoO.m62oOooooOooo(), adRequest, ((O0OOoO0OOo) this.f117O000oO000o).m122O000oO000o());
    }

    @Override // p006O00o0O00o0.InterfaceC0848oOooOoOooO
    public void show(Activity activity) {
        Object obj = this.f121oOooOoOooO;
        if (obj != null) {
            ((RewardedAd) obj).show(activity, ((O0OOoO0OOo) this.f117O000oO000o).m123O00ooO00oo());
        } else {
            this.f118O00ooO00oo.handleError(C5813oOooooOooo.m13378oOooOoOooO(this.f120oOoOoOoO));
        }
    }
}
