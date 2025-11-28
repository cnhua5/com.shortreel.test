package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;

/* loaded from: classes7.dex */
public class SimpleMediaTUView extends FrameLayout {
    ImageView m;
    private int n;
    ImageView o;
    private int o0;
    private Bitmap om;
    private int oo;

    /* renamed from: com.thinkup.basead.ui.SimpleMediaTUView$1, reason: invalid class name */
    public class AnonymousClass1 implements m.o {
        final /* synthetic */ String o;

        public AnonymousClass1(String str) {
            this.o = str;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, final Bitmap bitmap) {
            if (TextUtils.equals(str, this.o)) {
                SimpleMediaTUView.this.post(new Runnable() { // from class: com.thinkup.basead.ui.SimpleMediaTUView.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SimpleMediaTUView.this.om = bitmap;
                        SimpleMediaTUView.this.o(bitmap);
                        SimpleMediaTUView.this.o.setImageBitmap(bitmap);
                        SimpleMediaTUView.this.o.setVisibility(0);
                        m0.o(SimpleMediaTUView.this.getContext(), bitmap, new m0.o() { // from class: com.thinkup.basead.ui.SimpleMediaTUView.1.1.1
                            @Override // com.thinkup.core.common.ooo.m0.o
                            public final void o() {
                            }

                            @Override // com.thinkup.core.common.ooo.m0.o
                            public final void o(Bitmap bitmap2) {
                                SimpleMediaTUView.this.m.setImageBitmap(bitmap2);
                                SimpleMediaTUView.this.m.setVisibility(0);
                            }
                        });
                    }
                });
            }
        }
    }

    public SimpleMediaTUView(Context context) {
        this(context, null);
    }

    public void initView(ooo oooVar) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_simple_media_ad_view", "layout"), this);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.oo = iMax;
        this.n = iMax;
        this.o0 = iMax;
        this.m = (ImageView) findViewById(o0o.o(getContext(), "myoffer_simple_background", "id"));
        ImageView imageView = (ImageView) findViewById(o0o.o(getContext(), "myoffer_simple_main_image", "id"));
        this.o = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        String strOn0 = oooVar.on0();
        try {
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, strOn0), new AnonymousClass1(strOn0));
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.om;
        if (bitmap == null) {
            if (size != 0 && size < this.n) {
                this.n = size;
            }
            if (size2 == 0 || size2 >= this.o0) {
                return;
            }
            this.o0 = size2;
            return;
        }
        boolean z2 = true;
        if (size == 0 || size >= this.n) {
            z = false;
        } else {
            this.n = size;
            z = true;
        }
        if (size2 == 0 || size2 >= this.o0) {
            z2 = z;
        } else {
            this.o0 = size2;
        }
        if (z2) {
            o(bitmap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setLayoutParams(android.view.ViewGroup.LayoutParams r6) {
        /*
            r5 = this;
            super.setLayoutParams(r6)
            int r0 = r6.width
            r1 = 1
            r2 = -2
            r3 = -1
            if (r0 == r3) goto L15
            if (r0 != r2) goto Ld
            goto L15
        Ld:
            int r4 = r5.n
            if (r4 == r0) goto L19
            r5.n = r0
            r0 = r1
            goto L1a
        L15:
            int r0 = r5.oo
            r5.n = r0
        L19:
            r0 = 0
        L1a:
            int r6 = r6.height
            if (r6 == r3) goto L28
            if (r6 != r2) goto L21
            goto L28
        L21:
            int r2 = r5.o0
            if (r2 == r6) goto L2c
            r5.o0 = r6
            goto L2d
        L28:
            int r6 = r5.oo
            r5.o0 = r6
        L2c:
            r1 = r0
        L2d:
            android.graphics.Bitmap r6 = r5.om
            if (r6 == 0) goto L36
            if (r1 == 0) goto L36
            r5.o(r6)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.SimpleMediaTUView.setLayoutParams(android.view.ViewGroup$LayoutParams):void");
    }

    public SimpleMediaTUView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static void m(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(Bitmap bitmap) {
        int[] iArrO = mon.o(this.n, this.o0, bitmap.getWidth() / bitmap.getHeight());
        ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
        layoutParams.width = iArrO[0];
        layoutParams.height = iArrO[1];
        this.o.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            int i = layoutParams2.width == -2 ? iArrO[0] : this.n;
            int i2 = layoutParams2.height == -2 ? iArrO[1] : this.o0;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (!childAt.equals(this.o)) {
                    ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                    layoutParams3.width = i;
                    childAt.setLayoutParams(layoutParams3);
                    ViewGroup.LayoutParams layoutParams4 = childAt.getLayoutParams();
                    layoutParams4.height = i2;
                    childAt.setLayoutParams(layoutParams4);
                }
            }
        }
    }

    public SimpleMediaTUView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private static void o(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            view.setLayoutParams(layoutParams);
        }
    }
}
