package com.kwai.network.a;

import android.graphics.Bitmap;
import com.kwai.network.a.cm;

/* loaded from: classes6.dex */
public class bm implements gk {
    public final /* synthetic */ cm a;

    public bm(cm cmVar) {
        this.a = cmVar;
    }

    @Override // com.kwai.network.a.hn.a
    public void a(Bitmap bitmap) {
        if (bitmap != null) {
            tl tlVar = new tl();
            tlVar.a = bitmap.getWidth();
            tlVar.b = bitmap.getHeight();
            cm cmVar = this.a;
            cmVar.a(((cm.a) cmVar.c.a).m, cmVar.i, cmVar.b, tlVar);
        }
    }
}
