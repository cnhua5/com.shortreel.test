package com.google.firebase.sessions;

import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.Oo0OoƃOo0Oo෦ƃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5278Oo0OoOo0Oo implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12812oOooOoOooO;

    public C5278Oo0OoOo0Oo(oOooOoOooO oooooooooo) {
        this.f12812oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SessionsActivityLifecycleCallbacks m11522oOoOoOoO(SharedSessionRepository sharedSessionRepository) {
        return new SessionsActivityLifecycleCallbacks(sharedSessionRepository);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5278Oo0OoOo0Oo m11523oOooOoOooO(oOooOoOooO oooooooooo) {
        return new C5278Oo0OoOo0Oo(oooooooooo);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SessionsActivityLifecycleCallbacks get() {
        return m11522oOoOoOoO((SharedSessionRepository) this.f12812oOooOoOooO.get());
    }
}
