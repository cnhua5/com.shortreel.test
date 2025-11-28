package com.fasterxml.jackson.annotation;

import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.annotation.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public class O000oO000o implements Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final O000oO000o f9397oOOoooOOoo;
    private static final long serialVersionUID = 1;
    protected final Class<?> _contentFilter;
    protected final oOOoooOOoo _contentInclusion;
    protected final Class<?> _valueFilter;
    protected final oOOoooOOoo _valueInclusion;

    static {
        oOOoooOOoo oooooooooo = oOOoooOOoo.USE_DEFAULTS;
        f9397oOOoooOOoo = new O000oO000o(oooooooooo, oooooooooo, null, null);
    }

    public O000oO000o(oOOoooOOoo oooooooooo, oOOoooOOoo oooooooooo2, Class cls, Class cls2) {
        this._valueInclusion = oooooooooo == null ? oOOoooOOoo.USE_DEFAULTS : oooooooooo;
        this._contentInclusion = oooooooooo2 == null ? oOOoooOOoo.USE_DEFAULTS : oooooooooo2;
        this._valueFilter = cls == Void.class ? null : cls;
        this._contentFilter = cls2 == Void.class ? null : cls2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m8026oOooOoOooO() {
        return f9397oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        O000oO000o o000oO000o = (O000oO000o) obj;
        return o000oO000o._valueInclusion == this._valueInclusion && o000oO000o._contentInclusion == this._contentInclusion && o000oO000o._valueFilter == this._valueFilter && o000oO000o._contentFilter == this._contentFilter;
    }

    public int hashCode() {
        return (this._valueInclusion.hashCode() << 2) + this._contentInclusion.hashCode();
    }

    public Object readResolve() {
        oOOoooOOoo oooooooooo = this._valueInclusion;
        oOOoooOOoo oooooooooo2 = oOOoooOOoo.USE_DEFAULTS;
        return (oooooooooo == oooooooooo2 && this._contentInclusion == oooooooooo2 && this._valueFilter == null && this._contentFilter == null) ? f9397oOOoooOOoo : this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(80);
        sb.append("JsonInclude.Value(value=");
        sb.append(this._valueInclusion);
        sb.append(",content=");
        sb.append(this._contentInclusion);
        if (this._valueFilter != null) {
            sb.append(",valueFilter=");
            sb.append(this._valueFilter.getName());
            sb.append(".class");
        }
        if (this._contentFilter != null) {
            sb.append(",contentFilter=");
            sb.append(this._contentFilter.getName());
            sb.append(".class");
        }
        sb.append(')');
        return sb.toString();
    }
}
