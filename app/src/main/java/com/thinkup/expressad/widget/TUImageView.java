package com.thinkup.expressad.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.thinkup.expressad.foundation.on.o0.m;
import com.thinkup.expressad.foundation.on.o0.n;

/* loaded from: classes7.dex */
public class TUImageView extends ImageView {
    private static final String o = "at-widget-imageview";
    private Bitmap m;
    private String n;

    /* renamed from: com.thinkup.expressad.widget.TUImageView$1, reason: invalid class name */
    public class AnonymousClass1 implements n {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            TUImageView.this.setImageBitmap(bitmap);
        }
    }

    public TUImageView(Context context) {
        super(context);
        this.m = null;
    }

    private void o() {
        if (getContext() != null) {
            m.o(getContext()).o(this.n, new AnonymousClass1());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            Bitmap bitmap = this.m;
            if (bitmap == null || !bitmap.isRecycled()) {
                super.onDraw(canvas);
            } else if (getContext() != null) {
                m.o(getContext()).o(this.n, new AnonymousClass1());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.m = bitmap;
        if (bitmap == null || !bitmap.isRecycled()) {
            super.setImageBitmap(bitmap);
        } else {
            this.m = null;
            super.setImageBitmap(null);
        }
    }

    public void setImageUrl(String str) {
        this.n = str;
    }

    public TUImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = null;
    }

    public TUImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = null;
    }
}
