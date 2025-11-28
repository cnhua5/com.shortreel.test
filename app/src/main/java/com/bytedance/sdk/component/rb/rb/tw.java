package com.bytedance.sdk.component.rb.rb;

import com.bytedance.sdk.component.rb.xdg;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class tw extends fxn {
    private Throwable fxn;
    private String gff;
    private int kg;

    public tw(int i, String str, Throwable th) {
        this.kg = i;
        this.gff = str;
        this.fxn = th;
    }

    private void kg(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        xdg xdgVarTw = gffVar.tw();
        if (xdgVarTw != null) {
            xdgVarTw.fxn(this.kg, this.gff, this.fxn);
        }
    }

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public void fxn(com.bytedance.sdk.component.rb.gff.gff gffVar) {
        gffVar.fxn(new com.bytedance.sdk.component.rb.gff.fxn(this.kg, this.gff, this.fxn));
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

    @Override // com.bytedance.sdk.component.rb.rb.jq
    public String fxn() {
        return "failed";
    }
}
