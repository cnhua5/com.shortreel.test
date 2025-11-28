package com.google.firebase.sessions;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p317ooOo0ooOo0.O0O0oO0O0o;
import p317ooOo0ooOo0.O0Oo0O0Oo0;
import p317ooOo0ooOo0.oOoOoOoO;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/google/firebase/sessions/EventGDTLogger;", "Lcom/google/firebase/sessions/EventGDTLoggerInterface;", "Lo0ooʛo0ooؾʛ/oOoooĚoOoooюĚ;", "LooOo0ǾooOo0পǾ/O0Oo0ũO0Oo0ಒũ;", "transportFactoryProvider", "<init>", "(Lo0ooʛo0ooؾʛ/oOoooĚoOoooюĚ;)V", "Lcom/google/firebase/sessions/SessionEvent;", "sessionEvent", "", "oOooOęoOooOၑę", "(Lcom/google/firebase/sessions/SessionEvent;)V", "value", "", "oOoOŞoOoO๓Ş", "(Lcom/google/firebase/sessions/SessionEvent;)[B", "Lo0ooʛo0ooؾʛ/oOoooĚoOoooюĚ;", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventGDTLogger implements EventGDTLoggerInterface {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6468oOooooOooo transportFactoryProvider;

    public EventGDTLogger(InterfaceC6468oOooooOooo transportFactoryProvider) {
        Intrinsics.checkNotNullParameter(transportFactoryProvider, "transportFactoryProvider");
        this.transportFactoryProvider = transportFactoryProvider;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final byte[] m11455oOoOoOoO(SessionEvent value) {
        String strMo16895oOooooOooo = SessionEvents.f12838oOooOoOooO.m11565oOoOoOoO().mo16895oOooooOooo(value);
        Intrinsics.checkNotNullExpressionValue(strMo16895oOooooOooo, "encode(...)");
        Log.d("FirebaseSessions", "Session Event Type: " + value.getEventType().name());
        byte[] bytes = strMo16895oOooooOooo.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // com.google.firebase.sessions.EventGDTLoggerInterface
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo11456oOooOoOooO(SessionEvent sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
        ((O0Oo0O0Oo0) this.transportFactoryProvider.get()).mo18848oOooOoOooO("FIREBASE_APPQUALITY_SESSION", SessionEvent.class, C6673oOooooOooo.m18980oOooooOooo("json"), new O0O0oO0O0o() { // from class: com.google.firebase.sessions.oOoOŞoOoO๓Ş
            @Override // p317ooOo0ooOo0.O0O0oO0O0o
            public final Object apply(Object obj) {
                return this.f12891oOooOoOooO.m11455oOoOoOoO((SessionEvent) obj);
            }
        }).mo18851oOooOoOooO(oOoOoOoO.m18973O00ooO00oo(sessionEvent));
    }
}
