package p174o000oo000o;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p179o00O0o00O0.InterfaceC6158oOooooOooo;

/* renamed from: o000oƣo000o০ƣ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O000oO000o extends O0Oo0O0Oo0 implements InterfaceC6158oOooooOooo.oOooOoOooO {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Animatable f16108O0o00O0o00;

    public O000oO000o(ImageView imageView) {
        super(imageView);
    }

    @Override // p174o000oo000o.O0Oo0O0Oo0, p174o000oo000o.AbstractC6143oOooOoOooO, p174o000oo000o.O0OOoO0OOo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo15976O000oO000o(Drawable drawable) {
        super.mo15976O000oO000o(drawable);
        m15981O0oOoO0oOo(null);
        m15979O0oO0O0oO0(drawable);
    }

    @Override // p174o000oo000o.AbstractC6143oOooOoOooO, p174o000oo000o.O0OOoO0OOo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void mo15977O00ooO00oo(Drawable drawable) {
        super.mo15977O00ooO00oo(drawable);
        m15981O0oOoO0oOo(null);
        m15979O0oO0O0oO0(drawable);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m15978O0o0oO0o0o(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.f16108O0o00O0o00 = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f16108O0o00O0o00 = animatable;
        animatable.start();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m15979O0oO0O0oO0(Drawable drawable) {
        ((ImageView) this.f16115oOOoooOOoo).setImageDrawable(drawable);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public abstract void mo15980O0oOOO0oOO(Object obj);

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m15981O0oOoO0oOo(Object obj) {
        mo15980O0oOOO0oOO(obj);
        m15978O0o0oO0o0o(obj);
    }

    @Override // p174o000oo000o.O0OOoO0OOo
    /* renamed from: oOOooşoOOooವş */
    public void mo6880oOOoooOOoo(Object obj, InterfaceC6158oOooooOooo interfaceC6158oOooooOooo) {
        if (interfaceC6158oOooooOooo == null || !interfaceC6158oOooooOooo.mo16086oOooOoOooO(obj, this)) {
            m15981O0oOoO0oOo(obj);
        } else {
            m15978O0o0oO0o0o(obj);
        }
    }

    @Override // p174o000oo000o.O0Oo0O0Oo0, p174o000oo000o.AbstractC6143oOooOoOooO, p174o000oo000o.O0OOoO0OOo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo6881oOooooOooo(Drawable drawable) {
        super.mo6881oOooooOooo(drawable);
        Animatable animatable = this.f16108O0o00O0o00;
        if (animatable != null) {
            animatable.stop();
        }
        m15981O0oOoO0oOo(null);
        m15979O0oO0O0oO0(drawable);
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public void onStart() {
        Animatable animatable = this.f16108O0o00O0o00;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public void onStop() {
        Animatable animatable = this.f16108O0o00O0o00;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
