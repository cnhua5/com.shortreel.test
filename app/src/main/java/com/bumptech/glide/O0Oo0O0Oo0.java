package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import com.airbnb.lottie.O0ooO0oo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p127OoO0oOoO0o.AbstractC1236O0OooO0Ooo;
import p173o000Oo000O.AbstractC6141oOooOoOooO;
import p173o000Oo000O.C6142oOooooOooo;
import p173o000Oo000O.O000oO000o;
import p173o000Oo000O.O00ooO00oo;
import p173o000Oo000O.oOOoooOOoo;
import p173o000Oo000O.oOoOoOoO;
import p174o000oo000o.O0OOoO0OOo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: com.bumptech.glide.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 extends AbstractC6141oOooOoOooO implements Cloneable {

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public static final O00ooO00oo f7998o000o000 = (O00ooO00oo) ((O00ooO00oo) ((O00ooO00oo) new O00ooO00oo().m15915O000oO000o(AbstractC1236O0OooO0Ooo.f3543oOoOoOoO)).m15954o000oo000o(O0O0oO0O0o.LOW)).m15970oo000oo000(true);

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final Context f7999OoO0OOoO0O;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final ComponentCallbacks2C2741O0OooO0Ooo f8000OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final ComponentCallbacks2C2758oOooooOooo f8001OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final oOOoooOOoo f8002OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final Class f8003OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public O0o00O0o00 f8004Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public Object f8005Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public List f8006Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f8007OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f8008Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public boolean f8009OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public boolean f8010OooooOoooo = true;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public Float f8011OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public boolean f8012o0000o0000;

    /* renamed from: com.bumptech.glide.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f8013oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f8014oOooooOooo;

        static {
            int[] iArr = new int[O0O0oO0O0o.values().length];
            f8014oOooooOooo = iArr;
            try {
                iArr[O0O0oO0O0o.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8014oOooooOooo[O0O0oO0O0o.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8014oOooooOooo[O0O0oO0O0o.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8014oOooooOooo[O0O0oO0O0o.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f8013oOooOoOooO = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8013oOooOoOooO[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8013oOooOoOooO[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8013oOooOoOooO[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8013oOooOoOooO[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8013oOooOoOooO[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8013oOooOoOooO[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8013oOooOoOooO[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public O0Oo0O0Oo0(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0Ooo, Class cls, Context context) {
        this.f8001OoOoOOoOoO = componentCallbacks2C2758oOooooOooo;
        this.f8000OoOO0OoOO0 = componentCallbacks2C2741O0OooO0Ooo;
        this.f8003OoOoOoOo = cls;
        this.f7999OoO0OOoO0O = context;
        this.f8004Ooo00Ooo00 = componentCallbacks2C2741O0OooO0Ooo.m6732O0oOoO0oOo(cls);
        this.f8002OoOooOoOoo = componentCallbacks2C2758oOooooOooo.m6907O0Oo0O0Oo0();
        m6713o0oO0o0oO0(componentCallbacks2C2741O0OooO0Ooo.m6730O0oO0O0oO0());
        mo6724oOooOoOooO(componentCallbacks2C2741O0OooO0Ooo.m6731O0oOOO0oOO());
    }

    @Override // p173o000Oo000O.AbstractC6141oOooOoOooO
    public boolean equals(Object obj) {
        if (obj instanceof O0Oo0O0Oo0) {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) obj;
            if (super.equals(o0Oo0O0Oo0) && Objects.equals(this.f8003OoOoOoOo, o0Oo0O0Oo0.f8003OoOoOoOo) && this.f8004Ooo00Ooo00.equals(o0Oo0O0Oo0.f8004Ooo00Ooo00) && Objects.equals(this.f8005Ooo0OOoo0O, o0Oo0O0Oo0.f8005Ooo0OOoo0O) && Objects.equals(this.f8006Ooo0oOoo0o, o0Oo0O0Oo0.f8006Ooo0oOoo0o) && Objects.equals(this.f8007OooOoOooOo, o0Oo0O0Oo0.f8007OooOoOooOo) && Objects.equals(this.f8008Oooo0Oooo0, o0Oo0O0Oo0.f8008Oooo0Oooo0) && Objects.equals(this.f8011OoooOooo, o0Oo0O0Oo0.f8011OoooOooo) && this.f8010OooooOoooo == o0Oo0O0Oo0.f8010OooooOoooo && this.f8009OoooOOoooO == o0Oo0O0Oo0.f8009OoooOOoooO) {
                return true;
            }
        }
        return false;
    }

    @Override // p173o000Oo000O.AbstractC6141oOooOoOooO
    public int hashCode() {
        return O0o00O0o00.m16118O0oo0O0oo0(this.f8009OoooOOoooO, O0o00O0o00.m16118O0oo0O0oo0(this.f8010OooooOoooo, O0o00O0o00.m16117O0oOoO0oOo(this.f8011OoooOooo, O0o00O0o00.m16117O0oOoO0oOo(this.f8008Oooo0Oooo0, O0o00O0o00.m16117O0oOoO0oOo(this.f8007OooOoOooOo, O0o00O0o00.m16117O0oOoO0oOo(this.f8006Ooo0oOoo0o, O0o00O0o00.m16117O0oOoO0oOo(this.f8005Ooo0OOoo0O, O0o00O0o00.m16117O0oOoO0oOo(this.f8004Ooo00Ooo00, O0o00O0o00.m16117O0oOoO0oOo(this.f8003OoOoOoOo, super.hashCode())))))))));
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public O0Oo0O0Oo0 m6706o0Oo0o0Oo0(O000oO000o o000oO000o) {
        if (m15937Oo0oOOo0oO()) {
            return clone().m6706o0Oo0o0Oo0(o000oO000o);
        }
        if (o000oO000o != null) {
            if (this.f8006Ooo0oOoo0o == null) {
                this.f8006Ooo0oOoo0o = new ArrayList();
            }
            this.f8006Ooo0oOoo0o.add(o000oO000o);
        }
        return (O0Oo0O0Oo0) m15957o00OOo00OO();
    }

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public final oOoOoOoO m6707o0OoOo0OoO(O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, AbstractC6141oOooOoOooO abstractC6141oOooOoOooO, Executor executor) {
        return m6708o0Oooo0Ooo(new Object(), o0OOoO0OOo, o000oO000o, null, this.f8004Ooo00Ooo00, abstractC6141oOooOoOooO.m15928O0oooO0ooo(), abstractC6141oOooOoOooO.m15926O0oOoO0oOo(), abstractC6141oOooOoOooO.m15925O0oOOO0oOO(), abstractC6141oOooOoOooO, executor);
    }

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public final oOoOoOoO m6708o0Oooo0Ooo(Object obj, O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, oOOoooOOoo oooooooooo, O0o00O0o00 o0o00O0o00, O0O0oO0O0o o0O0oO0O0o, int i, int i2, AbstractC6141oOooOoOooO abstractC6141oOooOoOooO, Executor executor) {
        C6142oOooooOooo c6142oOooooOooo;
        oOOoooOOoo oooooooooo2;
        Object obj2;
        O0OOoO0OOo o0OOoO0OOo2;
        O000oO000o o000oO000o2;
        O0o00O0o00 o0o00O0o002;
        O0O0oO0O0o o0O0oO0O0o2;
        int i3;
        int i4;
        AbstractC6141oOooOoOooO abstractC6141oOooOoOooO2;
        Executor executor2;
        O0Oo0O0Oo0 o0Oo0O0Oo0;
        if (this.f8008Oooo0Oooo0 != null) {
            c6142oOooooOooo = new C6142oOooooOooo(obj, oooooooooo);
            oooooooooo2 = c6142oOooooOooo;
            o0Oo0O0Oo0 = this;
            obj2 = obj;
            o0OOoO0OOo2 = o0OOoO0OOo;
            o000oO000o2 = o000oO000o;
            o0o00O0o002 = o0o00O0o00;
            o0O0oO0O0o2 = o0O0oO0O0o;
            i3 = i;
            i4 = i2;
            abstractC6141oOooOoOooO2 = abstractC6141oOooOoOooO;
            executor2 = executor;
        } else {
            c6142oOooooOooo = null;
            oooooooooo2 = oooooooooo;
            obj2 = obj;
            o0OOoO0OOo2 = o0OOoO0OOo;
            o000oO000o2 = o000oO000o;
            o0o00O0o002 = o0o00O0o00;
            o0O0oO0O0o2 = o0O0oO0O0o;
            i3 = i;
            i4 = i2;
            abstractC6141oOooOoOooO2 = abstractC6141oOooOoOooO;
            executor2 = executor;
            o0Oo0O0Oo0 = this;
        }
        oOoOoOoO ooooooooM6710o0o00o0o00 = o0Oo0O0Oo0.m6710o0o00o0o00(obj2, o0OOoO0OOo2, o000oO000o2, oooooooooo2, o0o00O0o002, o0O0oO0O0o2, i3, i4, abstractC6141oOooOoOooO2, executor2);
        if (c6142oOooooOooo == null) {
            return ooooooooM6710o0o00o0o00;
        }
        int iM15926O0oOoO0oOo = this.f8008Oooo0Oooo0.m15926O0oOoO0oOo();
        int iM15925O0oOOO0oOO = this.f8008Oooo0Oooo0.m15925O0oOOO0oOO();
        if (O0o00O0o00.m16122OOo0OOo0(i, i2) && !this.f8008Oooo0Oooo0.m15946Ooo0oOoo0o()) {
            iM15926O0oOoO0oOo = abstractC6141oOooOoOooO.m15926O0oOoO0oOo();
            iM15925O0oOOO0oOO = abstractC6141oOooOoOooO.m15925O0oOOO0oOO();
        }
        O0Oo0O0Oo0 o0Oo0O0Oo02 = this.f8008Oooo0Oooo0;
        C6142oOooooOooo c6142oOooooOooo2 = c6142oOooooOooo;
        c6142oOooooOooo2.m15975O0oOOO0oOO(ooooooooM6710o0o00o0o00, o0Oo0O0Oo02.m6708o0Oooo0Ooo(obj, o0OOoO0OOo, o000oO000o, c6142oOooooOooo2, o0Oo0O0Oo02.f8004Ooo00Ooo00, o0Oo0O0Oo02.m15928O0oooO0ooo(), iM15926O0oOoO0oOo, iM15925O0oOOO0oOO, this.f8008Oooo0Oooo0, executor));
        return c6142oOooooOooo2;
    }

    @Override // p173o000Oo000O.AbstractC6141oOooOoOooO
    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O0Oo0O0Oo0 mo6724oOooOoOooO(AbstractC6141oOooOoOooO abstractC6141oOooOoOooO) {
        AbstractC6160O0OooO0Ooo.m16100O000oO000o(abstractC6141oOooOoOooO);
        return (O0Oo0O0Oo0) super.mo6724oOooOoOooO(abstractC6141oOooOoOooO);
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    public final oOoOoOoO m6710o0o00o0o00(Object obj, O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, oOOoooOOoo oooooooooo, O0o00O0o00 o0o00O0o00, O0O0oO0O0o o0O0oO0O0o, int i, int i2, AbstractC6141oOooOoOooO abstractC6141oOooOoOooO, Executor executor) {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f8007OooOoOooOo;
        if (o0Oo0O0Oo0 == null) {
            if (this.f8011OoooOooo == null) {
                return m6722oO0OOoO0OO(obj, o0OOoO0OOo, o000oO000o, abstractC6141oOooOoOooO, oooooooooo, o0o00O0o00, o0O0oO0O0o, i, i2, executor);
            }
            p173o000Oo000O.O0Oo0O0Oo0 o0Oo0O0Oo02 = new p173o000Oo000O.O0Oo0O0Oo0(obj, oooooooooo);
            o0Oo0O0Oo02.m15908O0oO0O0oO0(m6722oO0OOoO0OO(obj, o0OOoO0OOo, o000oO000o, abstractC6141oOooOoOooO, o0Oo0O0Oo02, o0o00O0o00, o0O0oO0O0o, i, i2, executor), m6722oO0OOoO0OO(obj, o0OOoO0OOo, o000oO000o, abstractC6141oOooOoOooO.clone().m15961o00ooo00oo(this.f8011OoooOooo.floatValue()), o0Oo0O0Oo02, o0o00O0o00, m6711o0o0Oo0o0O(o0O0oO0O0o), i, i2, executor));
            return o0Oo0O0Oo02;
        }
        if (this.f8012o0000o0000) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        O0o00O0o00 o0o00O0o002 = o0Oo0O0Oo0.f8010OooooOoooo ? o0o00O0o00 : o0Oo0O0Oo0.f8004Ooo00Ooo00;
        O0O0oO0O0o o0O0oO0O0oM15928O0oooO0ooo = o0Oo0O0Oo0.m15938OoO0OOoO0O() ? this.f8007OooOoOooOo.m15928O0oooO0ooo() : m6711o0o0Oo0o0O(o0O0oO0O0o);
        int iM15926O0oOoO0oOo = this.f8007OooOoOooOo.m15926O0oOoO0oOo();
        int iM15925O0oOOO0oOO = this.f8007OooOoOooOo.m15925O0oOOO0oOO();
        if (O0o00O0o00.m16122OOo0OOo0(i, i2) && !this.f8007OooOoOooOo.m15946Ooo0oOoo0o()) {
            iM15926O0oOoO0oOo = abstractC6141oOooOoOooO.m15926O0oOoO0oOo();
            iM15925O0oOOO0oOO = abstractC6141oOooOoOooO.m15925O0oOOO0oOO();
        }
        p173o000Oo000O.O0Oo0O0Oo0 o0Oo0O0Oo03 = new p173o000Oo000O.O0Oo0O0Oo0(obj, oooooooooo);
        oOoOoOoO ooooooooM6722oO0OOoO0OO = m6722oO0OOoO0OO(obj, o0OOoO0OOo, o000oO000o, abstractC6141oOooOoOooO, o0Oo0O0Oo03, o0o00O0o00, o0O0oO0O0o, i, i2, executor);
        this.f8012o0000o0000 = true;
        O0Oo0O0Oo0 o0Oo0O0Oo04 = this.f8007OooOoOooOo;
        oOoOoOoO ooooooooM6708o0Oooo0Ooo = o0Oo0O0Oo04.m6708o0Oooo0Ooo(obj, o0OOoO0OOo, o000oO000o, o0Oo0O0Oo03, o0o00O0o002, o0O0oO0O0oM15928O0oooO0ooo, iM15926O0oOoO0oOo, iM15925O0oOOO0oOO, o0Oo0O0Oo04, executor);
        this.f8012o0000o0000 = false;
        o0Oo0O0Oo03.m15908O0oO0O0oO0(ooooooooM6722oO0OOoO0OO, ooooooooM6708o0Oooo0Ooo);
        return o0Oo0O0Oo03;
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public final O0O0oO0O0o m6711o0o0Oo0o0O(O0O0oO0O0o o0O0oO0O0o) {
        int i = oOooOoOooO.f8014oOooooOooo[o0O0oO0O0o.ordinal()];
        if (i == 1) {
            return O0O0oO0O0o.NORMAL;
        }
        if (i == 2) {
            return O0O0oO0O0o.HIGH;
        }
        if (i == 3 || i == 4) {
            return O0O0oO0O0o.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m15928O0oooO0ooo());
    }

    @Override // p173o000Oo000O.AbstractC6141oOooOoOooO
    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O0Oo0O0Oo0 clone() {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) super.clone();
        o0Oo0O0Oo0.f8004Ooo00Ooo00 = o0Oo0O0Oo0.f8004Ooo00Ooo00.clone();
        if (o0Oo0O0Oo0.f8006Ooo0oOoo0o != null) {
            o0Oo0O0Oo0.f8006Ooo0oOoo0o = new ArrayList(o0Oo0O0Oo0.f8006Ooo0oOoo0o);
        }
        O0Oo0O0Oo0 o0Oo0O0Oo02 = o0Oo0O0Oo0.f8007OooOoOooOo;
        if (o0Oo0O0Oo02 != null) {
            o0Oo0O0Oo0.f8007OooOoOooOo = o0Oo0O0Oo02.clone();
        }
        O0Oo0O0Oo0 o0Oo0O0Oo03 = o0Oo0O0Oo0.f8008Oooo0Oooo0;
        if (o0Oo0O0Oo03 != null) {
            o0Oo0O0Oo0.f8008Oooo0Oooo0 = o0Oo0O0Oo03.clone();
        }
        return o0Oo0O0Oo0;
    }

    /* renamed from: o0oO0ǁo0oO0Ҋǁ, reason: contains not printable characters */
    public final void m6713o0oO0o0oO0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O0ooO0oo.m6003oOooOoOooO(it.next());
            m6706o0Oo0o0Oo0(null);
        }
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ, reason: contains not printable characters */
    public O0OOoO0OOo m6714o0oOOo0oOO(O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, Executor executor) {
        return m6716o0oo0o0oo0(o0OOoO0OOo, o000oO000o, this, executor);
    }

    /* renamed from: o0oOǂo0oOЪǂ, reason: contains not printable characters */
    public O0OOoO0OOo m6715o0oOo0oO(O0OOoO0OOo o0OOoO0OOo) {
        return m6714o0oOOo0oOO(o0OOoO0OOo, null, p180o00OOo00OO.oOOoooOOoo.m16132oOooooOooo());
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ, reason: contains not printable characters */
    public final O0OOoO0OOo m6716o0oo0o0oo0(O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, AbstractC6141oOooOoOooO abstractC6141oOooOoOooO, Executor executor) {
        AbstractC6160O0OooO0Ooo.m16100O000oO000o(o0OOoO0OOo);
        if (!this.f8009OoooOOoooO) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        oOoOoOoO ooooooooM6707o0OoOo0OoO = m6707o0OoOo0OoO(o0OOoO0OOo, o000oO000o, abstractC6141oOooOoOooO, executor);
        oOoOoOoO ooooooooMo15986oOooOoOooO = o0OOoO0OOo.mo15986oOooOoOooO();
        if (ooooooooM6707o0OoOo0OoO.mo15881O0OOoO0OOo(ooooooooMo15986oOooOoOooO) && !m6717o0ooOo0ooO(abstractC6141oOooOoOooO, ooooooooMo15986oOooOoOooO)) {
            if (!((oOoOoOoO) AbstractC6160O0OooO0Ooo.m16100O000oO000o(ooooooooMo15986oOooOoOooO)).isRunning()) {
                ooooooooMo15986oOooOoOooO.mo15882O0Oo0O0Oo0();
            }
            return o0OOoO0OOo;
        }
        this.f8000OoOO0OoOO0.m6728O0o0OO0o0O(o0OOoO0OOo);
        o0OOoO0OOo.mo15985oOoOoOoO(ooooooooM6707o0OoOo0OoO);
        this.f8000OoOO0OoOO0.m6739Oo00oOo00o(o0OOoO0OOo, ooooooooM6707o0OoOo0OoO);
        return o0OOoO0OOo;
    }

    /* renamed from: o0ooOǇo0ooO݁Ǉ, reason: contains not printable characters */
    public final boolean m6717o0ooOo0ooO(AbstractC6141oOooOoOooO abstractC6141oOooOoOooO, oOoOoOoO oooooooo) {
        return !abstractC6141oOooOoOooO.m15939OoO0oOoO0o() && oooooooo.mo15880O00ooO00oo();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* renamed from: o0ooǆo0ooӗǆ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p174o000oo000o.O0Oo0O0Oo0 m6718o0ooo0oo(android.widget.ImageView r4) {
        /*
            r3 = this;
            p180o00OOo00OO.O0o00O0o00.m16129oOooOoOooO()
            p180o00OOo00OO.AbstractC6160O0OooO0Ooo.m16100O000oO000o(r4)
            boolean r0 = r3.m15945Ooo0OOoo0O()
            if (r0 != 0) goto L4c
            boolean r0 = r3.m15942OoOooOoOoo()
            if (r0 == 0) goto L4c
            android.widget.ImageView$ScaleType r0 = r4.getScaleType()
            if (r0 == 0) goto L4c
            int[] r0 = com.bumptech.glide.O0Oo0O0Oo0.oOooOoOooO.f8013oOooOoOooO
            android.widget.ImageView$ScaleType r1 = r4.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L43;
                case 2: goto L3a;
                case 3: goto L31;
                case 4: goto L31;
                case 5: goto L31;
                case 6: goto L28;
                default: goto L27;
            }
        L27:
            goto L4c
        L28:
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r3.clone()
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r0.m15951OoooOooo()
            goto L4d
        L31:
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r3.clone()
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r0.m15950OooooOoooo()
            goto L4d
        L3a:
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r3.clone()
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r0.m15951OoooOooo()
            goto L4d
        L43:
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r3.clone()
            o000OƢo000OཱƢ.oOooOęoOooOၑę r0 = r0.m15948Oooo0Oooo0()
            goto L4d
        L4c:
            r0 = r3
        L4d:
            com.bumptech.glide.oOOooşoOOooವş r1 = r3.f8002OoOooOoOoo
            java.lang.Class r2 = r3.f8003OoOoOoOo
            o000oƣo000o০ƣ.O0Oo0ũO0Oo0ಒũ r4 = r1.m6889oOooOoOooO(r4, r2)
            r1 = 0
            java.util.concurrent.Executor r2 = p180o00OOo00OO.oOOoooOOoo.m16132oOooooOooo()
            o000oƣo000o০ƣ.O0OOoŨO0OOoચŨ r4 = r3.m6716o0oo0o0oo0(r4, r1, r0, r2)
            o000oƣo000o০ƣ.O0Oo0ũO0Oo0ಒũ r4 = (p174o000oo000o.O0Oo0O0Oo0) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.O0Oo0O0Oo0.m6718o0ooo0oo(android.widget.ImageView):o000oƣo000o০ƣ.O0Oo0ũO0Oo0ಒũ");
    }

    /* renamed from: oO000ǋoO000ٷǋ, reason: contains not printable characters */
    public O0Oo0O0Oo0 m6719oO000oO000(String str) {
        return m6720oO00OoO00O(str);
    }

    /* renamed from: oO00OǍoO00O߾Ǎ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 m6720oO00OoO00O(Object obj) {
        if (m15937Oo0oOOo0oO()) {
            return clone().m6720oO00OoO00O(obj);
        }
        this.f8005Ooo0OOoo0O = obj;
        this.f8009OoooOOoooO = true;
        return (O0Oo0O0Oo0) m15957o00OOo00OO();
    }

    /* renamed from: oO0O0ǊoO0O0ѰǊ, reason: contains not printable characters */
    public O0Oo0O0Oo0 m6721oO0O0oO0O0(Object obj) {
        return m6720oO00OoO00O(obj);
    }

    /* renamed from: oO0OOǎoO0OOĚǎ, reason: contains not printable characters */
    public final oOoOoOoO m6722oO0OOoO0OO(Object obj, O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, AbstractC6141oOooOoOooO abstractC6141oOooOoOooO, oOOoooOOoo oooooooooo, O0o00O0o00 o0o00O0o00, O0O0oO0O0o o0O0oO0O0o, int i, int i2, Executor executor) {
        Context context = this.f7999OoO0OOoO0O;
        oOOoooOOoo oooooooooo2 = this.f8002OoOooOoOoo;
        return p173o000Oo000O.O0OOoO0OOo.m15878Oo0OoOo0Oo(context, oooooooooo2, obj, this.f8005Ooo0OOoo0O, this.f8003OoOoOoOo, abstractC6141oOooOoOooO, i, i2, o0O0oO0O0o, o0OOoO0OOo, o000oO000o, this.f8006Ooo0oOoo0o, oooooooooo, oooooooooo2.m6883O00ooO00oo(), o0o00O0o00.m6743oOooooOooo(), executor);
    }
}
