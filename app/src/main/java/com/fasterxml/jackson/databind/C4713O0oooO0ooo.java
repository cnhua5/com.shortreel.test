package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.InterfaceC4695O0o0OO0o0O;
import com.fasterxml.jackson.databind.util.AbstractC4772oOooooOooo;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: com.fasterxml.jackson.databind.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4713O0oooO0ooo implements Serializable {
    private static final long serialVersionUID = 1;
    protected InterfaceC4695O0o0OO0o0O _encodedSimple;
    protected final String _namespace;
    protected final String _simpleName;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final C4713O0oooO0ooo f9645oOOoooOOoo = new C4713O0oooO0ooo("", null);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final C4713O0oooO0ooo f9644O000oO000o = new C4713O0oooO0ooo(new String(""), null);

    public C4713O0oooO0ooo(String str, String str2) {
        this._simpleName = AbstractC4772oOooooOooo.m8234O0Oo0O0Oo0(str);
        this._namespace = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C4713O0oooO0ooo c4713O0oooO0ooo = (C4713O0oooO0ooo) obj;
        String str = this._simpleName;
        if (str == null) {
            if (c4713O0oooO0ooo._simpleName != null) {
                return false;
            }
        } else if (!str.equals(c4713O0oooO0ooo._simpleName)) {
            return false;
        }
        String str2 = this._namespace;
        return str2 == null ? c4713O0oooO0ooo._namespace == null : str2.equals(c4713O0oooO0ooo._namespace);
    }

    public int hashCode() {
        return (Objects.hashCode(this._simpleName) * 31) + Objects.hashCode(this._namespace);
    }

    public Object readResolve() {
        String str;
        return (this._namespace == null && ((str = this._simpleName) == null || "".equals(str))) ? f9645oOOoooOOoo : this;
    }

    public String toString() {
        if (this._namespace == null) {
            return this._simpleName;
        }
        return "{" + this._namespace + "}" + this._simpleName;
    }
}
