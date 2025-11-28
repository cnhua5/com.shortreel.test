package com.facebook.fresco.animation.bitmap.preparation;

import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.DynamicRenderingFps;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"com/facebook/fresco/animation/bitmap/preparation/FrameLoaderStrategy$dynamicFpsRender$1", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/DynamicRenderingFps;", "", "renderingFps", "", "oOooOęoOooOၑę", "(I)V", "I", "oOoOŞoOoO๓Ş", "()I", "animationFps", "oOoooĚoOoooюĚ", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FrameLoaderStrategy$dynamicFpsRender$1 implements DynamicRenderingFps {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final int animationFps;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final /* synthetic */ FrameLoaderStrategy f8647oOooooOooo;

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.DynamicRenderingFps
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
    public int getAnimationFps() {
        return this.animationFps;
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.DynamicRenderingFps
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7324oOooOoOooO(int renderingFps) {
        if (renderingFps != this.f8647oOooooOooo.currentFps) {
            FrameLoaderStrategy frameLoaderStrategy = this.f8647oOooooOooo;
            frameLoaderStrategy.currentFps = RangesKt.coerceIn(renderingFps, 1, frameLoaderStrategy.maxAnimationFps);
            FrameLoader frameLoaderM7322O0OooO0Ooo = this.f8647oOooooOooo.m7322O0OooO0Ooo();
            if (frameLoaderM7322O0OooO0Ooo != null) {
                frameLoaderM7322O0OooO0Ooo.mo7358oOooooOooo(this.f8647oOooooOooo.currentFps);
            }
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.DynamicRenderingFps
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int mo7325oOooooOooo() {
        return this.f8647oOooooOooo.currentFps;
    }
}
