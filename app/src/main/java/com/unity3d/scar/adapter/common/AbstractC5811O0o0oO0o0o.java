package com.unity3d.scar.adapter.common;

/* renamed from: com.unity3d.scar.adapter.common.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC5811O0o0oO0o0o implements InterfaceC5809O0OooO0Ooo {
    protected String _description;
    protected Object[] _errorArguments;
    private Enum _errorCategory;

    public AbstractC5811O0o0oO0o0o(Enum r1, String str, Object... objArr) {
        this._errorCategory = r1;
        this._description = str;
        this._errorArguments = objArr;
    }

    public int getCode() {
        return -1;
    }

    public String getDescription() {
        return this._description;
    }

    public abstract String getDomain();

    public Object[] getErrorArguments() {
        return this._errorArguments;
    }

    public Enum<?> getErrorCategory() {
        return this._errorCategory;
    }
}
