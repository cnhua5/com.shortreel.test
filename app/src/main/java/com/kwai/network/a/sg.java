package com.kwai.network.a;

import androidx.annotation.Nullable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class sg implements mg {
    public final String a;
    public final a b;

    public enum a {
        Merge,
        Add,
        Subtract,
        Intersect,
        ExcludeIntersections
    }

    public sg(String str, a aVar) {
        this.a = str;
        this.b = aVar;
    }

    @Override // com.kwai.network.a.mg
    @Nullable
    public he a(wd wdVar, ch chVar) {
        wdVar.getClass();
        rd.d("Animation contains merge paths but they are disabled.");
        return null;
    }

    public String toString() {
        return "MergePaths{mode=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
