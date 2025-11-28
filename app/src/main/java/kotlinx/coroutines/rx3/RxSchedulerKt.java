package kotlinx.coroutines.rx3;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.DisposableHandle;
import org.jetbrains.annotations.NotNull;
import p070OOOOoOOOOo.oOoOoOoO;
import p124Oo0oOo0o.oOooOoOooO;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aY\u0010\u0016\u001a\u00020\u0015*\u00020\t2\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\r20\u0010\u0014\u001a,\u0012\u001e\u0012\u001c\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fj\u0002`\u0013\u0012\b\u0012\u00060\nj\u0002`\u000b0\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017*8\b\u0002\u0010\u0018\"\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f2\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f¨\u0006\u0019"}, d2 = {"Lio/reactivex/rxjava3/core/OOoOŽOOoOࣗŽ;", "Lkotlinx/coroutines/CoroutineDispatcher;", "asCoroutineDispatcher", "(Lio/reactivex/rxjava3/core/OOoOŽOOoOࣗŽ;)Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/rx3/SchedulerCoroutineDispatcher;", "(Lio/reactivex/rxjava3/core/OOoOŽOOoOࣗŽ;)Lkotlinx/coroutines/rx3/SchedulerCoroutineDispatcher;", "asCoroutineDispatcher0", "asScheduler", "(Lkotlinx/coroutines/CoroutineDispatcher;)Lio/reactivex/rxjava3/core/OOoOŽOOoOࣗŽ;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "delayMillis", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlinx/coroutines/rx3/Task;", "adaptForScheduling", "LOOOOoΊOOOOoඋΊ/oOoOŞoOoO๓Ş;", "scheduleTask", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/Runnable;JLkotlin/jvm/functions/Function1;)LOOOOoΊOOOOoඋΊ/oOoOŞoOoO๓Ş;", "Task", "kotlinx-coroutines-rx3"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRxScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxScheduler.kt\nkotlinx/coroutines/rx3/RxSchedulerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
/* loaded from: classes8.dex */
public final class RxSchedulerKt {
    @NotNull
    public static final CoroutineDispatcher asCoroutineDispatcher(@NotNull AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        return abstractC5888OOoOOOoO instanceof DispatcherScheduler ? ((DispatcherScheduler) abstractC5888OOoOOOoO).dispatcher : new SchedulerCoroutineDispatcher(abstractC5888OOoOOOoO);
    }

    @NotNull
    public static final AbstractC5888OOoOOOoO asScheduler(@NotNull CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher instanceof SchedulerCoroutineDispatcher ? ((SchedulerCoroutineDispatcher) coroutineDispatcher).getScheduler() : new DispatcherScheduler(coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, kotlinx.coroutines.DisposableHandle] */
    public static final oOoOoOoO scheduleTask(CoroutineScope coroutineScope, Runnable runnable, long j, Function1<? super Function1<? super Continuation<? super Unit>, ? extends Object>, ? extends Runnable> function1) {
        CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        oOoOoOoO ooooooooM1521O000oO000o = oOoOoOoO.m1521O000oO000o(new Runnable() { // from class: kotlinx.coroutines.rx3.O0o0OŮO0o0OࢎŮ
            @Override // java.lang.Runnable
            public final void run() {
                RxSchedulerKt.scheduleTask$lambda$0(objectRef);
            }
        });
        Runnable runnableInvoke = function1.invoke(new RxSchedulerKt$scheduleTask$toSchedule$1(ooooooooM1521O000oO000o, coroutineContext, oOooOoOooO.m2820O0ooO0oo(runnable)));
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            return oOoOoOoO.m1523oOOoooOOoo();
        }
        if (j <= 0) {
            runnableInvoke.run();
            return ooooooooM1521O000oO000o;
        }
        objectRef.element = DelayKt.getDelay(coroutineContext).invokeOnTimeout(j, runnableInvoke, coroutineContext);
        return ooooooooM1521O000oO000o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleTask$lambda$0(Ref.ObjectRef objectRef) {
        DisposableHandle disposableHandle = (DisposableHandle) objectRef.element;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object scheduleTask$task(p070OOOOoOOOOo.oOoOoOoO r4, kotlin.coroutines.CoroutineContext r5, final java.lang.Runnable r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx3.RxSchedulerKt$scheduleTask$task$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.rx3.RxSchedulerKt$scheduleTask$task$1 r0 = (kotlinx.coroutines.rx3.RxSchedulerKt$scheduleTask$task$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.rx3.RxSchedulerKt$scheduleTask$task$1 r0 = new kotlinx.coroutines.rx3.RxSchedulerKt$scheduleTask$task$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2e
            goto L58
        L2e:
            r4 = move-exception
            goto L55
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r4 = r4.isDisposed()
            if (r4 == 0) goto L44
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L44:
            kotlinx.coroutines.rx3.O0o00ŬO0o00̹Ŭ r4 = new kotlinx.coroutines.rx3.O0o00ŬO0o00̹Ŭ     // Catch: java.lang.Throwable -> L2e
            r4.<init>()     // Catch: java.lang.Throwable -> L2e
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            r6 = 0
            java.lang.Object r4 = kotlinx.coroutines.InterruptibleKt.runInterruptible$default(r6, r4, r0, r3, r6)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L58
            return r1
        L55:
            kotlinx.coroutines.rx3.RxCancellableKt.handleUndeliverableException(r4, r5)
        L58:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.RxSchedulerKt.scheduleTask$task(OOOOoΊOOOOoඋΊ.oOoOŞoOoO๓Ş, kotlin.coroutines.CoroutineContext, java.lang.Runnable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scheduleTask$task$lambda$1(Runnable runnable) {
        runnable.run();
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.4.2, binary compatibility with earlier versions")
    @JvmName(name = "asCoroutineDispatcher")
    /* renamed from: asCoroutineDispatcher, reason: collision with other method in class */
    public static final /* synthetic */ SchedulerCoroutineDispatcher m15729asCoroutineDispatcher(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        return new SchedulerCoroutineDispatcher(abstractC5888OOoOOOoO);
    }
}
