package com.google.firebase.sessions.settings;

import com.google.firebase.sessions.ApplicationInfo;
import kotlin.coroutines.CoroutineContext;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.settings.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5292oOooooOooo implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12991oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12992oOooooOooo;

    public C5292oOooooOooo(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        this.f12991oOooOoOooO = oooooooooo;
        this.f12992oOooooOooo = oooooooooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static RemoteSettingsFetcher m11695oOoOoOoO(ApplicationInfo applicationInfo, CoroutineContext coroutineContext) {
        return new RemoteSettingsFetcher(applicationInfo, coroutineContext);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5292oOooooOooo m11696oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        return new C5292oOooooOooo(oooooooooo, oooooooooo2);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public RemoteSettingsFetcher get() {
        return m11695oOoOoOoO((ApplicationInfo) this.f12991oOooOoOooO.get(), (CoroutineContext) this.f12992oOooooOooo.get());
    }
}
