package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import com.airbnb.lottie.O0ooO0oo;
import com.facebook.fresco.animation.bitmap.BitmapFrameRenderer;
import com.facebook.fresco.animation.bitmap.preparation.loadframe.FpsCompressorInfo;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p258oOOO0oOOO0.oOooOoOooO;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderFactory;", "", "", "cacheKey", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "bitmapFrameRenderer", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "animationInformation", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoader;", "oOoooĚoOoooюĚ", "(Ljava/lang/String;Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;)Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoader;", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "oOooOęoOooOၑę", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "platformBitmapFactory", "", "I", "maxFpsRender", "oOoOŞoOoO๓Ş", "bufferLengthMilliseconds", "Companion", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FrameLoaderFactory {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: oOOooşoOOooವş */
    public static final ConcurrentHashMap f8678oOOoooOOoo = new ConcurrentHashMap();

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public final int bufferLengthMilliseconds;

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final oOooOoOooO platformBitmapFactory;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public final int maxFpsRender;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderFactory$Companion;", "", "<init>", "()V", "Ljava/util/Date;", "until", "", "oOooOęoOooOၑę", "(Ljava/util/Date;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "", "UNUSED_FRAME_LOADERS", "Ljava/util/concurrent/ConcurrentHashMap;", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimationLoaderFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationLoaderFactory.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderFactory$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,65:1\n535#2:66\n520#2,6:67\n216#3,2:73\n*S KotlinDebug\n*F\n+ 1 AnimationLoaderFactory.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderFactory$Companion\n*L\n53#1:66\n53#1:67,6\n55#1:73,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOooOęoOooOၑę */
        public final void m7368oOooOoOooO(Date until) {
            Intrinsics.checkNotNullParameter(until, "until");
            synchronized (FrameLoaderFactory.f8678oOOoooOOoo) {
                ConcurrentHashMap concurrentHashMap = FrameLoaderFactory.f8678oOOoooOOoo;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = concurrentHashMap.entrySet().iterator();
                if (it.hasNext()) {
                    O0ooO0oo.m6003oOooOoOooO(((Map.Entry) it.next()).getValue());
                    throw null;
                }
                Iterator it2 = linkedHashMap.entrySet().iterator();
                if (it2.hasNext()) {
                    O0ooO0oo.m6003oOooOoOooO(((Map.Entry) it2.next()).getValue());
                    throw null;
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        private Companion() {
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final FrameLoader m7367oOooooOooo(String cacheKey, BitmapFrameRenderer bitmapFrameRenderer, p247oO0o0oO0o0.oOooOoOooO animationInformation) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        ConcurrentHashMap concurrentHashMap = f8678oOOoooOOoo;
        synchronized (concurrentHashMap) {
            O0ooO0oo.m6003oOooOoOooO(concurrentHashMap.get(cacheKey));
            Unit unit = Unit.INSTANCE;
        }
        return new BufferFrameLoader(this.platformBitmapFactory, bitmapFrameRenderer, new FpsCompressorInfo(this.maxFpsRender), animationInformation, this.bufferLengthMilliseconds);
    }
}
