package com.google.firebase.sessions.settings;

import com.google.firebase.sessions.ApplicationInfo;
import com.google.firebase.sessions.TimeProvider;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p134OoOOOoOO.O0O0oO0O0o;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.settings.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public final class oOoOoOoO implements InterfaceC0875oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f12985O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f12986oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f12987oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12988oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12989oOooooOooo;

    public oOoOoOoO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4, oOooOoOooO oooooooooo5) {
        this.f12988oOooOoOooO = oooooooooo;
        this.f12989oOooooOooo = oooooooooo2;
        this.f12987oOoOoOoO = oooooooooo3;
        this.f12986oOOoooOOoo = oooooooooo4;
        this.f12985O000oO000o = oooooooooo5;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static RemoteSettings m11689oOoOoOoO(TimeProvider timeProvider, O0O0oO0O0o o0O0oO0O0o, ApplicationInfo applicationInfo, CrashlyticsSettingsFetcher crashlyticsSettingsFetcher, SettingsCache settingsCache) {
        return new RemoteSettings(timeProvider, o0O0oO0O0o, applicationInfo, crashlyticsSettingsFetcher, settingsCache);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOoOoOoO m11690oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4, oOooOoOooO oooooooooo5) {
        return new oOoOoOoO(oooooooooo, oooooooooo2, oooooooooo3, oooooooooo4, oooooooooo5);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public RemoteSettings get() {
        return m11689oOoOoOoO((TimeProvider) this.f12988oOooOoOooO.get(), (O0O0oO0O0o) this.f12989oOooooOooo.get(), (ApplicationInfo) this.f12987oOoOoOoO.get(), (CrashlyticsSettingsFetcher) this.f12986oOOoooOOoo.get(), (SettingsCache) this.f12985O000oO000o.get());
    }
}
