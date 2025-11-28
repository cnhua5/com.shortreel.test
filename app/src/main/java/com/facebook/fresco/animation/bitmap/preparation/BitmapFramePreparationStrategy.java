package com.facebook.fresco.animation.bitmap.preparation;

import com.facebook.fresco.animation.backend.oOooOoOooO;
import com.facebook.fresco.animation.bitmap.BitmapFrameCache;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JA\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparationStrategy;", "", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparer;", "bitmapFramePreparer", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "bitmapFrameCache", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "animationBackend", "", "lastDrawnFrameNumber", "Lkotlin/Function0;", "", "onAnimationLoaded", "oOoOŞoOoO๓Ş", "(Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparer;Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;ILkotlin/jvm/functions/Function0;)V", "canvasWidth", "canvasHeight", "oOooOęoOooOၑę", "(IILkotlin/jvm/functions/Function0;)V", "frameNumber", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "oOoooĚoOoooюĚ", "(III)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface BitmapFramePreparationStrategy {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static /* synthetic */ void m7302oOOoooOOoo(BitmapFramePreparationStrategy bitmapFramePreparationStrategy, BitmapFramePreparer bitmapFramePreparer, BitmapFrameCache bitmapFrameCache, oOooOoOooO oooooooooo, int i, Function0 function0, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareFrames");
            }
            if ((i2 & 16) != 0) {
                function0 = null;
            }
            bitmapFramePreparationStrategy.mo7299oOoOoOoO(bitmapFramePreparer, bitmapFrameCache, oooooooooo, i, function0);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static void m7303oOoOoOoO(BitmapFramePreparationStrategy bitmapFramePreparationStrategy, BitmapFramePreparer bitmapFramePreparer, BitmapFrameCache bitmapFrameCache, oOooOoOooO animationBackend, int i, Function0 function0) {
            Intrinsics.checkNotNullParameter(bitmapFramePreparer, "bitmapFramePreparer");
            Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
            Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static AbstractC6435oOooOoOooO m7304oOooOoOooO(BitmapFramePreparationStrategy bitmapFramePreparationStrategy, int i, int i2, int i3) {
            return null;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static void m7305oOooooOooo(BitmapFramePreparationStrategy bitmapFramePreparationStrategy, int i, int i2, Function0 function0) {
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    void mo7299oOoOoOoO(BitmapFramePreparer bitmapFramePreparer, BitmapFrameCache bitmapFrameCache, oOooOoOooO animationBackend, int lastDrawnFrameNumber, Function0 onAnimationLoaded);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    void mo7300oOooOoOooO(int canvasWidth, int canvasHeight, Function0 onAnimationLoaded);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    AbstractC6435oOooOoOooO mo7301oOooooOooo(int frameNumber, int canvasWidth, int canvasHeight);
}
