package com.fasterxml.jackson.core;

import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.core.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4696O0o0oO0o0o implements Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static C4696O0o0oO0o0o f9509oOOoooOOoo = new C4696O0o0oO0o0o(1000, -1, 1000, 20000000, 50000);
    private static final long serialVersionUID = 1;
    protected final long _maxDocLen;
    protected final int _maxNameLen;
    protected final int _maxNestingDepth;
    protected final int _maxNumLen;
    protected final int _maxStringLen;
    protected final long _maxTokenCount;

    public C4696O0o0oO0o0o(int i, long j, int i2, int i3, int i4) {
        this(i, j, i2, i3, i4, -1L);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C4696O0o0oO0o0o m8042oOooOoOooO() {
        return f9509oOOoooOOoo;
    }

    public C4696O0o0oO0o0o(int i, long j, int i2, int i3, int i4, long j2) {
        this._maxNestingDepth = i;
        this._maxDocLen = j;
        this._maxNumLen = i2;
        this._maxStringLen = i3;
        this._maxNameLen = i4;
        this._maxTokenCount = j2;
    }
}
