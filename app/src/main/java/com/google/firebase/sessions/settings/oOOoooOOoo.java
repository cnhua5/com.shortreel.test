package com.google.firebase.sessions.settings;

import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.settings.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes5.dex */
public final class oOOoooOOoo implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12983oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12984oOooooOooo;

    public oOOoooOOoo(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        this.f12983oOooOoOooO = oooooooooo;
        this.f12984oOooooOooo = oooooooooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SessionsSettings m11686oOoOoOoO(SettingsProvider settingsProvider, SettingsProvider settingsProvider2) {
        return new SessionsSettings(settingsProvider, settingsProvider2);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOOoooOOoo m11687oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        return new oOOoooOOoo(oooooooooo, oooooooooo2);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SessionsSettings get() {
        return m11686oOoOoOoO((SettingsProvider) this.f12983oOooOoOooO.get(), (SettingsProvider) this.f12984oOooooOooo.get());
    }
}
