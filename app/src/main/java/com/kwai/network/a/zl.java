package com.kwai.network.a;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.wl;

/* loaded from: classes6.dex */
public class zl extends dm<gl> {
    public zl(@NonNull wl.b<gl> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
        tl tlVar = this.b;
        int i3 = this.c.f.f;
        tlVar.a = aa.a(i3, i3, i);
        tl tlVar2 = this.b;
        int i4 = this.c.f.e;
        tlVar2.b = aa.a(i4, i4, i2);
        tl tlVar3 = this.b;
        tlVar3.a = aa.b(tlVar3.a, this.c.f.h);
        tl tlVar4 = this.b;
        tlVar4.b = aa.b(tlVar4.b, this.c.f.g);
    }

    @Override // com.kwai.network.a.wl
    public void f() {
    }

    @Override // com.kwai.network.a.dm
    @Nullable
    public View k() {
        return null;
    }
}
