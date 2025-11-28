package com.google.firebase.sessions.api;

import android.util.Log;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\rH\u0080@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014RT\u0010\u0018\u001aB\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00120\u0012 \u0016* \u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00120\u0012\u0018\u00010\r0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/google/firebase/sessions/api/FirebaseSessionsDependencies;", "", "<init>", "()V", "Lcom/google/firebase/sessions/api/SessionSubscriber$Name;", "subscriberName", "", "oOooOęoOooOၑę", "(Lcom/google/firebase/sessions/api/SessionSubscriber$Name;)V", "Lcom/google/firebase/sessions/api/SessionSubscriber;", "subscriber", "O000oŠO000o͗Š", "(Lcom/google/firebase/sessions/api/SessionSubscriber;)V", "", "oOoOŞoOoO๓Ş", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oOOooşoOOooವş", "(Lcom/google/firebase/sessions/api/SessionSubscriber$Name;)Lcom/google/firebase/sessions/api/SessionSubscriber;", "Lcom/google/firebase/sessions/api/FirebaseSessionsDependencies$oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "(Lcom/google/firebase/sessions/api/SessionSubscriber$Name;)Lcom/google/firebase/sessions/api/FirebaseSessionsDependencies$oOooOęoOooOၑę;", "", "kotlin.jvm.PlatformType", "Ljava/util/Map;", "dependencies", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebaseSessionsDependencies.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseSessionsDependencies.kt\ncom/google/firebase/sessions/api/FirebaseSessionsDependencies\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,100:1\n462#2:101\n412#2:102\n1246#3,2:103\n1249#3:116\n116#4,11:105\n*S KotlinDebug\n*F\n+ 1 FirebaseSessionsDependencies.kt\ncom/google/firebase/sessions/api/FirebaseSessionsDependencies\n*L\n75#1:101\n75#1:102\n75#1:103,2\n75#1:116\n76#1:105,11\n*E\n"})
/* loaded from: classes5.dex */
public final class FirebaseSessionsDependencies {

    /* renamed from: oOooOęoOooOၑę */
    public static final FirebaseSessionsDependencies f12880oOooOoOooO = new FirebaseSessionsDependencies();

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public static final Map dependencies = Collections.synchronizedMap(new LinkedHashMap());

    /* renamed from: com.google.firebase.sessions.api.FirebaseSessionsDependencies$oOooOęoOooOၑę */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public final Mutex f12882oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public SessionSubscriber f12883oOooooOooo;

        public oOooOoOooO(Mutex mutex, SessionSubscriber sessionSubscriber) {
            Intrinsics.checkNotNullParameter(mutex, "mutex");
            this.f12882oOooOoOooO = mutex;
            this.f12883oOooooOooo = sessionSubscriber;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof oOooOoOooO)) {
                return false;
            }
            oOooOoOooO oooooooooo = (oOooOoOooO) obj;
            return Intrinsics.areEqual(this.f12882oOooOoOooO, oooooooooo.f12882oOooOoOooO) && Intrinsics.areEqual(this.f12883oOooooOooo, oooooooooo.f12883oOooooOooo);
        }

        public int hashCode() {
            int iHashCode = this.f12882oOooOoOooO.hashCode() * 31;
            SessionSubscriber sessionSubscriber = this.f12883oOooooOooo;
            return iHashCode + (sessionSubscriber == null ? 0 : sessionSubscriber.hashCode());
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final void m11621oOoOoOoO(SessionSubscriber sessionSubscriber) {
            this.f12883oOooooOooo = sessionSubscriber;
        }

        /* renamed from: oOooOęoOooOၑę */
        public final Mutex m11622oOooOoOooO() {
            return this.f12882oOooOoOooO;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final SessionSubscriber m11623oOooooOooo() {
            return this.f12883oOooooOooo;
        }

        public String toString() {
            return "Dependency(mutex=" + this.f12882oOooOoOooO + ", subscriber=" + this.f12883oOooooOooo + ')';
        }

        public /* synthetic */ oOooOoOooO(Mutex mutex, SessionSubscriber sessionSubscriber, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mutex, (i & 2) != 0 ? null : sessionSubscriber);
        }
    }

    /* renamed from: com.google.firebase.sessions.api.FirebaseSessionsDependencies$oOoooĚoOoooюĚ */
    public static final class C5282oOooooOooo extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C5282oOooooOooo(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FirebaseSessionsDependencies.this.m11619oOoOoOoO(this);
        }
    }

    private FirebaseSessionsDependencies() {
    }

    /* renamed from: O000oŠO000o͗Š */
    public static final void m11616O000oO000o(SessionSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        SessionSubscriber.Name nameMo3773oOooooOooo = subscriber.mo3773oOooooOooo();
        oOooOoOooO ooooooooooM11620oOooooOooo = f12880oOooOoOooO.m11620oOooooOooo(nameMo3773oOooooOooo);
        if (ooooooooooM11620oOooooOooo.m11623oOooooOooo() != null) {
            Log.d("FirebaseSessions", "Subscriber " + nameMo3773oOooooOooo + " already registered.");
            return;
        }
        ooooooooooM11620oOooooOooo.m11621oOoOoOoO(subscriber);
        Log.d("FirebaseSessions", "Subscriber " + nameMo3773oOooooOooo + " registered.");
        Mutex.DefaultImpls.unlock$default(ooooooooooM11620oOooooOooo.m11622oOooOoOooO(), null, 1, null);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static final void m11617oOooOoOooO(SessionSubscriber.Name subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        Map dependencies2 = dependencies;
        if (dependencies2.containsKey(subscriberName)) {
            Log.d("FirebaseSessions", "Dependency " + subscriberName + " already added.");
            return;
        }
        Intrinsics.checkNotNullExpressionValue(dependencies2, "dependencies");
        dependencies2.put(subscriberName, new oOooOoOooO(MutexKt.Mutex(true), null, 2, null));
        Log.d("FirebaseSessions", "Dependency to " + subscriberName + " added.");
    }

    /* renamed from: oOOooşoOOooವş */
    public final SessionSubscriber m11618oOOoooOOoo(SessionSubscriber.Name subscriberName) {
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        SessionSubscriber sessionSubscriberM11623oOooooOooo = m11620oOooooOooo(subscriberName).m11623oOooooOooo();
        if (sessionSubscriberM11623oOooooOooo != null) {
            return sessionSubscriberM11623oOooooOooo;
        }
        throw new IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00a1 -> B:56:0x00a2). Please report as a decompilation issue!!! */
    /* renamed from: oOoOŞoOoO๓Ş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11619oOoOoOoO(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.google.firebase.sessions.api.FirebaseSessionsDependencies.C5282oOooooOooo
            if (r0 == 0) goto L13
            r0 = r11
            com.google.firebase.sessions.api.FirebaseSessionsDependencies$oOoooĚoOoooюĚ r0 = (com.google.firebase.sessions.api.FirebaseSessionsDependencies.C5282oOooooOooo) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.api.FirebaseSessionsDependencies$oOoooĚoOoooюĚ r0 = new com.google.firebase.sessions.api.FirebaseSessionsDependencies$oOoooĚoOoooюĚ
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r2 = r0.L$5
            java.lang.Object r5 = r0.L$4
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r7 = r0.L$2
            com.google.firebase.sessions.api.SessionSubscriber$Name r7 = (com.google.firebase.sessions.api.SessionSubscriber.Name) r7
            java.lang.Object r8 = r0.L$1
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.L$0
            java.util.Map r9 = (java.util.Map) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto La2
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L48:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.Map r11 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.dependencies
            java.lang.String r2 = "dependencies"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r5 = r11.size()
            int r5 = kotlin.collections.MapsKt.mapCapacity(r5)
            r2.<init>(r5)
            java.util.Set r11 = r11.entrySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r8 = r11
            r5 = r2
        L6b:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto Lb5
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r6 = r11.getKey()
            r7 = r6
            com.google.firebase.sessions.api.SessionSubscriber$Name r7 = (com.google.firebase.sessions.api.SessionSubscriber.Name) r7
            java.lang.Object r11 = r11.getValue()
            com.google.firebase.sessions.api.FirebaseSessionsDependencies$oOooOęoOooOၑę r11 = (com.google.firebase.sessions.api.FirebaseSessionsDependencies.oOooOoOooO) r11
            kotlinx.coroutines.sync.Mutex r6 = r11.m11622oOooOoOooO()
            r0.L$0 = r5
            r0.L$1 = r8
            r0.L$2 = r7
            r0.L$3 = r6
            r0.L$4 = r5
            r0.L$5 = r2
            r0.label = r3
            java.lang.Object r11 = r6.lock(r4, r0)
            if (r11 != r1) goto La1
            return r1
        La1:
            r9 = r5
        La2:
            com.google.firebase.sessions.api.FirebaseSessionsDependencies r11 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.f12880oOooOoOooO     // Catch: java.lang.Throwable -> Lb0
            com.google.firebase.sessions.api.SessionSubscriber r11 = r11.m11618oOOoooOOoo(r7)     // Catch: java.lang.Throwable -> Lb0
            r6.unlock(r4)
            r5.put(r2, r11)
            r5 = r9
            goto L6b
        Lb0:
            r11 = move-exception
            r6.unlock(r4)
            throw r11
        Lb5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.api.FirebaseSessionsDependencies.m11619oOoOoOoO(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final oOooOoOooO m11620oOooooOooo(SessionSubscriber.Name subscriberName) {
        Map dependencies2 = dependencies;
        Intrinsics.checkNotNullExpressionValue(dependencies2, "dependencies");
        Object obj = dependencies2.get(subscriberName);
        if (obj != null) {
            Intrinsics.checkNotNullExpressionValue(obj, "getOrElse(...)");
            return (oOooOoOooO) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + subscriberName + ". Dependencies should be added at class load time.");
    }
}
