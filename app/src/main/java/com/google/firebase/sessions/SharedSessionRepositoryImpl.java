package com.google.firebase.sessions;

import android.util.Log;
import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b(\b\u0001\u0018\u00002\u00020\u0001:\u0001EBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J \u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00105\u001a\u00020\u000b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010:\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u001e8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b$\u00109R\"\u0010A\u001a\u00020\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/google/firebase/sessions/SharedSessionRepositoryImpl;", "Lcom/google/firebase/sessions/SharedSessionRepository;", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "sessionsSettings", "Lcom/google/firebase/sessions/SessionGenerator;", "sessionGenerator", "Lcom/google/firebase/sessions/SessionFirelogPublisher;", "sessionFirelogPublisher", "Lcom/google/firebase/sessions/TimeProvider;", "timeProvider", "Landroidx/datastore/core/DataStore;", "Lcom/google/firebase/sessions/SessionData;", "sessionDataStore", "Lcom/google/firebase/sessions/ProcessDataManager;", "processDataManager", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "<init>", "(Lcom/google/firebase/sessions/settings/SessionsSettings;Lcom/google/firebase/sessions/SessionGenerator;Lcom/google/firebase/sessions/SessionFirelogPublisher;Lcom/google/firebase/sessions/TimeProvider;Landroidx/datastore/core/DataStore;Lcom/google/firebase/sessions/ProcessDataManager;Lkotlin/coroutines/CoroutineContext;)V", "", "oOoOŞoOoO๓Ş", "()V", "oOooOęoOooOၑę", "", JsonStorageKeyNames.SESSION_ID_KEY, "Lcom/google/firebase/sessions/SharedSessionRepositoryImpl$NotificationType;", "type", "O0oo0ŴO0oo0ဉŴ", "(Ljava/lang/String;Lcom/google/firebase/sessions/SharedSessionRepositoryImpl$NotificationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionData", "", "O0oOoųO0oOoৈų", "(Lcom/google/firebase/sessions/SessionData;)Z", "O0oO0űO0oO0ƙű", "O0oOOŲO0oOOࢲŲ", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "oOoooĚoOoooюĚ", "Lcom/google/firebase/sessions/SessionGenerator;", "Lcom/google/firebase/sessions/SessionFirelogPublisher;", "oOOooşoOOooವş", "Lcom/google/firebase/sessions/TimeProvider;", "O000oŠO000o͗Š", "Landroidx/datastore/core/DataStore;", "O00ooťO00ooӂť", "Lcom/google/firebase/sessions/ProcessDataManager;", "O0O0oŦO0O0oࢼŦ", "Lkotlin/coroutines/CoroutineContext;", "O0OOoŨO0OOoચŨ", "Lcom/google/firebase/sessions/SessionData;", "O0o0oůO0o0oͻů", "()Lcom/google/firebase/sessions/SessionData;", "O0ooŵO0ooॷŵ", "(Lcom/google/firebase/sessions/SessionData;)V", "localSessionData", "value", "O0Oo0ũO0Oo0ಒũ", "Z", "()Z", "isInForeground", "O0OooūO0Oooېū", "Lcom/google/firebase/sessions/SharedSessionRepositoryImpl$NotificationType;", "getPreviousNotificationType$com_google_firebase_firebase_sessions", "()Lcom/google/firebase/sessions/SharedSessionRepositoryImpl$NotificationType;", "setPreviousNotificationType$com_google_firebase_firebase_sessions", "(Lcom/google/firebase/sessions/SharedSessionRepositoryImpl$NotificationType;)V", "previousNotificationType", "O0o00ŬO0o00̹Ŭ", "Ljava/lang/String;", "previousSessionId", "NotificationType", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedSessionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedSessionRepository.kt\ncom/google/firebase/sessions/SharedSessionRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1863#2,2:258\n*S KotlinDebug\n*F\n+ 1 SharedSessionRepository.kt\ncom/google/firebase/sessions/SharedSessionRepositoryImpl\n*L\n199#1:258,2\n*E\n"})
/* loaded from: classes5.dex */
public final class SharedSessionRepositoryImpl implements SharedSessionRepository {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final DataStore sessionDataStore;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final ProcessDataManager processDataManager;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final CoroutineContext backgroundDispatcher;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public SessionData localSessionData;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public boolean isInForeground;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public NotificationType previousNotificationType;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public String previousSessionId;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final TimeProvider timeProvider;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final SessionFirelogPublisher sessionFirelogPublisher;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final SessionsSettings sessionsSettings;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final SessionGenerator sessionGenerator;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/firebase/sessions/SharedSessionRepositoryImpl$NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "oOOooşoOOooವş", "O000oŠO000o͗Š", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotificationType {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final /* synthetic */ NotificationType[] f12871O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final /* synthetic */ EnumEntries f12872O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final NotificationType f12873oOOoooOOoo = new NotificationType("GENERAL", 0);

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final NotificationType f12870O000oO000o = new NotificationType("FALLBACK", 1);

        static {
            NotificationType[] notificationTypeArrM11605oOooOoOooO = m11605oOooOoOooO();
            f12871O00ooO00oo = notificationTypeArrM11605oOooOoOooO;
            f12872O0O0oO0O0o = EnumEntriesKt.enumEntries(notificationTypeArrM11605oOooOoOooO);
        }

        public NotificationType(String str, int i) {
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ NotificationType[] m11605oOooOoOooO() {
            return new NotificationType[]{f12873oOOoooOOoo, f12870O000oO000o};
        }

        public static NotificationType valueOf(String str) {
            return (NotificationType) Enum.valueOf(NotificationType.class, str);
        }

        public static NotificationType[] values() {
            return (NotificationType[]) f12871O00ooO00oo.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NotificationType.values().length];
            try {
                iArr[NotificationType.f12873oOOoooOOoo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationType.f12870O000oO000o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public oOOoooOOoo(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedSessionRepositoryImpl.this.m11603O0oo0O0oo0(null, null, this);
        }
    }

    /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends SuspendLambda implements Function2 {
        final /* synthetic */ SessionData $sessionData;
        int label;

        /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public static final class oOooOoOooO extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SharedSessionRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public oOooOoOooO(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sharedSessionRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                oOooOoOooO oooooooooo = new oOooOoOooO(this.this$0, continuation);
                oooooooooo.L$0 = obj;
                return oooooooooo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SessionData sessionData = (SessionData) this.L$0;
                boolean zM11602O0oOoO0oOo = this.this$0.m11602O0oOoO0oOo(sessionData);
                boolean zM11600O0oO0O0oO0 = this.this$0.m11600O0oO0O0oO0(sessionData);
                boolean zM11601O0oOOO0oOO = this.this$0.m11601O0oOOO0oOO(sessionData);
                Map mapMo11532oOOoooOOoo = zM11600O0oO0O0oO0 ? this.this$0.processDataManager.mo11532oOOoooOOoo() : zM11601O0oOOO0oOO ? this.this$0.processDataManager.mo11530O000oO000o(sessionData.getProcessDataMap()) : sessionData.getProcessDataMap();
                SessionDetails sessionDetails = zM11600O0oO0O0oO0 ? null : sessionData.getSessionDetails();
                if (!zM11602O0oOoO0oOo && !zM11600O0oO0O0oO0) {
                    return zM11601O0oOOO0oOO ? SessionData.copy$default(sessionData, null, null, this.this$0.processDataManager.mo11530O000oO000o(mapMo11532oOOoooOOoo), 3, null) : sessionData;
                }
                SessionDetails sessionDetailsM11577oOooOoOooO = this.this$0.sessionGenerator.m11577oOooOoOooO(sessionDetails);
                this.this$0.sessionFirelogPublisher.mo11568oOooOoOooO(sessionDetailsM11577oOooOoOooO);
                this.this$0.processDataManager.mo11531O00ooO00oo();
                return sessionData.copy(sessionDetailsM11577oOooOoOooO, null, mapMo11532oOOoooOOoo);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final Object invoke(SessionData sessionData, Continuation continuation) {
                return ((oOooOoOooO) create(sessionData, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOoOoOoO(SessionData sessionData, Continuation continuation) {
            super(2, continuation);
            this.$sessionData = sessionData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SharedSessionRepositoryImpl.this.new oOoOoOoO(this.$sessionData, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
        
            if (r10.updateData(r0, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
        
            if (r10.m11603O0oo0O0oo0(r0, r3, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L23
                if (r0 == r3) goto L1b
                if (r0 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9a
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1b:
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L20
                goto L9a
            L20:
                r0 = move-exception
                r10 = r0
                goto L3d
            L23:
                kotlin.ResultKt.throwOnFailure(r10)
                com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.this     // Catch: java.lang.Exception -> L20
                androidx.datastore.core.DataStore r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.m11590O000oO000o(r10)     // Catch: java.lang.Exception -> L20
                com.google.firebase.sessions.SharedSessionRepositoryImpl$oOoOŞoOoO๓Ş$oOooOęoOooOၑę r0 = new com.google.firebase.sessions.SharedSessionRepositoryImpl$oOoOŞoOoO๓Ş$oOooOęoOooOၑę     // Catch: java.lang.Exception -> L20
                com.google.firebase.sessions.SharedSessionRepositoryImpl r4 = com.google.firebase.sessions.SharedSessionRepositoryImpl.this     // Catch: java.lang.Exception -> L20
                r5 = 0
                r0.<init>(r4, r5)     // Catch: java.lang.Exception -> L20
                r9.label = r3     // Catch: java.lang.Exception -> L20
                java.lang.Object r10 = r10.updateData(r0, r9)     // Catch: java.lang.Exception -> L20
                if (r10 != r1) goto L9a
                goto L99
            L3d:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r3 = "App foregrounded, failed to update data. Message: "
                r0.append(r3)
                java.lang.String r10 = r10.getMessage()
                r0.append(r10)
                java.lang.String r10 = r0.toString()
                java.lang.String r0 = "FirebaseSessions"
                android.util.Log.d(r0, r10)
                com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.this
                com.google.firebase.sessions.SessionData r0 = r9.$sessionData
                boolean r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.m11596O0o00O0o00(r10, r0)
                if (r10 == 0) goto L9a
                com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.this
                com.google.firebase.sessions.SessionGenerator r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.m11592O0O0oO0O0o(r10)
                com.google.firebase.sessions.SessionData r0 = r9.$sessionData
                com.google.firebase.sessions.SessionDetails r0 = r0.getSessionDetails()
                com.google.firebase.sessions.SessionDetails r4 = r10.m11577oOooOoOooO(r0)
                com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.this
                com.google.firebase.sessions.SessionData r3 = r9.$sessionData
                r7 = 4
                r8 = 0
                r5 = 0
                r6 = 0
                com.google.firebase.sessions.SessionData r0 = com.google.firebase.sessions.SessionData.copy$default(r3, r4, r5, r6, r7, r8)
                r10.m11604O0ooO0oo(r0)
                com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.this
                com.google.firebase.sessions.SessionFirelogPublisher r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.m11591O00ooO00oo(r10)
                r10.mo11568oOooOoOooO(r4)
                com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.this
                java.lang.String r0 = r4.getSessionId()
                com.google.firebase.sessions.SharedSessionRepositoryImpl$NotificationType r3 = com.google.firebase.sessions.SharedSessionRepositoryImpl.NotificationType.f12870O000oO000o
                r9.label = r2
                java.lang.Object r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.m11597O0o0OO0o0O(r10, r0, r3, r9)
                if (r10 != r1) goto L9a
            L99:
                return r1
            L9a:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SharedSessionRepositoryImpl.oOoOoOoO.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((oOoOoOoO) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static final class C5280oOooOoOooO extends SuspendLambda implements Function2 {
        int label;

        /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public static final class C0300oOooOoOooO extends SuspendLambda implements Function3 {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ SharedSessionRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0300oOooOoOooO(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, Continuation continuation) {
                super(3, continuation);
                this.this$0 = sharedSessionRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowCollector flowCollector = (FlowCollector) this.L$0;
                    Throwable th = (Throwable) this.L$1;
                    SessionData sessionData = new SessionData(this.this$0.sessionGenerator.m11577oOooOoOooO(null), (Time) null, (Map) null, 4, (DefaultConstructorMarker) null);
                    Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + sessionData.getSessionDetails().getSessionId());
                    this.L$0 = null;
                    this.label = 1;
                    if (flowCollector.emit(sessionData, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector flowCollector, Throwable th, Continuation continuation) {
                C0300oOooOoOooO c0300oOooOoOooO = new C0300oOooOoOooO(this.this$0, continuation);
                c0300oOooOoOooO.L$0 = flowCollector;
                c0300oOooOoOooO.L$1 = th;
                return c0300oOooOoOooO.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
        public static final class oOooooOooo implements FlowCollector {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final /* synthetic */ SharedSessionRepositoryImpl f12874oOOoooOOoo;

            public oOooooOooo(SharedSessionRepositoryImpl sharedSessionRepositoryImpl) {
                this.f12874oOOoooOOoo = sharedSessionRepositoryImpl;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final Object emit(SessionData sessionData, Continuation continuation) {
                this.f12874oOOoooOOoo.m11604O0ooO0oo(sessionData);
                Object objM11603O0oo0O0oo0 = this.f12874oOOoooOOoo.m11603O0oo0O0oo0(sessionData.getSessionDetails().getSessionId(), NotificationType.f12873oOOoooOOoo, continuation);
                return objM11603O0oo0O0oo0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11603O0oo0O0oo0 : Unit.INSTANCE;
            }
        }

        public C5280oOooOoOooO(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SharedSessionRepositoryImpl.this.new C5280oOooOoOooO(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowM15651catch = FlowKt.m15651catch(SharedSessionRepositoryImpl.this.sessionDataStore.getData(), new C0300oOooOoOooO(SharedSessionRepositoryImpl.this, null));
                oOooooOooo oooooooooo = new oOooooOooo(SharedSessionRepositoryImpl.this);
                this.label = 1;
                if (flowM15651catch.collect(oooooooooo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C5280oOooOoOooO) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5281oOooooOooo extends SuspendLambda implements Function2 {
        int label;

        /* renamed from: com.google.firebase.sessions.SharedSessionRepositoryImpl$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public static final class oOooOoOooO extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SharedSessionRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public oOooOoOooO(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sharedSessionRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                oOooOoOooO oooooooooo = new oOooOoOooO(this.this$0, continuation);
                oooooooooo.L$0 = obj;
                return oooooooooo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return SessionData.copy$default((SessionData) this.L$0, null, this.this$0.timeProvider.mo11612oOooOoOooO(), null, 5, null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final Object invoke(SessionData sessionData, Continuation continuation) {
                return ((oOooOoOooO) create(sessionData, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C5281oOooooOooo(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SharedSessionRepositoryImpl.this.new C5281oOooooOooo(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DataStore dataStore = SharedSessionRepositoryImpl.this.sessionDataStore;
                    oOooOoOooO oooooooooo = new oOooOoOooO(SharedSessionRepositoryImpl.this, null);
                    this.label = 1;
                    if (dataStore.updateData(oooooooooo, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                SharedSessionRepositoryImpl sharedSessionRepositoryImpl = SharedSessionRepositoryImpl.this;
                sharedSessionRepositoryImpl.m11604O0ooO0oo(SessionData.copy$default(sharedSessionRepositoryImpl.m11599O0o0oO0o0o(), null, SharedSessionRepositoryImpl.this.timeProvider.mo11612oOooOoOooO(), null, 5, null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C5281oOooooOooo) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SharedSessionRepositoryImpl(SessionsSettings sessionsSettings, SessionGenerator sessionGenerator, SessionFirelogPublisher sessionFirelogPublisher, TimeProvider timeProvider, DataStore sessionDataStore, ProcessDataManager processDataManager, CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
        Intrinsics.checkNotNullParameter(sessionGenerator, "sessionGenerator");
        Intrinsics.checkNotNullParameter(sessionFirelogPublisher, "sessionFirelogPublisher");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(sessionDataStore, "sessionDataStore");
        Intrinsics.checkNotNullParameter(processDataManager, "processDataManager");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.sessionsSettings = sessionsSettings;
        this.sessionGenerator = sessionGenerator;
        this.sessionFirelogPublisher = sessionFirelogPublisher;
        this.timeProvider = timeProvider;
        this.sessionDataStore = sessionDataStore;
        this.processDataManager = processDataManager;
        this.backgroundDispatcher = backgroundDispatcher;
        this.previousNotificationType = NotificationType.f12873oOOoooOOoo;
        this.previousSessionId = "";
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(backgroundDispatcher), null, null, new C5280oOooOoOooO(null), 3, null);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final SessionData m11599O0o0oO0o0o() {
        SessionData sessionData = this.localSessionData;
        if (sessionData != null) {
            return sessionData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("localSessionData");
        return null;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean m11600O0oO0O0oO0(SessionData sessionData) {
        Map<String, ProcessData> processDataMap = sessionData.getProcessDataMap();
        if (processDataMap == null) {
            Log.d("FirebaseSessions", "No process data map");
            return true;
        }
        boolean zMo11533oOoOoOoO = this.processDataManager.mo11533oOoOoOoO(processDataMap);
        if (zMo11533oOoOoOoO) {
            Log.d("FirebaseSessions", "Cold app start detected");
        }
        return zMo11533oOoOoOoO;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final boolean m11601O0oOOO0oOO(SessionData sessionData) {
        Map<String, ProcessData> processDataMap = sessionData.getProcessDataMap();
        if (processDataMap == null) {
            Log.d("FirebaseSessions", "No process data for " + this.processDataManager.mo11534oOooOoOooO());
            return true;
        }
        boolean zMo11535oOooooOooo = this.processDataManager.mo11535oOooooOooo(processDataMap);
        if (zMo11535oOooooOooo) {
            Log.d("FirebaseSessions", "Process " + this.processDataManager.mo11534oOooOoOooO() + " is stale");
        }
        return zMo11535oOooooOooo;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final boolean m11602O0oOoO0oOo(SessionData sessionData) {
        Time backgroundTime = sessionData.getBackgroundTime();
        if (backgroundTime == null) {
            Log.d("FirebaseSessions", "Session " + sessionData.getSessionDetails().getSessionId() + " has not backgrounded yet");
            return false;
        }
        boolean z = Duration.m15437compareToLRDsOJo(this.timeProvider.mo11612oOooOoOooO().m11609minus5sfh64U(backgroundTime), this.sessionsSettings.m11672oOooooOooo()) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + sessionData.getSessionDetails().getSessionId() + " is expired");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11603O0oo0O0oo0(java.lang.String r6, com.google.firebase.sessions.SharedSessionRepositoryImpl.NotificationType r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.google.firebase.sessions.SharedSessionRepositoryImpl.oOOoooOOoo
            if (r0 == 0) goto L13
            r0 = r8
            com.google.firebase.sessions.SharedSessionRepositoryImpl$oOOooşoOOooವş r0 = (com.google.firebase.sessions.SharedSessionRepositoryImpl.oOOoooOOoo) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.google.firebase.sessions.SharedSessionRepositoryImpl$oOOooşoOOooವş r0 = new com.google.firebase.sessions.SharedSessionRepositoryImpl$oOOooşoOOooವş
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            r7 = r6
            com.google.firebase.sessions.SharedSessionRepositoryImpl$NotificationType r7 = (com.google.firebase.sessions.SharedSessionRepositoryImpl.NotificationType) r7
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            r5.previousNotificationType = r7
            java.lang.String r8 = r5.previousSessionId
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)
            if (r8 == 0) goto L4a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L4a:
            r5.previousSessionId = r6
            com.google.firebase.sessions.api.FirebaseSessionsDependencies r8 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.f12880oOooOoOooO
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = r8.m11619oOoOoOoO(r0)
            if (r8 != r1) goto L5b
            return r1
        L5b:
            java.util.Map r8 = (java.util.Map) r8
            java.util.Collection r8 = r8.values()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L67:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lcd
            java.lang.Object r0 = r8.next()
            com.google.firebase.sessions.api.SessionSubscriber r0 = (com.google.firebase.sessions.api.SessionSubscriber) r0
            com.google.firebase.sessions.api.SessionSubscriber$SessionDetails r1 = new com.google.firebase.sessions.api.SessionSubscriber$SessionDetails
            r1.<init>(r6)
            r0.mo3771oOoOoOoO(r1)
            int[] r1 = com.google.firebase.sessions.SharedSessionRepositoryImpl.WhenMappings.$EnumSwitchMapping$0
            int r2 = r7.ordinal()
            r1 = r1[r2]
            java.lang.String r2 = "Notified "
            if (r1 == r3) goto Lac
            r4 = 2
            if (r1 != r4) goto La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            com.google.firebase.sessions.api.SessionSubscriber$Name r0 = r0.mo3773oOooooOooo()
            r1.append(r0)
            java.lang.String r0 = " of new fallback session "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            goto Lc7
        La6:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        Lac:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            com.google.firebase.sessions.api.SessionSubscriber$Name r0 = r0.mo3773oOooooOooo()
            r1.append(r0)
            java.lang.String r0 = " of new session "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        Lc7:
            java.lang.String r1 = "FirebaseSessions"
            android.util.Log.d(r1, r0)
            goto L67
        Lcd:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SharedSessionRepositoryImpl.m11603O0oo0O0oo0(java.lang.String, com.google.firebase.sessions.SharedSessionRepositoryImpl$NotificationType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m11604O0ooO0oo(SessionData sessionData) {
        Intrinsics.checkNotNullParameter(sessionData, "<set-?>");
        this.localSessionData = sessionData;
    }

    @Override // com.google.firebase.sessions.SharedSessionRepository
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo11586oOoOoOoO() {
        this.isInForeground = false;
        if (this.localSessionData == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.processDataManager.mo11534oOooOoOooO());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.backgroundDispatcher), null, null, new C5281oOooooOooo(null), 3, null);
    }

    @Override // com.google.firebase.sessions.SharedSessionRepository
    /* renamed from: oOooOęoOooOၑę */
    public void mo11587oOooOoOooO() {
        this.isInForeground = true;
        if (this.localSessionData == null) {
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        SessionData sessionDataM11599O0o0oO0o0o = m11599O0o0oO0o0o();
        Log.d("FirebaseSessions", "App foregrounded on " + this.processDataManager.mo11534oOooOoOooO());
        if (m11602O0oOoO0oOo(sessionDataM11599O0o0oO0o0o) || m11601O0oOOO0oOO(sessionDataM11599O0o0oO0o0o)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.backgroundDispatcher), null, null, new oOoOoOoO(sessionDataM11599O0o0oO0o0o, null), 3, null);
        }
    }

    @Override // com.google.firebase.sessions.SharedSessionRepository
    /* renamed from: oOoooĚoOoooюĚ, reason: from getter */
    public boolean getIsInForeground() {
        return this.isInForeground;
    }
}
