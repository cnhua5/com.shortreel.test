package com.bytedance.sdk.component.rb.hm.kg;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.rb.hm.gff.kg.fxn;
import com.bytedance.sdk.component.rb.ud;
import com.bytedance.sdk.component.utils.dgx;

/* loaded from: classes3.dex */
public class hm<T> implements bh {
    private void kg(final com.bytedance.sdk.component.rb.hm.gff.gff gffVar, final byte[] bArr, final com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        try {
            new com.bytedance.sdk.component.rb.hm.gff.kg.fxn().fxn(bArr, gffVar.rmu(), new fxn.InterfaceC0163fxn() { // from class: com.bytedance.sdk.component.rb.hm.kg.hm.2
                @Override // com.bytedance.sdk.component.rb.hm.gff.kg.fxn.InterfaceC0163fxn
                public void fxn(Drawable drawable) {
                    fxnVar.fxn(new com.bytedance.sdk.component.rb.hm.gff.hm().fxn(gffVar, drawable, null, true));
                }

                @Override // com.bytedance.sdk.component.rb.hm.gff.kg.fxn.InterfaceC0163fxn
                public void fxn() {
                    fxnVar.fxn(1002, "decode gif fail", new Exception("decode gif fail"));
                }

                @Override // com.bytedance.sdk.component.rb.hm.gff.kg.fxn.InterfaceC0163fxn
                public void fxn(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.bh.fxn(bArr)) {
                        hm.this.fxn(gffVar, bArr, true, fxnVar);
                    } else {
                        fxnVar.fxn(1001, "result type is gif but data not image", new Exception("gif not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            fxnVar.fxn(2000, "decode gif error", th);
        }
    }

    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public boolean fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar, ud udVar, com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        byte[] bArrZu = gffVar.zu();
        if (bArrZu == null) {
            fxnVar.fxn(2000, "imageData is empty", new Exception("imageData is empty"));
            return false;
        }
        int iMvp = gffVar.mvp();
        gffVar.fxn(bArrZu.length);
        if (iMvp == 2) {
            boolean z = (com.bytedance.sdk.component.utils.bh.kg(bArrZu) || dgx.fxn(bArrZu, 0)) ? false : true;
            if (com.bytedance.sdk.component.utils.bh.fxn(bArrZu)) {
                fxn(gffVar, bArrZu, z, fxnVar);
            } else {
                fxnVar.fxn(1001, "result type is bit but data not image", new Exception("not image format"));
            }
        } else if (iMvp == 3) {
            fxnVar.fxn(new com.bytedance.sdk.component.rb.hm.gff.hm().fxn(gffVar, bArrZu, null, com.bytedance.sdk.component.utils.bh.kg(bArrZu)));
        } else if (com.bytedance.sdk.component.utils.bh.kg(bArrZu)) {
            kg(gffVar, bArrZu, fxnVar);
        } else if (dgx.fxn(bArrZu, 0)) {
            fxn(gffVar, bArrZu, fxnVar);
        } else if (com.bytedance.sdk.component.utils.bh.fxn(bArrZu)) {
            fxn(gffVar, bArrZu, true, fxnVar);
        } else {
            fxnVar.fxn(1001, "is not supprot image type", new Exception("not supprot image type"));
        }
        return false;
    }

    private void fxn(final com.bytedance.sdk.component.rb.hm.gff.gff gffVar, final byte[] bArr, final com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        try {
            new com.bytedance.sdk.component.rb.hm.gff.kg.fxn().fxn(bArr, new fxn.InterfaceC0163fxn() { // from class: com.bytedance.sdk.component.rb.hm.kg.hm.1
                @Override // com.bytedance.sdk.component.rb.hm.gff.kg.fxn.InterfaceC0163fxn
                public void fxn(Drawable drawable) {
                    fxnVar.fxn(new com.bytedance.sdk.component.rb.hm.gff.hm().fxn(gffVar, drawable, null, false));
                }

                @Override // com.bytedance.sdk.component.rb.hm.gff.kg.fxn.InterfaceC0163fxn
                public void fxn() {
                    fxnVar.fxn(1002, "decode webp animate fail", new Exception("decode webp animate fail"));
                }

                @Override // com.bytedance.sdk.component.rb.hm.gff.kg.fxn.InterfaceC0163fxn
                public void fxn(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.bh.fxn(bArr)) {
                        hm.this.fxn(gffVar, bArr, true, fxnVar);
                    } else {
                        fxnVar.fxn(1001, "result type is webp animated but data not image", new Exception("webp animated not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            fxnVar.fxn(2000, "decode webp animation error", th);
        }
    }

    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public String fxn() {
        return "decode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar, byte[] bArr, boolean z, com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        try {
            com.bytedance.sdk.component.rb.hm.gff.bh bhVarRmu = gffVar.rmu();
            Bitmap bitmapFxn = bhVarRmu.fxn(gffVar).fxn(bArr);
            if (bitmapFxn != null) {
                gffVar.hie();
                gffVar.fxn();
                bitmapFxn.getWidth();
                bitmapFxn.getHeight();
                bitmapFxn.getByteCount();
                fxnVar.fxn(new com.bytedance.sdk.component.rb.hm.gff.hm().fxn(gffVar, bitmapFxn, null, false));
                if (z) {
                    fxn(gffVar.je(), bhVarRmu, gffVar.hie(), bitmapFxn);
                    return;
                }
                return;
            }
            gffVar.hie();
            gffVar.fxn();
            fxnVar.fxn(1002, "decode failed bitmap null", new Exception("decode failed bitmap null"));
        } catch (Throwable th) {
            gffVar.hie();
            gffVar.fxn();
            fxnVar.fxn(1002, "decode failed:" + th.getMessage(), th);
        }
    }

    private void fxn(com.bytedance.sdk.component.rb.kg kgVar, com.bytedance.sdk.component.rb.hm.gff.bh bhVar, String str, Bitmap bitmap) {
        if (kgVar == null || bhVar == null || !kgVar.rb()) {
            return;
        }
        bhVar.fxn(kgVar).fxn(str, bitmap);
    }
}
