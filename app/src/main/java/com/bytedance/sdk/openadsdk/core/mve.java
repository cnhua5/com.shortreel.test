package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class mve {
    public static ConcurrentHashMap<Integer, mve> fxn = new ConcurrentHashMap<>();
    private String bh;
    private int hm;
    private int rb;
    private String kg = "";
    private String gff = "";

    private void bh() {
        this.kg = "";
        this.gff = "";
        this.hm = 0;
        this.rb = 0;
    }

    public String fxn() {
        return this.bh;
    }

    public String gff() {
        return this.gff;
    }

    public int hm() {
        return this.hm;
    }

    public String kg() {
        return this.kg;
    }

    public int rb() {
        return this.rb;
    }

    public static void gff(int i) {
        mve mveVar;
        if (i == 0) {
            return;
        }
        if (fxn == null) {
            fxn = new ConcurrentHashMap<>();
        }
        if (!fxn.containsKey(Integer.valueOf(i)) || (mveVar = fxn.get(Integer.valueOf(i))) == null) {
            return;
        }
        mveVar.kg(1);
    }

    public void fxn(int i) {
        this.hm = i;
    }

    public void kg(int i) {
        this.rb = i;
    }

    public static void kg(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar == null || TextUtils.isEmpty(jzVar.yup())) {
            return;
        }
        int iXs = jzVar.xs();
        Integer numValueOf = Integer.valueOf(iXs);
        if (iXs == 0) {
            return;
        }
        if (fxn == null) {
            fxn = new ConcurrentHashMap<>();
        }
        mve mveVar = fxn.containsKey(numValueOf) ? fxn.get(numValueOf) : null;
        if (mveVar == null) {
            mveVar = new mve();
        }
        String strEtc = jzVar.etc();
        if (TextUtils.isEmpty(strEtc) || !strEtc.equals(mveVar.fxn())) {
            mveVar.bh();
            mveVar.fxn(jzVar);
            fxn.put(numValueOf, mveVar);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar != null) {
            String strEtc = jzVar.etc();
            if (!TextUtils.isEmpty(strEtc)) {
                this.bh = strEtc;
            }
            String strRhk = jzVar.rhk();
            if (TextUtils.isEmpty(strRhk) && jzVar.ew()) {
                strRhk = jzVar.jpi().jq();
            }
            if (!TextUtils.isEmpty(strRhk)) {
                String[] strArrSplit = strRhk.split("/");
                if (strArrSplit.length >= 3) {
                    this.kg = strArrSplit[2];
                }
            }
            if (jzVar.bz() == null || TextUtils.isEmpty(jzVar.bz().gff())) {
                return;
            }
            this.gff = jzVar.bz().gff();
        }
    }

    public static void gff(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        mve mveVar;
        if (jzVar == null) {
            return;
        }
        int iXs = jzVar.xs();
        Integer numValueOf = Integer.valueOf(iXs);
        if (iXs == 0) {
            return;
        }
        if (fxn == null) {
            fxn = new ConcurrentHashMap<>();
        }
        if (!fxn.containsKey(numValueOf) || (mveVar = fxn.get(numValueOf)) == null) {
            return;
        }
        mveVar.fxn(1);
    }
}
