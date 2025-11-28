package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.AbstractC4694O0OooO0Ooo;
import com.fasterxml.jackson.core.AbstractC4703oOooooOooo;
import com.fasterxml.jackson.databind.cfg.C4718O0o0OO0o0O;
import com.fasterxml.jackson.databind.cfg.C4719O0o0oO0o0o;
import com.fasterxml.jackson.databind.cfg.C4726oOooOoOooO;
import com.fasterxml.jackson.databind.cfg.O000oO000o;
import com.fasterxml.jackson.databind.cfg.O0Oo0O0Oo0;
import com.fasterxml.jackson.databind.deser.C4729oOooooOooo;
import com.fasterxml.jackson.databind.deser.oOOoooOOoo;
import com.fasterxml.jackson.databind.introspect.C4730O0OooO0Ooo;
import com.fasterxml.jackson.databind.introspect.C4732O0o0oO0o0o;
import com.fasterxml.jackson.databind.introspect.C4733O0oO0O0oO0;
import com.fasterxml.jackson.databind.introspect.C4735O0oOoO0oOo;
import com.fasterxml.jackson.databind.introspect.O0o00O0o00;
import com.fasterxml.jackson.databind.jsontype.impl.C4739oOooooOooo;
import com.fasterxml.jackson.databind.jsontype.impl.oOooOoOooO;
import com.fasterxml.jackson.databind.ser.C4745oOooooOooo;
import com.fasterxml.jackson.databind.ser.O0O0oO0O0o;
import com.fasterxml.jackson.databind.ser.oOOoooOOoo;
import com.fasterxml.jackson.databind.util.C4760O0OooO0Ooo;
import java.io.Serializable;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p301oo0oooo0oo.AbstractC6594oOooooOooo;

/* renamed from: com.fasterxml.jackson.databind.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0ooO0oo extends AbstractC4694O0OooO0Ooo implements Serializable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final C4726oOooOoOooO f9646O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final AbstractC4742oOooooOooo f9647oOOoooOOoo;
    private static final long serialVersionUID = 2;
    protected final O000oO000o _coercionConfigs;
    protected final O0Oo0O0Oo0 _configOverrides;
    protected O000oO000o _deserializationConfig;
    protected oOOoooOOoo _deserializationContext;
    protected O0Oo0O0Oo0 _injectableValues;
    protected final com.fasterxml.jackson.core.oOOoooOOoo _jsonFactory;
    protected C4735O0oOoO0oOo _mixIns;
    protected Set<Object> _registeredModuleTypes;
    protected final ConcurrentHashMap<AbstractC4706O0OooO0Ooo, O0o00O0o00> _rootDeserializers;
    protected OOo0OOo0 _serializationConfig;
    protected O0O0oO0O0o _serializerFactory;
    protected com.fasterxml.jackson.databind.ser.oOOoooOOoo _serializerProvider;
    protected AbstractC6594oOooooOooo _subtypeResolver;
    protected com.fasterxml.jackson.databind.type.O000oO000o _typeFactory;

    static {
        C4733O0oO0O0oO0 c4733O0oO0O0oO0 = new C4733O0oO0O0oO0();
        f9647oOOoooOOoo = c4733O0oO0O0oO0;
        f9646O000oO000o = new C4726oOooOoOooO(null, c4733O0oO0O0oO0, null, null, com.fasterxml.jackson.databind.type.O000oO000o.m8127oOooOoOooO(), null, C4760O0OooO0Ooo.f9857O0o0oO0o0o, null, Locale.getDefault(), null, AbstractC4703oOooooOooo.m8075oOooOoOooO(), oOooOoOooO.f9791oOOoooOOoo, new C4732O0o0oO0o0o(), C4719O0o0oO0o0o.m8112oOooOoOooO());
    }

    public O0ooO0oo() {
        this(null, null, null);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public O0ooO0oo m8103oOooOoOooO(EnumC4711O0oOoO0oOo enumC4711O0oOoO0oOo, boolean z) {
        this._serializationConfig = (OOo0OOo0) (z ? this._serializationConfig.m8113O000oO000o(enumC4711O0oOoO0oOo) : this._serializationConfig.m8114O00ooO00oo(enumC4711O0oOoO0oOo));
        this._deserializationConfig = (O000oO000o) (z ? this._deserializationConfig.m8113O000oO000o(enumC4711O0oOoO0oOo) : this._deserializationConfig.m8114O00ooO00oo(enumC4711O0oOoO0oOo));
        return this;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0o00O0o00 m8104oOooooOooo() {
        return new C4730O0OooO0Ooo();
    }

    public O0ooO0oo(com.fasterxml.jackson.core.oOOoooOOoo oooooooooo) {
        this(oooooooooo, null, null);
    }

    public O0ooO0oo(com.fasterxml.jackson.core.oOOoooOOoo oooooooooo, com.fasterxml.jackson.databind.ser.oOOoooOOoo oooooooooo2, oOOoooOOoo oooooooooo3) {
        this._rootDeserializers = new ConcurrentHashMap<>(64, 0.6f, 2);
        if (oooooooooo == null) {
            this._jsonFactory = new C4712O0oo0O0oo0(this);
        } else {
            this._jsonFactory = oooooooooo;
            if (oooooooooo.mo8070oOOoooOOoo() == null) {
                oooooooooo.m8069O00ooO00oo(this);
            }
        }
        this._subtypeResolver = new C4739oOooooOooo();
        com.fasterxml.jackson.databind.util.O0Oo0O0Oo0 o0Oo0O0Oo0 = new com.fasterxml.jackson.databind.util.O0Oo0O0Oo0();
        this._typeFactory = com.fasterxml.jackson.databind.type.O000oO000o.m8127oOooOoOooO();
        C4735O0oOoO0oOo c4735O0oOoO0oOo = new C4735O0oOoO0oOo(null);
        this._mixIns = c4735O0oOoO0oOo;
        C4726oOooOoOooO c4726oOooOoOooOM8119oOooooOooo = f9646O000oO000o.m8119oOooooOooo(m8104oOooooOooo());
        O0Oo0O0Oo0 o0Oo0O0Oo02 = new O0Oo0O0Oo0();
        this._configOverrides = o0Oo0O0Oo02;
        O000oO000o o000oO000o = new O000oO000o();
        this._coercionConfigs = o000oO000o;
        this._serializationConfig = new OOo0OOo0(c4726oOooOoOooOM8119oOooooOooo, this._subtypeResolver, c4735O0oOoO0oOo, o0Oo0O0Oo0, o0Oo0O0Oo02, C4718O0o0OO0o0O.m8109oOooOoOooO());
        this._deserializationConfig = new O000oO000o(c4726oOooOoOooOM8119oOooooOooo, this._subtypeResolver, c4735O0oOoO0oOo, o0Oo0O0Oo0, o0Oo0O0Oo02, o000oO000o, C4718O0o0OO0o0O.m8109oOooOoOooO());
        boolean zM8068O000oO000o = this._jsonFactory.m8068O000oO000o();
        OOo0OOo0 oOo0OOo0 = this._serializationConfig;
        EnumC4711O0oOoO0oOo enumC4711O0oOoO0oOo = EnumC4711O0oOoO0oOo.SORT_PROPERTIES_ALPHABETICALLY;
        if (oOo0OOo0.m8116oOoOoOoO(enumC4711O0oOoO0oOo) ^ zM8068O000oO000o) {
            m8103oOooOoOooO(enumC4711O0oOoO0oOo, zM8068O000oO000o);
        }
        this._serializerProvider = oooooooooo2 == null ? new oOOoooOOoo.oOooOoOooO() : oooooooooo2;
        this._deserializationContext = oooooooooo3 == null ? new oOOoooOOoo.oOooOoOooO(C4729oOooooOooo.f9751O0o0OO0o0O) : oooooooooo3;
        this._serializerFactory = C4745oOooooOooo.f9797O00ooO00oo;
    }
}
