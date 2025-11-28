package p024O0o00O0o00;

import android.graphics.PointF;
import java.util.Collections;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p085OOoOOOoO.C1117oOooOoOooO;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0o00ŬO0o00̹Ŭ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0883O0oO0O0oO0 extends AbstractC0887oOooOoOooO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final PointF f338O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final PointF f339O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f340O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f341O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public oOoOoOoO f342O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public oOoOoOoO f343O0oO0O0oO0;

    public C0883O0oO0O0oO0(AbstractC0887oOooOoOooO abstractC0887oOooOoOooO, AbstractC0887oOooOoOooO abstractC0887oOooOoOooO2) {
        super(Collections.EMPTY_LIST);
        this.f338O0Oo0O0Oo0 = new PointF();
        this.f339O0OooO0Ooo = new PointF();
        this.f340O0o00O0o00 = abstractC0887oOooOoOooO;
        this.f341O0o0OO0o0O = abstractC0887oOooOoOooO2;
        mo228O0oO0O0oO0(m261O00ooO00oo());
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void mo228O0oO0O0oO0(float f) {
        this.f340O0o00O0o00.mo228O0oO0O0oO0(f);
        this.f341O0o0OO0o0O.mo228O0oO0O0oO0(f);
        this.f338O0Oo0O0Oo0.set(((Float) this.f340O0o00O0o00.mo227O0OOoO0OOo()).floatValue(), ((Float) this.f341O0o0OO0o0O.mo227O0OOoO0OOo()).floatValue());
        for (int i = 0; i < this.f380oOooOoOooO.size(); i++) {
            ((AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo) this.f380oOooOoOooO.get(i)).mo137O0O0oO0O0o();
        }
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        Float f2;
        C1117oOooOoOooO c1117oOooOoOooOM268oOooooOooo;
        C1117oOooOoOooO c1117oOooOoOooOM268oOooooOooo2;
        Float f3 = null;
        if (this.f342O0o0oO0o0o == null || (c1117oOooOoOooOM268oOooooOooo2 = this.f340O0o00O0o00.m268oOooooOooo()) == null) {
            f2 = null;
        } else {
            Float f4 = c1117oOooOoOooOM268oOooooOooo2.f2351O0OOoO0OOo;
            oOoOoOoO oooooooo = this.f342O0o0oO0o0o;
            float f5 = c1117oOooOoOooOM268oOooooOooo2.f2350O0O0oO0O0o;
            f2 = (Float) oooooooo.m1811oOooooOooo(f5, f4 == null ? f5 : f4.floatValue(), (Float) c1117oOooOoOooOM268oOooooOooo2.f2363oOooooOooo, (Float) c1117oOooOoOooOM268oOooooOooo2.f2361oOoOoOoO, this.f340O0o00O0o00.m266oOOoooOOoo(), this.f340O0o00O0o00.m260O000oO000o(), this.f340O0o00O0o00.m261O00ooO00oo());
        }
        if (this.f343O0oO0O0oO0 != null && (c1117oOooOoOooOM268oOooooOooo = this.f341O0o0OO0o0O.m268oOooooOooo()) != null) {
            Float f6 = c1117oOooOoOooOM268oOooooOooo.f2351O0OOoO0OOo;
            oOoOoOoO oooooooo2 = this.f343O0oO0O0oO0;
            float f7 = c1117oOooOoOooOM268oOooooOooo.f2350O0O0oO0O0o;
            f3 = (Float) oooooooo2.m1811oOooooOooo(f7, f6 == null ? f7 : f6.floatValue(), (Float) c1117oOooOoOooOM268oOooooOooo.f2363oOooooOooo, (Float) c1117oOooOoOooOM268oOooooOooo.f2361oOoOoOoO, this.f341O0o0OO0o0O.m266oOOoooOOoo(), this.f341O0o0OO0o0O.m260O000oO000o(), this.f341O0o0OO0o0O.m261O00ooO00oo());
        }
        if (f2 == null) {
            this.f339O0OooO0Ooo.set(this.f338O0Oo0O0Oo0.x, 0.0f);
        } else {
            this.f339O0OooO0Ooo.set(f2.floatValue(), 0.0f);
        }
        if (f3 == null) {
            PointF pointF = this.f339O0OooO0Ooo;
            pointF.set(pointF.x, this.f338O0Oo0O0Oo0.y);
        } else {
            PointF pointF2 = this.f339O0OooO0Ooo;
            pointF2.set(pointF2.x, f3.floatValue());
        }
        return this.f339O0OooO0Ooo;
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo227O0OOoO0OOo() {
        return mo210O0Oo0O0Oo0(null, 0.0f);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m231OOOoOOOo(oOoOoOoO oooooooo) {
        oOoOoOoO oooooooo2 = this.f342O0o0oO0o0o;
        if (oooooooo2 != null) {
            oooooooo2.m1810oOoOoOoO(null);
        }
        this.f342O0o0oO0o0o = oooooooo;
        if (oooooooo != null) {
            oooooooo.m1810oOoOoOoO(this);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m232OOo0OOo0(oOoOoOoO oooooooo) {
        oOoOoOoO oooooooo2 = this.f343O0oO0O0oO0;
        if (oooooooo2 != null) {
            oooooooo2.m1810oOoOoOoO(null);
        }
        this.f343O0oO0O0oO0 = oooooooo;
        if (oooooooo != null) {
            oooooooo.m1810oOoOoOoO(this);
        }
    }
}
