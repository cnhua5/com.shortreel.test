package com.google.firebase.sessions.settings;

import android.content.Context;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.settings.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5291oOooOoOooO implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12990oOooOoOooO;

    public C5291oOooOoOooO(oOooOoOooO oooooooooo) {
        this.f12990oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static LocalOverrideSettings m11692oOoOoOoO(Context context) {
        return new LocalOverrideSettings(context);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5291oOooOoOooO m11693oOooOoOooO(oOooOoOooO oooooooooo) {
        return new C5291oOooOoOooO(oooooooooo);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LocalOverrideSettings get() {
        return m11692oOoOoOoO((Context) this.f12990oOooOoOooO.get());
    }
}
