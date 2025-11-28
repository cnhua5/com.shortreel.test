package com.google.firebase.sessions;

import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5277OOoOOOoO implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12804oOooOoOooO;

    public C5277OOoOOOoO(oOooOoOooO oooooooooo) {
        this.f12804oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SessionDataSerializer m11513oOoOoOoO(SessionGenerator sessionGenerator) {
        return new SessionDataSerializer(sessionGenerator);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5277OOoOOOoO m11514oOooOoOooO(oOooOoOooO oooooooooo) {
        return new C5277OOoOOOoO(oooooooooo);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SessionDataSerializer get() {
        return m11513oOoOoOoO((SessionGenerator) this.f12804oOooOoOooO.get());
    }
}
