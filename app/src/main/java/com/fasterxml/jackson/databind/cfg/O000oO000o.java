package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.type.EnumC4758oOooOoOooO;
import java.io.Serializable;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.cfg.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public class O000oO000o implements Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int f9687oOOoooOOoo = EnumC4758oOooOoOooO.values().length;
    private static final long serialVersionUID = 1;
    protected EnumC4725oOoOoOoO _defaultAction;
    protected final OOOoOOOo _defaultCoercions;
    protected Map<Class<?>, OOOoOOOo> _perClassCoercions;
    protected OOOoOOOo[] _perTypeCoercions;

    public O000oO000o() {
        this(EnumC4725oOoOoOoO.TryConvert, new OOOoOOOo(), null, null);
    }

    public O000oO000o(EnumC4725oOoOoOoO enumC4725oOoOoOoO, OOOoOOOo oOOoOOOo, OOOoOOOo[] oOOoOOOoArr, Map map) {
        this._defaultCoercions = oOOoOOOo;
        this._defaultAction = enumC4725oOoOoOoO;
        this._perTypeCoercions = oOOoOOOoArr;
        this._perClassCoercions = map;
    }
}
