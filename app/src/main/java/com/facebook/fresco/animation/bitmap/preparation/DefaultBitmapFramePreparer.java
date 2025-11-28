package com.facebook.fresco.animation.bitmap.preparation;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.facebook.fresco.animation.bitmap.BitmapFrameCache;
import com.facebook.fresco.animation.bitmap.BitmapFrameRenderer;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\tJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00000\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/DefaultBitmapFramePreparer;", "Lcom/facebook/fresco/animation/bitmap/preparation/BitmapFramePreparer;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;", "bitmapFrameCache", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "animationBackend", "", "frameNumber", "", "oOooOęoOooOၑę", "(Lcom/facebook/fresco/animation/bitmap/BitmapFrameCache;Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;I)Z", "backend", "O0O0oŦO0O0oࢼŦ", "(Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;I)I", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "platformBitmapFactory", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "oOoooĚoOoooюĚ", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "bitmapFrameRenderer", "Landroid/graphics/Bitmap$Config;", "oOoOŞoOoO๓Ş", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Ljava/util/concurrent/ExecutorService;", "oOOooşoOOooವş", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/lang/Class;", "O000oŠO000o͗Š", "Ljava/lang/Class;", "TAG", "Landroid/util/SparseArray;", "Ljava/lang/Runnable;", "O00ooťO00ooӂť", "Landroid/util/SparseArray;", "pendingFrameDecodeJobs", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DefaultBitmapFramePreparer implements BitmapFramePreparer {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final Class TAG;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final SparseArray pendingFrameDecodeJobs;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final ExecutorService executorService;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final Bitmap.Config bitmapConfig;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final p258oOOO0oOOO0.oOooOoOooO platformBitmapFactory;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final BitmapFrameRenderer bitmapFrameRenderer;

    /* renamed from: com.facebook.fresco.animation.bitmap.preparation.DefaultBitmapFramePreparer$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final BitmapFrameCache f8628O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int f8629O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int f8630O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final /* synthetic */ DefaultBitmapFramePreparer f8631O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final com.facebook.fresco.animation.backend.oOooOoOooO f8632oOOoooOOoo;

        public oOooOoOooO(DefaultBitmapFramePreparer defaultBitmapFramePreparer, com.facebook.fresco.animation.backend.oOooOoOooO animationBackend, BitmapFrameCache bitmapFrameCache, int i, int i2) {
            Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
            Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
            this.f8631O0OOoO0OOo = defaultBitmapFramePreparer;
            this.f8632oOOoooOOoo = animationBackend;
            this.f8628O000oO000o = bitmapFrameCache;
            this.f8629O00ooO00oo = i;
            this.f8630O0O0oO0O0o = i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final boolean m7313oOooOoOooO(int i, int i2) {
            AbstractC6435oOooOoOooO abstractC6435oOooOoOooOMo7283O00ooO00oo;
            int i3 = 2;
            try {
                if (i2 == 1) {
                    abstractC6435oOooOoOooOMo7283O00ooO00oo = this.f8628O000oO000o.mo7283O00ooO00oo(i, this.f8632oOOoooOOoo.mo7272oOooooOooo(), this.f8632oOOoooOOoo.mo7269oOOoooOOoo());
                } else {
                    if (i2 != 2) {
                        return false;
                    }
                    abstractC6435oOooOoOooOMo7283O00ooO00oo = this.f8631O0OOoO0OOo.platformBitmapFactory.m18059oOooooOooo(this.f8632oOOoooOOoo.mo7272oOooooOooo(), this.f8632oOOoooOOoo.mo7269oOOoooOOoo(), this.f8631O0OOoO0OOo.bitmapConfig);
                    i3 = -1;
                }
                AbstractC6435oOooOoOooO abstractC6435oOooOoOooO = abstractC6435oOooOoOooOMo7283O00ooO00oo;
                boolean zM7314oOooooOooo = m7314oOooooOooo(i, abstractC6435oOooOoOooO, i2);
                AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooO);
                return (zM7314oOooooOooo || i3 == -1) ? zM7314oOooooOooo : m7313oOooOoOooO(i, i3);
            } catch (RuntimeException e) {
                p222o0oO0o0oO0.oOooOoOooO.m17240O0oo0O0oo0(this.f8631O0OOoO0OOo.TAG, "Failed to create frame bitmap", e);
                return false;
            } finally {
                AbstractC6435oOooOoOooO.m17337O0o00O0o00(null);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean m7314oOooooOooo(int i, AbstractC6435oOooOoOooO abstractC6435oOooOoOooO, int i2) {
            if (AbstractC6435oOooOoOooO.m17338OOOoOOOo(abstractC6435oOooOoOooO) && abstractC6435oOooOoOooO != null) {
                BitmapFrameRenderer bitmapFrameRenderer = this.f8631O0OOoO0OOo.bitmapFrameRenderer;
                Object objM17344O0oO0O0oO0 = abstractC6435oOooOoOooO.m17344O0oO0O0oO0();
                Intrinsics.checkNotNullExpressionValue(objM17344O0oO0O0oO0, "get(...)");
                if (bitmapFrameRenderer.mo7292oOooOoOooO(i, (Bitmap) objM17344O0oO0O0oO0)) {
                    p222o0oO0o0oO0.oOooOoOooO.m17234O0o00O0o00(this.f8631O0OOoO0OOo.TAG, "Frame %d ready.", Integer.valueOf(i));
                    synchronized (this.f8631O0OOoO0OOo.pendingFrameDecodeJobs) {
                        this.f8628O000oO000o.mo7285oOoOoOoO(i, abstractC6435oOooOoOooO, i2);
                        Unit unit = Unit.INSTANCE;
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f8628O000oO000o.mo7284oOOoooOOoo(this.f8629O00ooO00oo)) {
                    p222o0oO0o0oO0.oOooOoOooO.m17234O0o00O0o00(this.f8631O0OOoO0OOo.TAG, "Frame %d is cached already.", Integer.valueOf(this.f8629O00ooO00oo));
                    SparseArray sparseArray = this.f8631O0OOoO0OOo.pendingFrameDecodeJobs;
                    DefaultBitmapFramePreparer defaultBitmapFramePreparer = this.f8631O0OOoO0OOo;
                    synchronized (sparseArray) {
                        defaultBitmapFramePreparer.pendingFrameDecodeJobs.remove(this.f8630O0O0oO0O0o);
                        Unit unit = Unit.INSTANCE;
                    }
                    return;
                }
                if (m7313oOooOoOooO(this.f8629O00ooO00oo, 1)) {
                    p222o0oO0o0oO0.oOooOoOooO.m17234O0o00O0o00(this.f8631O0OOoO0OOo.TAG, "Prepared frame %d.", Integer.valueOf(this.f8629O00ooO00oo));
                } else {
                    p222o0oO0o0oO0.oOooOoOooO.m17228O000oO000o(this.f8631O0OOoO0OOo.TAG, "Could not prepare frame %d.", Integer.valueOf(this.f8629O00ooO00oo));
                }
                SparseArray sparseArray2 = this.f8631O0OOoO0OOo.pendingFrameDecodeJobs;
                DefaultBitmapFramePreparer defaultBitmapFramePreparer2 = this.f8631O0OOoO0OOo;
                synchronized (sparseArray2) {
                    defaultBitmapFramePreparer2.pendingFrameDecodeJobs.remove(this.f8630O0O0oO0O0o);
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                SparseArray sparseArray3 = this.f8631O0OOoO0OOo.pendingFrameDecodeJobs;
                DefaultBitmapFramePreparer defaultBitmapFramePreparer3 = this.f8631O0OOoO0OOo;
                synchronized (sparseArray3) {
                    defaultBitmapFramePreparer3.pendingFrameDecodeJobs.remove(this.f8630O0O0oO0O0o);
                    Unit unit3 = Unit.INSTANCE;
                    throw th;
                }
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m7312O0O0oO0O0o(com.facebook.fresco.animation.backend.oOooOoOooO backend, int frameNumber) {
        return (backend.hashCode() * 31) + frameNumber;
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.BitmapFramePreparer
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo7306oOooOoOooO(BitmapFrameCache bitmapFrameCache, com.facebook.fresco.animation.backend.oOooOoOooO animationBackend, int frameNumber) throws Throwable {
        Throwable th;
        Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
        Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
        int iM7312O0O0oO0O0o = m7312O0O0oO0O0o(animationBackend, frameNumber);
        synchronized (this.pendingFrameDecodeJobs) {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (this.pendingFrameDecodeJobs.get(iM7312O0O0oO0O0o) != null) {
                    p222o0oO0o0oO0.oOooOoOooO.m17234O0o00O0o00(this.TAG, "Already scheduled decode job for frame %d", Integer.valueOf(frameNumber));
                    return true;
                }
                if (bitmapFrameCache.mo7284oOOoooOOoo(frameNumber)) {
                    p222o0oO0o0oO0.oOooOoOooO.m17234O0o00O0o00(this.TAG, "Frame %d is cached already.", Integer.valueOf(frameNumber));
                    return true;
                }
                try {
                    oOooOoOooO oooooooooo = new oOooOoOooO(this, animationBackend, bitmapFrameCache, frameNumber, iM7312O0O0oO0O0o);
                    this.pendingFrameDecodeJobs.put(iM7312O0O0oO0O0o, oooooooooo);
                    this.executorService.execute(oooooooooo);
                    Unit unit = Unit.INSTANCE;
                    return true;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }
}
