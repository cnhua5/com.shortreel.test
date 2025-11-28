package com.facebook.fresco.animation.bitmap.cache;

import android.util.SparseArray;
import com.facebook.fresco.animation.bitmap.BitmapFrameCache;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p222o0oO0o0oO0.oOooOoOooO;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;
import p273oOo00oOo00.C6528O0OooO0Ooo;
import p273oOo00oOo00.O000oO000o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0001 J\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J/\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00040\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e¨\u0006!"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/cache/FrescoFrameCache;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "", "frameNumber", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "O000oŠO000o͗Š", "(I)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "width", "height", "O00ooťO00ooӂť", "(III)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "", "oOOooşoOOooವş", "(I)Z", "bitmapReference", "frameType", "", "oOooOęoOooOၑę", "(ILo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;I)V", "oOoOŞoOoO๓Ş", "O0O0oŦO0O0oࢼŦ", "(I)V", "Z", "enableBitmapReusing", "Landroid/util/SparseArray;", "LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "Landroid/util/SparseArray;", "preparedPendingFrames", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "lastRenderedItem", "Companion", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FrescoFrameCache implements BitmapFrameCache {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Class f8615oOOoooOOoo = FrescoFrameCache.class;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public AbstractC6435oOooOoOooO lastRenderedItem;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final boolean enableBitmapReusing;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final SparseArray preparedPendingFrames;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tR\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/cache/FrescoFrameCache$Companion;", "", "<init>", "()V", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "closeableImage", "Landroid/graphics/Bitmap;", "oOoooĚoOoooюĚ", "(Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "bitmapReference", "oOoOŞoOoO๓Ş", "Ljava/lang/Class;", "TAG", "Ljava/lang/Class;", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final AbstractC6435oOooOoOooO m7296oOoOoOoO(AbstractC6435oOooOoOooO bitmapReference) {
            O000oO000o o000oO000oM18119OoOoOOoOoO = O000oO000o.m18119OoOoOOoOoO(bitmapReference, C6528O0OooO0Ooo.f18215oOOoooOOoo, 0);
            Intrinsics.checkNotNullExpressionValue(o000oO000oM18119OoOoOOoOoO, "of(...)");
            return AbstractC6435oOooOoOooO.m17339Oo00oOo00o(o000oO000oM18119OoOoOOoOoO);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final AbstractC6435oOooOoOooO m7297oOooooOooo(AbstractC6435oOooOoOooO closeableImage) {
            try {
                if (AbstractC6435oOooOoOooO.m17338OOOoOOOo(closeableImage)) {
                    Intrinsics.checkNotNull(closeableImage);
                    if (closeableImage.m17344O0oO0O0oO0() instanceof O000oO000o) {
                        Object objM17344O0oO0O0oO0 = closeableImage.m17344O0oO0O0oO0();
                        Intrinsics.checkNotNull(objM17344O0oO0O0oO0, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
                        return ((O000oO000o) objM17344O0oO0O0oO0).mo18120oOoOoOoO();
                    }
                }
                AbstractC6435oOooOoOooO.m17337O0o00O0o00(closeableImage);
                return null;
            } finally {
                AbstractC6435oOooOoOooO.m17337O0o00O0o00(closeableImage);
            }
        }

        private Companion() {
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: O000oŠO000o͗Š */
    public synchronized AbstractC6435oOooOoOooO mo7282O000oO000o(int frameNumber) {
        throw null;
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: O00ooťO00ooӂť */
    public synchronized AbstractC6435oOooOoOooO mo7283O00ooO00oo(int frameNumber, int width, int height) {
        if (this.enableBitmapReusing) {
            throw null;
        }
        return null;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final synchronized void m7294O0O0oO0O0o(int frameNumber) {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO = (AbstractC6435oOooOoOooO) this.preparedPendingFrames.get(frameNumber);
        if (abstractC6435oOooOoOooO != null) {
            this.preparedPendingFrames.delete(frameNumber);
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooO);
            oOooOoOooO.m17235O0o0OO0o0O(f8615oOOoooOOoo, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(frameNumber), this.preparedPendingFrames);
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOOooşoOOooವş */
    public synchronized boolean mo7284oOOoooOOoo(int frameNumber) {
        throw null;
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOoOŞoOoO๓Ş */
    public synchronized void mo7285oOoOoOoO(int frameNumber, AbstractC6435oOooOoOooO bitmapReference, int frameType) {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM7296oOoOoOoO;
        Throwable th;
        Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
        try {
            abstractC6435oOooOoOooOM7296oOoOoOoO = INSTANCE.m7296oOoOoOoO(bitmapReference);
            if (abstractC6435oOooOoOooOM7296oOoOoOoO != null) {
                try {
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM7296oOoOoOoO);
                    throw th;
                }
            }
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM7296oOoOoOoO);
        } catch (Throwable th3) {
            abstractC6435oOooOoOooOM7296oOoOoOoO = null;
            th = th3;
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOooOęoOooOၑę */
    public synchronized void mo7286oOooOoOooO(int frameNumber, AbstractC6435oOooOoOooO bitmapReference, int frameType) {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM7296oOoOoOoO;
        Throwable th;
        Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
        m7294O0O0oO0O0o(frameNumber);
        try {
            abstractC6435oOooOoOooOM7296oOoOoOoO = INSTANCE.m7296oOoOoOoO(bitmapReference);
            if (abstractC6435oOooOoOooOM7296oOoOoOoO != null) {
                try {
                    AbstractC6435oOooOoOooO.m17337O0o00O0o00(this.lastRenderedItem);
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM7296oOoOoOoO);
                    throw th;
                }
            }
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM7296oOoOoOoO);
        } catch (Throwable th3) {
            abstractC6435oOooOoOooOM7296oOoOoOoO = null;
            th = th3;
        }
    }

    @Override // com.facebook.fresco.animation.bitmap.BitmapFrameCache
    /* renamed from: oOoooĚoOoooюĚ */
    public synchronized AbstractC6435oOooOoOooO mo7287oOooooOooo(int frameNumber) {
        return INSTANCE.m7297oOooooOooo(AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.lastRenderedItem));
    }
}
