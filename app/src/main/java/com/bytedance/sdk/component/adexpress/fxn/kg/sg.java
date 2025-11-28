package com.bytedance.sdk.component.adexpress.fxn.kg;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class sg {
    private static volatile sg fxn;
    private AtomicBoolean kg = new AtomicBoolean(false);

    private sg() {
    }

    private JSONObject gff(String str) {
        com.bytedance.sdk.component.adexpress.fxn.fxn.gff gffVarGff = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff();
        if (gffVarGff == null) {
            return null;
        }
        com.bytedance.sdk.component.sg.kg.kg kgVarSg = gffVarGff.sg();
        kgVarSg.kg(str);
        com.bytedance.sdk.component.sg.kg kgVarFxn = kgVarSg.fxn();
        if (kgVarFxn != null) {
            try {
                if (kgVarFxn.bh() && kgVarFxn.hm() != null) {
                    return new JSONObject(kgVarFxn.hm());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Set<String> kg(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return bh.fxn().kg(str);
    }

    public static sg fxn() {
        if (fxn == null) {
            synchronized (sg.class) {
                try {
                    if (fxn == null) {
                        fxn = new sg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    private void kg() {
        if (com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff() == null) {
            return;
        }
        int iFxn = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff().fxn();
        if (iFxn <= 0) {
            iFxn = 100;
        }
        List<com.bytedance.sdk.component.adexpress.fxn.gff.kg> listKg = bh.fxn().kg();
        if (listKg == null || listKg.isEmpty() || iFxn >= listKg.size()) {
            if (listKg == null) {
                return;
            }
            listKg.size();
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVar : listKg) {
            treeMap.put(kgVar.sg(), kgVar);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (listKg.size() - (iFxn * 0.75f));
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                ((Long) entry.getKey()).getClass();
                com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVar2 = (com.bytedance.sdk.component.adexpress.fxn.gff.kg) entry.getValue();
                if (kgVar2 != null) {
                    hashSet.add(kgVar2.kg());
                }
            }
        }
        fxn(hashSet);
        this.kg.set(false);
    }

    public com.bytedance.sdk.component.adexpress.fxn.gff.kg fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return bh.fxn().fxn(str);
    }

    public void fxn(com.bytedance.sdk.component.adexpress.fxn.gff.hm hmVar, String str) {
        String strTw;
        if (hmVar == null) {
            return;
        }
        final String str2 = hmVar.fxn;
        final String str3 = hmVar.gff;
        final String str4 = hmVar.kg;
        final String str5 = hmVar.hm;
        final String str6 = hmVar.rb;
        if (com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff() != null) {
            strTw = com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().gff().tw();
        } else {
            strTw = "";
        }
        final String str7 = TextUtils.isEmpty(str) ? strTw : str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.hm.hm.fxn(new com.bytedance.sdk.component.tw.tw("saveTemplate") { // from class: com.bytedance.sdk.component.adexpress.fxn.kg.sg.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                sg.this.fxn(str2, str3, str4, str5, str6, str7);
            }
        }, 10);
    }

    private void kg(String str, String str2, String str3, String str4, String str5, String str6) {
        bh.fxn().fxn(new com.bytedance.sdk.component.adexpress.fxn.gff.kg().fxn(str).kg(str2).gff(str3).hm(str4).rb(str5).bh(str6).fxn(Long.valueOf(System.currentTimeMillis())), false);
        kg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void fxn(String str, String str2, String str3, String str4, String str5, String str6) throws Throwable {
        String str7;
        try {
            try {
                if (fxn(str) != null) {
                    if (!TextUtils.isEmpty(str4)) {
                        if (!TextUtils.isEmpty(str3)) {
                            str7 = str5;
                            kg(str6, str, str3, str2, str4, str7);
                        }
                    }
                    return;
                }
                str7 = str5;
                if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                    fxn(str2, str6, str);
                } else {
                    kg(str6, str, str3, str2, str4, str7);
                }
                boolean zFxn = tw.fxn(str7);
                if (!kg.rb() || zFxn) {
                    rb.kg().fxn(true);
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    private void fxn(String str, String str2, String str3) {
        JSONObject jSONObjectGff;
        if (TextUtils.isEmpty(str) || (jSONObjectGff = gff(str)) == null) {
            return;
        }
        String strOptString = jSONObjectGff.optString("md5");
        String strOptString2 = jSONObjectGff.optString("version");
        String strOptString3 = jSONObjectGff.optString("data");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVarFxn = new com.bytedance.sdk.component.adexpress.fxn.gff.kg().fxn(str2).kg(str3).gff(strOptString).hm(str).rb(strOptString3).bh(strOptString2).fxn(Long.valueOf(System.currentTimeMillis()));
        bh.fxn().fxn(kgVarFxn, false);
        kg();
        if (tw.fxn(strOptString2)) {
            kgVarFxn.bh(strOptString2);
            rb.kg().fxn(true);
        }
    }

    public void fxn(Set<String> set) {
        try {
            bh.fxn().fxn(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
