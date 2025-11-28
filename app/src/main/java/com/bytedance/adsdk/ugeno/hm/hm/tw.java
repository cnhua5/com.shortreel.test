package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class tw extends gff {
    private int dgx;
    private int mvp;
    private int rlu;

    public tw(Context context) {
        super(context);
        this.dgx = -1;
        this.mvp = -1;
        this.rlu = -1;
    }

    @Override // com.bytedance.adsdk.ugeno.hm.hm.gff
    public boolean fxn(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(String.valueOf(objArr[0]), -1);
            int iFxn2 = com.bytedance.adsdk.ugeno.sg.gff.fxn(String.valueOf(objArr[1]), -1);
            int iFxn3 = com.bytedance.adsdk.ugeno.sg.gff.fxn(String.valueOf(objArr[2]), -1);
            Map<String, String> map = this.rb;
            if (map == null || map.isEmpty()) {
                HashMap map2 = new HashMap();
                map2.put("fromIndex", Integer.valueOf(iFxn));
                map2.put("toIndex", Integer.valueOf(iFxn2));
                map2.put("type", Integer.valueOf(iFxn3));
                Iterator<bh.fxn> it = this.gff.kg().iterator();
                while (it.hasNext()) {
                    it.next().kg(map2);
                }
                this.fxn.fxn(this.kg, this.bh, this.gff.kg());
            } else {
                this.dgx = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("fromIndex"), -1);
                this.mvp = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("toIndex"), -1);
                int iFxn4 = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.rb.get("type"), -1);
                this.rlu = iFxn4;
                if (iFxn == this.dgx && iFxn2 == this.mvp && iFxn3 == iFxn4) {
                    this.fxn.fxn(this.kg, this.bh, this.gff.kg());
                }
            }
        }
        return false;
    }
}
