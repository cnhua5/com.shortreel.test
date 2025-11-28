package com.fasterxml.jackson.databind.ser.std;

import java.text.DateFormat;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.fasterxml.jackson.databind.ser.std.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o extends O0o00O0o00 {
    protected final DateFormat _customFormat;
    protected final AtomicReference<DateFormat> _reusedCustomFormat;
    protected final Boolean _useTimestamp;

    public O000oO000o(Class cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        this._useTimestamp = bool;
        this._customFormat = dateFormat;
        this._reusedCustomFormat = dateFormat == null ? null : new AtomicReference<>();
    }
}
