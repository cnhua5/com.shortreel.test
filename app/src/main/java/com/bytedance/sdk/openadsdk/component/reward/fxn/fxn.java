package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.jq;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    public com.bytedance.sdk.openadsdk.component.reward.kg.kg afz;
    public final bh ax;
    public boolean bfa;
    public boolean bgy;
    public final int bh;

    @NonNull
    public final ckl bx;
    public final gff ci;
    public final AtomicBoolean ckl;
    public final boolean deg;
    public final AtomicBoolean dgx;
    public boolean dpn;
    public final AtomicBoolean dx;
    public final com.bytedance.sdk.openadsdk.core.rlu.hm.kg ei;
    public com.bytedance.sdk.openadsdk.component.reward.dgx fa;
    public float fe;
    public int fqt;
    public int fsb;
    public final int fxn;
    public com.bytedance.sdk.openadsdk.common.rlu gaw;
    public final boolean gff;
    public final hie ggo;

    @Nullable
    public com.bytedance.sdk.openadsdk.activity.tw gs;
    public boolean hb;
    public final AtomicBoolean hie;
    public final boolean hm;
    public boolean ibh;
    public boolean ig;
    public final rlu ij;
    public final xdg ils;
    public final AtomicBoolean iwp;
    public final AtomicBoolean je;
    public int jq;
    public final AtomicBoolean jz;
    public final tw ke;
    public final Context kee;
    public jz kg;
    public boolean kwc;
    public int kwn;
    public int ln;
    public boolean lz;
    public com.bytedance.sdk.openadsdk.component.reward.top.gff mcr;
    public final com.bytedance.sdk.openadsdk.component.reward.view.hie mve;
    public final AtomicBoolean mvp;
    public com.bytedance.sdk.openadsdk.utils.zu ncz;
    public String np;
    private long oot;
    public boolean pjf;
    public final mve ps;
    public final com.bytedance.sdk.openadsdk.component.reward.view.mvp qhf;
    public long qn;
    public final String rb;
    public final AtomicBoolean rlu;
    public final AtomicBoolean rmu;
    public boolean rns;
    public boolean rrd;
    public com.bytedance.sdk.openadsdk.mvp.jq rz;

    /* renamed from: sg */
    public final boolean f20087sg;
    public final rb swx;
    public int tw;
    public final AtomicBoolean ud;
    public final hm uhw;
    public final AtomicBoolean ums;
    public boolean uws;
    public boolean vts;
    public final com.bytedance.sdk.openadsdk.component.reward.view.jq wc;
    public final AtomicBoolean xdg;
    public boolean xtn;

    @NonNull
    public final mvp yws;
    private long yx;

    @NonNull
    public final Activity zk;
    public final dgx zn;
    public final AtomicBoolean zu;
    public boolean zz;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.fxn$1 */
    public class AnonymousClass1 implements jq.fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
        public View fxn() {
            com.bytedance.sdk.openadsdk.component.reward.view.mvp mvpVar = fxn.this.qhf;
            if (mvpVar != null) {
                return mvpVar.hie();
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
        public void kg() {
            mvp mvpVar = fxn.this.yws;
            if (mvpVar != null) {
                mvpVar.rb();
            }
        }
    }

    public fxn(@NonNull Activity activity, mve mveVar, @NonNull jz jzVar, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar, int i) {
        this(activity, mveVar, jzVar, kgVar, i, null);
    }

    public Map<String, Object> bh() {
        HashMap map = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar = this.mve;
        if (hieVar != null) {
            map.put("dynamic_show_type", Integer.valueOf(hieVar.dgx()));
            JSONObject jSONObjectFxn = this.mve.fxn((JSONObject) null);
            if (jSONObjectFxn != null) {
                Iterator<String> itKeys = jSONObjectFxn.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectFxn.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return map;
    }

    public void fxn(boolean z) {
        this.zz = z;
        this.yws.hm(z);
    }

    public long gff() {
        return this.oot + (SystemClock.elapsedRealtime() - this.yx);
    }

    public boolean hm() {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        return !this.bfa || (twVar = this.gs) == null || !(twVar instanceof com.bytedance.sdk.openadsdk.activity.rb) || ((com.bytedance.sdk.openadsdk.activity.rb) twVar).fxn;
    }

    public void kg() {
        if (this.yx <= 0) {
            this.yx = SystemClock.elapsedRealtime();
        }
        this.oot += SystemClock.elapsedRealtime() - this.yx;
    }

    public com.bytedance.sdk.openadsdk.hm.sg rb() {
        if (!this.kg.bh()) {
            com.bytedance.sdk.openadsdk.hm.sg sgVar = new com.bytedance.sdk.openadsdk.hm.sg();
            sgVar.fxn(System.currentTimeMillis(), 1.0f);
            return sgVar;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar = this.mve;
        if (hieVar != null && hieVar.fxn() != null) {
            return this.mve.fxn().getAdShowTime();
        }
        com.bytedance.sdk.openadsdk.hm.sg sgVar2 = new com.bytedance.sdk.openadsdk.hm.sg();
        sgVar2.fxn(System.currentTimeMillis(), 1.0f);
        return sgVar2;
    }

    public fxn(@NonNull Activity activity, mve mveVar, @NonNull jz jzVar, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar, int i, @Nullable fxn fxnVar) {
        this.tw = 0;
        this.jq = 0;
        this.hie = new AtomicBoolean(false);
        this.dgx = new AtomicBoolean(false);
        this.mvp = new AtomicBoolean(false);
        this.rlu = new AtomicBoolean(false);
        this.zu = new AtomicBoolean(false);
        this.ckl = new AtomicBoolean(false);
        this.xdg = new AtomicBoolean(false);
        this.rmu = new AtomicBoolean(false);
        this.je = new AtomicBoolean(false);
        this.ud = new AtomicBoolean(false);
        this.dx = new AtomicBoolean(false);
        this.ums = new AtomicBoolean(false);
        this.iwp = new AtomicBoolean(false);
        this.jz = new AtomicBoolean(false);
        this.xtn = false;
        this.fqt = 1;
        this.qn = 0L;
        this.gs = null;
        this.ibh = true;
        this.dpn = false;
        this.lz = false;
        this.zk = activity;
        this.ei = kgVar;
        Context contextFxn = com.bytedance.sdk.openadsdk.core.rmu.fxn();
        this.kee = contextFxn;
        this.kg = jzVar;
        this.fxn = i;
        this.rrd = fxnVar != null;
        this.rns = i == 0 || i == 1;
        this.deg = i == 0 || i == 2;
        this.ps = mveVar;
        boolean z = jzVar.rrd().getDurationSlotType() == 7;
        this.hm = z;
        this.rb = z ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.vts = jzVar.bh();
        this.f20087sg = dx.rlu(jzVar);
        int iXs = jzVar.xs();
        this.bh = iXs;
        this.pjf = com.bytedance.sdk.openadsdk.core.rmu.hm().xdg(String.valueOf(iXs));
        this.gff = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().rlu(String.valueOf(iXs));
        this.zn = new dgx(this);
        this.qhf = i == 2 ? new com.bytedance.sdk.openadsdk.component.reward.view.rlu(this) : jzVar.bh() ? new com.bytedance.sdk.openadsdk.component.reward.view.mvp(this) : new com.bytedance.sdk.openadsdk.component.reward.view.dgx(this);
        this.wc = new com.bytedance.sdk.openadsdk.component.reward.view.jq(this);
        this.bx = new ckl(this);
        this.uhw = new hm(this);
        this.ke = new tw(this, jzVar);
        com.bytedance.sdk.openadsdk.component.reward.view.hie hieVar = fxnVar != null ? fxnVar.mve : new com.bytedance.sdk.openadsdk.component.reward.view.hie(this);
        this.mve = hieVar;
        hieVar.fxn(this);
        this.ils = new xdg(this);
        this.ij = new rlu(this);
        this.yws = new mvp(this);
        this.swx = new rb(this);
        this.ggo = new hie(this);
        bh bhVar = fxnVar != null ? fxnVar.ax : new bh(this);
        this.ax = bhVar;
        bhVar.fxn(this);
        this.ci = new gff(this);
        this.rz = new com.bytedance.sdk.openadsdk.mvp.jq(contextFxn);
        this.ncz = com.bytedance.sdk.openadsdk.utils.jq.fxn(activity, new jq.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.fxn.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
            public View fxn() {
                com.bytedance.sdk.openadsdk.component.reward.view.mvp mvpVar = fxn.this.qhf;
                if (mvpVar != null) {
                    return mvpVar.hie();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
            public void kg() {
                mvp mvpVar = fxn.this.yws;
                if (mvpVar != null) {
                    mvpVar.rb();
                }
            }
        });
    }

    public void fxn() {
        this.yx = SystemClock.elapsedRealtime();
    }
}
