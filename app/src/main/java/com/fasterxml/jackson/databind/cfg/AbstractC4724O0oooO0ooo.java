package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.C4713O0oooO0ooo;
import com.fasterxml.jackson.databind.EnumC4711O0oOoO0oOo;
import com.fasterxml.jackson.databind.introspect.C4735O0oOoO0oOo;
import com.fasterxml.jackson.databind.util.O0Oo0O0Oo0;
import java.io.Serializable;
import p301oo0oooo0oo.AbstractC6594oOooooOooo;

/* renamed from: com.fasterxml.jackson.databind.cfg.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4724O0oooO0ooo extends O0ooO0oo implements Serializable {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final O0OOoO0OOo f9729O00ooO00oo = O0OOoO0OOo.m8106oOooOoOooO();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final long f9730O0O0oO0O0o = EnumC4711O0oOoO0oOo.m8099oOooooOooo();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final long f9731O0OOoO0OOo = (((EnumC4711O0oOoO0oOo.AUTO_DETECT_FIELDS.m8100oOOoooOOoo() | EnumC4711O0oOoO0oOo.AUTO_DETECT_GETTERS.m8100oOOoooOOoo()) | EnumC4711O0oOoO0oOo.AUTO_DETECT_IS_GETTERS.m8100oOOoooOOoo()) | EnumC4711O0oOoO0oOo.AUTO_DETECT_SETTERS.m8100oOOoooOOoo()) | EnumC4711O0oOoO0oOo.AUTO_DETECT_CREATORS.m8100oOOoooOOoo();
    protected final O0o00O0o00 _attributes;
    protected final O0Oo0O0Oo0 _configOverrides;
    protected final C4718O0o0OO0o0O _datatypeFeatures;
    protected final C4735O0oOoO0oOo _mixIns;
    protected final C4713O0oooO0ooo _rootName;
    protected final O0Oo0O0Oo0 _rootNames;
    protected final AbstractC6594oOooooOooo _subtypeResolver;
    protected final Class<?> _view;

    public AbstractC4724O0oooO0ooo(C4726oOooOoOooO c4726oOooOoOooO, AbstractC6594oOooooOooo abstractC6594oOooooOooo, C4735O0oOoO0oOo c4735O0oOoO0oOo, O0Oo0O0Oo0 o0Oo0O0Oo0, O0Oo0O0Oo0 o0Oo0O0Oo02, C4718O0o0OO0o0O c4718O0o0OO0o0O) {
        super(c4726oOooOoOooO, f9730O0O0oO0O0o);
        this._mixIns = c4735O0oOoO0oOo;
        this._subtypeResolver = abstractC6594oOooooOooo;
        this._rootNames = o0Oo0O0Oo0;
        this._rootName = null;
        this._view = null;
        this._attributes = O0o00O0o00.m8107oOooOoOooO();
        this._configOverrides = o0Oo0O0Oo02;
        this._datatypeFeatures = c4718O0o0OO0o0O;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AbstractC4724O0oooO0ooo m8113O000oO000o(EnumC4711O0oOoO0oOo... enumC4711O0oOoO0oOoArr) {
        long jM8100oOOoooOOoo = this._mapperFeatures;
        for (EnumC4711O0oOoO0oOo enumC4711O0oOoO0oOo : enumC4711O0oOoO0oOoArr) {
            jM8100oOOoooOOoo |= enumC4711O0oOoO0oOo.m8100oOOoooOOoo();
        }
        return jM8100oOOoooOOoo == this._mapperFeatures ? this : mo8095oOOoooOOoo(jM8100oOOoooOOoo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AbstractC4724O0oooO0ooo m8114O00ooO00oo(EnumC4711O0oOoO0oOo... enumC4711O0oOoO0oOoArr) {
        long j = this._mapperFeatures;
        for (EnumC4711O0oOoO0oOo enumC4711O0oOoO0oOo : enumC4711O0oOoO0oOoArr) {
            j &= ~enumC4711O0oOoO0oOo.m8100oOOoooOOoo();
        }
        return j == this._mapperFeatures ? this : mo8095oOOoooOOoo(j);
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract AbstractC4724O0oooO0ooo mo8095oOOoooOOoo(long j);

    public AbstractC4724O0oooO0ooo(AbstractC4724O0oooO0ooo abstractC4724O0oooO0ooo, long j) {
        super(abstractC4724O0oooO0ooo, j);
        this._mixIns = abstractC4724O0oooO0ooo._mixIns;
        this._subtypeResolver = abstractC4724O0oooO0ooo._subtypeResolver;
        this._rootNames = abstractC4724O0oooO0ooo._rootNames;
        this._rootName = abstractC4724O0oooO0ooo._rootName;
        this._view = abstractC4724O0oooO0ooo._view;
        this._attributes = abstractC4724O0oooO0ooo._attributes;
        this._configOverrides = abstractC4724O0oooO0ooo._configOverrides;
        this._datatypeFeatures = abstractC4724O0oooO0ooo._datatypeFeatures;
    }
}
