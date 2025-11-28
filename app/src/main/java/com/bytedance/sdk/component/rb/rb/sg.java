package com.bytedance.sdk.component.rb.rb;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class sg extends fxn {
    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        List<com.bytedance.sdk.component.rb.gff.gff> linkedList;
        String strIwp = gffVar.iwp();
        Map<String, List<com.bytedance.sdk.component.rb.gff.gff>> mapTw = gffVar.je().tw();
        synchronized (mapTw) {
            try {
                linkedList = mapTw.get(strIwp);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (linkedList) {
            try {
                linkedList.add(gffVar);
                mapTw.put(strIwp, linkedList);
                if (linkedList.size() <= 1) {
                    gffVar.fxn(new hm());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "check_duplicate";
    }
}
