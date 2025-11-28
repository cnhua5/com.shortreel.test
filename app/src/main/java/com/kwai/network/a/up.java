package com.kwai.network.a;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class up extends tp {

    @Nullable
    public dk i;

    public up(@NonNull bo boVar, @NonNull p1 p1Var) {
        super(boVar, p1Var);
    }

    @Override // com.kwai.network.a.sp
    public void a(@NonNull dk dkVar, View view) {
        this.i = dkVar;
        this.c = view;
        this.b.removeAllViews();
    }

    @Override // com.kwai.network.a.sp
    @Nullable
    public View b(int i) {
        wl<?> wlVar;
        bl blVarA;
        dk dkVar = this.i;
        if (dkVar == null || (wlVar = dkVar.b) == null || (blVarA = aa.a(i, wlVar)) == null) {
            return null;
        }
        return blVarA.d();
    }

    @Override // com.kwai.network.a.sp
    @Nullable
    public bl c(int i) {
        wl<?> wlVar;
        dk dkVar = this.i;
        if (dkVar == null || (wlVar = dkVar.b) == null) {
            return null;
        }
        return aa.a(i, wlVar);
    }

    @Override // com.kwai.network.a.sp
    public void d() {
        this.i = null;
        this.c = null;
        this.b.removeAllViews();
    }

    @Override // com.kwai.network.a.sp
    public int f() {
        wl<?> wlVar;
        if (this.i == null) {
            q();
        }
        dk dkVar = this.i;
        if (dkVar == null || (wlVar = dkVar.b) == null) {
            return 0;
        }
        return aa.a(wlVar.b, wlVar.c.a.c).a;
    }

    @Override // com.kwai.network.a.sp
    @Nullable
    public b3 g() {
        b3 b3Var;
        n1 n1Var = this.e.b;
        if (n1Var == null || (b3Var = n1Var.a) == null) {
            return null;
        }
        return b3Var;
    }

    @Override // com.kwai.network.a.sp
    @Nullable
    public dk j() {
        return this.i;
    }
}
