package com.facebook.fresco.vito.renderer;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nImageRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRenderer.kt\ncom/facebook/fresco/vito/renderer/ImageRenderer$createRenderCommand$2\n+ 2 ImageRenderer.kt\ncom/facebook/fresco/vito/renderer/ImageRenderer\n*L\n1#1,133:1\n128#2,3:134\n*S KotlinDebug\n*F\n+ 1 ImageRenderer.kt\ncom/facebook/fresco/vito/renderer/ImageRenderer$createRenderCommand$2\n*L\n104#1:134,3\n*E\n"})
/* loaded from: classes4.dex */
public final class ImageRenderer$createRenderCommand$2 implements Function1<Canvas, Unit> {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final /* synthetic */ Paint f8908O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final /* synthetic */ Matrix f8909O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final /* synthetic */ Shape f8910O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ DrawableImageDataModel f8911oOOoooOOoo;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
        m7464oOooOoOooO(canvas);
        return Unit.INSTANCE;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m7464oOooOoOooO(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f8911oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().setBounds(0, 0, this.f8911oOOoooOOoo.getWidth(), this.f8911oOOoooOOoo.getHeight());
        if (this.f8911oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().getColorFilter() != null) {
            this.f8911oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().setColorFilter(null);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f8911oOOoooOOoo.getWidth(), this.f8911oOOoooOOoo.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        this.f8911oOOoooOOoo.getCom.thinkup.expressad.foundation.m0.mn.n java.lang.String().draw(new Canvas(bitmapCreateBitmap));
        ImageRenderer imageRenderer = ImageRenderer.f8900oOooOoOooO;
        Paint paint = this.f8908O000oO000o;
        Matrix matrix = this.f8909O00ooO00oo;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.getShader().setLocalMatrix(matrix);
        this.f8910O0O0oO0O0o.mo7458oOooOoOooO(canvas, this.f8908O000oO000o);
    }
}
