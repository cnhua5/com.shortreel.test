package com.kwai.network.a;

import android.graphics.Path;
import androidx.annotation.Nullable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class xg implements mg {
    public final boolean a;
    public final Path.FillType b;
    public final String c;

    @Nullable
    public final xf d;

    @Nullable
    public final ag e;

    public xg(String str, boolean z, Path.FillType fillType, @Nullable xf xfVar, @Nullable ag agVar) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = xfVar;
        this.e = agVar;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new le(wdVar, chVar, this);
    }

    public Path.FillType b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    @Nullable
    public ag d() {
        return this.e;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }

    @Nullable
    public xf a() {
        return this.d;
    }
}
