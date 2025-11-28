package com.facebook.fresco.vito.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
/* loaded from: classes4.dex */
public final class ImageRenderer$bitmapRenderCommand$1 implements Function1<Canvas, Unit> {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final /* synthetic */ Bitmap f8901O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final /* synthetic */ Paint f8902O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ Matrix f8903oOOoooOOoo;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
        m7462oOooOoOooO(canvas);
        return Unit.INSTANCE;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m7462oOooOoOooO(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.concat(this.f8903oOOoooOOoo);
        canvas.drawBitmap(this.f8901O000oO000o, 0.0f, 0.0f, this.f8902O00ooO00oo);
    }
}
