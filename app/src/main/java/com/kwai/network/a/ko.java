package com.kwai.network.a;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class ko<T> extends eo<T> {

    @NonNull
    public final Class<T> c;

    public ko(@NonNull bo boVar, @NonNull Class<T> cls, @NonNull T t) {
        super(boVar, t);
        this.c = cls;
    }

    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        this.a.c.a(this.c, this.b);
        return true;
    }
}
