package com.fasterxml.jackson.databind;

import java.io.Serializable;
import java.lang.reflect.Type;
import p297oo0Ooo0O.oOooOoOooO;

/* renamed from: com.fasterxml.jackson.databind.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4706O0OooO0Ooo extends oOooOoOooO implements Serializable, Type {
    private static final long serialVersionUID = 1;
    protected final boolean _asStatic;
    protected final Class<?> _class;
    protected final int _hash;
    protected final Object _typeHandler;
    protected final Object _valueHandler;

    public AbstractC4706O0OooO0Ooo(Class cls, int i, Object obj, Object obj2, boolean z) {
        this._class = cls;
        this._hash = (i * 31) + cls.hashCode();
        this._valueHandler = obj;
        this._typeHandler = obj2;
        this._asStatic = z;
    }

    public int hashCode() {
        return this._hash;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract StringBuilder mo8097oOoOoOoO(StringBuilder sb);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m8098oOooooOooo() {
        StringBuilder sb = new StringBuilder(40);
        mo8097oOoOoOoO(sb);
        return sb.toString();
    }
}
