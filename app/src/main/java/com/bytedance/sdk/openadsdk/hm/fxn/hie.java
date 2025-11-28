package com.bytedance.sdk.openadsdk.hm.fxn;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.ckl.gff.hm;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hie implements com.bytedance.sdk.component.bh.fxn.kg.gff {
    public iwp<com.bytedance.sdk.openadsdk.hm.fxn> fxn;
    private final gff kg = gff.fxn();

    private boolean gff(List<com.bytedance.sdk.openadsdk.hm.fxn> list) {
        JSONObject jSONObjectGff;
        if (list == null || list.size() == 0 || (jSONObjectGff = list.get(0).gff()) == null) {
            return true;
        }
        return TextUtils.isEmpty(jSONObjectGff.optString("app_log_url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.bh.fxn.hm.fxn>> hm(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        HashMap<String, List<com.bytedance.sdk.component.bh.fxn.hm.fxn>> map = new HashMap<>();
        new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar = list.get(i);
            JSONObject jSONObjectSg = fxnVar.sg();
            if (jSONObjectSg != null) {
                String strOptString = jSONObjectSg.optString("app_log_url");
                List<com.bytedance.sdk.component.bh.fxn.hm.fxn> arrayList = map.get(strOptString);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(strOptString, arrayList);
                }
                arrayList.add(fxnVar);
            }
        }
        return map;
    }

    public com.bytedance.sdk.openadsdk.hm.rb kg(List<hm.fxn> list) {
        if (this.fxn == null) {
            this.fxn = rmu.gff();
        }
        if (list != null && list.size() != 0 && com.bytedance.sdk.openadsdk.core.settings.jq.fxn()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<hm.fxn> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().kg);
                }
                jSONObject.put("stats_list", jSONArray);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis / 1000;
                jSONObject.put("ts", j);
                jSONObject.put("ts_ms", jCurrentTimeMillis);
                String strHm = com.bytedance.sdk.openadsdk.core.jq.kg().hm();
                if (strHm == null) {
                    strHm = "";
                }
                StringBuilder sb = new StringBuilder(uhw.fxn());
                sb.append("-");
                sb.append(jCurrentTimeMillis);
                jSONObject.put("req_sign", com.bytedance.sdk.component.utils.rb.fxn(strHm + j + BuildConfig.VERSION_NAME));
                jSONObject.put("req_uniq", com.bytedance.sdk.component.utils.rb.fxn(sb.toString()));
                return this.fxn.kg(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.kg.gff
    public void fxn(final List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, @Nullable final com.bytedance.sdk.component.bh.fxn.kg.kg kgVar) {
        com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar;
        if (list == null || list.isEmpty() || !rmu.hm().hx() || (fxnVar = list.get(0)) == null) {
            return;
        }
        byte bHm = fxnVar.hm();
        final ArrayList arrayList = new ArrayList();
        if (bHm == 0) {
            com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.1
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar2.kg("applog");
                    return fxnVar2;
                }
            });
            yws.fxn(new com.bytedance.sdk.component.tw.gff.kg(7, "upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = hie.this.hm(list).entrySet().iterator();
                    } catch (Throwable th) {
                        dx.gff("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    Iterator it2 = it;
                    if (it2 == null) {
                        com.bytedance.sdk.component.bh.fxn.kg.kg kgVar2 = kgVar;
                        if (kgVar2 != null) {
                            kgVar2.fxn(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it2.hasNext()) {
                        try {
                            fxn.fxn(fxn.hm);
                            List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list2 = (List) ((Map.Entry) it2.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.hm.fxn(fxnVar2.gff(), fxnVar2.sg()));
                            }
                            com.bytedance.sdk.openadsdk.hm.rb rbVarFxn = hie.this.fxn(arrayList2);
                            if (kgVar != null && rbVarFxn != null) {
                                boolean z = hie.this.fxn(arrayList2, rbVarFxn) ? true : rbVarFxn.hm;
                                arrayList.add(new com.bytedance.sdk.component.bh.fxn.kg.gff.fxn(new com.bytedance.sdk.component.bh.fxn.kg.gff.kg(rbVarFxn.fxn, rbVarFxn.kg, rbVarFxn.gff, z, ""), list2));
                                if (rbVarFxn.kg == 200) {
                                    fxn.fxn(fxn.hm, true);
                                    com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.2.1
                                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                            fxnVar3.kg("applog");
                                            return fxnVar3;
                                        }
                                    });
                                } else if (z) {
                                    fxn.fxn(fxn.hm, false);
                                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.2.2
                                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                            fxnVar3.kg("applog");
                                            return fxnVar3;
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.2.3
                                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                            fxnVar3.kg("applog");
                                            return fxnVar3;
                                        }
                                    });
                                }
                            }
                            if (kgVar != null && rbVarFxn == null) {
                                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.2.4
                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar3.kg("applog");
                                        return fxnVar3;
                                    }
                                });
                            }
                        } catch (Throwable th2) {
                            dx.gff("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    com.bytedance.sdk.component.bh.fxn.kg.kg kgVar3 = kgVar;
                    if (kgVar3 != null) {
                        kgVar3.fxn(arrayList);
                    }
                }
            });
            return;
        }
        if (bHm == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar2 : list) {
                arrayList2.add(new hm.fxn(fxnVar2.gff(), fxnVar2.sg()));
            }
            fxn.fxn(fxn.rb);
            if (arrayList2.size() > 0) {
                com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.3
                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar3.kg("stats");
                        return fxnVar3;
                    }
                });
                yws.fxn(new com.bytedance.sdk.component.tw.gff.kg(6, "upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.hm.rb rbVarKg = hie.this.kg(arrayList2);
                        if (kgVar != null && rbVarKg != null) {
                            arrayList.add(new com.bytedance.sdk.component.bh.fxn.kg.gff.fxn(new com.bytedance.sdk.component.bh.fxn.kg.gff.kg(rbVarKg.fxn, rbVarKg.kg, rbVarKg.gff, rbVarKg.hm, ""), list));
                            kgVar.fxn(arrayList);
                            if (rbVarKg.kg == 200) {
                                fxn.fxn(fxn.rb, true);
                                com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.4.1
                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar3.kg("stats");
                                        return fxnVar3;
                                    }
                                });
                            } else if (rbVarKg.hm) {
                                fxn.fxn(fxn.rb, false);
                                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.4.2
                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar3.kg("stats");
                                        return fxnVar3;
                                    }
                                });
                            } else {
                                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.4.3
                                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                        fxnVar3.kg("stats");
                                        return fxnVar3;
                                    }
                                });
                            }
                        }
                        if (kgVar == null || rbVarKg != null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.hm.fxn.hie.4.4
                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar3.kg("stats");
                                return fxnVar3;
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fxn(List<com.bytedance.sdk.openadsdk.hm.fxn> list, com.bytedance.sdk.openadsdk.hm.rb rbVar) {
        int i;
        return !gff(list) && (i = rbVar.kg) >= 400 && i < 500;
    }

    public com.bytedance.sdk.openadsdk.hm.rb fxn(List<com.bytedance.sdk.openadsdk.hm.fxn> list) throws JSONException {
        if (this.fxn == null) {
            this.fxn = rmu.gff();
        }
        if (this.fxn == null) {
            return null;
        }
        int iLn = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ln();
        if (3 == iLn) {
            return this.fxn.fxn(this.kg.fxn(this.kg.fxn(list, false), System.currentTimeMillis(), this.kg.kg(), true), this.kg.fxn(list), true);
        }
        if (2 == iLn) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectKg = this.kg.kg();
            this.fxn.fxn(this.kg.fxn(this.kg.fxn(list, true), jCurrentTimeMillis, jSONObjectKg, true), this.kg.fxn(list), true);
            return this.fxn.fxn(this.kg.fxn(this.kg.kg(list), jCurrentTimeMillis, jSONObjectKg, false), this.kg.fxn(list), false);
        }
        return this.fxn.fxn(this.kg.fxn(list, System.currentTimeMillis(), this.kg.kg(), false), this.kg.fxn(list), false);
    }
}
