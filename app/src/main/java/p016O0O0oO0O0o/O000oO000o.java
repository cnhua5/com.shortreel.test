package p016O0O0oO0O0o;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.unity3d.scar.adapter.common.C5813oOooooOooo;
import com.unity3d.scar.adapter.common.O0OOoO0OOo;
import com.unity3d.scar.adapter.common.oOOoooOOoo;
import p006O00o0O00o0.InterfaceC0848oOooOoOooO;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;
import p006O00o0O00o0.oOoOoOoO;
import p009O00ooO00oo.oOooOoOooO;

/* renamed from: O0O0o͠O0O0oੰ͠.O000oŠO000o͗Š */
/* loaded from: classes7.dex */
public class O000oO000o extends AbstractC0860oOooOoOooO implements InterfaceC0848oOooOoOooO {
    public O000oO000o(Context context, oOooOoOooO oooooooooo, oOoOoOoO oooooooo, oOOoooOOoo oooooooooo2, O0OOoO0OOo o0OOoO0OOo) {
        super(context, oooooooo, oooooooooo, oooooooooo2);
        this.f117O000oO000o = new O00ooO00oo(o0OOoO0OOo, this);
    }

    @Override // p016O0O0oO0O0o.AbstractC0860oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo114oOooooOooo(AdRequest adRequest, InterfaceC0849oOooooOooo interfaceC0849oOooooOooo) {
        InterstitialAd.load(this.f122oOooooOooo, this.f120oOoOoOoO.m62oOooooOooo(), adRequest, ((O00ooO00oo) this.f117O000oO000o).m118O000oO000o());
    }

    @Override // p006O00o0O00o0.InterfaceC0848oOooOoOooO
    public void show(Activity activity) {
        Object obj = this.f121oOooOoOooO;
        if (obj != null) {
            ((InterstitialAd) obj).show(activity);
        } else {
            this.f118O00ooO00oo.handleError(C5813oOooooOooo.m13378oOooOoOooO(this.f120oOoOoOoO));
        }
    }
}
