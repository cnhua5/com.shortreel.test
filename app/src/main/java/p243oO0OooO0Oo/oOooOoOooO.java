package p243oO0OooO0Oo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.facebook.drawee.drawable.VisibilityAwareDrawable;
import com.facebook.drawee.drawable.VisibilityCallback;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.O0OOoO0OOo;
import p236oO000oO000.oOooOoOooO;
import p306ooO00ooO00.InterfaceC6604oOooooOooo;

/* renamed from: oO0OoǓoO0Oo̯Ǔ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOooOoOooO implements VisibilityCallback {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InterfaceC6604oOooooOooo f18014oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean f18016oOooOoOooO = false;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f18017oOooooOooo = false;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f18015oOoOoOoO = true;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final p236oO000oO000.oOooOoOooO f18013O000oO000o = p236oO000oO000.oOooOoOooO.m17717oOooOoOooO();

    public oOooOoOooO(InterfaceC6604oOooooOooo interfaceC6604oOooooOooo) {
        if (interfaceC6604oOooooOooo != null) {
            m17927O0oOoO0oOo(interfaceC6604oOooooOooo);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooOoOooO m17915oOOoooOOoo(InterfaceC6604oOooooOooo interfaceC6604oOooooOooo, Context context) {
        oOooOoOooO oooooooooo = new oOooOoOooO(interfaceC6604oOooooOooo);
        oooooooooo.m17924O0o0oO0o0o(context);
        return oooooooooo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m17916O000oO000o() {
        if (this.f18016oOooOoOooO) {
            this.f18013O000oO000o.m17718oOooooOooo(oOooOoOooO.EnumC0698oOooOoOooO.ON_DETACH_CONTROLLER);
            this.f18016oOooOoOooO = false;
            if (m17920O0Oo0O0Oo0()) {
                throw null;
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public p306ooO00ooO00.oOooOoOooO m17917O00ooO00oo() {
        return null;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public InterfaceC6604oOooooOooo m17918O0O0oO0O0o() {
        return (InterfaceC6604oOooooOooo) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f18014oOOoooOOoo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Drawable m17919O0OOoO0OOo() {
        InterfaceC6604oOooooOooo interfaceC6604oOooooOooo = this.f18014oOOoooOOoo;
        if (interfaceC6604oOooooOooo == null) {
            return null;
        }
        return interfaceC6604oOooooOooo.mo17753oOooOoOooO();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean m17920O0Oo0O0Oo0() {
        return false;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m17921O0OooO0Ooo() {
        this.f18013O000oO000o.m17718oOooooOooo(oOooOoOooO.EnumC0698oOooOoOooO.ON_HOLDER_ATTACH);
        this.f18017oOooooOooo = true;
        m17929oOoOoOoO();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m17922O0o00O0o00() {
        this.f18013O000oO000o.m17718oOooooOooo(oOooOoOooO.EnumC0698oOooOoOooO.ON_HOLDER_DETACH);
        this.f18017oOooooOooo = false;
        m17929oOoOoOoO();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean m17923O0o0OO0o0O(MotionEvent motionEvent) {
        if (m17920O0Oo0O0Oo0()) {
            throw null;
        }
        return false;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m17925O0oO0O0oO0() {
        m17926O0oOOO0oOO(null);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m17926O0oOOO0oOO(p306ooO00ooO00.oOooOoOooO oooooooooo) {
        boolean z = this.f18016oOooOoOooO;
        if (z) {
            m17916O000oO000o();
        }
        if (m17920O0Oo0O0Oo0()) {
            this.f18013O000oO000o.m17718oOooooOooo(oOooOoOooO.EnumC0698oOooOoOooO.ON_CLEAR_OLD_CONTROLLER);
            throw null;
        }
        this.f18013O000oO000o.m17718oOooooOooo(oOooOoOooO.EnumC0698oOooOoOooO.ON_CLEAR_CONTROLLER);
        if (z) {
            m17930oOooooOooo();
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void m17927O0oOoO0oOo(InterfaceC6604oOooooOooo interfaceC6604oOooooOooo) {
        this.f18013O000oO000o.m17718oOooooOooo(oOooOoOooO.EnumC0698oOooOoOooO.ON_SET_HIERARCHY);
        boolean zM17920O0Oo0O0Oo0 = m17920O0Oo0O0Oo0();
        m17928O0oo0O0oo0(null);
        InterfaceC6604oOooooOooo interfaceC6604oOooooOooo2 = (InterfaceC6604oOooooOooo) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(interfaceC6604oOooooOooo);
        this.f18014oOOoooOOoo = interfaceC6604oOooooOooo2;
        Drawable drawableMo17753oOooOoOooO = interfaceC6604oOooooOooo2.mo17753oOooOoOooO();
        mo7248oOooOoOooO(drawableMo17753oOooOoOooO == null || drawableMo17753oOooOoOooO.isVisible());
        m17928O0oo0O0oo0(this);
        if (zM17920O0Oo0O0Oo0) {
            throw null;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m17928O0oo0O0oo0(VisibilityCallback visibilityCallback) {
        Object objM17919O0OOoO0OOo = m17919O0OOoO0OOo();
        if (objM17919O0OOoO0OOo instanceof VisibilityAwareDrawable) {
            ((VisibilityAwareDrawable) objM17919O0OOoO0OOo).mo7247O0o0OO0o0O(visibilityCallback);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m17929oOoOoOoO() {
        if (this.f18017oOooooOooo && this.f18015oOoOoOoO) {
            m17930oOooooOooo();
        } else {
            m17916O000oO000o();
        }
    }

    @Override // com.facebook.drawee.drawable.VisibilityCallback
    /* renamed from: oOooOęoOooOၑę */
    public void mo7248oOooOoOooO(boolean z) {
        if (this.f18015oOoOoOoO == z) {
            return;
        }
        this.f18013O000oO000o.m17718oOooooOooo(z ? oOooOoOooO.EnumC0698oOooOoOooO.ON_DRAWABLE_SHOW : oOooOoOooO.EnumC0698oOooOoOooO.ON_DRAWABLE_HIDE);
        this.f18015oOoOoOoO = z;
        m17929oOoOoOoO();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m17930oOooooOooo() {
        if (this.f18016oOooOoOooO) {
            return;
        }
        this.f18013O000oO000o.m17718oOooooOooo(oOooOoOooO.EnumC0698oOooOoOooO.ON_ATTACH_CONTROLLER);
        this.f18016oOooOoOooO = true;
    }

    @Override // com.facebook.drawee.drawable.VisibilityCallback
    public void onDraw() {
        if (this.f18016oOooOoOooO) {
            return;
        }
        p222o0oO0o0oO0.oOooOoOooO.m17242O0ooO0oo(p236oO000oO000.oOooOoOooO.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(null)), toString());
        this.f18017oOooooOooo = true;
        this.f18015oOoOoOoO = true;
        m17929oOoOoOoO();
    }

    public String toString() {
        return O0OOoO0OOo.m17019oOooooOooo(this).m17022oOoOoOoO("controllerAttached", this.f18016oOooOoOooO).m17022oOoOoOoO("holderAttached", this.f18017oOooooOooo).m17022oOoOoOoO("drawableVisible", this.f18015oOoOoOoO).m17024oOooooOooo("events", this.f18013O000oO000o.toString()).toString();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m17924O0o0oO0o0o(Context context) {
    }
}
