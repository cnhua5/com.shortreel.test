package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.O0o00O0o00;
import com.fasterxml.jackson.databind.ser.O00ooO00oo;
import com.fasterxml.jackson.databind.ser.impl.AbstractC4743oOooooOooo;
import com.fasterxml.jackson.databind.ser.impl.oOoOoOoO;
import com.fasterxml.jackson.databind.ser.impl.oOooOoOooO;
import com.fasterxml.jackson.databind.ser.std.O0O0oO0O0o;
import java.text.DateFormat;

/* renamed from: com.fasterxml.jackson.databind.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class Oo00oOo00o extends oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final AbstractC4709O0oO0O0oO0 f9684O000oO000o = new oOooOoOooO("Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)");

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final AbstractC4709O0oO0O0oO0 f9685O00ooO00oo = new oOoOoOoO();
    protected DateFormat _dateFormat;
    protected AbstractC4709O0oO0O0oO0 _keySerializer;
    protected final AbstractC4743oOooooOooo _knownSerializers;
    protected AbstractC4709O0oO0O0oO0 _unknownTypeSerializer = f9685O00ooO00oo;
    protected AbstractC4709O0oO0O0oO0 _nullValueSerializer = O0O0oO0O0o.f9798O000oO000o;
    protected AbstractC4709O0oO0O0oO0 _nullKeySerializer = f9684O000oO000o;
    protected final OOo0OOo0 _config = null;
    protected final com.fasterxml.jackson.databind.ser.O0O0oO0O0o _serializerFactory = null;
    protected final O00ooO00oo _serializerCache = new O00ooO00oo();
    protected final Class<?> _serializationView = null;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient O0o00O0o00 f9686oOOoooOOoo = null;
    protected final boolean _stdNullValueSerializer = true;
}
