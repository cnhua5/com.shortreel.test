package com.bumptech.glide;

import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.O000oO000o;
import com.bumptech.glide.load.data.O00ooO00oo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0o00O0o00;
import p127OoO0oOoO0o.C1249O0oooO0ooo;
import p127OoO0oOoO0o.O0Oo0O0Oo0;
import p127OoO0oOoO0o.OOo0OOo0;
import p137OoOoOOoOoO.C1290O0oOoO0oOo;
import p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO;
import p175o000o000.C6145oOooOoOooO;
import p175o000o000.C6146oOooooOooo;
import p175o000o000.O000oO000o;
import p175o000o000.oOOoooOOoo;
import p175o000o000.oOoOoOoO;
import p181o00Ooo00Oo.oOooOoOooO;

/* loaded from: classes3.dex */
public class Registry {

    /* renamed from: O000oŠO000o͗Š */
    public final O00ooO00oo f8034O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final p162OooooOoooo.O00ooO00oo f8035O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C6146oOooooOooo f8036O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final oOOoooOOoo f8037O0OOoO0OOo = new oOOoooOOoo();

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final oOoOoOoO f8038O0Oo0O0Oo0 = new oOoOoOoO();

    /* renamed from: O0OooūO0Oooېū */
    public final Pools.Pool f8039O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş */
    public final p175o000o000.O00ooO00oo f8040oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final O000oO000o f8041oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final C1290O0oOoO0oOo f8042oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final C6145oOooOoOooO f8043oOooooOooo;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public NoModelLoaderAvailableException(Object obj, List list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }

        public NoModelLoaderAvailableException(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        Pools.Pool poolM16148O000oO000o = oOooOoOooO.m16148O000oO000o();
        this.f8039O0OooO0Ooo = poolM16148O000oO000o;
        this.f8042oOooOoOooO = new C1290O0oOoO0oOo(poolM16148O000oO000o);
        this.f8043oOooooOooo = new C6145oOooOoOooO();
        this.f8041oOoOoOoO = new O000oO000o();
        this.f8040oOOoooOOoo = new p175o000o000.O00ooO00oo();
        this.f8034O000oO000o = new O00ooO00oo();
        this.f8035O00ooO00oo = new p162OooooOoooo.O00ooO00oo();
        this.f8036O0O0oO0O0o = new C6146oOooooOooo();
        m6757O0ooO0oo(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    /* renamed from: O000oŠO000o͗Š */
    public Registry m6744O000oO000o(String str, Class cls, Class cls2, InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0Ooo) {
        this.f8041oOoOoOoO.m16007oOooOoOooO(str, interfaceC1193O0OooO0Ooo, cls, cls2);
        return this;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final List m6745O00ooO00oo(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f8041oOoOoOoO.m16005oOOoooOOoo(cls, cls2)) {
            for (Class cls5 : this.f8035O00ooO00oo.m4075oOooooOooo(cls4, cls3)) {
                arrayList.add(new O0Oo0O0Oo0(cls, cls4, cls5, this.f8041oOoOoOoO.m16008oOooooOooo(cls, cls4), this.f8035O00ooO00oo.m4074oOooOoOooO(cls4, cls5), this.f8039O0OooO0Ooo));
            }
        }
        return arrayList;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public List m6746O0O0oO0O0o() {
        List listM16023oOooooOooo = this.f8036O0O0oO0O0o.m16023oOooooOooo();
        if (listM16023oOooooOooo.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listM16023oOooooOooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public C1249O0oooO0ooo m6747O0OOoO0OOo(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        C1249O0oooO0ooo c1249O0oooO0oooM16017oOooOoOooO = this.f8038O0Oo0O0Oo0.m16017oOooOoOooO(cls, cls2, cls3);
        C1249O0oooO0ooo c1249O0oooO0ooo = null;
        if (this.f8038O0Oo0O0Oo0.m16016oOoOoOoO(c1249O0oooO0oooM16017oOooOoOooO)) {
            return null;
        }
        if (c1249O0oooO0oooM16017oOooOoOooO != null) {
            return c1249O0oooO0oooM16017oOooOoOooO;
        }
        List listM6745O00ooO00oo = m6745O00ooO00oo(cls, cls2, cls3);
        if (listM6745O00ooO00oo.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            c1249O0oooO0ooo = new C1249O0oooO0ooo(cls4, cls5, cls6, listM6745O00ooO00oo, this.f8039O0OooO0Ooo);
        }
        this.f8038O0Oo0O0Oo0.m16015oOOoooOOoo(cls4, cls5, cls6, c1249O0oooO0ooo);
        return c1249O0oooO0ooo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public List m6748O0Oo0O0Oo0(Object obj) {
        return this.f8042oOooOoOooO.m3296oOOoooOOoo(obj);
    }

    /* renamed from: O0OooūO0Oooېū */
    public List m6749O0OooO0Ooo(Class cls, Class cls2, Class cls3) {
        List listM16013oOooOoOooO = this.f8037O0OOoO0OOo.m16013oOooOoOooO(cls, cls2, cls3);
        if (listM16013oOooOoOooO == null) {
            listM16013oOooOoOooO = new ArrayList();
            Iterator it = this.f8042oOooOoOooO.m3297oOoOoOoO(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f8041oOoOoOoO.m16005oOOoooOOoo((Class) it.next(), cls2)) {
                    if (!this.f8035O00ooO00oo.m4075oOooooOooo(cls4, cls3).isEmpty() && !listM16013oOooOoOooO.contains(cls4)) {
                        listM16013oOooOoOooO.add(cls4);
                    }
                }
            }
            this.f8037O0OOoO0OOo.m16014oOooooOooo(cls, cls2, cls3, Collections.unmodifiableList(listM16013oOooOoOooO));
        }
        return listM16013oOooOoOooO;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public O0o00O0o00 m6750O0o00O0o00(OOo0OOo0 oOo0OOo0) {
        O0o00O0o00 o0o00O0o00M16011oOooooOooo = this.f8040oOOoooOOoo.m16011oOooooOooo(oOo0OOo0.mo3026oOooOoOooO());
        if (o0o00O0o00M16011oOooooOooo != null) {
            return o0o00O0o00M16011oOooooOooo;
        }
        throw new NoResultEncoderAvailableException(oOo0OOo0.mo3026oOooOoOooO());
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public com.bumptech.glide.load.data.O000oO000o m6751O0o0OO0o0O(Object obj) {
        return this.f8034O000oO000o.m6763oOooOoOooO(obj);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public p118Oo0oOOo0oO.oOOoooOOoo m6752O0o0oO0o0o(Object obj) {
        p118Oo0oOOo0oO.oOOoooOOoo ooooooooooM16020oOooooOooo = this.f8043oOooooOooo.m16020oOooooOooo(obj.getClass());
        if (ooooooooooM16020oOooooOooo != null) {
            return ooooooooooM16020oOooooOooo;
        }
        throw new NoSourceEncoderAvailableException(obj.getClass());
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean m6753O0oO0O0oO0(OOo0OOo0 oOo0OOo0) {
        return this.f8040oOOoooOOoo.m16011oOooooOooo(oOo0OOo0.mo3026oOooOoOooO()) != null;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public Registry m6754O0oOOO0oOO(ImageHeaderParser imageHeaderParser) {
        this.f8036O0O0oO0O0o.m16022oOooOoOooO(imageHeaderParser);
        return this;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public Registry m6755O0oOoO0oOo(O000oO000o.oOooOoOooO oooooooooo) {
        this.f8034O000oO000o.m6764oOooooOooo(oooooooooo);
        return this;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public Registry m6756O0oo0O0oo0(Class cls, Class cls2, p162OooooOoooo.O000oO000o o000oO000o) {
        this.f8035O00ooO00oo.m4073oOoOoOoO(cls, cls2, o000oO000o);
        return this;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final Registry m6757O0ooO0oo(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f8041oOoOoOoO.m16004O000oO000o(arrayList);
        return this;
    }

    /* renamed from: oOOooşoOOooವş */
    public Registry m6758oOOoooOOoo(Class cls, Class cls2, InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOO) {
        this.f8042oOooOoOooO.m3298oOooOoOooO(cls, cls2, interfaceC1289O0oOOO0oOO);
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public Registry m6759oOoOoOoO(Class cls, Class cls2, InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0Ooo) {
        m6744O000oO000o("legacy_append", cls, cls2, interfaceC1193O0OooO0Ooo);
        return this;
    }

    /* renamed from: oOooOęoOooOၑę */
    public Registry m6760oOooOoOooO(Class cls, p118Oo0oOOo0oO.oOOoooOOoo oooooooooo) {
        this.f8043oOooooOooo.m16019oOooOoOooO(cls, oooooooooo);
        return this;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public Registry m6761oOooooOooo(Class cls, O0o00O0o00 o0o00O0o00) {
        this.f8040oOOoooOOoo.m16010oOooOoOooO(cls, o0o00O0o00);
        return this;
    }
}
