package com.google.firebase.crashlytics.internal.concurrency;

import android.os.Looper;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p303oo0ooo0o.O00ooO00oo;
import p320ooOoooOo.O000oO000o;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorkers;", "", "Ljava/util/concurrent/ExecutorService;", "backgroundExecutorService", "blockingExecutorService", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V", "LooOoɳooOoڂɳ/O000oŠO000o͗Š;", "oOooOęoOooOၑę", "LooOoɳooOoڂɳ/O000oŠO000o͗Š;", "common", "oOoooĚoOoooюĚ", "diskWrite", "oOoOŞoOoO๓Ş", "dataCollect", "oOOooşoOOooವş", "network", "Companion", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CrashlyticsWorkers {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O000oŠO000o͗Š */
    public static boolean f12696O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public final O000oO000o network;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public final O000oO000o dataCollect;

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final O000oO000o common;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public final O000oO000o diskWrite;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ+\u0010\u0011\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/google/firebase/crashlytics/internal/concurrency/CrashlyticsWorkers$Companion;", "", "<init>", "()V", "", "O0o00ŬO0o00̹Ŭ", "O0Oo0ũO0Oo0ಒũ", "O0O0oŦO0O0oࢼŦ", "", "O0ooŵO0ooॷŵ", "()Z", "O0oo0ŴO0oo0ဉŴ", "O0oOoųO0oOoৈų", "Lkotlin/Function0;", "isCorrectThread", "", "failureMessage", "O0o0oůO0o0oͻů", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "enforcement", "Z", "O0oO0űO0oO0ƙű", "O0oooŷO0oooـŷ", "(Z)V", "getEnforcement$annotations", "kotlin.jvm.PlatformType", "O0oOOŲO0oOOࢲŲ", "()Ljava/lang/String;", KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_THREADNASME, "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* renamed from: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$oOoOŞoOoO๓Ş */
        public /* synthetic */ class oOoOoOoO extends FunctionReferenceImpl implements Function0 {
            public oOoOoOoO(Object obj) {
                super(0, obj, Companion.class, "isNotMainThread", "isNotMainThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: oOooOęoOooOၑę */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).m11385O0ooO0oo());
            }
        }

        /* renamed from: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$oOooOęoOooOၑę */
        public /* synthetic */ class oOooOoOooO extends FunctionReferenceImpl implements Function0 {
            public oOooOoOooO(Object obj) {
                super(0, obj, Companion.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: oOooOęoOooOၑę */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).m11382O0oOoO0oOo());
            }
        }

        /* renamed from: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$oOoooĚoOoooюĚ */
        public /* synthetic */ class C5267oOooooOooo extends FunctionReferenceImpl implements Function0 {
            public C5267oOooooOooo(Object obj) {
                super(0, obj, Companion.class, "isBlockingThread", "isBlockingThread()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: oOooOęoOooOၑę */
            public final Boolean invoke() {
                return Boolean.valueOf(((Companion) this.receiver).m11383O0oo0O0oo0());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public static final String m11369O0OOoO0OOo() {
            return "Must be called on a background thread, was called on " + CrashlyticsWorkers.INSTANCE.m11381O0oOOO0oOO() + '.';
        }

        /* renamed from: O0OooūO0Oooېū */
        public static final String m11370O0OooO0Ooo() {
            return "Must be called on a blocking thread, was called on " + CrashlyticsWorkers.INSTANCE.m11381O0oOOO0oOO() + '.';
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public static final String m11371O0o0OO0o0O() {
            return "Must not be called on a main thread, was called on " + CrashlyticsWorkers.INSTANCE.m11381O0oOOO0oOO() + '.';
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final void m11376O0O0oO0O0o() {
            m11379O0o0oO0o0o(new oOooOoOooO(this), new Function0() { // from class: ooOoɳooOoڂɳ.O00ooťO00ooӂť
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CrashlyticsWorkers.Companion.m11369O0OOoO0OOo();
                }
            });
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final void m11377O0Oo0O0Oo0() {
            m11379O0o0oO0o0o(new C5267oOooooOooo(this), new Function0() { // from class: ooOoɳooOoڂɳ.O0OOoŨO0OOoચŨ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CrashlyticsWorkers.Companion.m11370O0OooO0Ooo();
                }
            });
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public final void m11378O0o00O0o00() {
            m11379O0o0oO0o0o(new oOoOoOoO(this), new Function0() { // from class: ooOoɳooOoڂɳ.O0O0oŦO0O0oࢼŦ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CrashlyticsWorkers.Companion.m11371O0o0OO0o0O();
                }
            });
        }

        /* renamed from: O0o0oůO0o0oͻů */
        public final void m11379O0o0oO0o0o(Function0 isCorrectThread, Function0 failureMessage) {
            if (((Boolean) isCorrectThread.invoke()).booleanValue()) {
                return;
            }
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo((String) failureMessage.invoke());
            m11380O0oO0O0oO0();
        }

        /* renamed from: O0oO0űO0oO0ƙű */
        public final boolean m11380O0oO0O0oO0() {
            return CrashlyticsWorkers.f12696O000oO000o;
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public final String m11381O0oOOO0oOO() {
            return Thread.currentThread().getName();
        }

        /* renamed from: O0oOoųO0oOoৈų */
        public final boolean m11382O0oOoO0oOo() {
            String strM11381O0oOOO0oOO = m11381O0oOOO0oOO();
            Intrinsics.checkNotNullExpressionValue(strM11381O0oOOO0oOO, "<get-threadName>(...)");
            return StringsKt.contains$default((CharSequence) strM11381O0oOOO0oOO, (CharSequence) "Firebase Background Thread #", false, 2, (Object) null);
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public final boolean m11383O0oo0O0oo0() {
            String strM11381O0oOOO0oOO = m11381O0oOOO0oOO();
            Intrinsics.checkNotNullExpressionValue(strM11381O0oOOO0oOO, "<get-threadName>(...)");
            return StringsKt.contains$default((CharSequence) strM11381O0oOOO0oOO, (CharSequence) "Firebase Blocking Thread #", false, 2, (Object) null);
        }

        /* renamed from: O0oooŷO0oooـŷ */
        public final void m11384O0oooO0ooo(boolean z) {
            CrashlyticsWorkers.f12696O000oO000o = z;
        }

        /* renamed from: O0ooŵO0ooॷŵ */
        public final boolean m11385O0ooO0oo() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        private Companion() {
        }
    }

    public CrashlyticsWorkers(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.common = new O000oO000o(backgroundExecutorService);
        this.diskWrite = new O000oO000o(backgroundExecutorService);
        this.dataCollect = new O000oO000o(backgroundExecutorService);
        this.network = new O000oO000o(blockingExecutorService);
    }

    /* renamed from: O000oŠO000o͗Š */
    public static final void m11361O000oO000o() {
        INSTANCE.m11378O0o00O0o00();
    }

    /* renamed from: O00ooťO00ooӂť */
    public static final void m11362O00ooO00oo(boolean z) {
        INSTANCE.m11384O0oooO0ooo(z);
    }

    /* renamed from: oOOooşoOOooವş */
    public static final void m11363oOOoooOOoo() {
        INSTANCE.m11377O0Oo0O0Oo0();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final void m11364oOoOoOoO() {
        INSTANCE.m11376O0O0oO0O0o();
    }
}
