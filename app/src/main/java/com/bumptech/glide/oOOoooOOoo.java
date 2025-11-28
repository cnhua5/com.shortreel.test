package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import java.util.List;
import java.util.Map;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p127OoO0oOoO0o.O0o00O0o00;
import p173o000Oo000O.O00ooO00oo;
import p174o000oo000o.O0Oo0O0Oo0;
import p180o00OOo00OO.O000oO000o;

/* renamed from: com.bumptech.glide.oOOooşoOOooವş */
/* loaded from: classes3.dex */
public class oOOoooOOoo extends ContextWrapper {

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static final O0o00O0o00 f8136O0o00O0o00 = new C2757oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public final List f8137O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final Map f8138O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final O0o00O0o00 f8139O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final O000oO000o f8140O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final int f8141O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public O00ooO00oo f8142O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş */
    public final ComponentCallbacks2C2758oOooooOooo.oOooOoOooO f8143oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final p174o000oo000o.O00ooO00oo f8144oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final InterfaceC1233oOooooOooo f8145oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O000oO000o.InterfaceC6159oOooooOooo f8146oOooooOooo;

    public oOOoooOOoo(Context context, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, O000oO000o.InterfaceC6159oOooooOooo interfaceC6159oOooooOooo, p174o000oo000o.O00ooO00oo o00ooO00oo, ComponentCallbacks2C2758oOooooOooo.oOooOoOooO oooooooooo, Map map, List list, O0o00O0o00 o0o00O0o00, O000oO000o o000oO000o, int i) {
        super(context.getApplicationContext());
        this.f8145oOooOoOooO = interfaceC1233oOooooOooo;
        this.f8144oOoOoOoO = o00ooO00oo;
        this.f8143oOOoooOOoo = oooooooooo;
        this.f8137O000oO000o = list;
        this.f8138O00ooO00oo = map;
        this.f8139O0O0oO0O0o = o0o00O0o00;
        this.f8140O0OOoO0OOo = o000oO000o;
        this.f8141O0Oo0O0Oo0 = i;
        this.f8146oOooooOooo = O000oO000o.m16087oOooOoOooO(interfaceC6159oOooooOooo);
    }

    /* renamed from: O000oŠO000o͗Š */
    public O0o00O0o00 m6882O000oO000o(Class cls) {
        O0o00O0o00 o0o00O0o00 = (O0o00O0o00) this.f8138O00ooO00oo.get(cls);
        if (o0o00O0o00 == null) {
            for (Map.Entry entry : this.f8138O00ooO00oo.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    o0o00O0o00 = (O0o00O0o00) entry.getValue();
                }
            }
        }
        return o0o00O0o00 == null ? f8136O0o00O0o00 : o0o00O0o00;
    }

    /* renamed from: O00ooťO00ooӂť */
    public O0o00O0o00 m6883O00ooO00oo() {
        return this.f8139O0O0oO0O0o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public O000oO000o m6884O0O0oO0O0o() {
        return this.f8140O0OOoO0OOo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public int m6885O0OOoO0OOo() {
        return this.f8141O0Oo0O0Oo0;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public Registry m6886O0Oo0O0Oo0() {
        return (Registry) this.f8146oOooooOooo.get();
    }

    /* renamed from: oOOooşoOOooವş */
    public synchronized O00ooO00oo m6887oOOoooOOoo() {
        try {
            if (this.f8142O0OooO0Ooo == null) {
                this.f8142O0OooO0Ooo = (O00ooO00oo) this.f8143oOOoooOOoo.build().m15947OooOoOooOo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f8142O0OooO0Ooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public List m6888oOoOoOoO() {
        return this.f8137O000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę */
    public O0Oo0O0Oo0 m6889oOooOoOooO(ImageView imageView, Class cls) {
        return this.f8144oOoOoOoO.m15982oOooOoOooO(imageView, cls);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public InterfaceC1233oOooooOooo m6890oOooooOooo() {
        return this.f8145oOooOoOooO;
    }
}
