package com.thinkup.expressad.video.module.o.o;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.thinkup.expressad.foundation.m0.o0o;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class mm extends oo {
    private int o;

    public mm(ImageView imageView, int i) {
        super(imageView);
        this.o = i;
    }

    @Override // com.thinkup.expressad.video.module.o.o.oo, com.thinkup.expressad.foundation.on.o0.n
    public final void o(Bitmap bitmap, String str) {
        Bitmap bitmapO;
        if (bitmap == null) {
            return;
        }
        try {
            WeakReference<ImageView> weakReference = this.n;
            if (weakReference == null || weakReference.get() == null || bitmap.isRecycled() || (bitmapO = o0o.o(bitmap, this.o)) == null) {
                return;
            }
            this.n.get().setImageBitmap(bitmapO);
        } catch (Throwable th) {
            if (com.thinkup.expressad.m.o) {
                th.printStackTrace();
            }
        }
    }
}
