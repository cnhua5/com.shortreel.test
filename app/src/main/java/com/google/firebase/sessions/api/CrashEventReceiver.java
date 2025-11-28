package com.google.firebase.sessions.api;

import com.google.firebase.sessions.SharedSessionRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R(\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b\u0005\u0010\u0007\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/sessions/api/CrashEventReceiver;", "", "<init>", "()V", "", "oOoooĚoOoooюĚ", "Lcom/google/firebase/sessions/SharedSessionRepository;", "Lcom/google/firebase/sessions/SharedSessionRepository;", "oOooOęoOooOၑę", "()Lcom/google/firebase/sessions/SharedSessionRepository;", "oOoOŞoOoO๓Ş", "(Lcom/google/firebase/sessions/SharedSessionRepository;)V", "getSharedSessionRepository$com_google_firebase_firebase_sessions$annotations", "sharedSessionRepository", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CrashEventReceiver {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final CrashEventReceiver f12878oOooOoOooO = new CrashEventReceiver();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public static SharedSessionRepository sharedSessionRepository;

    private CrashEventReceiver() {
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final void m11613oOooooOooo() {
        try {
            if (sharedSessionRepository == null) {
                f12878oOooOoOooO.m11614oOoOoOoO(SharedSessionRepository.INSTANCE.m11589oOooOoOooO());
            }
            CrashEventReceiver crashEventReceiver = f12878oOooOoOooO;
            if (crashEventReceiver.m11615oOooOoOooO().mo11588oOooooOooo()) {
                crashEventReceiver.m11615oOooOoOooO().mo11586oOoOoOoO();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m11614oOoOoOoO(SharedSessionRepository sharedSessionRepository2) {
        Intrinsics.checkNotNullParameter(sharedSessionRepository2, "<set-?>");
        sharedSessionRepository = sharedSessionRepository2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final SharedSessionRepository m11615oOooOoOooO() {
        SharedSessionRepository sharedSessionRepository2 = sharedSessionRepository;
        if (sharedSessionRepository2 != null) {
            return sharedSessionRepository2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedSessionRepository");
        return null;
    }
}
