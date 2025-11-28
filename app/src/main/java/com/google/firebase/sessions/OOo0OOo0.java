package com.google.firebase.sessions;

import android.content.Context;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes5.dex */
public final class OOo0OOo0 implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12802oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12803oOooooOooo;

    public OOo0OOo0(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        this.f12802oOooOoOooO = oooooooooo;
        this.f12803oOooooOooo = oooooooooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ProcessDataManagerImpl m11510oOoOoOoO(Context context, UuidGenerator uuidGenerator) {
        return new ProcessDataManagerImpl(context, uuidGenerator);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static OOo0OOo0 m11511oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        return new OOo0OOo0(oooooooooo, oooooooooo2);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ProcessDataManagerImpl get() {
        return m11510oOoOoOoO((Context) this.f12802oOooOoOooO.get(), (UuidGenerator) this.f12803oOooooOooo.get());
    }
}
