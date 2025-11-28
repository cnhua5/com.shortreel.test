package com.thinkup.expressad.foundation.on.o;

import android.graphics.Bitmap;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class on extends o<String, Bitmap> {
    private static Reference<Bitmap> o(Bitmap bitmap) {
        return new WeakReference(bitmap);
    }

    @Override // com.thinkup.expressad.foundation.on.o.o
    public final /* synthetic */ Reference<Bitmap> n(Bitmap bitmap) {
        return new WeakReference(bitmap);
    }
}
