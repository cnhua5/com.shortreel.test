package p110Oo0OOo0O;

import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.audio.C4810oOooOoOooO;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import p120Oo0oOo0o.Ooo00Ooo00;
import p211o0Ooo0Oo.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0OɗOo0Oકɗ.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1178Oo0oOOo0oO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOooOoOooO f3075oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOOoooOOoo f3076oOooooOooo;

    /* renamed from: Oo0OɗOo0Oકɗ.Oo0oOƆOo0oOࡂƆ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onTrackSelectionsInvalidated();
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract void mo2434O000oO000o(Object obj);

    /* renamed from: O00ooťO00ooӂť */
    public void mo2318O00ooO00oo() {
        this.f3075oOooOoOooO = null;
        this.f3076oOooooOooo = null;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public abstract C1179OoO0OoO0 mo2435O0O0oO0O0o(InterfaceC4922ooOo0ooOo0[] interfaceC4922ooOo0ooOo0Arr, Ooo00Ooo00 ooo00Ooo00, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, AbstractC4930oooooooooo abstractC4930oooooooooo);

    /* renamed from: O0OOoŨO0OOoચŨ */
    public abstract void mo2319O0OOoO0OOo(C4810oOooOoOooO c4810oOooOoOooO);

    /* renamed from: oOOooşoOOooವş */
    public abstract boolean mo2329oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m2505oOoOoOoO() {
        oOooOoOooO oooooooooo = this.f3075oOooOoOooO;
        if (oooooooooo != null) {
            oooooooooo.onTrackSelectionsInvalidated();
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo m2506oOooOoOooO() {
        return (oOOoooOOoo) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f3076oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m2507oOooooOooo(oOooOoOooO oooooooooo, oOOoooOOoo oooooooooo2) {
        this.f3075oOooOoOooO = oooooooooo;
        this.f3076oOooooOooo = oooooooooo2;
    }
}
