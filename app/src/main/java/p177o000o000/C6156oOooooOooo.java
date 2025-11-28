package p177o000o000;

import android.view.View;

/* renamed from: o000ˊo000ນˊ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C6156oOooooOooo extends oOoOoOoO {
    public C6156oOooooOooo(View view, int i) {
        super(view, i);
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16071oOoOoOoO() {
        this.f16175oOoOoOoO.setAlpha(0.0f);
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo16072oOooOoOooO() {
        if (this.f16176oOooOoOooO) {
            return;
        }
        m16080O000oO000o(this.f16175oOoOoOoO.animate().alpha(0.0f).setDuration(this.f16174oOOoooOOoo).withLayer()).start();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16073oOooooOooo() {
        this.f16175oOoOoOoO.animate().alpha(1.0f).setDuration(this.f16174oOOoooOOoo).withLayer().start();
    }
}
