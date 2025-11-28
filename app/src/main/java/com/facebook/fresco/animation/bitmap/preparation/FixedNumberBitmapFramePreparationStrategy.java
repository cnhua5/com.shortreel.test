package com.facebook.fresco.animation.bitmap.preparation;

import com.facebook.fresco.animation.backend.oOooOoOooO;
import com.facebook.fresco.animation.bitmap.BitmapFrameCache;
import com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/FixedNumberBitmapFramePreparationStrategy;", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparationStrategy;", "", "framesToPrepare", "<init>", "(I)V", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparer;", "bitmapFramePreparer", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "bitmapFrameCache", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "animationBackend", "lastDrawnFrameNumber", "Lkotlin/Function0;", "", "onAnimationLoaded", "oOoOŞoOoO๓Ş", "(Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparer;Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;ILkotlin/jvm/functions/Function0;)V", "oOooOęoOooOၑę", "I", "Ljava/lang/Class;", "oOoooĚoOoooюĚ", "Ljava/lang/Class;", "TAG", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FixedNumberBitmapFramePreparationStrategy implements BitmapFramePreparationStrategy {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final int framesToPrepare;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final Class TAG;

    @JvmOverloads
    public FixedNumberBitmapFramePreparationStrategy() {
        this(0, 1, null);
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7299oOoOoOoO(BitmapFramePreparer bitmapFramePreparer, BitmapFrameCache bitmapFrameCache, oOooOoOooO animationBackend, int lastDrawnFrameNumber, Function0 onAnimationLoaded) {
        Intrinsics.checkNotNullParameter(bitmapFramePreparer, "bitmapFramePreparer");
        Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
        Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
        int i = this.framesToPrepare;
        int i2 = 1;
        if (1 <= i) {
            while (true) {
                int iMo7270oOoOoOoO = (lastDrawnFrameNumber + i2) % animationBackend.mo7270oOoOoOoO();
                if (p222o0oO0o0oO0.oOooOoOooO.m17233O0OooO0Ooo(2)) {
                    p222o0oO0o0oO0.oOooOoOooO.m17235O0o0OO0o0O(this.TAG, "Preparing frame %d, last drawn: %d", Integer.valueOf(iMo7270oOoOoOoO), Integer.valueOf(lastDrawnFrameNumber));
                }
                if (!bitmapFramePreparer.mo7306oOooOoOooO(bitmapFrameCache, animationBackend, iMo7270oOoOoOoO)) {
                    return;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (onAnimationLoaded != null) {
            onAnimationLoaded.invoke();
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy
    /* renamed from: oOooOęoOooOၑę */
    public void mo7300oOooOoOooO(int i, int i2, Function0 function0) {
        BitmapFramePreparationStrategy.DefaultImpls.m7305oOooooOooo(this, i, i2, function0);
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy
    /* renamed from: oOoooĚoOoooюĚ */
    public AbstractC6435oOooOoOooO mo7301oOooooOooo(int i, int i2, int i3) {
        return BitmapFramePreparationStrategy.DefaultImpls.m7304oOooOoOooO(this, i, i2, i3);
    }

    public FixedNumberBitmapFramePreparationStrategy(int i) {
        this.framesToPrepare = i;
        this.TAG = FixedNumberBitmapFramePreparationStrategy.class;
    }

    public /* synthetic */ FixedNumberBitmapFramePreparationStrategy(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i);
    }
}
