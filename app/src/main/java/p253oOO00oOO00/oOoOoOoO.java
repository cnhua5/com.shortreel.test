package p253oOO00oOO00;

import android.R;
import android.view.View;
import android.widget.TextView;
import p257oOO0oOO0.InterfaceC6518oOooOoOooO;

/* renamed from: oOO00ʮoOO00ࢣʮ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO implements InterfaceC6518oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f18079O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f18080O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f18081O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f18082O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f18083O0Oo0O0Oo0 = R.style.Animation.Toast;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f18084O0OooO0Ooo = 2000;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f18085O0o00O0o00 = 3500;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f18086oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f18087oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public View f18088oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public TextView f18089oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float m17998O000oO000o() {
        return this.f18081O0O0oO0O0o;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m17999O00ooO00oo() {
        return this.f18085O0o00O0o00;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m18000O0O0oO0O0o() {
        return this.f18084O0OooO0Ooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float m18001O0OOoO0OOo() {
        return this.f18082O0OOoO0OOo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public View m18002O0Oo0O0Oo0() {
        return this.f18088oOooOoOooO;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int m18003O0OooO0Ooo() {
        return this.f18079O000oO000o;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int m18004O0o00O0o00() {
        return this.f18080O00ooO00oo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m18005oOOoooOOoo() {
        return this.f18087oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m18006oOoOoOoO() {
        return this.f18086oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m18007oOooooOooo() {
        return this.f18083O0Oo0O0Oo0;
    }

    @Override // p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void setDuration(int i) {
        this.f18086oOOoooOOoo = i;
    }

    @Override // p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void setGravity(int i, int i2, int i3) {
        this.f18087oOoOoOoO = i;
        this.f18079O000oO000o = i2;
        this.f18080O00ooO00oo = i3;
    }

    @Override // p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void setMargin(float f, float f2) {
        this.f18081O0O0oO0O0o = f;
        this.f18082O0OOoO0OOo = f2;
    }

    @Override // p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void setText(CharSequence charSequence) {
        TextView textView = this.f18089oOooooOooo;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    @Override // p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void setView(View view) {
        this.f18088oOooOoOooO = view;
        if (view == null) {
            this.f18089oOooooOooo = null;
        } else {
            this.f18089oOooooOooo = m18056oOooOoOooO(view);
        }
    }
}
