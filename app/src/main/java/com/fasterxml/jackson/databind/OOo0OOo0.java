package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.O0o00O0o00;
import com.fasterxml.jackson.core.util.C4705oOooooOooo;
import com.fasterxml.jackson.databind.cfg.AbstractC4724O0oooO0ooo;
import com.fasterxml.jackson.databind.cfg.C4717O0OooO0Ooo;
import com.fasterxml.jackson.databind.cfg.C4718O0o0OO0o0O;
import com.fasterxml.jackson.databind.cfg.C4726oOooOoOooO;
import com.fasterxml.jackson.databind.cfg.O0ooO0oo;
import com.fasterxml.jackson.databind.introspect.C4735O0oOoO0oOo;
import com.fasterxml.jackson.databind.ser.O000oO000o;
import com.fasterxml.jackson.databind.util.O0Oo0O0Oo0;
import java.io.Serializable;
import p301oo0oooo0oo.AbstractC6594oOooooOooo;

/* renamed from: com.fasterxml.jackson.databind.OOo0ŻOOo0૭Ż */
/* loaded from: classes4.dex */
public final class OOo0OOo0 extends AbstractC4724O0oooO0ooo implements Serializable {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final O0o00O0o00 f9654O0Oo0O0Oo0 = new C4705oOooooOooo();

    /* renamed from: O0OooūO0Oooېū */
    public static final int f9655O0OooO0Ooo = O0ooO0oo.m8115oOooOoOooO(EnumC4716OOoOOOoO.class);
    private static final long serialVersionUID = 1;
    protected final C4717O0OooO0Ooo _ctorDetector;
    protected final O0o00O0o00 _defaultPrettyPrinter;
    protected final O000oO000o _filterProvider;
    protected final int _formatWriteFeatures;
    protected final int _formatWriteFeaturesToChange;
    protected final int _generatorFeatures;
    protected final int _generatorFeaturesToChange;
    protected final int _serFeatures;

    public OOo0OOo0(C4726oOooOoOooO c4726oOooOoOooO, AbstractC6594oOooooOooo abstractC6594oOooooOooo, C4735O0oOoO0oOo c4735O0oOoO0oOo, O0Oo0O0Oo0 o0Oo0O0Oo0, com.fasterxml.jackson.databind.cfg.O0Oo0O0Oo0 o0Oo0O0Oo02, C4718O0o0OO0o0O c4718O0o0OO0o0O) {
        super(c4726oOooOoOooO, abstractC6594oOooooOooo, c4735O0oOoO0oOo, o0Oo0O0Oo0, o0Oo0O0Oo02, c4718O0o0OO0o0O);
        this._serFeatures = f9655O0OooO0Ooo;
        this._defaultPrettyPrinter = f9654O0Oo0O0Oo0;
        this._ctorDetector = null;
        this._generatorFeatures = 0;
        this._generatorFeaturesToChange = 0;
        this._formatWriteFeatures = 0;
        this._formatWriteFeaturesToChange = 0;
    }

    @Override // com.fasterxml.jackson.databind.cfg.AbstractC4724O0oooO0ooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final OOo0OOo0 mo8095oOOoooOOoo(long j) {
        return new OOo0OOo0(this, j, this._serFeatures, this._generatorFeatures, this._generatorFeaturesToChange, this._formatWriteFeatures, this._formatWriteFeaturesToChange);
    }

    public OOo0OOo0(OOo0OOo0 oOo0OOo0, long j, int i, int i2, int i3, int i4, int i5) {
        super(oOo0OOo0, j);
        this._serFeatures = i;
        oOo0OOo0.getClass();
        this._defaultPrettyPrinter = oOo0OOo0._defaultPrettyPrinter;
        this._ctorDetector = oOo0OOo0._ctorDetector;
        this._generatorFeatures = i2;
        this._generatorFeaturesToChange = i3;
        this._formatWriteFeatures = i4;
        this._formatWriteFeaturesToChange = i5;
    }
}
