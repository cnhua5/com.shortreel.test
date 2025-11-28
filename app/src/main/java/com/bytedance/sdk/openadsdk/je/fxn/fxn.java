package com.bytedance.sdk.openadsdk.je.fxn;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.hie;
import com.bytedance.sdk.component.rb.tw;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.jq.hm;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.Map;

/* loaded from: classes4.dex */
public class fxn {

    /* renamed from: com.bytedance.sdk.openadsdk.je.fxn.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0219fxn {
        void fxn(int i, String str, Throwable th);

        void fxn(String str, kg kgVar);
    }

    public void fxn(com.bytedance.sdk.openadsdk.je.fxn fxnVar, final InterfaceC0219fxn interfaceC0219fxn, int i, int i2, ImageView.ScaleType scaleType, String str, final int i3, jz jzVar) {
        hie hieVarFxn = hm.fxn(fxnVar.fxn).fxn(fxnVar.kg).fxn(i).kg(i2).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn())).kg(str).fxn(scaleType).fxn(!TextUtils.isEmpty(str));
        if (i3 <= 0 || Build.VERSION.SDK_INT < 26) {
            hieVarFxn.gff(1);
        } else {
            hieVarFxn.gff(2).fxn(new tw() { // from class: com.bytedance.sdk.openadsdk.je.fxn.fxn.1
                @Override // com.bytedance.sdk.component.rb.tw
                public Bitmap fxn(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.hm.fxn.fxn(rmu.fxn(), bitmap, i3);
                }
            });
        }
        hieVarFxn.fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, fxnVar.fxn, new xdg() { // from class: com.bytedance.sdk.openadsdk.je.fxn.fxn.2
            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(dgx dgxVar) {
                fxn.this.fxn(dgxVar, interfaceC0219fxn);
            }

            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(int i4, String str2, Throwable th) {
                fxn.this.fxn(i4, str2, th, interfaceC0219fxn);
            }
        }));
    }

    public void fxn(dgx dgxVar, InterfaceC0219fxn interfaceC0219fxn) {
        if (interfaceC0219fxn != null) {
            Object objKg = dgxVar.kg();
            int iFxn = fxn(dgxVar);
            if (objKg instanceof Drawable) {
                interfaceC0219fxn.fxn(dgxVar.fxn(), new kg((Drawable) objKg, iFxn));
                return;
            }
            if (objKg instanceof byte[]) {
                interfaceC0219fxn.fxn(dgxVar.fxn(), new kg((byte[]) objKg, iFxn));
                return;
            }
            if (objKg instanceof Bitmap) {
                interfaceC0219fxn.fxn(dgxVar.fxn(), new kg((Bitmap) objKg, dgxVar.gff() instanceof Bitmap ? (Bitmap) dgxVar.gff() : null, iFxn));
            } else {
                interfaceC0219fxn.fxn(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int fxn(dgx dgxVar) {
        Object obj;
        Map<String, String> mapHm = dgxVar.hm();
        if (mapHm == null || (obj = mapHm.get("image_size")) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    public void fxn(int i, String str, Throwable th, InterfaceC0219fxn interfaceC0219fxn) {
        if (interfaceC0219fxn != null) {
            interfaceC0219fxn.fxn(i, str, th);
        }
    }
}
