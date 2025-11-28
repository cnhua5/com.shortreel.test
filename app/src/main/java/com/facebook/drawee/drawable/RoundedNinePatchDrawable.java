package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p242oO0OOoO0OO.O0OOoO0OOo;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/drawee/drawable/RoundedNinePatchDrawable;", "LoO0OOǎoO0OOĚǎ/O0OOoŨO0OOoચŨ;", "Landroid/graphics/drawable/NinePatchDrawable;", "ninePatchDrawable", "<init>", "(Landroid/graphics/drawable/NinePatchDrawable;)V", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RoundedNinePatchDrawable extends O0OOoO0OOo {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedNinePatchDrawable(NinePatchDrawable ninePatchDrawable) {
        super(ninePatchDrawable);
        Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
    }

    @Override // p242oO0OOoO0OO.O0OOoO0OOo, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("RoundedNinePatchDrawable#draw");
        }
        if (!mo17880O0OooO0Ooo()) {
            super.draw(canvas);
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
                return;
            }
            return;
        }
        mo17881O0oO0O0oO0();
        m17893O0o0OO0o0O();
        canvas.clipPath(this.f17933O0OOoO0OOo);
        super.draw(canvas);
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7847oOooooOooo();
        }
    }
}
