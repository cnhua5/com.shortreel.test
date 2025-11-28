package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.O000oO000o;
import com.fasterxml.jackson.annotation.oOoOoOoO;
import com.fasterxml.jackson.databind.AbstractC4742oOooooOooo;
import com.fasterxml.jackson.databind.EnumC4711O0oOoO0oOo;
import com.fasterxml.jackson.databind.introspect.AbstractC4734O0oOOO0oOO;
import com.fasterxml.jackson.databind.introspect.O0o00O0o00;
import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.databind.cfg.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0ooO0oo implements O0o00O0o00.oOooOoOooO, Serializable {
    private static final long serialVersionUID = 2;
    protected final C4726oOooOoOooO _base;
    protected final long _mapperFeatures;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final O000oO000o f9733oOOoooOOoo = O000oO000o.m8026oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final oOoOoOoO.C0260oOoOoOoO f9732O000oO000o = oOoOoOoO.C0260oOoOoOoO.m8030oOooooOooo();

    public O0ooO0oo(C4726oOooOoOooO c4726oOooOoOooO, long j) {
        this._base = c4726oOooOoOooO;
        this._mapperFeatures = j;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m8115oOooOoOooO(Class cls) {
        int mask = 0;
        for (Object obj : (Enum[]) cls.getEnumConstants()) {
            O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) obj;
            if (o0O0oO0O0o.mo8096oOooOoOooO()) {
                mask |= o0O0oO0O0o.getMask();
            }
        }
        return mask;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m8116oOoOoOoO(EnumC4711O0oOoO0oOo enumC4711O0oOoO0oOo) {
        return enumC4711O0oOoO0oOo.m8101oOoOoOoO(this._mapperFeatures);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public AbstractC4742oOooooOooo m8117oOooooOooo() {
        return m8116oOoOoOoO(EnumC4711O0oOoO0oOo.USE_ANNOTATIONS) ? this._base.m8118oOooOoOooO() : AbstractC4734O0oOOO0oOO.f9770oOOoooOOoo;
    }

    public O0ooO0oo(O0ooO0oo o0ooO0oo, long j) {
        this._base = o0ooO0oo._base;
        this._mapperFeatures = j;
    }
}
