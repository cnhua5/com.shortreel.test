package com.bytedance.sdk.openadsdk.core;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class zn {
    private static zn fxn;
    private com.bytedance.sdk.openadsdk.fxn.hm.kg bh;
    private com.bytedance.sdk.openadsdk.fxn.rb.fxn hm;
    private com.bytedance.sdk.openadsdk.fxn.gff.kg rb;
    private int kg = 0;
    private Map<Integer, com.bytedance.sdk.openadsdk.core.model.fxn> gff = new ConcurrentHashMap();

    /* renamed from: sg */
    private final Map<String, fxn> f20178sg = new HashMap();

    public interface fxn {
        void fxn();
    }

    private zn() {
    }

    @MainThread
    public static zn fxn() {
        if (fxn == null) {
            fxn = new zn();
        }
        return fxn;
    }

    public com.bytedance.sdk.openadsdk.fxn.gff.kg gff() {
        return this.rb;
    }

    public com.bytedance.sdk.openadsdk.fxn.hm.kg hm() {
        return this.bh;
    }

    public com.bytedance.sdk.openadsdk.fxn.rb.fxn kg() {
        return this.hm;
    }

    public void rb() {
        this.hm = null;
        this.rb = null;
        this.bh = null;
    }

    private static String hm(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar == null) {
            return null;
        }
        String strEtc = jzVar.etc();
        return TextUtils.isEmpty(strEtc) ? String.valueOf(jzVar.hashCode()) : strEtc;
    }

    public void gff(int i) {
        this.gff.remove(Integer.valueOf(i));
    }

    public com.bytedance.sdk.openadsdk.core.model.fxn kg(int i) {
        return this.gff.remove(Integer.valueOf(i));
    }

    public void gff(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        String strHm = hm(jzVar);
        if (TextUtils.isEmpty(strHm)) {
            return;
        }
        this.f20178sg.remove(strHm);
    }

    public void kg(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        fxn fxnVar;
        if (jzVar == null) {
            return;
        }
        String strHm = hm(jzVar);
        if (TextUtils.isEmpty(strHm) || (fxnVar = this.f20178sg.get(strHm)) == null) {
            return;
        }
        fxnVar.fxn();
    }

    public com.bytedance.sdk.openadsdk.core.model.jz fxn(int i) {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarRemove = this.gff.remove(Integer.valueOf(i));
        if (fxnVarRemove != null) {
            return fxnVarRemove.ckl();
        }
        return null;
    }

    public int fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.model.fxn();
        fxnVar.kg(jzVar);
        return fxn(fxnVar);
    }

    public void fxn(com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar) {
        this.rb = kgVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar) {
        this.hm = fxnVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.fxn.hm.kg kgVar) {
        this.bh = kgVar;
    }

    public int fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        int i = this.kg + 1;
        this.kg = i;
        this.gff.put(Integer.valueOf(i), fxnVar);
        return this.kg;
    }

    public static int fxn(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("meta_index", -1);
        }
        return -1;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, fxn fxnVar) {
        if (jzVar == null || fxnVar == null) {
            return;
        }
        String strHm = hm(jzVar);
        if (TextUtils.isEmpty(strHm)) {
            return;
        }
        this.f20178sg.put(strHm, fxnVar);
    }
}
