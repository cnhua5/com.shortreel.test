package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p127OoO0oOoO0o.AbstractC1236O0OooO0Ooo;
import p161OoooOOoooO.C1433O0oo0O0oo0;
import p161OoooOOoooO.C1434O0oooO0ooo;
import p161OoooOOoooO.InterfaceC1425O0OooO0Ooo;
import p161OoooOOoooO.InterfaceC1426O0o0OO0o0O;
import p161OoooOOoooO.InterfaceC1432O0oOoO0oOo;
import p161OoooOOoooO.InterfaceC1438oOooooOooo;
import p173o000Oo000O.O00ooO00oo;
import p173o000Oo000O.oOoOoOoO;
import p174o000oo000o.O0OOoO0OOo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: com.bumptech.glide.O0OooūO0Oooېū */
/* loaded from: classes3.dex */
public class ComponentCallbacks2C2741O0OooO0Ooo implements ComponentCallbacks2, InterfaceC1426O0o0OO0o0O {

    /* renamed from: O0oOoųO0oOoৈų */
    public static final O00ooO00oo f8015O0oOoO0oOo = (O00ooO00oo) O00ooO00oo.m15871o0Oo0o0Oo0(Bitmap.class).m15947OooOoOooOo();

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static final O00ooO00oo f8016O0oo0O0oo0 = (O00ooO00oo) O00ooO00oo.m15871o0Oo0o0Oo0(GifDrawable.class).m15947OooOoOooOo();

    /* renamed from: O0ooŵO0ooॷŵ */
    public static final O00ooO00oo f8017O0ooO0oo = (O00ooO00oo) ((O00ooO00oo) O00ooO00oo.m15873o0Ooo0Oo(AbstractC1236O0OooO0Ooo.f3543oOoOoOoO).m15954o000oo000o(O0O0oO0O0o.LOW)).m15970oo000oo000(true);

    /* renamed from: O000oŠO000o͗Š */
    public final Context f8018O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final InterfaceC1425O0OooO0Ooo f8019O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C1433O0oo0O0oo0 f8020O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final InterfaceC1432O0oOoO0oOo f8021O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final C1434O0oooO0ooo f8022O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final Runnable f8023O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final InterfaceC1438oOooooOooo f8024O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final CopyOnWriteArrayList f8025O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public O00ooO00oo f8026O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean f8027O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public boolean f8028O0oOOO0oOO;

    /* renamed from: oOOooşoOOooವş */
    public final ComponentCallbacks2C2758oOooooOooo f8029oOOoooOOoo;

    /* renamed from: com.bumptech.glide.O0OooūO0Oooېū$oOooOęoOooOၑę */
    public class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0Ooo = ComponentCallbacks2C2741O0OooO0Ooo.this;
            componentCallbacks2C2741O0OooO0Ooo.f8019O00ooO00oo.mo4031oOooOoOooO(componentCallbacks2C2741O0OooO0Ooo);
        }
    }

    /* renamed from: com.bumptech.glide.O0OooūO0Oooېū$oOoooĚoOoooюĚ */
    public class C2742oOooooOooo implements InterfaceC1438oOooooOooo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public final C1433O0oo0O0oo0 f8031oOooOoOooO;

        public C2742oOooooOooo(C1433O0oo0O0oo0 c1433O0oo0O0oo0) {
            this.f8031oOooOoOooO = c1433O0oo0O0oo0;
        }

        @Override // p161OoooOOoooO.InterfaceC1438oOooooOooo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public void mo4069oOooOoOooO(boolean z) {
            if (z) {
                synchronized (ComponentCallbacks2C2741O0OooO0Ooo.this) {
                    this.f8031oOooOoOooO.m4048O000oO000o();
                }
            }
        }
    }

    public ComponentCallbacks2C2741O0OooO0Ooo(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, InterfaceC1425O0OooO0Ooo interfaceC1425O0OooO0Ooo, InterfaceC1432O0oOoO0oOo interfaceC1432O0oOoO0oOo, Context context) {
        this(componentCallbacks2C2758oOooooOooo, interfaceC1425O0OooO0Ooo, interfaceC1432O0oOoO0oOo, new C1433O0oo0O0oo0(), componentCallbacks2C2758oOooooOooo.m6905O0O0oO0O0o(), context);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public O0Oo0O0Oo0 m6725O0Oo0O0Oo0(Class cls) {
        return new O0Oo0O0Oo0(this.f8029oOOoooOOoo, this, cls, this.f8018O000oO000o);
    }

    /* renamed from: O0OooūO0Oooېū */
    public O0Oo0O0Oo0 m6726O0OooO0Ooo() {
        return m6725O0Oo0O0Oo0(Bitmap.class).mo6724oOooOoOooO(f8015O0oOoO0oOo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public O0Oo0O0Oo0 m6727O0o00O0o00() {
        return m6725O0Oo0O0Oo0(Drawable.class);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m6728O0o0OO0o0O(O0OOoO0OOo o0OOoO0OOo) {
        if (o0OOoO0OOo == null) {
            return;
        }
        m6741Oo0OoOo0Oo(o0OOoO0OOo);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final synchronized void m6729O0o0oO0o0o() {
        try {
            Iterator it = this.f8022O0Oo0O0Oo0.m4056O0OooO0Ooo().iterator();
            while (it.hasNext()) {
                m6728O0o0OO0o0O((O0OOoO0OOo) it.next());
            }
            this.f8022O0Oo0O0Oo0.m4055O0Oo0O0Oo0();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public List m6730O0oO0O0oO0() {
        return this.f8025O0o0OO0o0O;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public synchronized O00ooO00oo m6731O0oOOO0oOO() {
        return this.f8026O0o0oO0o0o;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public O0o00O0o00 m6732O0oOoO0oOo(Class cls) {
        return this.f8029oOOoooOOoo.m6907O0Oo0O0Oo0().m6882O000oO000o(cls);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public O0Oo0O0Oo0 m6733O0oo0O0oo0(String str) {
        return m6727O0o00O0o00().m6719oO000oO000(str);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public synchronized void m6734O0oooO0ooo() {
        m6735O0ooO0oo();
        Iterator it = this.f8021O0OOoO0OOo.mo4029oOooOoOooO().iterator();
        while (it.hasNext()) {
            ((ComponentCallbacks2C2741O0OooO0Ooo) it.next()).m6735O0ooO0oo();
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public synchronized void m6735O0ooO0oo() {
        this.f8020O0O0oO0O0o.m4052oOoOoOoO();
    }

    /* renamed from: OOOoźOOOoօź */
    public synchronized void m6736OOOoOOOo() {
        this.f8020O0O0oO0O0o.m4051oOOoooOOoo();
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public synchronized void m6737OOo0OOo0() {
        this.f8020O0O0oO0O0o.m4049O00ooO00oo();
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public synchronized void m6738OOoOOOoO(O00ooO00oo o00ooO00oo) {
        this.f8026O0o0oO0o0o = (O00ooO00oo) ((O00ooO00oo) o00ooO00oo.clone()).m15969oOooooOooo();
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public synchronized void m6739Oo00oOo00o(O0OOoO0OOo o0OOoO0OOo, oOoOoOoO oooooooo) {
        this.f8022O0Oo0O0Oo0.m4057O0o00O0o00(o0OOoO0OOo);
        this.f8020O0O0oO0O0o.m4050O0O0oO0O0o(oooooooo);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public synchronized boolean m6740Oo0OOOo0OO(O0OOoO0OOo o0OOoO0OOo) {
        oOoOoOoO ooooooooMo15986oOooOoOooO = o0OOoO0OOo.mo15986oOooOoOooO();
        if (ooooooooMo15986oOooOoOooO == null) {
            return true;
        }
        if (!this.f8020O0O0oO0O0o.m4053oOooOoOooO(ooooooooMo15986oOooOoOooO)) {
            return false;
        }
        this.f8022O0Oo0O0Oo0.m4058O0o0OO0o0O(o0OOoO0OOo);
        o0OOoO0OOo.mo15985oOoOoOoO(null);
        return true;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public final void m6741Oo0OoOo0Oo(O0OOoO0OOo o0OOoO0OOo) {
        boolean zM6740Oo0OOOo0OO = m6740Oo0OOOo0OO(o0OOoO0OOo);
        oOoOoOoO ooooooooMo15986oOooOoOooO = o0OOoO0OOo.mo15986oOooOoOooO();
        if (zM6740Oo0OOOo0OO || this.f8029oOOoooOOoo.m6911O0oOoO0oOo(o0OOoO0OOo) || ooooooooMo15986oOooOoOooO == null) {
            return;
        }
        o0OOoO0OOo.mo15985oOoOoOoO(null);
        ooooooooMo15986oOooOoOooO.clear();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public synchronized void onDestroy() {
        this.f8022O0Oo0O0Oo0.onDestroy();
        m6729O0o0oO0o0o();
        this.f8020O0O0oO0O0o.m4054oOooooOooo();
        this.f8019O00ooO00oo.mo4032oOooooOooo(this);
        this.f8019O00ooO00oo.mo4032oOooooOooo(this.f8024O0o00O0o00);
        O0o00O0o00.m16125Oo0OOOo0OO(this.f8023O0OooO0Ooo);
        this.f8029oOOoooOOoo.m6912O0oooO0ooo(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public synchronized void onStart() {
        m6737OOo0OOo0();
        this.f8022O0Oo0O0Oo0.onStart();
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public synchronized void onStop() {
        try {
            this.f8022O0Oo0O0Oo0.onStop();
            if (this.f8028O0oOOO0oOO) {
                m6729O0o0oO0o0o();
            } else {
                m6736OOOoOOOo();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.f8027O0oO0O0oO0) {
            m6734O0oooO0ooo();
        }
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f8020O0O0oO0O0o + ", treeNode=" + this.f8021O0OOoO0OOo + "}";
    }

    public ComponentCallbacks2C2741O0OooO0Ooo(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, InterfaceC1425O0OooO0Ooo interfaceC1425O0OooO0Ooo, InterfaceC1432O0oOoO0oOo interfaceC1432O0oOoO0oOo, C1433O0oo0O0oo0 c1433O0oo0O0oo0, p161OoooOOoooO.oOoOoOoO oooooooo, Context context) {
        this.f8022O0Oo0O0Oo0 = new C1434O0oooO0ooo();
        oOooOoOooO oooooooooo = new oOooOoOooO();
        this.f8023O0OooO0Ooo = oooooooooo;
        this.f8029oOOoooOOoo = componentCallbacks2C2758oOooooOooo;
        this.f8019O00ooO00oo = interfaceC1425O0OooO0Ooo;
        this.f8021O0OOoO0OOo = interfaceC1432O0oOoO0oOo;
        this.f8020O0O0oO0O0o = c1433O0oo0O0oo0;
        this.f8018O000oO000o = context;
        InterfaceC1438oOooooOooo interfaceC1438oOooooOoooMo4027oOooOoOooO = oooooooo.mo4027oOooOoOooO(context.getApplicationContext(), new C2742oOooooOooo(c1433O0oo0O0oo0));
        this.f8024O0o00O0o00 = interfaceC1438oOooooOoooMo4027oOooOoOooO;
        componentCallbacks2C2758oOooooOooo.m6910O0oOOO0oOO(this);
        if (O0o00O0o00.m16120O0ooO0oo()) {
            O0o00O0o00.m16124Oo00oOo00o(oooooooooo);
        } else {
            interfaceC1425O0OooO0Ooo.mo4031oOooOoOooO(this);
        }
        interfaceC1425O0OooO0Ooo.mo4031oOooOoOooO(interfaceC1438oOooooOoooMo4027oOooOoOooO);
        this.f8025O0o0OO0o0O = new CopyOnWriteArrayList(componentCallbacks2C2758oOooooOooo.m6907O0Oo0O0Oo0().m6888oOoOoOoO());
        m6738OOoOOOoO(componentCallbacks2C2758oOooooOooo.m6907O0Oo0O0Oo0().m6887oOOoooOOoo());
    }
}
