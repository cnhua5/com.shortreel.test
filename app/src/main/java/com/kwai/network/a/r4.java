package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import org.jetbrains.annotations.Nullable;
import p088OOoOOOoO.C1123oOooooOooo;
import p088OOoOOOoO.oOoOoOoO;
import p275oOo0oOo0.oOooOoOooO;

/* loaded from: classes6.dex */
public final class r4 implements w4 {
    public final i5 a;

    public r4(@Nullable i5 i5Var) {
        this.a = i5Var;
    }

    @Override // com.kwai.network.a.w4
    public boolean a() {
        i5 i5Var = this.a;
        if (i5Var != null) {
            return i5Var.a;
        }
        return false;
    }

    @Override // com.kwai.network.a.w4
    public boolean b() {
        return this.a != null;
    }

    @Override // com.kwai.network.a.w4
    public void c() {
        i5 i5Var = this.a;
        if (i5Var != null) {
            i5Var.b = true;
        }
    }

    @Override // com.kwai.network.a.w4
    public long d() {
        KNAdInfo kNAdInfo;
        i5 i5Var = this.a;
        if (i5Var == null || (kNAdInfo = i5Var.e) == null) {
            return 0L;
        }
        return kNAdInfo.creativeId;
    }

    @Override // com.kwai.network.a.w4
    @Nullable
    public oOooOoOooO g() {
        C1123oOooooOooo c1123oOooooOooo;
        i5 i5Var = this.a;
        if (i5Var == null || (c1123oOooooOooo = i5Var.f) == null) {
            return null;
        }
        return c1123oOooooOooo.m1876oOoOoOoO();
    }

    @Override // com.kwai.network.a.w4
    @Nullable
    public String getTrackId() {
        i5 i5Var = this.a;
        if (i5Var != null) {
            return i5Var.c;
        }
        return null;
    }

    @Override // com.kwai.network.a.w4
    @Nullable
    public e3 j() {
        i5 i5Var = this.a;
        if (i5Var != null) {
            return i5Var.a();
        }
        return null;
    }

    @Override // com.kwai.network.a.w4
    @Nullable
    public KNAdInfo k() {
        i5 i5Var = this.a;
        if (i5Var != null) {
            return i5Var.e;
        }
        return null;
    }

    @Override // com.kwai.network.a.w4
    @Nullable
    public oOoOoOoO l() {
        i5 i5Var = this.a;
        if (i5Var != null) {
            return i5Var.g;
        }
        return null;
    }
}
