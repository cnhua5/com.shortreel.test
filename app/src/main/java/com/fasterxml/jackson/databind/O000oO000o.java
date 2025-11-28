package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.AbstractC4724O0oooO0ooo;
import com.fasterxml.jackson.databind.cfg.C4717O0OooO0Ooo;
import com.fasterxml.jackson.databind.cfg.C4718O0o0OO0o0O;
import com.fasterxml.jackson.databind.cfg.C4726oOooOoOooO;
import com.fasterxml.jackson.databind.cfg.O0ooO0oo;
import com.fasterxml.jackson.databind.introspect.C4735O0oOoO0oOo;
import com.fasterxml.jackson.databind.util.O0O0oO0O0o;
import com.fasterxml.jackson.databind.util.O0Oo0O0Oo0;
import java.io.Serializable;
import p301oo0oooo0oo.AbstractC6594oOooooOooo;
import p307ooO0OooO0O.oOooOoOooO;

/* renamed from: com.fasterxml.jackson.databind.O000oŠO000o͗Š */
/* loaded from: classes4.dex */
public final class O000oO000o extends AbstractC4724O0oooO0ooo implements Serializable {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final int f9572O0Oo0O0Oo0 = O0ooO0oo.m8115oOooOoOooO(O0O0oO0O0o.class);
    private static final long serialVersionUID = 2;
    protected final com.fasterxml.jackson.databind.cfg.O000oO000o _coercionConfigs;
    protected final C4717O0OooO0Ooo _ctorDetector;
    protected final int _deserFeatures;
    protected final int _formatReadFeatures;
    protected final int _formatReadFeaturesToChange;
    protected final oOooOoOooO _nodeFactory;
    protected final int _parserFeatures;
    protected final int _parserFeaturesToChange;
    protected final O0O0oO0O0o _problemHandlers;

    public O000oO000o(C4726oOooOoOooO c4726oOooOoOooO, AbstractC6594oOooooOooo abstractC6594oOooooOooo, C4735O0oOoO0oOo c4735O0oOoO0oOo, O0Oo0O0Oo0 o0Oo0O0Oo0, com.fasterxml.jackson.databind.cfg.O0Oo0O0Oo0 o0Oo0O0Oo02, com.fasterxml.jackson.databind.cfg.O000oO000o o000oO000o, C4718O0o0OO0o0O c4718O0o0OO0o0O) {
        super(c4726oOooOoOooO, abstractC6594oOooooOooo, c4735O0oOoO0oOo, o0Oo0O0Oo0, o0Oo0O0Oo02, c4718O0o0OO0o0O);
        this._deserFeatures = f9572O0Oo0O0Oo0;
        this._nodeFactory = oOooOoOooO.f18641oOOoooOOoo;
        this._ctorDetector = null;
        this._coercionConfigs = o000oO000o;
        this._parserFeatures = 0;
        this._parserFeaturesToChange = 0;
        this._formatReadFeatures = 0;
        this._formatReadFeaturesToChange = 0;
    }

    @Override // com.fasterxml.jackson.databind.cfg.AbstractC4724O0oooO0ooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final O000oO000o mo8095oOOoooOOoo(long j) {
        return new O000oO000o(this, j, this._deserFeatures, this._parserFeatures, this._parserFeaturesToChange, this._formatReadFeatures, this._formatReadFeaturesToChange);
    }

    public O000oO000o(O000oO000o o000oO000o, long j, int i, int i2, int i3, int i4, int i5) {
        super(o000oO000o, j);
        this._deserFeatures = i;
        o000oO000o.getClass();
        this._nodeFactory = o000oO000o._nodeFactory;
        this._coercionConfigs = o000oO000o._coercionConfigs;
        this._ctorDetector = o000oO000o._ctorDetector;
        this._parserFeatures = i2;
        this._parserFeaturesToChange = i3;
        this._formatReadFeatures = i4;
        this._formatReadFeaturesToChange = i5;
    }
}
