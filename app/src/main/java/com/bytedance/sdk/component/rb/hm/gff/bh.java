package com.bytedance.sdk.component.rb.hm.gff;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.rb.dx;
import com.bytedance.sdk.component.rb.je;
import com.bytedance.sdk.component.rb.rlu;
import com.bytedance.sdk.component.rb.rmu;
import com.bytedance.sdk.component.rb.ums;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class bh {
    private com.bytedance.sdk.component.rb.hm bh;
    private volatile rmu gff;
    private volatile je hm;
    private Context jq;
    private final rlu kg;

    /* renamed from: sg, reason: collision with root package name */
    private ExecutorService f20027sg;
    private ExecutorService tw;
    private Map<String, List<gff>> fxn = new ConcurrentHashMap();
    private Map<String, com.bytedance.sdk.component.rb.gff> rb = new ConcurrentHashMap();

    public bh(Context context, rlu rluVar) {
        this.kg = (rlu) sg.fxn(rluVar);
        this.jq = context;
        com.bytedance.sdk.component.rb.hm.gff.fxn.kg.fxn(context, rluVar.tw());
    }

    private ExecutorService dgx() {
        ExecutorService executorServiceKg = this.kg.kg();
        return executorServiceKg != null ? executorServiceKg : com.bytedance.sdk.component.rb.hm.fxn.kg.fxn();
    }

    private com.bytedance.sdk.component.rb.hm hie() {
        com.bytedance.sdk.component.rb.hm hmVarHm = this.kg.hm();
        return hmVarHm == null ? new com.bytedance.sdk.component.rb.kg.fxn() : hmVarHm;
    }

    private com.bytedance.sdk.component.rb.gff hm(com.bytedance.sdk.component.rb.kg kgVar) {
        com.bytedance.sdk.component.rb.gff gffVarSg = this.kg.sg();
        return gffVarSg != null ? gffVarSg : new com.bytedance.sdk.component.rb.hm.gff.fxn.fxn.kg(kgVar.tw(), kgVar.fxn());
    }

    public ums bh() {
        rlu rluVar = this.kg;
        if (rluVar != null) {
            return rluVar.jq();
        }
        return null;
    }

    public Context fxn() {
        return this.jq;
    }

    public Collection<com.bytedance.sdk.component.rb.gff> gff() {
        return this.rb.values();
    }

    public Map<String, List<gff>> jq() {
        return this.fxn;
    }

    public je kg() {
        return this.hm;
    }

    public ExecutorService rb() {
        ExecutorService executorServiceFxn;
        dx dxVarGff = this.kg.gff();
        if (dxVarGff != null && (executorServiceFxn = dxVarGff.fxn()) != null) {
            return executorServiceFxn;
        }
        if (this.f20027sg == null) {
            this.f20027sg = dgx();
        }
        return this.f20027sg;
    }

    public boolean sg() {
        rlu rluVar = this.kg;
        if (rluVar != null) {
            return rluVar.hie();
        }
        return false;
    }

    public ExecutorService tw() {
        ExecutorService executorServiceKg;
        dx dxVarGff = this.kg.gff();
        if (dxVarGff != null && (executorServiceKg = dxVarGff.kg()) != null) {
            return executorServiceKg;
        }
        if (this.tw == null) {
            this.tw = com.bytedance.sdk.component.rb.hm.fxn.kg.fxn();
        }
        return this.tw;
    }

    public rmu fxn(com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar == null) {
            kgVar = com.bytedance.sdk.component.rb.hm.gff.fxn.kg.hie();
        }
        if (this.gff == null) {
            synchronized (com.bytedance.sdk.component.rb.hm.gff.fxn.kg.gff.class) {
                try {
                    if (this.gff == null) {
                        this.gff = new com.bytedance.sdk.component.rb.hm.gff.fxn.kg.gff(new com.bytedance.sdk.component.rb.hm.gff.fxn.kg.fxn(kgVar.kg(), kgVar.gff()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.gff;
    }

    public com.bytedance.sdk.component.rb.gff gff(com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar == null) {
            kgVar = com.bytedance.sdk.component.rb.hm.gff.fxn.kg.hie();
        }
        String string = kgVar.tw().toString();
        com.bytedance.sdk.component.rb.gff gffVar = this.rb.get(string);
        if (gffVar != null) {
            return gffVar;
        }
        com.bytedance.sdk.component.rb.gff gffVarHm = hm(kgVar);
        this.rb.put(string, gffVarHm);
        return gffVarHm;
    }

    public je kg(com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar == null) {
            kgVar = com.bytedance.sdk.component.rb.hm.gff.fxn.kg.hie();
        }
        if (this.hm == null) {
            synchronized (com.bytedance.sdk.component.rb.hm.gff.fxn.kg.kg.class) {
                try {
                    if (this.hm == null) {
                        this.hm = new com.bytedance.sdk.component.rb.hm.gff.fxn.kg.kg(kgVar.kg(), kgVar.hm());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.hm;
    }

    public com.bytedance.sdk.component.rb.hm hm() {
        if (this.bh == null) {
            this.bh = hie();
        }
        return this.bh;
    }

    public com.bytedance.sdk.component.rb.gff fxn(String str) {
        return gff(com.bytedance.sdk.component.rb.hm.gff.fxn.kg.fxn(new File(str)));
    }

    public com.bytedance.sdk.component.rb.hm.gff.kg.kg fxn(gff gffVar) {
        ImageView.ScaleType scaleTypeHm = gffVar.hm();
        if (scaleTypeHm == null) {
            scaleTypeHm = com.bytedance.sdk.component.rb.hm.gff.kg.kg.fxn;
        }
        ImageView.ScaleType scaleType = scaleTypeHm;
        Bitmap.Config configDgx = gffVar.dgx();
        if (configDgx == null) {
            configDgx = com.bytedance.sdk.component.rb.hm.gff.kg.kg.kg;
        }
        return new com.bytedance.sdk.component.rb.hm.gff.kg.kg(gffVar.kg(), gffVar.gff(), scaleType, configDgx, gffVar.bh(), gffVar.sg());
    }
}
