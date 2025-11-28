package com.bytedance.sdk.component.rb.rb;

import com.bytedance.sdk.component.rb.xdg;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class rlu<T> extends fxn {
    private T fxn;
    private boolean gff;
    private com.bytedance.sdk.component.rb.bh kg;

    public rlu(T t, com.bytedance.sdk.component.rb.bh bhVar, boolean z) {
        this.fxn = t;
        this.kg = bhVar;
        this.gff = z;
    }

    private Map<String, String> kg() {
        com.bytedance.sdk.component.rb.bh bhVar = this.kg;
        if (bhVar != null) {
            return bhVar.rb();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        String strIwp = gffVar.iwp();
        Map<String, List<com.bytedance.sdk.component.rb.gff.gff>> mapTw = gffVar.je().tw();
        List<com.bytedance.sdk.component.rb.gff.gff> list = mapTw.get(strIwp);
        if (list == null) {
            kg(gffVar);
            return;
        }
        synchronized (list) {
            try {
                Iterator<com.bytedance.sdk.component.rb.gff.gff> it = list.iterator();
                while (it.hasNext()) {
                    kg(it.next());
                }
                list.clear();
                mapTw.remove(strIwp);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void kg(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        xdg xdgVarTw = gffVar.tw();
        if (xdgVarTw != null) {
            xdgVarTw.fxn(new com.bytedance.sdk.component.rb.gff.hm().fxn(gffVar, this.fxn, kg(), this.gff));
        }
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "success";
    }
}
