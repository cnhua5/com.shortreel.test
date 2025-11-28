package p209o0Oooo0Ooo;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: o0Oooʒo0OooՀʒ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public final class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f17136oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f17137oOooooOooo;

    /* renamed from: o0Oooʒo0OooՀʒ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6358oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f17138oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Map f17139oOooooOooo = null;

        public C6358oOooooOooo(String str) {
            this.f17138oOooOoOooO = str;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOoOoOoO m16892oOooOoOooO() {
            return new oOoOoOoO(this.f17138oOooOoOooO, this.f17139oOooooOooo == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f17139oOooooOooo)));
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C6358oOooooOooo m16893oOooooOooo(Annotation annotation) {
            if (this.f17139oOooooOooo == null) {
                this.f17139oOooooOooo = new HashMap();
            }
            this.f17139oOooooOooo.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOoOoOoO m16888oOOoooOOoo(String str) {
        return new oOoOoOoO(str, Collections.EMPTY_MAP);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C6358oOooooOooo m16889oOooOoOooO(String str) {
        return new C6358oOooooOooo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oOoOoOoO)) {
            return false;
        }
        oOoOoOoO oooooooo = (oOoOoOoO) obj;
        return this.f17136oOooOoOooO.equals(oooooooo.f17136oOooOoOooO) && this.f17137oOooooOooo.equals(oooooooo.f17137oOooooOooo);
    }

    public int hashCode() {
        return (this.f17136oOooOoOooO.hashCode() * 31) + this.f17137oOooooOooo.hashCode();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Annotation m16890oOoOoOoO(Class cls) {
        return (Annotation) this.f17137oOooooOooo.get(cls);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m16891oOooooOooo() {
        return this.f17136oOooOoOooO;
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f17136oOooOoOooO + ", properties=" + this.f17137oOooooOooo.values() + "}";
    }

    public oOoOoOoO(String str, Map map) {
        this.f17136oOooOoOooO = str;
        this.f17137oOooooOooo = map;
    }
}
