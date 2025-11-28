package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.AbstractC4706O0OooO0Ooo;
import com.fasterxml.jackson.databind.O0o00O0o00;
import com.fasterxml.jackson.databind.util.O00ooO00oo;
import com.fasterxml.jackson.databind.util.O0OOoO0OOo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.fasterxml.jackson.databind.deser.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o implements Serializable {
    private static final long serialVersionUID = 1;
    protected final O0OOoO0OOo _cachedDeserializers;
    protected final HashMap<AbstractC4706O0OooO0Ooo, O0o00O0o00> _incompleteDeserializers;
    private final ReentrantLock _incompleteDeserializersLock;

    public O000oO000o() {
        this(2000);
    }

    public Object writeReplace() {
        this._incompleteDeserializers.clear();
        return this;
    }

    public O000oO000o(int i) {
        this(new O00ooO00oo(Math.min(64, i >> 2), i));
    }

    public O000oO000o(O0OOoO0OOo o0OOoO0OOo) {
        this._incompleteDeserializers = new HashMap<>(8);
        this._incompleteDeserializersLock = new ReentrantLock();
        this._cachedDeserializers = o0OOoO0OOo;
    }
}
