package com.facebook.fresco.animation.drawable;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p255oOO0oOO0.oOooOoOooO;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018¨\u0006!"}, d2 = {"Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2DebugDrawListener;", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2$DrawListener;", "<init>", "()V", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "animatedDrawable", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "frameScheduler", "", "frameNumberToDraw", "", "frameDrawn", "isAnimationRunning", "", "animationStartTimeMs", "animationTimeMs", "lastFrameAnimationTimeMs", "actualRenderTimeStartMs", "actualRenderTimeEndMs", "startRenderTimeForNextFrameMs", "scheduledRenderTimeForNextFrameMs", "", "oOooOęoOooOၑę", "(Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;IZZJJJJJJJ)V", "I", "lastFrameNumber", "oOoooĚoOoooюĚ", "skippedFrames", "oOoOŞoOoO๓Ş", "duplicateFrames", "oOOooşoOOooವş", "drawCalls", "Companion", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AnimatedDrawable2DebugDrawListener implements AnimatedDrawable2.DrawListener {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Class f8711O000oO000o = AnimatedDrawable2DebugDrawListener.class;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public int drawCalls;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public int duplicateFrames;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public int lastFrameNumber = -1;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public int skippedFrames;

    @Override // com.facebook.fresco.animation.drawable.AnimatedDrawable2.DrawListener
    /* renamed from: oOooOęoOooOၑę */
    public void mo7378oOooOoOooO(AnimatedDrawable2 animatedDrawable, oOooOoOooO frameScheduler, int frameNumberToDraw, boolean frameDrawn, boolean isAnimationRunning, long animationStartTimeMs, long animationTimeMs, long lastFrameAnimationTimeMs, long actualRenderTimeStartMs, long actualRenderTimeEndMs, long startRenderTimeForNextFrameMs, long scheduledRenderTimeForNextFrameMs) {
        Intrinsics.checkNotNullParameter(animatedDrawable, "animatedDrawable");
        Intrinsics.checkNotNullParameter(frameScheduler, "frameScheduler");
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo = animatedDrawable.get_animationBackend();
        if (oooooooooo != null) {
            int iMo7270oOoOoOoO = oooooooooo.mo7270oOoOoOoO();
            long j = animationTimeMs - lastFrameAnimationTimeMs;
            this.drawCalls++;
            int i = this.lastFrameNumber;
            int i2 = (i + 1) % iMo7270oOoOoOoO;
            if (i2 != frameNumberToDraw) {
                if (i == frameNumberToDraw) {
                    this.duplicateFrames++;
                } else {
                    int i3 = (frameNumberToDraw - i2) % iMo7270oOoOoOoO;
                    if (i3 < 0) {
                        i3 += iMo7270oOoOoOoO;
                    }
                    this.skippedFrames += i3;
                }
            }
            this.lastFrameNumber = frameNumberToDraw;
            p222o0oO0o0oO0.oOooOoOooO.m17248oOooOoOooO(f8711O000oO000o, "draw: frame: %2d, drawn: %b, delay: %3d ms, rendering: %3d ms, prev: %3d ms ago, duplicates: %3d, skipped: %3d, draw calls: %4d, anim time: %6d ms, next start: %6d ms, next scheduled: %6d ms", Integer.valueOf(frameNumberToDraw), Boolean.valueOf(frameDrawn), Long.valueOf((animationTimeMs % frameScheduler.mo7397oOooOoOooO()) - frameScheduler.mo7398oOooooOooo(frameNumberToDraw)), Long.valueOf(actualRenderTimeEndMs - actualRenderTimeStartMs), Long.valueOf(j), Integer.valueOf(this.duplicateFrames), Integer.valueOf(this.skippedFrames), Integer.valueOf(this.drawCalls), Long.valueOf(animationTimeMs), Long.valueOf(startRenderTimeForNextFrameMs), Long.valueOf(scheduledRenderTimeForNextFrameMs));
        }
    }
}
