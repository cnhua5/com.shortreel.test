package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.util.internal.oOoOoOoO;
import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.databind.util.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public class O00ooO00oo implements O0OOoO0OOo, Serializable {
    private static final long serialVersionUID = 2;
    protected final int _initialEntries;
    protected final int _maxEntries;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final transient oOoOoOoO f9849oOOoooOOoo;

    public O00ooO00oo(int i, int i2) {
        this._initialEntries = i;
        this._maxEntries = i2;
        this.f9849oOOoooOOoo = new oOoOoOoO.C0264oOoOoOoO().m8195oOoOoOoO(i).m8194oOOoooOOoo(i2).m8197oOooooOooo(4).m8196oOooOoOooO();
    }

    public Object readResolve() {
        return new O00ooO00oo(this._initialEntries, this._maxEntries);
    }
}
