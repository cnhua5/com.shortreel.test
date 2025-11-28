package com.google.firebase.sessions;

import com.google.firebase.sessions.settings.SessionsSettings;
import kotlin.coroutines.CoroutineContext;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;
import p256oOO0oOO0.O000oO000o;

/* renamed from: com.google.firebase.sessions.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5275O0oo0O0oo0 implements InterfaceC0875oOooooOooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f12795oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f12796oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12797oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12798oOooooOooo;

    public C5275O0oo0O0oo0(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4) {
        this.f12797oOooOoOooO = oooooooooo;
        this.f12798oOooooOooo = oooooooooo2;
        this.f12796oOoOoOoO = oooooooooo3;
        this.f12795oOOoooOOoo = oooooooooo4;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static FirebaseSessions m11507oOoOoOoO(O000oO000o o000oO000o, SessionsSettings sessionsSettings, CoroutineContext coroutineContext, SessionsActivityLifecycleCallbacks sessionsActivityLifecycleCallbacks) {
        return new FirebaseSessions(o000oO000o, sessionsSettings, coroutineContext, sessionsActivityLifecycleCallbacks);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5275O0oo0O0oo0 m11508oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4) {
        return new C5275O0oo0O0oo0(oooooooooo, oooooooooo2, oooooooooo3, oooooooooo4);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public FirebaseSessions get() {
        return m11507oOoOoOoO((O000oO000o) this.f12797oOooOoOooO.get(), (SessionsSettings) this.f12798oOooooOooo.get(), (CoroutineContext) this.f12796oOoOoOoO.get(), (SessionsActivityLifecycleCallbacks) this.f12795oOOoooOOoo.get());
    }
}
