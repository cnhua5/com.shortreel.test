package com.kwai.network.a;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class vg implements mg {
    public final String a;
    public final yf b;
    public final yf c;
    public final ig d;

    public vg(String str, yf yfVar, yf yfVar2, ig igVar) {
        this.a = str;
        this.b = yfVar;
        this.c = yfVar2;
        this.d = igVar;
    }

    @Override // com.kwai.network.a.mg
    @Nullable
    public he a(wd wdVar, ch chVar) {
        return new te(wdVar, chVar, this);
    }

    public String b() {
        return this.a;
    }

    public yf c() {
        return this.c;
    }

    public ig d() {
        return this.d;
    }

    public yf a() {
        return this.b;
    }
}
