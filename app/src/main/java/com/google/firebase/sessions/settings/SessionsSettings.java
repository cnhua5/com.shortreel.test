package com.google.firebase.sessions.settings;

import androidx.camera.video.AudioStats;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/google/firebase/sessions/settings/SessionsSettings;", "", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "localOverrideSettings", "remoteSettings", "<init>", "(Lcom/google/firebase/sessions/settings/SettingsProvider;Lcom/google/firebase/sessions/settings/SettingsProvider;)V", "", "O00ooťO00ooӂť", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "samplingRate", "", "oOOooşoOOooವş", "(D)Z", "Lkotlin/time/Duration;", "sessionRestartTimeout", "O000oŠO000o͗Š", "(J)Z", "oOooOęoOooOၑę", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "oOoooĚoOoooюĚ", "oOoOŞoOoO๓Ş", "()Z", "sessionsEnabled", "()D", "()J", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SessionsSettings {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final SettingsProvider localOverrideSettings;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final SettingsProvider remoteSettings;

    /* renamed from: com.google.firebase.sessions.settings.SessionsSettings$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public oOooOoOooO(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionsSettings.this.m11668O00ooO00oo(this);
        }
    }

    public SessionsSettings(SettingsProvider localOverrideSettings, SettingsProvider remoteSettings) {
        Intrinsics.checkNotNullParameter(localOverrideSettings, "localOverrideSettings");
        Intrinsics.checkNotNullParameter(remoteSettings, "remoteSettings");
        this.localOverrideSettings = localOverrideSettings;
        this.remoteSettings = remoteSettings;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m11667O000oO000o(long sessionRestartTimeout) {
        return Duration.m15465isPositiveimpl(sessionRestartTimeout) && Duration.m15460isFiniteimpl(sessionRestartTimeout);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.mo11649oOooooOooo(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11668O00ooO00oo(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.firebase.sessions.settings.SessionsSettings.oOooOoOooO
            if (r0 == 0) goto L13
            r0 = r6
            com.google.firebase.sessions.settings.SessionsSettings$oOooOęoOooOၑę r0 = (com.google.firebase.sessions.settings.SessionsSettings.oOooOoOooO) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.settings.SessionsSettings$oOooOęoOooOၑę r0 = new com.google.firebase.sessions.settings.SessionsSettings$oOooOęoOooOၑę
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            com.google.firebase.sessions.settings.SessionsSettings r2 = (com.google.firebase.sessions.settings.SessionsSettings) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.google.firebase.sessions.settings.SettingsProvider r6 = r5.localOverrideSettings
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.mo11649oOooooOooo(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            com.google.firebase.sessions.settings.SettingsProvider r6 = r2.remoteSettings
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.mo11649oOooooOooo(r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SessionsSettings.m11668O00ooO00oo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m11669oOOoooOOoo(double samplingRate) {
        return AudioStats.AUDIO_AMPLITUDE_NONE <= samplingRate && samplingRate <= 1.0d;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m11670oOoOoOoO() {
        Boolean boolMo11647oOoOoOoO = this.localOverrideSettings.mo11647oOoOoOoO();
        if (boolMo11647oOoOoOoO != null) {
            return boolMo11647oOoOoOoO.booleanValue();
        }
        Boolean boolMo11647oOoOoOoO2 = this.remoteSettings.mo11647oOoOoOoO();
        if (boolMo11647oOoOoOoO2 != null) {
            return boolMo11647oOoOoOoO2.booleanValue();
        }
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final double m11671oOooOoOooO() {
        Double dMo11648oOooOoOooO = this.localOverrideSettings.mo11648oOooOoOooO();
        if (dMo11648oOooOoOooO != null) {
            double dDoubleValue = dMo11648oOooOoOooO.doubleValue();
            if (m11669oOOoooOOoo(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dMo11648oOooOoOooO2 = this.remoteSettings.mo11648oOooOoOooO();
        if (dMo11648oOooOoOooO2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dMo11648oOooOoOooO2.doubleValue();
        if (m11669oOOoooOOoo(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long m11672oOooooOooo() {
        Duration durationMo11646oOOoooOOoo = this.localOverrideSettings.mo11646oOOoooOOoo();
        if (durationMo11646oOOoooOOoo != null) {
            long rawValue = durationMo11646oOOoooOOoo.getRawValue();
            if (m11667O000oO000o(rawValue)) {
                return rawValue;
            }
        }
        Duration durationMo11646oOOoooOOoo2 = this.remoteSettings.mo11646oOOoooOOoo();
        if (durationMo11646oOOoooOOoo2 != null) {
            long rawValue2 = durationMo11646oOOoooOOoo2.getRawValue();
            if (m11667O000oO000o(rawValue2)) {
                return rawValue2;
            }
        }
        Duration.Companion companion = Duration.INSTANCE;
        return DurationKt.toDuration(30, DurationUnit.MINUTES);
    }
}
