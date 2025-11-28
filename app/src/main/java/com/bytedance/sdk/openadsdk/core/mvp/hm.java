package com.bytedance.sdk.openadsdk.core.mvp;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp.kg.fxn;
import com.bytedance.sdk.openadsdk.core.mvp.kg.gff;
import com.bytedance.sdk.openadsdk.core.mvp.kg.kg;
import com.thinkup.basead.ui.improveclick.om;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm {
    private boolean ckl;
    private boolean dx;
    private String iwp;
    private boolean je;
    private jz rmu;
    private boolean ud;
    private String ums;
    private long xdg;
    private final AtomicBoolean rlu = new AtomicBoolean(false);
    private final AtomicBoolean zu = new AtomicBoolean(false);
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> fxn = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> kg = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> gff = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> hm = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> rb = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> bh = new ArrayList();

    /* renamed from: sg */
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> f20156sg = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> tw = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> jq = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> hie = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.kg> dgx = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.fxn> mvp = new ArrayList();

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.hm$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ bh fxn;
        final /* synthetic */ int kg;

        public AnonymousClass1(bh bhVar, int i) {
            bhVar = bhVar;
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            bh bhVar = bhVar;
            if (bhVar != null) {
                bhVar.fxn(i);
            }
        }
    }

    public void bh(long j) {
        if (!fxn(j, this.f20156sg, null, this.ckl ? null : new gff.kg("skip", this.rmu)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_skip", (JSONObject) null);
    }

    public void dgx(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.jq.addAll(list);
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn fxnVar) {
        if (!fxn(-1L, this.fxn, fxnVar, this.ckl ? null : new gff.kg("error", this.rmu, 0.0f)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_error", (JSONObject) null);
    }

    public void gff(long j) {
        if (!fxn(j, this.hm, null, this.ckl ? null : new gff.kg("resume", this.rmu, j)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_resume", (JSONObject) null);
    }

    public void hie(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.fxn.addAll(list);
    }

    public void hm(long j) {
        if (!fxn(j, this.rb, null, new gff.kg(this.ckl ? om.o.mn : "complete", this.rmu, 1.0f)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_complete", (JSONObject) null);
    }

    public void jq(long j) {
        if (!fxn(j, this.hie, null, this.ckl ? null : new gff.kg("unmute", this.rmu, j)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_unmute", (JSONObject) null);
    }

    public void kg(long j) {
        if (!fxn(j, this.gff, null, this.ckl ? null : new gff.kg("pause", this.rmu, j)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_pause", (JSONObject) null);
    }

    public void mvp(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.hie.addAll(list);
    }

    public void rb(long j) {
        if (this.zu.compareAndSet(false, true)) {
            fxn(j, this.bh, (com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn) null);
        }
    }

    public void sg(long j) {
        if (!fxn(j, this.tw, null, new gff.kg(this.ckl ? "click" : "clickTracking", this.rmu)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_video_click", (JSONObject) null);
    }

    public void tw(long j) {
        if (!fxn(j, this.jq, null, this.ckl ? null : new gff.kg("mute", this.rmu, j)) || this.ckl) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_mute", (JSONObject) null);
    }

    public void rb(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.bh.addAll(list);
    }

    private String kg() {
        if (this.iwp == null) {
            this.iwp = UUID.randomUUID().toString();
        }
        return this.iwp;
    }

    public void bh(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.f20156sg.addAll(list);
    }

    public void fxn(long j) {
        if (this.rlu.compareAndSet(false, true)) {
            if (!fxn(j, this.kg, null, new gff.kg(this.ckl ? "show_impression" : "impression", this.rmu)) || this.ckl) {
                return;
            }
            com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_impression", (JSONObject) null);
        }
    }

    public void gff(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.hm.addAll(list);
    }

    public void hm(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.rb.addAll(list);
    }

    public void jq(List<com.bytedance.sdk.openadsdk.core.mvp.kg.fxn> list) {
        this.mvp.addAll(list);
        Collections.sort(this.mvp);
    }

    public void sg(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.tw.addAll(list);
    }

    public void tw(List<com.bytedance.sdk.openadsdk.core.mvp.kg.kg> list) {
        this.dgx.addAll(list);
        Collections.sort(this.dgx);
    }

    private JSONArray gff() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.mvp.kg.kg> it = this.dgx.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().kg());
        }
        return jSONArray;
    }

    private JSONArray hm() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.mvp.kg.fxn> it = this.mvp.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().kg());
        }
        return jSONArray;
    }

    public void kg(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.gff.addAll(list);
    }

    public void fxn(long j, long j2, bh bhVar) {
        gff.kg kgVar;
        if (System.currentTimeMillis() - this.xdg >= 1000 && j >= 0 && j2 > 0) {
            this.xdg = System.currentTimeMillis();
            float f = j / j2;
            List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> listFxn = fxn(j, f);
            float f2 = 0.25f;
            if (f >= 0.25f && !this.je) {
                fxn("firstQuartile");
                this.je = true;
                if (bhVar != null) {
                    fxn(bhVar, 6);
                }
                if (!this.ckl) {
                    kgVar = new gff.kg("firstQuartile", this.rmu, 0.25f);
                    f = f2;
                }
                f = f2;
                kgVar = null;
            } else {
                f2 = 0.5f;
                if (f >= 0.5f && !this.ud) {
                    fxn("midpoint");
                    this.ud = true;
                    if (bhVar != null) {
                        fxn(bhVar, 7);
                    }
                    if (!this.ckl) {
                        kgVar = new gff.kg("midpoint", this.rmu, 0.5f);
                        f = f2;
                    }
                    f = f2;
                    kgVar = null;
                } else {
                    f2 = 0.75f;
                    if (f >= 0.75f && !this.dx) {
                        fxn("thirdQuartile");
                        this.dx = true;
                        if (bhVar != null) {
                            fxn(bhVar, 8);
                        }
                        if (!this.ckl) {
                            kgVar = new gff.kg("thirdQuartile", this.rmu, 0.75f);
                            f = f2;
                        }
                        f = f2;
                    }
                    kgVar = null;
                }
            }
            if (f < 0.03f) {
                f = 0.0f;
            }
            if (!this.ckl && !listFxn.isEmpty()) {
                com.bytedance.sdk.openadsdk.core.mvp.kg.gff gffVar = listFxn.get(0);
                if ((gffVar instanceof com.bytedance.sdk.openadsdk.core.mvp.kg.fxn) && ((com.bytedance.sdk.openadsdk.core.mvp.kg.fxn) gffVar).fxn() == 0) {
                    com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_start", (JSONObject) null);
                    kgVar = new gff.kg("start", this.rmu, f);
                }
            }
            if (listFxn.isEmpty()) {
                return;
            }
            if (kgVar == null) {
                kgVar = new gff.kg(om.o.mn, this.rmu, f);
            }
            fxn(j, listFxn, null, kgVar);
        }
    }

    private void fxn(bh bhVar, int i) {
        com.bytedance.sdk.component.utils.jq.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.mvp.hm.1
            final /* synthetic */ bh fxn;
            final /* synthetic */ int kg;

            public AnonymousClass1(bh bhVar2, int i2) {
                bhVar = bhVar2;
                i = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                bh bhVar2 = bhVar;
                if (bhVar2 != null) {
                    bhVar2.fxn(i);
                }
            }
        });
    }

    private void fxn(String str) {
        try {
            if (this.ckl) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event", str);
                com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "vast_play_track", jSONObject);
            } else if ("firstQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_first_quartile", (JSONObject) null);
            } else if ("midpoint".equals(str)) {
                com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_midpoint", (JSONObject) null);
            } else if ("thirdQuartile".equals(str)) {
                com.bytedance.sdk.openadsdk.hm.gff.kg(this.rmu, this.ums, "track_third_quartile", (JSONObject) null);
            }
        } catch (Throwable unused) {
        }
    }

    private boolean fxn(long j, List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list, com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn fxnVar, gff.kg kgVar) {
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc;
        jz jzVar = this.rmu;
        String strDgx = null;
        if (jzVar != null && (kgVarZc = jzVar.zc()) != null) {
            strDgx = kgVarZc.dgx();
        }
        return com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.rmu, list, fxnVar, j, strDgx, kgVar, kg());
    }

    private boolean fxn(long j, List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list, com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn fxnVar) {
        return fxn(j, list, fxnVar, null);
    }

    public List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> fxn(long j, float f) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.dgx.size(); i++) {
            com.bytedance.sdk.openadsdk.core.mvp.kg.kg kgVar = this.dgx.get(i);
            if (kgVar.fxn(f)) {
                arrayList.add(kgVar);
            }
        }
        for (int i2 = 0; i2 < this.mvp.size(); i2++) {
            com.bytedance.sdk.openadsdk.core.mvp.kg.fxn fxnVar = this.mvp.get(i2);
            if (fxnVar.fxn(j)) {
                arrayList.add(fxnVar);
            }
        }
        return arrayList;
    }

    public void fxn(List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list) {
        this.kg.addAll(list);
    }

    public JSONObject fxn() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.fxn));
        jSONObject.put("impressionTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.kg));
        jSONObject.put("pauseTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.gff));
        jSONObject.put("resumeTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.hm));
        jSONObject.put("completeTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.rb));
        jSONObject.put("closeTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.bh));
        jSONObject.put("skipTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.f20156sg));
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.tw));
        jSONObject.put("muteTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.jq));
        jSONObject.put("unMuteTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.hie));
        jSONObject.put("fractionalTrackers", gff());
        jSONObject.put("absoluteTrackers", hm());
        return jSONObject;
    }

    public void fxn(JSONObject jSONObject) {
        hie(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("errorTrackers")));
        fxn(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("impressionTrackers")));
        kg(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("pauseTrackers"), true));
        gff(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("resumeTrackers"), true));
        hm(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("completeTrackers")));
        rb(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("closeTrackers")));
        bh(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("skipTrackers")));
        sg(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("clickTrackers")));
        dgx(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("muteTrackers"), true));
        mvp(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jSONObject.optJSONArray("unMuteTrackers"), true));
        tw(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.kg(jSONObject.optJSONArray("fractionalTrackers")));
        jq(com.bytedance.sdk.openadsdk.core.mvp.kg.gff.gff(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void fxn(jz jzVar) {
        this.rmu = jzVar;
        this.ums = jzVar.rb();
        this.ckl = jzVar.ew();
    }

    public void fxn(String str, long j) {
        if (TextUtils.isEmpty(str) || j < 0) {
            return;
        }
        jq(Collections.singletonList(new fxn.C0198fxn(str, j).fxn()));
    }

    public void fxn(String str, float f) {
        if (TextUtils.isEmpty(str) || f < 0.0f) {
            return;
        }
        tw(Collections.singletonList(new kg.fxn(str, f).fxn()));
    }

    public void fxn(hm hmVar) {
        hie(hmVar.fxn);
        fxn(hmVar.kg);
        kg(hmVar.gff);
        gff(hmVar.hm);
        hm(hmVar.rb);
        rb(hmVar.bh);
        bh(hmVar.f20156sg);
        sg(hmVar.tw);
        dgx(hmVar.jq);
        mvp(hmVar.hie);
        tw(hmVar.dgx);
        jq(hmVar.mvp);
    }
}
