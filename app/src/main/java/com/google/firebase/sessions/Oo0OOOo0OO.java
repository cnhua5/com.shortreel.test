package com.google.firebase.sessions;

import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class Oo0OOOo0OO implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12810oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12811oOooooOooo;

    public Oo0OOOo0OO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        this.f12810oOooOoOooO = oooooooooo;
        this.f12811oOooooOooo = oooooooooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SessionGenerator m11519oOoOoOoO(TimeProvider timeProvider, UuidGenerator uuidGenerator) {
        return new SessionGenerator(timeProvider, uuidGenerator);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Oo0OOOo0OO m11520oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        return new Oo0OOOo0OO(oooooooooo, oooooooooo2);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SessionGenerator get() {
        return m11519oOoOoOoO((TimeProvider) this.f12810oOooOoOooO.get(), (UuidGenerator) this.f12811oOooooOooo.get());
    }
}
