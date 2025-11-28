package com.facebook.fresco.vito.renderer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
/* loaded from: classes4.dex */
public final class ImageRenderer$createRenderCommand$1 implements Function1<Canvas, Unit> {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final /* synthetic */ Matrix f8904O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final /* synthetic */ Shape f8905O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final /* synthetic */ Paint f8906O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ DrawableImageDataModel f8907oOOoooOOoo;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
        m7463oOooOoOooO(canvas);
        return Unit.INSTANCE;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m7463oOooOoOooO(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f8907oOOoooOOoo.getWidth() <= 0 || this.f8907oOOoooOOoo.getHeight() <= 0) {
            this.f8907oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().setBounds((int) ((RectShape) this.f8905O00ooO00oo).getRect().left, (int) ((RectShape) this.f8905O00ooO00oo).getRect().top, (int) ((RectShape) this.f8905O00ooO00oo).getRect().right, (int) ((RectShape) this.f8905O00ooO00oo).getRect().bottom);
        } else {
            this.f8907oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().setBounds(0, 0, this.f8907oOOoooOOoo.getWidth(), this.f8907oOOoooOOoo.getHeight());
            canvas.concat(this.f8904O000oO000o);
        }
        if (!Intrinsics.areEqual(this.f8907oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().getColorFilter(), this.f8906O0O0oO0O0o.getColorFilter())) {
            this.f8907oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().setColorFilter(this.f8906O0O0oO0O0o.getColorFilter());
        }
        this.f8907oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().setAlpha(this.f8906O0O0oO0O0o.getAlpha());
        this.f8907oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().draw(canvas);
    }
}
