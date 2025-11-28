package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.ser.O0OOoO0OOo;
import com.fasterxml.jackson.databind.ser.oOoOoOoO;
import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.databind.cfg.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OOo0OOo0 implements Serializable {
    private static final long serialVersionUID = 1;
    protected final O0OOoO0OOo[] _additionalKeySerializers;
    protected final O0OOoO0OOo[] _additionalSerializers;
    protected final oOoOoOoO[] _modifiers;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final O0OOoO0OOo[] f9735oOOoooOOoo = new O0OOoO0OOo[0];

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final oOoOoOoO[] f9734O000oO000o = new oOoOoOoO[0];

    public OOo0OOo0() {
        this(null, null, null);
    }

    public OOo0OOo0(O0OOoO0OOo[] o0OOoO0OOoArr, O0OOoO0OOo[] o0OOoO0OOoArr2, oOoOoOoO[] ooooooooArr) {
        this._additionalSerializers = o0OOoO0OOoArr == null ? f9735oOOoooOOoo : o0OOoO0OOoArr;
        this._additionalKeySerializers = o0OOoO0OOoArr2 == null ? f9735oOOoooOOoo : o0OOoO0OOoArr2;
        this._modifiers = ooooooooArr == null ? f9734O000oO000o : ooooooooArr;
    }
}
