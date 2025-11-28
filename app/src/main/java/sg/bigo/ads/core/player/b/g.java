package sg.bigo.ads.core.player.b;

import android.content.Context;
import android.view.TextureView;
import android.widget.FrameLayout;

/* loaded from: classes7.dex */
public final class g extends TextureView {
    int a;
    int b;
    private int c;

    public g(Context context, int i, int i2, int i3) {
        super(context);
        this.a = i;
        this.b = i2;
        this.c = i3;
        setLayoutParams((i3 == 1 || i3 == 4) ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-1, -2, 17));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (RuntimeException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (r12 != 4) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[PHI: r11 r12
  0x0082: PHI (r11v12 int) = (r11v11 int), (r11v14 int) binds: [B:37:0x0092, B:34:0x0080] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r12v7 int) = (r12v6 int), (r12v8 int) binds: [B:37:0x0092, B:34:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 173
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.b.g.onMeasure(int, int):void");
    }
}
