package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.AnimationCoordinator;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameResult;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&¨\u0006)"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/AnimationCoordinator;", "", "<init>", "()V", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/DynamicRenderingFps;", "animation", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;", "frameResult", "", "O0OOoŨO0OOoચŨ", "(Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/DynamicRenderingFps;Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;)V", "", "O0OooūO0Oooېū", "()Z", "O0Oo0ũO0Oo0ಒũ", "", "delta", "O0o00ŬO0o00̹Ŭ", "(Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/DynamicRenderingFps;I)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "oOoooĚoOoooюĚ", "Ljava/util/concurrent/atomic/AtomicInteger;", "successCounter", "oOoOŞoOoO๓Ş", "failuresCounter", "oOOooşoOOooವş", "criticalCounter", "Ljava/util/concurrent/ConcurrentHashMap;", "O000oŠO000o͗Š", "Ljava/util/concurrent/ConcurrentHashMap;", "runningAnimations", "Landroid/os/Handler;", "O00ooťO00ooӂť", "Lkotlin/Lazy;", "()Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "O0O0oŦO0O0oࢼŦ", "Ljava/lang/Runnable;", "calculatePerformance", "clearUnusedFrameLoaders", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationCoordinator.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/AnimationCoordinator\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,130:1\n216#2,2:131\n216#2,2:133\n*S KotlinDebug\n*F\n+ 1 AnimationCoordinator.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/AnimationCoordinator\n*L\n53#1:131,2\n58#1:133,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AnimationCoordinator {

    /* renamed from: O000oŠO000o͗Š, reason: from kotlin metadata */
    public static final ConcurrentHashMap runningAnimations;

    /* renamed from: O00ooťO00ooӂť, reason: from kotlin metadata */
    public static final Lazy handler;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: from kotlin metadata */
    public static final Runnable calculatePerformance;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: from kotlin metadata */
    public static final Runnable clearUnusedFrameLoaders;

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public static final AtomicInteger criticalCounter;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public static final AtomicInteger failuresCounter;

    /* renamed from: oOooOęoOooOၑę */
    public static final AnimationCoordinator f8660oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public static final AtomicInteger successCounter;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FrameResult.FrameType.values().length];
            try {
                iArr[FrameResult.FrameType.f8688oOOoooOOoo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FrameResult.FrameType.f8684O000oO000o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FrameResult.FrameType.f8685O00ooO00oo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        AnimationCoordinator animationCoordinator = new AnimationCoordinator();
        f8660oOooOoOooO = animationCoordinator;
        successCounter = new AtomicInteger(0);
        failuresCounter = new AtomicInteger(0);
        criticalCounter = new AtomicInteger(0);
        runningAnimations = new ConcurrentHashMap();
        handler = LazyKt.lazy(new Function0() { // from class: oO0ooǗoO0ooԍǗ.oOooOęoOooOၑę
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AnimationCoordinator.m7334O0O0oO0O0o();
            }
        });
        Runnable runnable = new Runnable() { // from class: oO0ooǗoO0ooԍǗ.oOoooĚoOoooюĚ
            @Override // java.lang.Runnable
            public final void run() {
                AnimationCoordinator.m7335oOOoooOOoo();
            }
        };
        calculatePerformance = runnable;
        Runnable runnable2 = new Runnable() { // from class: oO0ooǗoO0ooԍǗ.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                AnimationCoordinator.m7333O000oO000o();
            }
        };
        clearUnusedFrameLoaders = runnable2;
        animationCoordinator.m7339O00ooO00oo().post(runnable);
        animationCoordinator.m7339O00ooO00oo().post(runnable2);
    }

    private AnimationCoordinator() {
    }

    /* renamed from: O000oŠO000o͗Š */
    public static final void m7333O000oO000o() {
        FrameLoaderFactory.INSTANCE.m7368oOooOoOooO(new Date(System.currentTimeMillis() - 10000));
        f8660oOooOoOooO.m7341O0Oo0O0Oo0();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final Handler m7334O0O0oO0O0o() {
        HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    /* renamed from: oOOooşoOOooವş */
    public static final void m7335oOOoooOOoo() {
        float andSet = successCounter.getAndSet(0);
        float andSet2 = failuresCounter.getAndSet(0);
        float andSet3 = criticalCounter.getAndSet(0);
        float f = andSet + andSet2 + andSet3;
        if (f > 0.0f) {
            float f2 = andSet / f;
            float f3 = andSet3 / f;
            if (andSet2 / f > 0.25f || f3 > 0.1f) {
                for (Map.Entry entry : runningAnimations.entrySet()) {
                    f8660oOooOoOooO.m7343O0o00O0o00((DynamicRenderingFps) entry.getKey(), -((Number) entry.getValue()).intValue());
                }
            } else if (f2 > 0.98f) {
                for (Map.Entry entry2 : runningAnimations.entrySet()) {
                    f8660oOooOoOooO.m7343O0o00O0o00((DynamicRenderingFps) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                }
            }
            runningAnimations.clear();
        }
        f8660oOooOoOooO.m7342O0OooO0Ooo();
    }

    /* renamed from: O00ooťO00ooӂť */
    public final Handler m7339O00ooO00oo() {
        return (Handler) handler.getValue();
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final void m7340O0OOoO0OOo(DynamicRenderingFps animation, FrameResult frameResult) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(frameResult, "frameResult");
        ConcurrentHashMap concurrentHashMap = runningAnimations;
        if (!concurrentHashMap.contains(animation)) {
            concurrentHashMap.put(animation, Integer.valueOf((int) (animation.getAnimationFps() * 0.2f)));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[frameResult.getType().ordinal()];
        if (i == 1) {
            successCounter.incrementAndGet();
        } else if (i == 2) {
            failuresCounter.incrementAndGet();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            criticalCounter.incrementAndGet();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final boolean m7341O0Oo0O0Oo0() {
        return m7339O00ooO00oo().postDelayed(clearUnusedFrameLoaders, 10000L);
    }

    /* renamed from: O0OooūO0Oooېū */
    public final boolean m7342O0OooO0Ooo() {
        return m7339O00ooO00oo().postDelayed(calculatePerformance, 2000L);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void m7343O0o00O0o00(DynamicRenderingFps animation, int delta) {
        int iCoerceIn = RangesKt.coerceIn(animation.mo7325oOooooOooo() + delta, (int) RangesKt.coerceAtLeast(animation.getAnimationFps() * 0.5f, 1.0f), animation.getAnimationFps());
        if (iCoerceIn != animation.mo7325oOooooOooo()) {
            animation.mo7324oOooOoOooO(iCoerceIn);
        }
    }
}
