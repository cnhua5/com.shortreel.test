package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.core.C4702oOooOoOooO;
import com.fasterxml.jackson.databind.AbstractC4742oOooooOooo;
import com.fasterxml.jackson.databind.O0OOoO0OOo;
import com.fasterxml.jackson.databind.OOOoOOOo;
import com.fasterxml.jackson.databind.introspect.AbstractC4737oOooOoOooO;
import com.fasterxml.jackson.databind.introspect.O0o00O0o00;
import com.fasterxml.jackson.databind.type.O000oO000o;
import j$.util.DesugarTimeZone;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;
import p301oo0oooo0oo.oOoOoOoO;
import p301oo0oooo0oo.oOooOoOooO;

/* renamed from: com.fasterxml.jackson.databind.cfg.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4726oOooOoOooO implements Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final TimeZone f9742oOOoooOOoo = DesugarTimeZone.getTimeZone("UTC");
    private static final long serialVersionUID = 1;
    protected final AbstractC4737oOooOoOooO _accessorNaming;
    protected final AbstractC4742oOooooOooo _annotationIntrospector;
    protected final InterfaceC4727oOooooOooo _cacheProvider;
    protected final O0o00O0o00 _classIntrospector;
    protected final DateFormat _dateFormat;
    protected final C4702oOooOoOooO _defaultBase64;
    protected final O0OOoO0OOo _enumNamingStrategy;
    protected final AbstractC4722O0oOoO0oOo _handlerInstantiator;
    protected final Locale _locale;
    protected final OOOoOOOo _propertyNamingStrategy;
    protected final TimeZone _timeZone;
    protected final O000oO000o _typeFactory;
    protected final oOoOoOoO _typeResolverBuilder;
    protected final oOooOoOooO _typeValidator;

    public C4726oOooOoOooO(O0o00O0o00 o0o00O0o00, AbstractC4742oOooooOooo abstractC4742oOooooOooo, OOOoOOOo oOOoOOOo, O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, oOoOoOoO oooooooo, DateFormat dateFormat, AbstractC4722O0oOoO0oOo abstractC4722O0oOoO0oOo, Locale locale, TimeZone timeZone, C4702oOooOoOooO c4702oOooOoOooO, oOooOoOooO oooooooooo, AbstractC4737oOooOoOooO abstractC4737oOooOoOooO, InterfaceC4727oOooooOooo interfaceC4727oOooooOooo) {
        this._classIntrospector = o0o00O0o00;
        this._annotationIntrospector = abstractC4742oOooooOooo;
        this._propertyNamingStrategy = oOOoOOOo;
        this._typeFactory = o000oO000o;
        this._dateFormat = dateFormat;
        this._locale = locale;
        this._timeZone = timeZone;
        this._defaultBase64 = c4702oOooOoOooO;
        this._typeValidator = oooooooooo;
        this._accessorNaming = abstractC4737oOooOoOooO;
        this._cacheProvider = interfaceC4727oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public AbstractC4742oOooooOooo m8118oOooOoOooO() {
        return this._annotationIntrospector;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C4726oOooOoOooO m8119oOooooOooo(O0o00O0o00 o0o00O0o00) {
        return this._classIntrospector == o0o00O0o00 ? this : new C4726oOooOoOooO(o0o00O0o00, this._annotationIntrospector, this._propertyNamingStrategy, null, this._typeFactory, null, this._dateFormat, null, this._locale, this._timeZone, this._defaultBase64, this._typeValidator, this._accessorNaming, this._cacheProvider);
    }
}
