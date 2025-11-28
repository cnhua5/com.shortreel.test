package com.google.firebase.sessions.settings;

import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.TimeProvider;
import kotlin.coroutines.CoroutineContext;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.settings.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O000oO000o implements InterfaceC0875oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f12960oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12961oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12962oOooooOooo;

    public O000oO000o(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3) {
        this.f12961oOooOoOooO = oooooooooo;
        this.f12962oOooooOooo = oooooooooo2;
        this.f12960oOoOoOoO = oooooooooo3;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SettingsCacheImpl m11650oOoOoOoO(CoroutineContext coroutineContext, TimeProvider timeProvider, DataStore dataStore) {
        return new SettingsCacheImpl(coroutineContext, timeProvider, dataStore);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m11651oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3) {
        return new O000oO000o(oooooooooo, oooooooooo2, oooooooooo3);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SettingsCacheImpl get() {
        return m11650oOoOoOoO((CoroutineContext) this.f12961oOooOoOooO.get(), (TimeProvider) this.f12962oOooooOooo.get(), (DataStore) this.f12960oOoOoOoO.get());
    }
}
