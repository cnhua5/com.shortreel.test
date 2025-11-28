package com.facebook.imagepipeline.listener;

import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p222o0oO0o0oO0.oOooOoOooO;
import p274oOo0OoOo0O.oOoOoOoO;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u0018\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001a\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J'\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$R,\u0010)\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0&\u0012\u0004\u0012\u00020'0%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'0%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010(¨\u0006,"}, d2 = {"Lcom/facebook/imagepipeline/listener/RequestLoggingListener;", "LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;", "<init>", "()V", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "request", "", "callerContextObject", "", "requestId", "", "isPrefetch", "", "oOOooşoOOooವş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Ljava/lang/Object;Ljava/lang/String;Z)V", "producerName", "oOooOęoOooOၑę", "(Ljava/lang/String;Ljava/lang/String;)V", "", "extraMap", "O00ooťO00ooӂť", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "throwable", "oOoOŞoOoO๓Ş", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "O0O0oŦO0O0oࢼŦ", "successful", "O0OOoŨO0OOoચŨ", "(Ljava/lang/String;Ljava/lang/String;Z)V", "oOoooĚoOoooюĚ", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Ljava/lang/String;Z)V", "O0Oo0ũO0Oo0ಒũ", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Ljava/lang/String;Ljava/lang/Throwable;Z)V", "id", "O000oŠO000o͗Š", "(Ljava/lang/String;)Z", "", "Landroid/util/Pair;", "", "Ljava/util/Map;", "producerStartTimeMap", "requestStartTimeMap", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RequestLoggingListener implements oOoOoOoO {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Map producerStartTimeMap = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final Map requestStartTimeMap = new HashMap();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/imagepipeline/listener/RequestLoggingListener$Companion;", "", "<init>", "()V", "", "startTime", "endTime", "oOoOŞoOoO๓Ş", "(Ljava/lang/Long;J)J", "oOOooşoOOooವş", "()J", "time", "", "TAG", "Ljava/lang/String;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long m7624oOOoooOOoo() {
            return SystemClock.uptimeMillis();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long m7625oOoOoOoO(Long startTime, long endTime) {
            if (startTime != null) {
                return endTime - startTime.longValue();
            }
            return -1L;
        }

        private Companion() {
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O000oŠO000o͗Š */
    public boolean mo7604O000oO000o(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return oOooOoOooO.m17233O0OooO0Ooo(2);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O00ooťO00ooӂť */
    public synchronized void mo7605O00ooO00oo(String requestId, String producerName, Map extraMap) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        if (oOooOoOooO.m17233O0OooO0Ooo(2)) {
            Long l = (Long) this.producerStartTimeMap.remove(Pair.create(requestId, producerName));
            Companion companion = INSTANCE;
            long jM7624oOOoooOOoo = companion.m7624oOOoooOOoo();
            oOooOoOooO.m17239O0oOoO0oOo("RequestLoggingListener", "time %d: onProducerFinishWithSuccess: {requestId: %s, producer: %s, elapsedTime: %d ms, extraMap: %s}", Long.valueOf(jM7624oOOoooOOoo), requestId, producerName, Long.valueOf(companion.m7625oOoOoOoO(l, jM7624oOOoooOOoo)), extraMap);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public synchronized void mo7606O0O0oO0O0o(String requestId, String producerName, Map extraMap) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        if (oOooOoOooO.m17233O0OooO0Ooo(2)) {
            Long l = (Long) this.producerStartTimeMap.remove(Pair.create(requestId, producerName));
            Companion companion = INSTANCE;
            long jM7624oOOoooOOoo = companion.m7624oOOoooOOoo();
            oOooOoOooO.m17239O0oOoO0oOo("RequestLoggingListener", "time %d: onProducerFinishWithCancellation: {requestId: %s, stage: %s, elapsedTime: %d ms, extraMap: %s}", Long.valueOf(jM7624oOOoooOOoo), requestId, producerName, Long.valueOf(companion.m7625oOoOoOoO(l, jM7624oOOoooOOoo)), extraMap);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public synchronized void mo7607O0OOoO0OOo(String requestId, String producerName, boolean successful) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        if (oOooOoOooO.m17233O0OooO0Ooo(2)) {
            Long l = (Long) this.producerStartTimeMap.remove(Pair.create(requestId, producerName));
            Companion companion = INSTANCE;
            long jM7624oOOoooOOoo = companion.m7624oOOoooOOoo();
            oOooOoOooO.m17239O0oOoO0oOo("RequestLoggingListener", "time %d: onUltimateProducerReached: {requestId: %s, producer: %s, elapsedTime: %d ms, success: %b}", Long.valueOf(jM7624oOOoooOOoo), requestId, producerName, Long.valueOf(companion.m7625oOoOoOoO(l, jM7624oOOoooOOoo)), Boolean.valueOf(successful));
        }
    }

    @Override // p274oOo0OoOo0O.oOoOoOoO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public synchronized void mo7608O0Oo0O0Oo0(com.facebook.imagepipeline.request.oOooOoOooO request, String requestId, Throwable throwable, boolean isPrefetch) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (oOooOoOooO.m17233O0OooO0Ooo(5)) {
            Long l = (Long) this.requestStartTimeMap.remove(requestId);
            Companion companion = INSTANCE;
            long jM7624oOOoooOOoo = companion.m7624oOOoooOOoo();
            oOooOoOooO.m17241O0oooO0ooo("RequestLoggingListener", "time %d: onRequestFailure: {requestId: %s, elapsedTime: %d ms, throwable: %s}", Long.valueOf(jM7624oOOoooOOoo), requestId, Long.valueOf(companion.m7625oOoOoOoO(l, jM7624oOOoooOOoo)), throwable.toString());
        }
    }

    @Override // p274oOo0OoOo0O.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public synchronized void mo7609oOOoooOOoo(com.facebook.imagepipeline.request.oOooOoOooO request, Object callerContextObject, String requestId, boolean isPrefetch) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callerContextObject, "callerContextObject");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (oOooOoOooO.m17233O0OooO0Ooo(2)) {
            Companion companion = INSTANCE;
            oOooOoOooO.m17238O0oOOO0oOO("RequestLoggingListener", "time %d: onRequestSubmit: {requestId: %s, callerContext: %s, isPrefetch: %b}", Long.valueOf(companion.m7624oOOoooOOoo()), requestId, callerContextObject, Boolean.valueOf(isPrefetch));
            this.requestStartTimeMap.put(requestId, Long.valueOf(companion.m7624oOOoooOOoo()));
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş */
    public synchronized void mo7610oOoOoOoO(String requestId, String producerName, Throwable throwable, Map extraMap) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (oOooOoOooO.m17233O0OooO0Ooo(5)) {
            Long l = (Long) this.producerStartTimeMap.remove(Pair.create(requestId, producerName));
            Companion companion = INSTANCE;
            long jM7624oOOoooOOoo = companion.m7624oOOoooOOoo();
            oOooOoOooO.m17243OOOoOOOo("RequestLoggingListener", throwable, "time %d: onProducerFinishWithFailure: {requestId: %s, stage: %s, elapsedTime: %d ms, extraMap: %s, throwable: %s}", Long.valueOf(jM7624oOOoooOOoo), requestId, producerName, Long.valueOf(companion.m7625oOoOoOoO(l, jM7624oOOoooOOoo)), extraMap, throwable.toString());
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: oOooOęoOooOၑę */
    public synchronized void mo7611oOooOoOooO(String requestId, String producerName) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        if (oOooOoOooO.m17233O0OooO0Ooo(2)) {
            Pair pairCreate = Pair.create(requestId, producerName);
            long jM7624oOOoooOOoo = INSTANCE.m7624oOOoooOOoo();
            this.producerStartTimeMap.put(pairCreate, Long.valueOf(jM7624oOOoooOOoo));
            oOooOoOooO.m17237O0oO0O0oO0("RequestLoggingListener", "time %d: onProducerStart: {requestId: %s, producer: %s}", Long.valueOf(jM7624oOOoooOOoo), requestId, producerName);
        }
    }

    @Override // p274oOo0OoOo0O.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public synchronized void mo7612oOooooOooo(com.facebook.imagepipeline.request.oOooOoOooO request, String requestId, boolean isPrefetch) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (oOooOoOooO.m17233O0OooO0Ooo(2)) {
            Long l = (Long) this.requestStartTimeMap.remove(requestId);
            Companion companion = INSTANCE;
            long jM7624oOOoooOOoo = companion.m7624oOOoooOOoo();
            oOooOoOooO.m17237O0oO0O0oO0("RequestLoggingListener", "time %d: onRequestSuccess: {requestId: %s, elapsedTime: %d ms}", Long.valueOf(jM7624oOOoooOOoo), requestId, Long.valueOf(companion.m7625oOoOoOoO(l, jM7624oOOoooOOoo)));
        }
    }
}
