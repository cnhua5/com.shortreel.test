package com.google.firebase.sessions;

import com.google.firebase.sessions.settings.SessionsSettings;
import kotlin.coroutines.CoroutineContext;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p134OoOOOoOO.O0O0oO0O0o;
import p144OoOoOoOo.oOooOoOooO;
import p256oOO0oOO0.O000oO000o;

/* renamed from: com.google.firebase.sessions.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class Oo00oOo00o implements InterfaceC0875oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f12805O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f12806oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f12807oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12808oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12809oOooooOooo;

    public Oo00oOo00o(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4, oOooOoOooO oooooooooo5) {
        this.f12808oOooOoOooO = oooooooooo;
        this.f12809oOooooOooo = oooooooooo2;
        this.f12807oOoOoOoO = oooooooooo3;
        this.f12806oOOoooOOoo = oooooooooo4;
        this.f12805O000oO000o = oooooooooo5;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SessionFirelogPublisherImpl m11516oOoOoOoO(O000oO000o o000oO000o, O0O0oO0O0o o0O0oO0O0o, SessionsSettings sessionsSettings, EventGDTLoggerInterface eventGDTLoggerInterface, CoroutineContext coroutineContext) {
        return new SessionFirelogPublisherImpl(o000oO000o, o0O0oO0O0o, sessionsSettings, eventGDTLoggerInterface, coroutineContext);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Oo00oOo00o m11517oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4, oOooOoOooO oooooooooo5) {
        return new Oo00oOo00o(oooooooooo, oooooooooo2, oooooooooo3, oooooooooo4, oooooooooo5);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SessionFirelogPublisherImpl get() {
        return m11516oOoOoOoO((O000oO000o) this.f12808oOooOoOooO.get(), (O0O0oO0O0o) this.f12809oOooooOooo.get(), (SessionsSettings) this.f12807oOoOoOoO.get(), (EventGDTLoggerInterface) this.f12806oOOoooOOoo.get(), (CoroutineContext) this.f12805O000oO000o.get());
    }
}
