package sg.bigo.ads.ad.c;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.utils.e;
import sg.bigo.ads.common.utils.u;

/* loaded from: classes8.dex */
public final class b {
    ImageView a;
    sg.bigo.ads.ad.b.c b;

    public b(@NonNull sg.bigo.ads.ad.b.c cVar) {
        ImageView imageView;
        Context context;
        this.b = cVar;
        if (cVar == null || (context = cVar.b.f) == null) {
            imageView = null;
        } else {
            imageView = new ImageView(context);
            int iA = e.a(context, 38);
            imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(iA, iA));
            imageView.setVisibility(8);
        }
        this.a = imageView;
    }

    public final void a() {
        ImageView imageView = this.a;
        if (imageView != null) {
            u.b(imageView);
            this.a = null;
        }
        sg.bigo.ads.ad.b.c cVar = this.b;
        if (cVar != null) {
            cVar.destroy();
            this.b = null;
        }
    }
}
