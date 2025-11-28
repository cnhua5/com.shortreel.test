package com.facebook.fresco.animation.bitmap;

import kotlin.Metadata;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u0016J\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J/\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "", "", "frameNumber", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "O000oŠO000o͗Š", "(I)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "width", "height", "O00ooťO00ooӂť", "(III)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "", "oOOooşoOOooವş", "(I)Z", "bitmapReference", "frameType", "", "oOooOęoOooOၑę", "(ILo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;I)V", "oOoOŞoOoO๓Ş", "FrameCacheListener", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface BitmapFrameCache {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache$FrameCacheListener;", "", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "bitmapFrameCache", "", "frameNumber", "", "oOooOęoOooOၑę", "(Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;I)V", "oOoooĚoOoooюĚ", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface FrameCacheListener {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void m7288oOooOoOooO(BitmapFrameCache bitmapFrameCache, int frameNumber);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void m7289oOooooOooo(BitmapFrameCache bitmapFrameCache, int frameNumber);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    AbstractC6435oOooOoOooO mo7282O000oO000o(int frameNumber);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    AbstractC6435oOooOoOooO mo7283O00ooO00oo(int frameNumber, int width, int height);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    boolean mo7284oOOoooOOoo(int frameNumber);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    void mo7285oOoOoOoO(int frameNumber, AbstractC6435oOooOoOooO bitmapReference, int frameType);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    void mo7286oOooOoOooO(int frameNumber, AbstractC6435oOooOoOooO bitmapReference, int frameType);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    AbstractC6435oOooOoOooO mo7287oOooooOooo(int frameNumber);
}
