package com.bytedance.sdk.component.rb.hm.kg;

import com.bytedance.sdk.component.rb.ud;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class rb implements bh {
    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public boolean fxn(com.bytedance.sdk.component.rb.hm.gff.gff gffVar, ud udVar, com.bytedance.sdk.component.rb.hm.gff.fxn fxnVar) {
        List<com.bytedance.sdk.component.rb.hm.gff.gff> copyOnWriteArrayList;
        String strDx = gffVar.dx();
        Map<String, List<com.bytedance.sdk.component.rb.hm.gff.gff>> mapJq = gffVar.rmu().jq();
        gffVar.mvp();
        gffVar.fxn();
        synchronized (mapJq) {
            try {
                copyOnWriteArrayList = mapJq.get(strDx);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    mapJq.put(strDx, copyOnWriteArrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(gffVar);
            if (copyOnWriteArrayList.size() <= 1) {
                return true;
            }
            gffVar.mvp();
            gffVar.fxn();
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.rb.hm.kg.bh
    public String fxn() {
        return "check_duplicate";
    }
}
