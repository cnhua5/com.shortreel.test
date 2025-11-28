package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import org.jetbrains.annotations.Nullable;
import p067OOO0OOO0.C1084oOooooOooo;
import p067OOO0OOO0.oOoOoOoO;
import p077OOOoOOOo.oOooOoOooO;

/* loaded from: classes6.dex */
public final class u3 implements z3 {
    public final k4 a;

    public u3(@Nullable k4 k4Var) {
        this.a = k4Var;
    }

    @Override // com.kwai.network.a.z3
    public boolean a() {
        k4 k4Var = this.a;
        if (k4Var != null) {
            return k4Var.a;
        }
        return false;
    }

    @Override // com.kwai.network.a.z3
    public boolean b() {
        return this.a != null;
    }

    @Override // com.kwai.network.a.z3
    public void c() {
        k4 k4Var = this.a;
        if (k4Var != null) {
            k4Var.b = true;
        }
    }

    @Override // com.kwai.network.a.z3
    public long d() {
        KNAdInfo kNAdInfo;
        k4 k4Var = this.a;
        if (k4Var == null || (kNAdInfo = k4Var.e) == null) {
            return 0L;
        }
        return kNAdInfo.creativeId;
    }

    @Override // com.kwai.network.a.z3
    @Nullable
    public oOoOoOoO e() {
        k4 k4Var = this.a;
        if (k4Var != null) {
            return k4Var.g;
        }
        return null;
    }

    @Override // com.kwai.network.a.z3
    @Nullable
    public KNAdInfo f() {
        k4 k4Var = this.a;
        if (k4Var != null) {
            return k4Var.e;
        }
        return null;
    }

    @Override // com.kwai.network.a.z3
    @Nullable
    public String getTrackId() {
        k4 k4Var = this.a;
        if (k4Var != null) {
            return k4Var.c;
        }
        return null;
    }

    @Override // com.kwai.network.a.z3
    @Nullable
    public e3 h() {
        k4 k4Var = this.a;
        if (k4Var != null) {
            return k4Var.a();
        }
        return null;
    }

    @Override // com.kwai.network.a.z3
    @Nullable
    public oOooOoOooO i() {
        C1084oOooooOooo c1084oOooooOooo;
        k4 k4Var = this.a;
        if (k4Var == null || (c1084oOooooOooo = k4Var.f) == null) {
            return null;
        }
        return c1084oOooooOooo.m1509oOoOoOoO();
    }
}
