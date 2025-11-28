package com.bytedance.adsdk.ugeno.hm.kg;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class fxn {
    public static final HashSet<String> fxn = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    protected Map<String, String> bh;
    protected com.bytedance.adsdk.ugeno.kg.gff gff;
    protected String hm;
    protected bh.fxn kg;
    protected String rb;

    /* renamed from: sg */
    protected String f19929sg;
    protected String tw;

    /* renamed from: com.bytedance.adsdk.ugeno.hm.kg.fxn$fxn */
    public static class C0137fxn {
        public static fxn fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
            if (fxnVar == null) {
                return null;
            }
            com.bytedance.adsdk.ugeno.hm.kg kgVarFxn = com.bytedance.adsdk.ugeno.hm.hm.fxn(fxnVar.kg());
            if (kgVarFxn == null) {
                return new gff(gffVar, str, fxnVar);
            }
            fxn fxnVarFxn = kgVarFxn.fxn(gffVar, str, fxnVar);
            return fxnVarFxn == null ? new gff(gffVar, str, fxnVar) : fxnVarFxn;
        }
    }

    public fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
        this.gff = gffVar;
        this.kg = fxnVar;
        this.f19929sg = str;
        rb();
    }

    private void rb() {
        bh.fxn fxnVar = this.kg;
        if (fxnVar == null) {
            return;
        }
        this.hm = fxnVar.fxn();
        this.rb = this.kg.kg();
        Map<String, String> mapGff = this.kg.gff();
        this.bh = mapGff;
        if (mapGff == null || mapGff.isEmpty() || !this.bh.containsKey("emitCustomEvent")) {
            return;
        }
        this.tw = this.bh.get("emitCustomEvent");
    }

    public abstract void fxn();

    public void gff() {
        if (hm()) {
            bh.fxn fxnVar = new bh.fxn();
            fxnVar.fxn("custom");
            fxnVar.kg("emit");
            HashMap map = new HashMap();
            map.put("name", this.tw);
            fxnVar.fxn(map);
            new kg(this.gff, this.rb, fxnVar).fxn();
        }
    }

    public boolean hm() {
        return !TextUtils.isEmpty(this.tw);
    }

    public void kg() {
        gff();
    }
}
