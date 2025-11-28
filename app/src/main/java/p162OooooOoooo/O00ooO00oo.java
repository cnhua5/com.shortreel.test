package p162OooooOoooo;

import java.util.ArrayList;
import java.util.List;

/* renamed from: OooooƞOooooלƞ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f4688oOooOoOooO = new ArrayList();

    /* renamed from: OooooƞOooooלƞ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final O000oO000o f4689oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Class f4690oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Class f4691oOooooOooo;

        public oOooOoOooO(Class cls, Class cls2, O000oO000o o000oO000o) {
            this.f4690oOooOoOooO = cls;
            this.f4691oOooooOooo = cls2;
            this.f4689oOoOoOoO = o000oO000o;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m4076oOooOoOooO(Class cls, Class cls2) {
            return this.f4690oOooOoOooO.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f4691oOooooOooo);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized void m4073oOoOoOoO(Class cls, Class cls2, O000oO000o o000oO000o) {
        this.f4688oOooOoOooO.add(new oOooOoOooO(cls, cls2, o000oO000o));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized O000oO000o m4074oOooOoOooO(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return O0O0oO0O0o.m4077oOooooOooo();
        }
        for (oOooOoOooO oooooooooo : this.f4688oOooOoOooO) {
            if (oooooooooo.m4076oOooOoOooO(cls, cls2)) {
                return oooooooooo.f4689oOoOoOoO;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized List m4075oOooooOooo(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (oOooOoOooO oooooooooo : this.f4688oOooOoOooO) {
            if (oooooooooo.m4076oOooOoOooO(cls, cls2) && !arrayList.contains(oooooooooo.f4691oOooooOooo)) {
                arrayList.add(oooooooooo.f4691oOooooOooo);
            }
        }
        return arrayList;
    }
}
