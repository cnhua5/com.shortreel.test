package com.google.firebase.sessions;

import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.settings.SessionsSettings;
import kotlin.coroutines.CoroutineContext;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class Oo0o0Oo0o0 implements InterfaceC0875oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f12813O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final oOooOoOooO f12814O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final oOooOoOooO f12815O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f12816oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f12817oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12818oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12819oOooooOooo;

    public Oo0o0Oo0o0(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4, oOooOoOooO oooooooooo5, oOooOoOooO oooooooooo6, oOooOoOooO oooooooooo7) {
        this.f12818oOooOoOooO = oooooooooo;
        this.f12819oOooooOooo = oooooooooo2;
        this.f12817oOoOoOoO = oooooooooo3;
        this.f12816oOOoooOOoo = oooooooooo4;
        this.f12813O000oO000o = oooooooooo5;
        this.f12814O00ooO00oo = oooooooooo6;
        this.f12815O0O0oO0O0o = oooooooooo7;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SharedSessionRepositoryImpl m11525oOoOoOoO(SessionsSettings sessionsSettings, SessionGenerator sessionGenerator, SessionFirelogPublisher sessionFirelogPublisher, TimeProvider timeProvider, DataStore dataStore, ProcessDataManager processDataManager, CoroutineContext coroutineContext) {
        return new SharedSessionRepositoryImpl(sessionsSettings, sessionGenerator, sessionFirelogPublisher, timeProvider, dataStore, processDataManager, coroutineContext);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Oo0o0Oo0o0 m11526oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3, oOooOoOooO oooooooooo4, oOooOoOooO oooooooooo5, oOooOoOooO oooooooooo6, oOooOoOooO oooooooooo7) {
        return new Oo0o0Oo0o0(oooooooooo, oooooooooo2, oooooooooo3, oooooooooo4, oooooooooo5, oooooooooo6, oooooooooo7);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public SharedSessionRepositoryImpl get() {
        return m11525oOoOoOoO((SessionsSettings) this.f12818oOooOoOooO.get(), (SessionGenerator) this.f12819oOooooOooo.get(), (SessionFirelogPublisher) this.f12817oOoOoOoO.get(), (TimeProvider) this.f12816oOOoooOOoo.get(), (DataStore) this.f12813O000oO000o.get(), (ProcessDataManager) this.f12814O00ooO00oo.get(), (CoroutineContext) this.f12815O0O0oO0O0o.get());
    }
}
