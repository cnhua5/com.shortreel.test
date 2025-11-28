package com.facebook.fresco.animation.drawable;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/facebook/fresco/animation/drawable/KAnimatedDrawable2$invalidateRunnable$1", "Ljava/lang/Runnable;", "", "run", "()V", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class KAnimatedDrawable2$invalidateRunnable$1 implements Runnable {

    /* renamed from: oOOooşoOOooವş */
    public final /* synthetic */ KAnimatedDrawable2 f8733oOOoooOOoo;

    @Override // java.lang.Runnable
    public void run() {
        this.f8733oOOoooOOoo.unscheduleSelf(this);
        this.f8733oOOoooOOoo.invalidateSelf();
    }
}
