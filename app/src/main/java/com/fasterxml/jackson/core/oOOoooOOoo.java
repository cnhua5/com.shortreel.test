package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.O000oO000o;
import com.fasterxml.jackson.core.io.AbstractC4701oOooooOooo;
import com.fasterxml.jackson.core.io.O0O0oO0O0o;
import com.fasterxml.jackson.core.io.O0OOoO0OOo;
import com.fasterxml.jackson.core.util.O00ooO00oo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p294oo0O0oo0O0.C6589oOooooOooo;

/* renamed from: com.fasterxml.jackson.core.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo extends AbstractC4698O0oOOO0oOO implements Serializable {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int f9536O00ooO00oo = oOooOoOooO.m8071oOooooOooo();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final int f9537O0O0oO0O0o = O0O0oO0O0o.m8039oOooOoOooO();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final int f9538O0OOoO0OOo = O000oO000o.oOooOoOooO.m8034oOooOoOooO();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final InterfaceC4695O0o0OO0o0O f9539O0Oo0O0Oo0 = new O0OOoO0OOo(" ");
    private static final long serialVersionUID = 2;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final transient p294oo0O0oo0O0.oOooOoOooO f9540O000oO000o;
    protected AbstractC4701oOooooOooo _characterEscapes;
    protected oOoOoOoO _errorReportConfiguration;
    protected int _factoryFeatures;
    protected final List<Object> _generatorDecorators;
    protected int _generatorFeatures;
    protected com.fasterxml.jackson.core.io.oOOoooOOoo _inputDecorator;
    protected int _maximumNonEscapedChar;
    protected AbstractC4694O0OooO0Ooo _objectCodec;
    protected O0O0oO0O0o _outputDecorator;
    protected int _parserFeatures;
    protected final char _quoteChar;
    protected com.fasterxml.jackson.core.util.O0O0oO0O0o _recyclerPool;
    protected InterfaceC4695O0o0OO0o0O _rootValueSeparator;
    protected C4696O0o0oO0o0o _streamReadConstraints;
    protected C4697O0oO0O0oO0 _streamWriteConstraints;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient C6589oOooooOooo f9541oOOoooOOoo;

    /* renamed from: com.fasterxml.jackson.core.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO implements com.fasterxml.jackson.core.util.oOOoooOOoo {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true),
        CHARSET_DETECTION(true);

        private final boolean _defaultState;

        oOooOoOooO(boolean z) {
            this._defaultState = z;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static int m8071oOooooOooo() {
            int mask = 0;
            for (oOooOoOooO oooooooooo : values()) {
                if (oooooooooo.mo8072oOooOoOooO()) {
                    mask |= oooooooooo.getMask();
                }
            }
            return mask;
        }

        @Override // com.fasterxml.jackson.core.util.oOOoooOOoo
        public int getMask() {
            return 1 << ordinal();
        }

        @Override // com.fasterxml.jackson.core.util.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean mo8072oOooOoOooO() {
            return this._defaultState;
        }
    }

    public oOOoooOOoo() {
        this(null);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static List m8067oOoOoOoO(List list) {
        return list == null ? list : new ArrayList(list);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m8068O000oO000o() {
        return false;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOOoooOOoo m8069O00ooO00oo(AbstractC4694O0OooO0Ooo abstractC4694O0OooO0Ooo) {
        this._objectCodec = abstractC4694O0OooO0Ooo;
        return this;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public AbstractC4694O0OooO0Ooo mo8070oOOoooOOoo() {
        return this._objectCodec;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4698O0oOOO0oOO
    /* renamed from: oOooOęoOooOၑę */
    public final int mo8044oOooOoOooO() {
        return this._factoryFeatures;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4698O0oOOO0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public C4696O0o0oO0o0o mo8045oOooooOooo() {
        return this._streamReadConstraints;
    }

    public Object readResolve() {
        return new oOOoooOOoo(this, this._objectCodec);
    }

    public oOOoooOOoo(AbstractC4694O0OooO0Ooo abstractC4694O0OooO0Ooo) {
        this.f9540O000oO000o = p294oo0O0oo0O0.oOooOoOooO.m18556oOoOoOoO();
        this._factoryFeatures = f9536O00ooO00oo;
        this._parserFeatures = f9537O0O0oO0O0o;
        this._generatorFeatures = f9538O0OOoO0OOo;
        this._rootValueSeparator = f9539O0Oo0O0Oo0;
        this._recyclerPool = O00ooO00oo.m8077oOooOoOooO();
        this._objectCodec = abstractC4694O0OooO0Ooo;
        this._quoteChar = '\"';
        this._streamReadConstraints = C4696O0o0oO0o0o.m8042oOooOoOooO();
        this._streamWriteConstraints = C4697O0oO0O0oO0.m8043oOooOoOooO();
        this._errorReportConfiguration = oOoOoOoO.m8073oOooOoOooO();
        this._generatorDecorators = null;
        this.f9541oOOoooOOoo = C6589oOooooOooo.m18565oOooOoOooO(this);
    }

    public oOOoooOOoo(oOOoooOOoo oooooooooo, AbstractC4694O0OooO0Ooo abstractC4694O0OooO0Ooo) {
        this.f9540O000oO000o = p294oo0O0oo0O0.oOooOoOooO.m18556oOoOoOoO();
        this._factoryFeatures = f9536O00ooO00oo;
        this._parserFeatures = f9537O0O0oO0O0o;
        this._generatorFeatures = f9538O0OOoO0OOo;
        this._rootValueSeparator = f9539O0Oo0O0Oo0;
        this._recyclerPool = oooooooooo._recyclerPool;
        this._objectCodec = abstractC4694O0OooO0Ooo;
        this._factoryFeatures = oooooooooo._factoryFeatures;
        this._parserFeatures = oooooooooo._parserFeatures;
        this._generatorFeatures = oooooooooo._generatorFeatures;
        this._generatorDecorators = m8067oOoOoOoO(oooooooooo._generatorDecorators);
        C4696O0o0oO0o0o c4696O0o0oO0o0o = oooooooooo._streamReadConstraints;
        Objects.requireNonNull(c4696O0o0oO0o0o);
        this._streamReadConstraints = c4696O0o0oO0o0o;
        C4697O0oO0O0oO0 c4697O0oO0O0oO0 = oooooooooo._streamWriteConstraints;
        Objects.requireNonNull(c4697O0oO0O0oO0);
        this._streamWriteConstraints = c4697O0oO0O0oO0;
        oOoOoOoO oooooooo = oooooooooo._errorReportConfiguration;
        Objects.requireNonNull(oooooooo);
        this._errorReportConfiguration = oooooooo;
        this._rootValueSeparator = oooooooooo._rootValueSeparator;
        this._maximumNonEscapedChar = oooooooooo._maximumNonEscapedChar;
        this._quoteChar = oooooooooo._quoteChar;
        this.f9541oOOoooOOoo = C6589oOooooOooo.m18565oOooOoOooO(this);
    }
}
