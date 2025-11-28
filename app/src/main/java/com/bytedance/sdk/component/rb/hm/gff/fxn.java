package com.bytedance.sdk.component.rb.hm.gff;

import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.ud;
import com.bytedance.sdk.component.rb.xdg;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class fxn<T> {
    private gff fxn;
    private ud kg;

    public fxn(gff gffVar, ud udVar) {
        this.fxn = gffVar;
        this.kg = udVar;
    }

    public void fxn(dgx<T> dgxVar) {
        try {
            ud udVar = this.kg;
            if (udVar != null) {
                udVar.fxn("success", this.fxn);
            }
            String strDx = this.fxn.dx();
            Map<String, List<gff>> mapJq = this.fxn.rmu().jq();
            List<gff> list = mapJq.get(strDx);
            if (list == null) {
                xdg xdgVarTw = this.fxn.tw();
                if (xdgVarTw != null) {
                    xdgVarTw.toString();
                    this.fxn.hie();
                    xdgVarTw.fxn(dgxVar);
                }
            } else {
                synchronized (list) {
                    try {
                        list.size();
                        for (gff gffVar : list) {
                            xdg xdgVarTw2 = gffVar.tw();
                            if (xdgVarTw2 != null) {
                                xdgVarTw2.toString();
                                gffVar.hie();
                                xdgVarTw2.fxn(dgxVar);
                            }
                        }
                        list.clear();
                        mapJq.remove(strDx);
                    } finally {
                    }
                }
            }
            ud udVar2 = this.kg;
            if (udVar2 != null) {
                udVar2.kg("success", this.fxn);
            }
        } catch (Throwable unused) {
        }
    }

    public void fxn(int i, String str, Throwable th) {
        try {
            ud udVar = this.kg;
            if (udVar != null) {
                udVar.fxn("failed", this.fxn);
            }
            String strDx = this.fxn.dx();
            Map<String, List<gff>> mapJq = this.fxn.rmu().jq();
            List<gff> list = mapJq.get(strDx);
            if (list == null) {
                xdg xdgVarTw = this.fxn.tw();
                if (xdgVarTw != null) {
                    xdgVarTw.fxn(i, str, th);
                }
            } else {
                synchronized (list) {
                    try {
                        Iterator<gff> it = list.iterator();
                        while (it.hasNext()) {
                            xdg xdgVarTw2 = it.next().tw();
                            if (xdgVarTw2 != null) {
                                xdgVarTw2.toString();
                                xdgVarTw2.fxn(i, str, th);
                            }
                        }
                        list.clear();
                        mapJq.remove(strDx);
                    } finally {
                    }
                }
            }
            ud udVar2 = this.kg;
            if (udVar2 != null) {
                udVar2.kg("failed", this.fxn);
            }
        } catch (Throwable unused) {
        }
    }
}
