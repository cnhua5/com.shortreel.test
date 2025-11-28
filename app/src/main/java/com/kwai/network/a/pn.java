package com.kwai.network.a;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.kwai.network.a.bl;

/* loaded from: classes6.dex */
public final class pn implements bl.a {
    public final /* synthetic */ tl a;
    public final /* synthetic */ sl b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Rect d;

    public pn(tl tlVar, sl slVar, float f, Rect rect) {
        this.a = tlVar;
        this.b = slVar;
        this.c = f;
        this.d = rect;
    }

    @Override // com.kwai.network.a.bl.a
    @NonNull
    public tl a() {
        return aa.a(this.a, this.b);
    }

    @Override // com.kwai.network.a.bl.a
    public float b() {
        return this.c;
    }

    @Override // com.kwai.network.a.bl.a
    @NonNull
    public Rect c() {
        return aa.a(this.d, this.b);
    }
}
