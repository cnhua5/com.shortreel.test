package sg.bigo.ads.ad.interstitial.e;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.interstitial.e.a.b;

/* loaded from: classes8.dex */
public final class b extends sg.bigo.ads.common.view.a.b {
    protected final int a;
    protected final boolean b;

    @Nullable
    protected final Drawable c;

    public b(float f, float f2, float f3, float f4, @Nullable Rect rect, float f5, @Nullable boolean[] zArr, @NonNull b.a aVar) {
        super(f, f2, f3, f4, rect, aVar.b, aVar.c, f5, zArr);
        int i = aVar.b;
        this.a = i;
        boolean z = aVar.a;
        this.b = z;
        if (z) {
            this.c = null;
        } else {
            Drawable drawableA = sg.bigo.ads.common.utils.d.a(f, f2, f3, f4, rect, i);
            this.c = this.n != null ? new LayerDrawable(new Drawable[]{drawableA, this.n}) : drawableA;
        }
    }

    @Nullable
    public final Drawable a() {
        return this.c;
    }

    public b(float f, float f2, @NonNull b.a aVar) {
        this(f, f, f, f, null, f2, null, aVar);
    }
}
