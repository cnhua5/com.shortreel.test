package p023O0OoO0Oo;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.unity3d.scar.adapter.common.O0O0oO0O0o;
import com.unity3d.scar.adapter.common.oOOoooOOoo;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;
import p037O0oOO0oO.oOooOoOooO;

/* renamed from: O0OoͨO0Oo࣐ͨ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes7.dex */
public class oOoOoOoO extends AbstractC0878oOooOoOooO {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public RelativeLayout f309O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f310O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f311O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public AdView f312O0OooO0Ooo;

    public oOoOoOoO(Context context, RelativeLayout relativeLayout, oOooOoOooO oooooooooo, p006O00o0O00o0.oOoOoOoO oooooooo, int i, int i2, oOOoooOOoo oooooooooo2, O0O0oO0O0o o0O0oO0O0o) {
        super(context, oooooooo, oooooooooo, oooooooooo2);
        this.f309O0O0oO0O0o = relativeLayout;
        this.f310O0OOoO0OOo = i;
        this.f311O0Oo0O0Oo0 = i2;
        this.f312O0OooO0Ooo = new AdView(this.f318oOooooOooo);
        this.f313O000oO000o = new oOOoooOOoo(o0O0oO0O0o, this);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m206oOOoooOOoo() {
        AdView adView;
        RelativeLayout relativeLayout = this.f309O0O0oO0O0o;
        if (relativeLayout == null || (adView = this.f312O0OooO0Ooo) == null) {
            return;
        }
        relativeLayout.removeView(adView);
    }

    @Override // p023O0OoO0Oo.AbstractC0878oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo193oOooooOooo(AdRequest adRequest, InterfaceC0849oOooooOooo interfaceC0849oOooooOooo) {
        AdView adView;
        RelativeLayout relativeLayout = this.f309O0O0oO0O0o;
        if (relativeLayout == null || (adView = this.f312O0OooO0Ooo) == null) {
            return;
        }
        relativeLayout.addView(adView);
        this.f312O0OooO0Ooo.setAdSize(new AdSize(this.f310O0OOoO0OOo, this.f311O0Oo0O0Oo0));
        this.f312O0OooO0Ooo.setAdUnitId(this.f316oOoOoOoO.m62oOooooOooo());
        this.f312O0OooO0Ooo.setAdListener(((oOOoooOOoo) this.f313O000oO000o).m205oOOoooOOoo());
        this.f312O0OooO0Ooo.loadAd(adRequest);
    }
}
