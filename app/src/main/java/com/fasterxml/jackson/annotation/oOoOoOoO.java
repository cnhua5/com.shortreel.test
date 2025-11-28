package com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import java.util.TimeZone;

/* JADX WARN: Method from annotation default annotation not found: lenient */
/* JADX WARN: Method from annotation default annotation not found: locale */
/* JADX WARN: Method from annotation default annotation not found: pattern */
/* JADX WARN: Method from annotation default annotation not found: shape */
/* JADX WARN: Method from annotation default annotation not found: timezone */
/* JADX WARN: Method from annotation default annotation not found: with */
/* JADX WARN: Method from annotation default annotation not found: without */
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.annotation.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public @interface oOoOoOoO {

    /* renamed from: com.fasterxml.jackson.annotation.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş, reason: invalid class name and collision with other inner class name */
    public static class C0260oOoOoOoO implements Serializable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final C0260oOoOoOoO f9423O000oO000o = new C0260oOoOoOoO();
        private static final long serialVersionUID = 1;
        private final oOooOoOooO _features;
        private final Boolean _lenient;
        private final Locale _locale;
        private final String _pattern;
        private final EnumC4691oOooooOooo _shape;
        private final String _timezoneStr;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public transient TimeZone f9424oOOoooOOoo;

        public C0260oOoOoOoO() {
            this("", EnumC4691oOooooOooo.ANY, "", "", oOooOoOooO.m8031oOooOoOooO(), null);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static boolean m8029oOooOoOooO(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            if (obj2 == null) {
                return false;
            }
            return obj.equals(obj2);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final C0260oOoOoOoO m8030oOooooOooo() {
            return f9423O000oO000o;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            C0260oOoOoOoO c0260oOoOoOoO = (C0260oOoOoOoO) obj;
            return this._shape == c0260oOoOoOoO._shape && this._features.equals(c0260oOoOoOoO._features) && m8029oOooOoOooO(this._lenient, c0260oOoOoOoO._lenient) && m8029oOooOoOooO(this._timezoneStr, c0260oOoOoOoO._timezoneStr) && m8029oOooOoOooO(this._pattern, c0260oOoOoOoO._pattern) && m8029oOooOoOooO(this.f9424oOOoooOOoo, c0260oOoOoOoO.f9424oOOoooOOoo) && m8029oOooOoOooO(this._locale, c0260oOoOoOoO._locale);
        }

        public int hashCode() {
            String str = this._timezoneStr;
            int iHashCode = str == null ? 1 : str.hashCode();
            String str2 = this._pattern;
            if (str2 != null) {
                iHashCode ^= str2.hashCode();
            }
            int iHashCode2 = iHashCode + this._shape.hashCode();
            Boolean bool = this._lenient;
            if (bool != null) {
                iHashCode2 ^= bool.hashCode();
            }
            Locale locale = this._locale;
            if (locale != null) {
                iHashCode2 += locale.hashCode();
            }
            return iHashCode2 ^ this._features.hashCode();
        }

        public String toString() {
            return String.format("JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s,features=%s)", this._pattern, this._shape, this._lenient, this._locale, this._timezoneStr, this._features);
        }

        public C0260oOoOoOoO(String str, EnumC4691oOooooOooo enumC4691oOooooOooo, String str2, String str3, oOooOoOooO oooooooooo, Boolean bool) {
            this(str, enumC4691oOooooOooo, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, oooooooooo, bool);
        }

        public C0260oOoOoOoO(String str, EnumC4691oOooooOooo enumC4691oOooooOooo, Locale locale, String str2, TimeZone timeZone, oOooOoOooO oooooooooo, Boolean bool) {
            this._pattern = str == null ? "" : str;
            this._shape = enumC4691oOooooOooo == null ? EnumC4691oOooooOooo.ANY : enumC4691oOooooOooo;
            this._locale = locale;
            this.f9424oOOoooOOoo = timeZone;
            this._timezoneStr = str2;
            this._features = oooooooooo == null ? oOooOoOooO.m8031oOooOoOooO() : oooooooooo;
            this._lenient = bool;
        }
    }

    /* renamed from: com.fasterxml.jackson.annotation.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final oOooOoOooO f9425oOoOoOoO = new oOooOoOooO(0, 0);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f9426oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f9427oOooooOooo;

        public oOooOoOooO(int i, int i2) {
            this.f9426oOooOoOooO = i;
            this.f9427oOooooOooo = i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOooOoOooO m8031oOooOoOooO() {
            return f9425oOoOoOoO;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            oOooOoOooO oooooooooo = (oOooOoOooO) obj;
            return oooooooooo.f9426oOooOoOooO == this.f9426oOooOoOooO && oooooooooo.f9427oOooooOooo == this.f9427oOooooOooo;
        }

        public int hashCode() {
            return this.f9427oOooooOooo + this.f9426oOooOoOooO;
        }

        public String toString() {
            return this == f9425oOoOoOoO ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f9426oOooOoOooO), Integer.valueOf(this.f9427oOooooOooo));
        }
    }

    /* renamed from: com.fasterxml.jackson.annotation.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC4691oOooooOooo {
        BINARY,
        BOOLEAN,
        NUMBER,
        NUMBER_FLOAT,
        NUMBER_INT,
        STRING,
        SCALAR,
        ARRAY,
        OBJECT,
        ANY,
        NATURAL,
        POJO
    }
}
