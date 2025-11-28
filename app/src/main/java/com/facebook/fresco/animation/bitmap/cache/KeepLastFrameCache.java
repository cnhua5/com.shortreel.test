package com.facebook.fresco.animation.bitmap.cache;

import android.graphics.Bitmap;
import com.facebook.fresco.animation.bitmap.BitmapFrameCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001e¨\u0006!"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/cache/KeepLastFrameCache;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "<init>", "()V", "", "frameNumber", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "O000oŠO000o͗Š", "(I)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "width", "height", "O00ooťO00ooӂť", "(III)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "", "oOOooşoOOooವş", "(I)Z", "bitmapReference", "frameType", "", "oOooOęoOooOၑę", "(ILo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;I)V", "oOoOŞoOoO๓Ş", "O0O0oŦO0O0oࢼŦ", "I", "lastFrameNumber", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache$FrameCacheListener;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache$FrameCacheListener;", "frameCacheListener", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "lastBitmapReference", "Companion", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class KeepLastFrameCache implements BitmapFrameCache {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public AbstractC6435oOooOoOooO lastBitmapReference;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public int lastFrameNumber = -1;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public BitmapFrameCache.FrameCacheListener frameCacheListener;

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: O000oŠO000o͗Š */
    public synchronized AbstractC6435oOooOoOooO mo7282O000oO000o(int frameNumber) {
        return this.lastFrameNumber == frameNumber ? AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.lastBitmapReference) : null;
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: O00ooťO00ooӂť */
    public synchronized AbstractC6435oOooOoOooO mo7283O00ooO00oo(int frameNumber, int width, int height) {
        try {
        } finally {
            m7298O0O0oO0O0o();
        }
        return AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.lastBitmapReference);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final synchronized void m7298O0O0oO0O0o() {
        BitmapFrameCache.FrameCacheListener frameCacheListener;
        try {
            int i = this.lastFrameNumber;
            if (i != -1 && (frameCacheListener = this.frameCacheListener) != null) {
                frameCacheListener.m7289oOooooOooo(this, i);
            }
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(this.lastBitmapReference);
            this.lastBitmapReference = null;
            this.lastFrameNumber = -1;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOOooşoOOooವş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean mo7284oOOoooOOoo(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.lastFrameNumber     // Catch: java.lang.Throwable -> Lf
            if (r2 != r0) goto L11
            o0oo0ǅo0oo0࣪ǅ.oOooOęoOooOၑę r2 = r1.lastBitmapReference     // Catch: java.lang.Throwable -> Lf
            boolean r2 = p229o0oo0o0oo0.AbstractC6435oOooOoOooO.m17338OOOoOOOo(r2)     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L11
            r2 = 1
            goto L12
        Lf:
            r2 = move-exception
            goto L14
        L11:
            r2 = 0
        L12:
            monitor-exit(r1)
            return r2
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.fresco.animation.bitmap.cache.KeepLastFrameCache.mo7284oOOoooOOoo(int):boolean");
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7285oOoOoOoO(int frameNumber, AbstractC6435oOooOoOooO bitmapReference, int frameType) {
        Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOooOęoOooOၑę */
    public synchronized void mo7286oOooOoOooO(int frameNumber, AbstractC6435oOooOoOooO bitmapReference, int frameType) {
        BitmapFrameCache.FrameCacheListener frameCacheListener;
        try {
            Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
            if (this.lastBitmapReference != null) {
                Object objM17344O0oO0O0oO0 = bitmapReference.m17344O0oO0O0oO0();
                AbstractC6435oOooOoOooO abstractC6435oOooOoOooO = this.lastBitmapReference;
                if (Intrinsics.areEqual(objM17344O0oO0O0oO0, abstractC6435oOooOoOooO != null ? (Bitmap) abstractC6435oOooOoOooO.m17344O0oO0O0oO0() : null)) {
                    return;
                }
            }
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(this.lastBitmapReference);
            int i = this.lastFrameNumber;
            if (i != -1 && (frameCacheListener = this.frameCacheListener) != null) {
                frameCacheListener.m7289oOooooOooo(this, i);
            }
            this.lastBitmapReference = AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(bitmapReference);
            BitmapFrameCache.FrameCacheListener frameCacheListener2 = this.frameCacheListener;
            if (frameCacheListener2 != null) {
                frameCacheListener2.m7288oOooOoOooO(this, frameNumber);
            }
            this.lastFrameNumber = frameNumber;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOoooĚoOoooюĚ */
    public synchronized AbstractC6435oOooOoOooO mo7287oOooooOooo(int frameNumber) {
        return AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.lastBitmapReference);
    }
}
