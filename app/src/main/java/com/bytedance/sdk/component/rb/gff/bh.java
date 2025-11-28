package com.bytedance.sdk.component.rb.gff;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.rb.dx;
import com.bytedance.sdk.component.rb.je;
import com.bytedance.sdk.component.rb.mvp;
import com.bytedance.sdk.component.rb.rlu;
import com.bytedance.sdk.component.rb.rmu;
import com.bytedance.sdk.component.rb.ums;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class bh {
    private com.bytedance.sdk.component.rb.hm bh;
    private final rlu kg;

    /* renamed from: sg, reason: collision with root package name */
    private mvp f20018sg;
    private ExecutorService tw;
    private Map<String, List<gff>> fxn = new ConcurrentHashMap();
    private Map<String, rmu> gff = new HashMap();
    private Map<String, je> hm = new HashMap();
    private Map<String, com.bytedance.sdk.component.rb.gff> rb = new HashMap();

    public bh(Context context, rlu rluVar) {
        this.kg = (rlu) sg.fxn(rluVar);
        com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn(context, rluVar.tw());
    }

    private com.bytedance.sdk.component.rb.gff bh(com.bytedance.sdk.component.rb.kg kgVar) {
        com.bytedance.sdk.component.rb.gff gffVarSg = this.kg.sg();
        return gffVarSg != null ? gffVarSg : new com.bytedance.sdk.component.rb.gff.fxn.fxn.kg(kgVar.tw(), kgVar.fxn(), sg());
    }

    private ExecutorService dgx() {
        ExecutorService executorServiceKg = this.kg.kg();
        return executorServiceKg != null ? executorServiceKg : com.bytedance.sdk.component.rb.fxn.gff.fxn();
    }

    private mvp hie() {
        mvp mvpVarFxn = this.kg.fxn();
        return mvpVarFxn != null ? mvpVarFxn : com.bytedance.sdk.component.rb.fxn.kg.fxn();
    }

    private rmu hm(com.bytedance.sdk.component.rb.kg kgVar) {
        rmu rmuVarRb = this.kg.rb();
        return rmuVarRb != null ? com.bytedance.sdk.component.rb.gff.fxn.kg.fxn.fxn(rmuVarRb) : com.bytedance.sdk.component.rb.gff.fxn.kg.fxn.fxn(kgVar.kg());
    }

    private com.bytedance.sdk.component.rb.hm jq() {
        com.bytedance.sdk.component.rb.hm hmVarHm = this.kg.hm();
        return hmVarHm == null ? new com.bytedance.sdk.component.rb.kg.fxn() : hmVarHm;
    }

    private je rb(com.bytedance.sdk.component.rb.kg kgVar) {
        je jeVarBh = this.kg.bh();
        return jeVarBh != null ? jeVarBh : com.bytedance.sdk.component.rb.gff.fxn.kg.rb.fxn(kgVar.kg());
    }

    public Collection<rmu> fxn() {
        return this.gff.values();
    }

    public Collection<com.bytedance.sdk.component.rb.gff> gff() {
        return this.rb.values();
    }

    public Collection<je> kg() {
        return this.hm.values();
    }

    public ExecutorService sg() {
        ExecutorService executorServiceFxn;
        dx dxVarGff = this.kg.gff();
        if (dxVarGff != null && (executorServiceFxn = dxVarGff.fxn()) != null) {
            return executorServiceFxn;
        }
        if (this.tw == null) {
            this.tw = dgx();
        }
        return this.tw;
    }

    public Map<String, List<gff>> tw() {
        return this.fxn;
    }

    public rmu fxn(com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar == null) {
            kgVar = com.bytedance.sdk.component.rb.gff.fxn.fxn.hie();
        }
        String string = kgVar.tw().toString();
        rmu rmuVar = this.gff.get(string);
        if (rmuVar != null) {
            return rmuVar;
        }
        rmu rmuVarHm = hm(kgVar);
        this.gff.put(string, rmuVarHm);
        return rmuVarHm;
    }

    public com.bytedance.sdk.component.rb.gff gff(com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar == null) {
            kgVar = com.bytedance.sdk.component.rb.gff.fxn.fxn.hie();
        }
        String string = kgVar.tw().toString();
        com.bytedance.sdk.component.rb.gff gffVar = this.rb.get(string);
        if (gffVar != null) {
            return gffVar;
        }
        com.bytedance.sdk.component.rb.gff gffVarBh = bh(kgVar);
        this.rb.put(string, gffVarBh);
        return gffVarBh;
    }

    public je kg(com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar == null) {
            kgVar = com.bytedance.sdk.component.rb.gff.fxn.fxn.hie();
        }
        String string = kgVar.tw().toString();
        je jeVar = this.hm.get(string);
        if (jeVar != null) {
            return jeVar;
        }
        je jeVarRb = rb(kgVar);
        this.hm.put(string, jeVarRb);
        return jeVarRb;
    }

    public mvp bh() {
        if (this.f20018sg == null) {
            this.f20018sg = hie();
        }
        return this.f20018sg;
    }

    public ums rb() {
        rlu rluVar = this.kg;
        if (rluVar != null) {
            return rluVar.jq();
        }
        return null;
    }

    public com.bytedance.sdk.component.rb.hm hm() {
        if (this.bh == null) {
            this.bh = jq();
        }
        return this.bh;
    }

    public com.bytedance.sdk.component.rb.gff fxn(String str) {
        return gff(com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn(new File(str)));
    }

    public com.bytedance.sdk.component.rb.gff.kg.fxn fxn(gff gffVar) {
        ImageView.ScaleType scaleTypeHm = gffVar.hm();
        if (scaleTypeHm == null) {
            scaleTypeHm = com.bytedance.sdk.component.rb.gff.kg.fxn.fxn;
        }
        ImageView.ScaleType scaleType = scaleTypeHm;
        Bitmap.Config configDgx = gffVar.dgx();
        if (configDgx == null) {
            configDgx = com.bytedance.sdk.component.rb.gff.kg.fxn.kg;
        }
        return new com.bytedance.sdk.component.rb.gff.kg.fxn(gffVar.kg(), gffVar.gff(), scaleType, configDgx, gffVar.bh(), gffVar.sg());
    }
}
