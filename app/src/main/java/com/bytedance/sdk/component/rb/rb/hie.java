package com.bytedance.sdk.component.rb.rb;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.rb.rmu;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class hie extends fxn {
    private Bitmap gff(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        return gffVar.je().fxn(gffVar.ud()).fxn(gffVar.hie());
    }

    private Bitmap kg(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        Collection<rmu> collectionFxn = gffVar.je().fxn();
        Bitmap bitmapFxn = null;
        if (collectionFxn == null) {
            return null;
        }
        Iterator<rmu> it = collectionFxn.iterator();
        while (it.hasNext() && (bitmapFxn = it.next().fxn(gffVar.hie())) == null) {
        }
        return bitmapFxn;
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        int iMvp = gffVar.mvp();
        Bitmap bitmapKg = (iMvp == 2 || iMvp == 1) ? (gffVar.dx() || gffVar.ud().jq()) ? kg(gffVar) : gff(gffVar) : null;
        if (bitmapKg == null) {
            gffVar.fxn(new mvp());
        } else {
            gffVar.fxn(new rlu(bitmapKg, null, false));
        }
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "memory_cache";
    }
}
