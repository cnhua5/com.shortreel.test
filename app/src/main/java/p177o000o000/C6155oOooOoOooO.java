package p177o000o000;

import android.animation.FloatEvaluator;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.lxj.xpopup.util.O000oO000o;

/* renamed from: o000ˊo000ນˊ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C6155oOooOoOooO extends oOoOoOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public FloatEvaluator f16180O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f16181O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Bitmap f16182O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f16183O0Oo0O0Oo0;

    public C6155oOooOoOooO(View view, int i) {
        super(view, 0);
        this.f16180O00ooO00oo = new FloatEvaluator();
        this.f16183O0Oo0O0Oo0 = false;
        this.f16181O0O0oO0O0o = i;
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16071oOoOoOoO() {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f16175oOoOoOoO.getResources(), O000oO000o.m12077Oo0o0Oo0o0(this.f16175oOoOoOoO.getContext(), this.f16182O0OOoO0OOo, 10.0f, true));
        if (this.f16183O0Oo0O0Oo0) {
            bitmapDrawable.setColorFilter(this.f16181O0O0oO0O0o, PorterDuff.Mode.SRC_OVER);
        }
        this.f16175oOoOoOoO.setBackground(bitmapDrawable);
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo16072oOooOoOooO() {
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16073oOooooOooo() {
    }
}
