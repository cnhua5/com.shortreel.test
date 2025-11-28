package com.facebook.fresco.animation.bitmap.preparation;

import com.facebook.fresco.animation.bitmap.BitmapFrameCache;
import com.facebook.fresco.animation.bitmap.BitmapFrameRenderer;
import com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy;
import com.facebook.fresco.animation.bitmap.preparation.FrameLoaderStrategy;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.AnimationCoordinator;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoaderFactory;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;
import p247oO0o0oO0o0.oOooOoOooO;
import p250oO0ooO0o.C6500oOooooOooo;

@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005*\u00011\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u001e\u0010.\u001a\u0004\u0018\u00010)8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/FrameLoaderStrategy;", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparationStrategy;", "", "canvasWidth", "canvasHeight", "Lkotlin/Function0;", "", "onAnimationLoaded", "oOooOęoOooOၑę", "(IILkotlin/jvm/functions/Function0;)V", "frameNumber", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "oOoooĚoOoooюĚ", "(III)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "LoO0oǕoO0oՏǕ/oOoooĚoOoooюĚ;", "O0Oo0ũO0Oo0ಒũ", "(II)LoO0oǕoO0oՏǕ/oOoooĚoOoooюĚ;", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "animationInformation", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "bitmapFrameRenderer", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderFactory;", "oOoOŞoOoO๓Ş", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoaderFactory;", "frameLoaderFactory", "", "oOOooşoOOooವş", "Z", "downscaleFrameToDrawableDimensions", "", "O000oŠO000o͗Š", "Ljava/lang/String;", "cacheKey", "O00ooťO00ooӂť", "I", "animationWidth", "O0O0oŦO0O0oࢼŦ", "animationHeight", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoader;", "O0OOoŨO0OOoચŨ", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoader;", "O0OooūO0Oooېū", "()Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoader;", "frameLoader", "maxAnimationFps", "currentFps", "com/facebook/fresco/animation/bitmap/preparation/FrameLoaderStrategy$dynamicFpsRender$1", "O0o00ŬO0o00̹Ŭ", "Lcom/facebook/fresco/animation/bitmap/preparation/FrameLoaderStrategy$dynamicFpsRender$1;", "dynamicFpsRender", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameLoaderStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameLoaderStrategy.kt\ncom/facebook/fresco/animation/bitmap/preparation/FrameLoaderStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
/* loaded from: classes4.dex */
public final class FrameLoaderStrategy implements BitmapFramePreparationStrategy {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final String cacheKey;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final int animationWidth;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final int animationHeight;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public FrameLoader frameLoader;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public final int maxAnimationFps;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public int currentFps;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public final FrameLoaderStrategy$dynamicFpsRender$1 dynamicFpsRender;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final boolean downscaleFrameToDrawableDimensions;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final FrameLoaderFactory frameLoaderFactory;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final oOooOoOooO animationInformation;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final BitmapFrameRenderer bitmapFrameRenderer;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Unit m7319O0o00O0o00() {
        return Unit.INSTANCE;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C6500oOooooOooo m7321O0Oo0O0Oo0(int canvasWidth, int canvasHeight) {
        if (!this.downscaleFrameToDrawableDimensions) {
            return new C6500oOooooOooo(this.animationWidth, this.animationHeight);
        }
        int iCoerceAtMost = this.animationWidth;
        int iCoerceAtMost2 = this.animationHeight;
        if (canvasWidth < iCoerceAtMost || canvasHeight < iCoerceAtMost2) {
            double d = iCoerceAtMost / iCoerceAtMost2;
            if (canvasHeight > canvasWidth) {
                iCoerceAtMost2 = RangesKt.coerceAtMost(canvasHeight, iCoerceAtMost2);
                iCoerceAtMost = (int) (iCoerceAtMost2 * d);
            } else {
                iCoerceAtMost = RangesKt.coerceAtMost(canvasWidth, iCoerceAtMost);
                iCoerceAtMost2 = (int) (iCoerceAtMost / d);
            }
        }
        return new C6500oOooooOooo(iCoerceAtMost, iCoerceAtMost2);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final FrameLoader m7322O0OooO0Ooo() {
        if (this.frameLoader == null) {
            this.frameLoader = this.frameLoaderFactory.m7367oOooooOooo(this.cacheKey, this.bitmapFrameRenderer, this.animationInformation);
        }
        return this.frameLoader;
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7299oOoOoOoO(BitmapFramePreparer bitmapFramePreparer, BitmapFrameCache bitmapFrameCache, com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo, int i, Function0 function0) {
        BitmapFramePreparationStrategy.DefaultImpls.m7303oOoOoOoO(this, bitmapFramePreparer, bitmapFrameCache, oooooooooo, i, function0);
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy
    /* renamed from: oOooOęoOooOၑę */
    public void mo7300oOooOoOooO(int canvasWidth, int canvasHeight, Function0 onAnimationLoaded) {
        if (canvasWidth <= 0 || canvasHeight <= 0 || this.animationWidth <= 0 || this.animationHeight <= 0) {
            return;
        }
        C6500oOooooOooo c6500oOooooOoooM7321O0Oo0O0Oo0 = m7321O0Oo0O0Oo0(canvasWidth, canvasHeight);
        FrameLoader frameLoaderM7322O0OooO0Ooo = m7322O0OooO0Ooo();
        if (frameLoaderM7322O0OooO0Ooo != null) {
            int iM17942oOooooOooo = c6500oOooooOoooM7321O0Oo0O0Oo0.m17942oOooooOooo();
            int iM17942oOooooOooo2 = c6500oOooooOoooM7321O0Oo0O0Oo0.m17942oOooooOooo();
            if (onAnimationLoaded == null) {
                onAnimationLoaded = new Function0() { // from class: oO0oǕoO0oՏǕ.oOooOęoOooOၑę
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FrameLoaderStrategy.m7319O0o00O0o00();
                    }
                };
            }
            frameLoaderM7322O0OooO0Ooo.mo7357oOooOoOooO(iM17942oOooooOooo, iM17942oOooooOooo2, onAnimationLoaded);
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy
    /* renamed from: oOoooĚoOoooюĚ */
    public AbstractC6435oOooOoOooO mo7301oOooooOooo(int frameNumber, int canvasWidth, int canvasHeight) {
        C6500oOooooOooo c6500oOooooOoooM7321O0Oo0O0Oo0 = m7321O0Oo0O0Oo0(canvasWidth, canvasHeight);
        FrameLoader frameLoaderM7322O0OooO0Ooo = m7322O0OooO0Ooo();
        FrameResult frameResultMo7356oOoOoOoO = frameLoaderM7322O0OooO0Ooo != null ? frameLoaderM7322O0OooO0Ooo.mo7356oOoOoOoO(frameNumber, c6500oOooooOoooM7321O0Oo0O0Oo0.m17942oOooooOooo(), c6500oOooooOoooM7321O0Oo0O0Oo0.m17941oOooOoOooO()) : null;
        if (frameResultMo7356oOoOoOoO != null) {
            AnimationCoordinator.f8660oOooOoOooO.m7340O0OOoO0OOo(this.dynamicFpsRender, frameResultMo7356oOoOoOoO);
        }
        if (frameResultMo7356oOoOoOoO != null) {
            return frameResultMo7356oOoOoOoO.getBitmapRef();
        }
        return null;
    }
}
