package com.facebook.fresco.animation.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.facebook.fresco.animation.backend.oOooOoOooO;
import com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparationStrategy;
import com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparer;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 i2\u00020\u00012\u00020\u0002:\u0003jkiJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u0005J'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0019\u0010\"\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010%\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00032\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0002¢\u0006\u0004\b,\u0010-J/\u00102\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010.\u001a\u00020*2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J'\u00104\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010.\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00105J7\u00107\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00032\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010=R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010CR\u0014\u0010F\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010ER\u0016\u0010I\u001a\u0004\u0018\u00010G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010HR\u0016\u0010L\u001a\u0004\u0018\u00010J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010KR\u0019\u0010Q\u001a\u0004\u0018\u00010M8\u0006¢\u0006\f\n\u0004\b\n\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010SR\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010VR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010XR\u0016\u0010Z\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010YR\u0016\u0010[\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010YR\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010]R\u0014\u0010a\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010`R\u0016\u0010b\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010YR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010dR\u0018\u0010h\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006l"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend;", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "", "", "oOoOŞoOoO๓Ş", "()I", "frameNumber", "O0Oo0ũO0Oo0ಒũ", "(I)I", "oOooOęoOooOၑę", "O0OOoŨO0OOoચŨ", "Landroid/graphics/drawable/Drawable;", "parent", "Landroid/graphics/Canvas;", "canvas", "", "O0o00ŬO0o00̹Ŭ", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;I)Z", "alpha", "", "O0OooūO0Oooېū", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "O00ooťO00ooӂť", "(Landroid/graphics/ColorFilter;)V", "Landroid/graphics/Rect;", "bounds", "O000oŠO000o͗Š", "(Landroid/graphics/Rect;)V", "oOoooĚoOoooюĚ", "oOOooşoOOooವş", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę$oOooOęoOooOၑę;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "O0O0oŦO0O0oࢼŦ", "(Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę$oOooOęoOooOၑę;)V", "frameType", "O0oO0űO0oO0ƙű", "(Landroid/graphics/Canvas;II)Z", "O0oOoųO0oOoৈų", "()V", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "targetBitmap", "O0oOOŲO0oOOࢲŲ", "(ILo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;)Z", "bitmap", "", "currentBoundsWidth", "currentBoundsHeight", "O0oo0ŴO0oo0ဉŴ", "(ILandroid/graphics/Bitmap;FF)Z", "O0o0OŮO0o0OࢎŮ", "(ILandroid/graphics/Bitmap;Landroid/graphics/Canvas;)V", "bitmapReference", "O0o0oůO0o0oͻů", "(ILo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;Landroid/graphics/Canvas;I)Z", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "platformBitmapFactory", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "bitmapFrameCache", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "animationInformation", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "bitmapFrameRenderer", "Z", "isNewRenderImplementation", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparationStrategy;", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparationStrategy;", "bitmapFramePreparationStrategy", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparer;", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparer;", "bitmapFramePreparer", "", "[F", "getCornerRadii", "()[F", "cornerRadii", "Landroid/graphics/Bitmap$Config;", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Rect;", "I", "bitmapWidth", "bitmapHeight", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "path", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "matrix", "pathFrameNumber", "Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend$FrameListener;", "Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend$FrameListener;", "frameListener", "O0ooŵO0ooॷŵ", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę$oOooOęoOooOၑę;", "animationListener", "Companion", "FrameListener", "FrameType", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BitmapAnimationBackend implements oOooOoOooO {

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static final Class f8594O0oooO0ooo = BitmapAnimationBackend.class;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final boolean isNewRenderImplementation;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final BitmapFramePreparationStrategy bitmapFramePreparationStrategy;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final BitmapFramePreparer bitmapFramePreparer;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final float[] cornerRadii;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public final Bitmap.Config bitmapConfig;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public final Paint paint;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public Rect bounds;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public int bitmapWidth;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public int bitmapHeight;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from kotlin metadata */
    public final Path path;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from kotlin metadata */
    public final Matrix matrix;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from kotlin metadata */
    public int pathFrameNumber;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from kotlin metadata */
    public FrameListener frameListener;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from kotlin metadata */
    public oOooOoOooO.InterfaceC0258oOooOoOooO animationListener;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final BitmapFrameRenderer bitmapFrameRenderer;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final p247oO0o0oO0o0.oOooOoOooO animationInformation;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final p258oOOO0oOOO0.oOooOoOooO platformBitmapFactory;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final BitmapFrameCache bitmapFrameCache;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend$FrameListener;", "", "Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend;", "backend", "", "frameNumber", "", "oOoOŞoOoO๓Ş", "(Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend;I)V", "frameType", "oOooOęoOooOၑę", "(Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend;II)V", "oOoooĚoOoooюĚ", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface FrameListener {
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        void m7279oOoOoOoO(BitmapAnimationBackend backend, int frameNumber);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void m7280oOooOoOooO(BitmapAnimationBackend backend, int frameNumber, int frameType);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void m7281oOooooOooo(BitmapAnimationBackend backend, int frameNumber);
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/BitmapAnimationBackend$FrameType;", "", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface FrameType {
    }

    @Override // com.facebook.fresco.animation.backend.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š */
    public void mo7262O000oO000o(Rect bounds) {
        this.bounds = bounds;
        this.bitmapFrameRenderer.mo7290O000oO000o(bounds);
        m7277O0oOoO0oOo();
    }

    @Override // com.facebook.fresco.animation.backend.oOooOoOooO
    /* renamed from: O00ooťO00ooӂť */
    public void mo7263O00ooO00oo(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    @Override // com.facebook.fresco.animation.backend.oOooOoOooO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7264O0O0oO0O0o(oOooOoOooO.InterfaceC0258oOooOoOooO listener) {
        this.animationListener = listener;
    }

    @Override // p247oO0o0oO0o0.oOooOoOooO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public int mo7265O0OOoO0OOo() {
        return this.animationInformation.mo7265O0OOoO0OOo();
    }

    @Override // p247oO0o0oO0o0.oOooOoOooO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int mo7266O0Oo0O0Oo0(int frameNumber) {
        return this.animationInformation.mo7266O0Oo0O0Oo0(frameNumber);
    }

    @Override // com.facebook.fresco.animation.backend.oOooOoOooO
    /* renamed from: O0OooūO0Oooېū */
    public void mo7267O0OooO0Ooo(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // com.facebook.fresco.animation.backend.oOooOoOooO
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean mo7268O0o00O0o00(Drawable parent, Canvas canvas, int frameNumber) throws Throwable {
        BitmapFramePreparer bitmapFramePreparer;
        BitmapFramePreparationStrategy bitmapFramePreparationStrategy;
        FrameListener frameListener;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        FrameListener frameListener2 = this.frameListener;
        if (frameListener2 != null) {
            frameListener2.m7279oOoOoOoO(this, frameNumber);
        }
        boolean zM7275O0oO0O0oO0 = m7275O0oO0O0oO0(canvas, frameNumber, 0);
        if (!zM7275O0oO0O0oO0 && (frameListener = this.frameListener) != null) {
            frameListener.m7281oOooooOooo(this, frameNumber);
        }
        if (!this.isNewRenderImplementation && (bitmapFramePreparer = this.bitmapFramePreparer) != null && (bitmapFramePreparationStrategy = this.bitmapFramePreparationStrategy) != null) {
            BitmapFramePreparationStrategy.DefaultImpls.m7302oOOoooOOoo(bitmapFramePreparationStrategy, bitmapFramePreparer, this.bitmapFrameCache, this, frameNumber, null, 16, null);
        }
        return zM7275O0oO0O0oO0;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m7273O0o0OO0o0O(int frameNumber, Bitmap bitmap, Canvas canvas) {
        Rect rect = this.bounds;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.paint);
        } else if (m7278O0oo0O0oo0(frameNumber, bitmap, rect.width(), rect.height())) {
            canvas.drawPath(this.path, this.paint);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.paint);
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final boolean m7274O0o0oO0o0o(int frameNumber, AbstractC6435oOooOoOooO bitmapReference, Canvas canvas, int frameType) {
        if (bitmapReference == null || !AbstractC6435oOooOoOooO.m17338OOOoOOOo(bitmapReference)) {
            return false;
        }
        Object objM17344O0oO0O0oO0 = bitmapReference.m17344O0oO0O0oO0();
        Intrinsics.checkNotNullExpressionValue(objM17344O0oO0O0oO0, "get(...)");
        m7273O0o0OO0o0O(frameNumber, (Bitmap) objM17344O0oO0O0oO0, canvas);
        if (frameType != 3 && !this.isNewRenderImplementation) {
            this.bitmapFrameCache.mo7286oOooOoOooO(frameNumber, bitmapReference, frameType);
        }
        FrameListener frameListener = this.frameListener;
        if (frameListener == null) {
            return true;
        }
        frameListener.m7280oOooOoOooO(this, frameNumber, frameType);
        return true;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean m7275O0oO0O0oO0(Canvas canvas, int frameNumber, int frameType) throws Throwable {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOMo7282O000oO000o;
        boolean zM7274O0o0oO0o0o;
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO = null;
        try {
            boolean z = false;
            int i = 1;
            if (this.isNewRenderImplementation) {
                BitmapFramePreparationStrategy bitmapFramePreparationStrategy = this.bitmapFramePreparationStrategy;
                AbstractC6435oOooOoOooO abstractC6435oOooOoOooOMo7301oOooooOooo = bitmapFramePreparationStrategy != null ? bitmapFramePreparationStrategy.mo7301oOooooOooo(frameNumber, canvas.getWidth(), canvas.getHeight()) : null;
                if (abstractC6435oOooOoOooOMo7301oOooooOooo != null) {
                    try {
                        if (abstractC6435oOooOoOooOMo7301oOooooOooo.mo17334O0ooO0oo()) {
                            Object objM17344O0oO0O0oO0 = abstractC6435oOooOoOooOMo7301oOooooOooo.m17344O0oO0O0oO0();
                            Intrinsics.checkNotNullExpressionValue(objM17344O0oO0O0oO0, "get(...)");
                            m7273O0o0OO0o0O(frameNumber, (Bitmap) objM17344O0oO0O0oO0, canvas);
                            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOMo7301oOooooOooo);
                            return true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        abstractC6435oOooOoOooO = abstractC6435oOooOoOooOMo7301oOooooOooo;
                        AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooO);
                        throw th;
                    }
                }
                BitmapFramePreparationStrategy bitmapFramePreparationStrategy2 = this.bitmapFramePreparationStrategy;
                if (bitmapFramePreparationStrategy2 != null) {
                    bitmapFramePreparationStrategy2.mo7300oOooOoOooO(canvas.getWidth(), canvas.getHeight(), null);
                }
                AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOMo7301oOooooOooo);
                return false;
            }
            if (frameType == 0) {
                abstractC6435oOooOoOooOMo7282O000oO000o = this.bitmapFrameCache.mo7282O000oO000o(frameNumber);
                zM7274O0o0oO0o0o = m7274O0o0oO0o0o(frameNumber, abstractC6435oOooOoOooOMo7282O000oO000o, canvas, 0);
            } else if (frameType == 1) {
                abstractC6435oOooOoOooOMo7282O000oO000o = this.bitmapFrameCache.mo7283O00ooO00oo(frameNumber, this.bitmapWidth, this.bitmapHeight);
                if (m7276O0oOOO0oOO(frameNumber, abstractC6435oOooOoOooOMo7282O000oO000o) && m7274O0o0oO0o0o(frameNumber, abstractC6435oOooOoOooOMo7282O000oO000o, canvas, 1)) {
                    z = true;
                }
                zM7274O0o0oO0o0o = z;
                i = 2;
            } else if (frameType == 2) {
                try {
                    abstractC6435oOooOoOooOMo7282O000oO000o = this.platformBitmapFactory.m18059oOooooOooo(this.bitmapWidth, this.bitmapHeight, this.bitmapConfig);
                    if (m7276O0oOOO0oOO(frameNumber, abstractC6435oOooOoOooOMo7282O000oO000o) && m7274O0o0oO0o0o(frameNumber, abstractC6435oOooOoOooOMo7282O000oO000o, canvas, 2)) {
                        z = true;
                    }
                    zM7274O0o0oO0o0o = z;
                    i = 3;
                } catch (RuntimeException e) {
                    p222o0oO0o0oO0.oOooOoOooO.m17240O0oo0O0oo0(f8594O0oooO0ooo, "Failed to create frame bitmap", e);
                    AbstractC6435oOooOoOooO.m17337O0o00O0o00(null);
                    return false;
                }
            } else {
                if (frameType != 3) {
                    AbstractC6435oOooOoOooO.m17337O0o00O0o00(null);
                    return false;
                }
                abstractC6435oOooOoOooOMo7282O000oO000o = this.bitmapFrameCache.mo7287oOooooOooo(frameNumber);
                zM7274O0o0oO0o0o = m7274O0o0oO0o0o(frameNumber, abstractC6435oOooOoOooOMo7282O000oO000o, canvas, 3);
                i = -1;
            }
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOMo7282O000oO000o);
            return (zM7274O0o0oO0o0o || i == -1) ? zM7274O0o0oO0o0o : m7275O0oO0O0oO0(canvas, frameNumber, i);
        } catch (Throwable th2) {
            th = th2;
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooO);
            throw th;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final boolean m7276O0oOOO0oOO(int frameNumber, AbstractC6435oOooOoOooO targetBitmap) {
        if (targetBitmap == null || !targetBitmap.mo17334O0ooO0oo()) {
            return false;
        }
        BitmapFrameRenderer bitmapFrameRenderer = this.bitmapFrameRenderer;
        Object objM17344O0oO0O0oO0 = targetBitmap.m17344O0oO0O0oO0();
        Intrinsics.checkNotNullExpressionValue(objM17344O0oO0O0oO0, "get(...)");
        boolean zMo7292oOooOoOooO = bitmapFrameRenderer.mo7292oOooOoOooO(frameNumber, (Bitmap) objM17344O0oO0O0oO0);
        if (!zMo7292oOooOoOooO) {
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(targetBitmap);
        }
        return zMo7292oOooOoOooO;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m7277O0oOoO0oOo() {
        int iMo7293oOooooOooo = this.bitmapFrameRenderer.mo7293oOooooOooo();
        this.bitmapWidth = iMo7293oOooooOooo;
        if (iMo7293oOooooOooo == -1) {
            Rect rect = this.bounds;
            this.bitmapWidth = rect != null ? rect.width() : -1;
        }
        int iMo7291oOOoooOOoo = this.bitmapFrameRenderer.mo7291oOOoooOOoo();
        this.bitmapHeight = iMo7291oOOoooOOoo;
        if (iMo7291oOOoooOOoo == -1) {
            Rect rect2 = this.bounds;
            this.bitmapHeight = rect2 != null ? rect2.height() : -1;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m7278O0oo0O0oo0(int frameNumber, Bitmap bitmap, float currentBoundsWidth, float currentBoundsHeight) {
        if (this.cornerRadii == null) {
            return false;
        }
        if (frameNumber == this.pathFrameNumber) {
            return true;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.matrix.setRectToRect(new RectF(0.0f, 0.0f, this.bitmapWidth, this.bitmapHeight), new RectF(0.0f, 0.0f, currentBoundsWidth, currentBoundsHeight), Matrix.ScaleToFit.FILL);
        bitmapShader.setLocalMatrix(this.matrix);
        this.paint.setShader(bitmapShader);
        this.path.addRoundRect(new RectF(0.0f, 0.0f, currentBoundsWidth, currentBoundsHeight), this.cornerRadii, Path.Direction.CW);
        this.pathFrameNumber = frameNumber;
        return true;
    }

    @Override // com.facebook.fresco.animation.backend.oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: from getter */
    public int getBitmapHeight() {
        return this.bitmapHeight;
    }

    @Override // p247oO0o0oO0o0.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo7270oOoOoOoO() {
        return this.animationInformation.mo7270oOoOoOoO();
    }

    @Override // p247oO0o0oO0o0.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public int mo7271oOooOoOooO() {
        return this.animationInformation.mo7271oOooOoOooO();
    }

    @Override // com.facebook.fresco.animation.backend.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: from getter */
    public int getBitmapWidth() {
        return this.bitmapWidth;
    }
}
