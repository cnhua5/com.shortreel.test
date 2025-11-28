package p223o0oO0o0oO0;

import com.google.firebase.encoders.EncodingException;
import p209o0Oooo0Ooo.O0O0oO0O0o;
import p209o0Oooo0Ooo.oOoOoOoO;

/* renamed from: o0oO0ʗo0oO0ȩʗ.O0Oo0ũO0Oo0ಒũ */
/* loaded from: classes5.dex */
public class O0Oo0O0Oo0 implements O0O0oO0O0o {

    /* renamed from: oOOooşoOOooವş */
    public final O00ooO00oo f17488oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public oOoOoOoO f17489oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public boolean f17490oOooOoOooO = false;

    /* renamed from: oOoooĚoOoooюĚ */
    public boolean f17491oOooooOooo = false;

    public O0Oo0O0Oo0(O00ooO00oo o00ooO00oo) {
        this.f17488oOOoooOOoo = o00ooO00oo;
    }

    @Override // p209o0Oooo0Ooo.O0O0oO0O0o
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public O0O0oO0O0o mo16886O0O0oO0O0o(boolean z) {
        m17283oOooOoOooO();
        this.f17488oOOoooOOoo.m17268O0oOOO0oOO(this.f17489oOoOoOoO, z, this.f17491oOooooOooo);
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void m17282oOoOoOoO(oOoOoOoO oooooooo, boolean z) {
        this.f17490oOooOoOooO = false;
        this.f17489oOoOoOoO = oooooooo;
        this.f17491oOooooOooo = z;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m17283oOooOoOooO() {
        if (this.f17490oOooOoOooO) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f17490oOooOoOooO = true;
    }

    @Override // p209o0Oooo0Ooo.O0O0oO0O0o
    /* renamed from: oOoooĚoOoooюĚ */
    public O0O0oO0O0o mo16887oOooooOooo(String str) {
        m17283oOooOoOooO();
        this.f17488oOOoooOOoo.m17262O0Oo0O0Oo0(this.f17489oOoOoOoO, str, this.f17491oOooooOooo);
        return this;
    }
}
