package com.airbnb.lottie;

import java.util.Arrays;

/* renamed from: com.airbnb.lottie.o000ơo000ࠦơ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class o000o000 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f7174oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Throwable f7175oOooooOooo;

    public o000o000(Object obj) {
        this.f7174oOooOoOooO = obj;
        this.f7175oOooooOooo = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o000o000)) {
            return false;
        }
        o000o000 o000o000Var = (o000o000) obj;
        if (m6129oOooooOooo() != null && m6129oOooooOooo().equals(o000o000Var.m6129oOooooOooo())) {
            return true;
        }
        if (m6128oOooOoOooO() == null || o000o000Var.m6128oOooOoOooO() == null) {
            return false;
        }
        return m6128oOooOoOooO().toString().equals(m6128oOooOoOooO().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m6129oOooooOooo(), m6128oOooOoOooO()});
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Throwable m6128oOooOoOooO() {
        return this.f7175oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Object m6129oOooooOooo() {
        return this.f7174oOooOoOooO;
    }

    public o000o000(Throwable th) {
        this.f7175oOooooOooo = th;
        this.f7174oOooOoOooO = null;
    }
}
