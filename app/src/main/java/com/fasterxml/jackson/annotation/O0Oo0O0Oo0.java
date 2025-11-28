package com.fasterxml.jackson.annotation;

import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.annotation.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0Oo0O0Oo0 implements Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final O0Oo0O0Oo0 f9398oOOoooOOoo;
    private static final long serialVersionUID = 1;
    private final EnumC4689O0o0oO0o0o _contentNulls;
    private final EnumC4689O0o0oO0o0o _nulls;

    static {
        EnumC4689O0o0oO0o0o enumC4689O0o0oO0o0o = EnumC4689O0o0oO0o0o.DEFAULT;
        f9398oOOoooOOoo = new O0Oo0O0Oo0(enumC4689O0o0oO0o0o, enumC4689O0o0oO0o0o);
    }

    public O0Oo0O0Oo0(EnumC4689O0o0oO0o0o enumC4689O0o0oO0o0o, EnumC4689O0o0oO0o0o enumC4689O0o0oO0o0o2) {
        this._nulls = enumC4689O0o0oO0o0o;
        this._contentNulls = enumC4689O0o0oO0o0o2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m8027oOooOoOooO(EnumC4689O0o0oO0o0o enumC4689O0o0oO0o0o, EnumC4689O0o0oO0o0o enumC4689O0o0oO0o0o2) {
        EnumC4689O0o0oO0o0o enumC4689O0o0oO0o0o3 = EnumC4689O0o0oO0o0o.DEFAULT;
        return enumC4689O0o0oO0o0o == enumC4689O0o0oO0o0o3 && enumC4689O0o0oO0o0o2 == enumC4689O0o0oO0o0o3;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m8028oOooooOooo() {
        return f9398oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) obj;
            if (o0Oo0O0Oo0._nulls == this._nulls && o0Oo0O0Oo0._contentNulls == this._contentNulls) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this._nulls.ordinal() + (this._contentNulls.ordinal() << 2);
    }

    public Object readResolve() {
        return m8027oOooOoOooO(this._nulls, this._contentNulls) ? f9398oOOoooOOoo : this;
    }

    public String toString() {
        return String.format("JsonSetter.Value(valueNulls=%s,contentNulls=%s)", this._nulls, this._contentNulls);
    }
}
