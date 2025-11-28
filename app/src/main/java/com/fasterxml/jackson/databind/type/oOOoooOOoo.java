package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.AbstractC4706O0OooO0Ooo;
import com.fasterxml.jackson.databind.util.AbstractC4772oOooooOooo;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.fasterxml.jackson.databind.type.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo implements Serializable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final AbstractC4706O0OooO0Ooo[] f9829O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final oOOoooOOoo f9830O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final String[] f9831oOOoooOOoo;
    private static final long serialVersionUID = 1;
    private final int _hashCode;
    private final String[] _names;
    private final AbstractC4706O0OooO0Ooo[] _types;
    private final String[] _unboundVariables;

    static {
        String[] strArr = new String[0];
        f9831oOOoooOOoo = strArr;
        AbstractC4706O0OooO0Ooo[] abstractC4706O0OooO0OooArr = new AbstractC4706O0OooO0Ooo[0];
        f9829O000oO000o = abstractC4706O0OooO0OooArr;
        f9830O00ooO00oo = new oOOoooOOoo(strArr, abstractC4706O0OooO0OooArr, null);
    }

    public oOOoooOOoo(String[] strArr, AbstractC4706O0OooO0Ooo[] abstractC4706O0OooO0OooArr, String[] strArr2) {
        strArr = strArr == null ? f9831oOOoooOOoo : strArr;
        this._names = strArr;
        abstractC4706O0OooO0OooArr = abstractC4706O0OooO0OooArr == null ? f9829O000oO000o : abstractC4706O0OooO0OooArr;
        this._types = abstractC4706O0OooO0OooArr;
        if (strArr.length == abstractC4706O0OooO0OooArr.length) {
            this._unboundVariables = strArr2;
            this._hashCode = Arrays.hashCode(abstractC4706O0OooO0OooArr);
            return;
        }
        throw new IllegalArgumentException("Mismatching names (" + strArr.length + "), types (" + abstractC4706O0OooO0OooArr.length + ")");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOOoooOOoo m8129oOooOoOooO() {
        return f9830O00ooO00oo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!AbstractC4772oOooooOooo.m8231O00ooO00oo(obj, getClass())) {
            return false;
        }
        oOOoooOOoo oooooooooo = (oOOoooOOoo) obj;
        return this._hashCode == oooooooooo._hashCode && Arrays.equals(this._types, oooooooooo._types);
    }

    public int hashCode() {
        return this._hashCode;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m8130oOoOoOoO() {
        return this._types.length;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public AbstractC4706O0OooO0Ooo m8131oOooooOooo(int i) {
        if (i < 0) {
            return null;
        }
        AbstractC4706O0OooO0Ooo[] abstractC4706O0OooO0OooArr = this._types;
        if (i >= abstractC4706O0OooO0OooArr.length) {
            return null;
        }
        AbstractC4706O0OooO0Ooo abstractC4706O0OooO0Ooo = abstractC4706O0OooO0OooArr[i];
        return abstractC4706O0OooO0Ooo == null ? O000oO000o.m8128oOooooOooo() : abstractC4706O0OooO0Ooo;
    }

    public Object readResolve() {
        String[] strArr = this._names;
        return (strArr == null || strArr.length == 0) ? f9830O00ooO00oo : this;
    }

    public String toString() {
        if (this._types.length == 0) {
            return "<>";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.less);
        int length = this._types.length;
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            AbstractC4706O0OooO0Ooo abstractC4706O0OooO0Ooo = this._types[i];
            if (abstractC4706O0OooO0Ooo == null) {
                sb.append("?");
            } else {
                sb.append(abstractC4706O0OooO0Ooo.m8098oOooooOooo());
            }
        }
        sb.append(Typography.greater);
        return sb.toString();
    }
}
