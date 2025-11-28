package com.bytedance.sdk.component.rb.gff;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.rb.ckl;
import com.bytedance.sdk.component.rb.gff.gff;
import com.bytedance.sdk.component.rb.hie;
import com.bytedance.sdk.component.rb.je;
import com.bytedance.sdk.component.rb.rlu;
import com.bytedance.sdk.component.utils.xdg;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class kg implements ckl {
    private volatile bh fxn;

    private kg() {
    }

    public static ckl fxn(Context context, rlu rluVar) {
        kg kgVar = new kg();
        kgVar.kg(context, rluVar);
        return kgVar;
    }

    private void kg(Context context, rlu rluVar) {
        if (this.fxn != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (rluVar == null) {
            rluVar = rb.fxn(context);
        }
        this.fxn = new bh(context, rluVar);
    }

    @Override // com.bytedance.sdk.component.rb.ckl
    public hie fxn(String str) {
        return new gff.kg(this.fxn).gff(str);
    }

    @Override // com.bytedance.sdk.component.rb.ckl
    public InputStream fxn(String str, String str2) throws NoSuchAlgorithmException {
        if (this.fxn != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = xdg.fxn(str);
            }
            Collection<je> collectionKg = this.fxn.kg();
            if (collectionKg != null) {
                Iterator<je> it = collectionKg.iterator();
                while (it.hasNext()) {
                    byte[] bArrFxn = it.next().fxn(str2);
                    if (bArrFxn != null) {
                        return new ByteArrayInputStream(bArrFxn);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.rb.gff> collectionGff = this.fxn.gff();
            if (collectionGff != null) {
                Iterator<com.bytedance.sdk.component.rb.gff> it2 = collectionGff.iterator();
                while (it2.hasNext()) {
                    InputStream inputStreamFxn = it2.next().fxn(str2);
                    if (inputStreamFxn != null) {
                        return inputStreamFxn;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.rb.ckl
    public boolean fxn(String str, String str2, String str3) throws NoSuchAlgorithmException {
        if (this.fxn == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = xdg.fxn(str);
        }
        com.bytedance.sdk.component.rb.gff gffVarFxn = this.fxn.fxn(str3);
        if (gffVarFxn != null) {
            return gffVarFxn.kg(str2);
        }
        return false;
    }
}
