package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn;
import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.hie;
import com.bytedance.sdk.component.rb.tw;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.fxn;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.model.ci;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.mve;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.ums;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.rmu;
import com.bytedance.sdk.openadsdk.utils.swx;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bh {
    private static String fxn = "/openad_image_cache";
    private static volatile bh gff = null;
    private static String kg = "openad_image_cache";
    private final Context bh;
    private final com.bytedance.sdk.openadsdk.kg.kg hm;
    private final iwp<com.bytedance.sdk.openadsdk.hm.fxn> rb;

    /* renamed from: sg, reason: collision with root package name */
    private final Map<String, AtomicInteger> f20075sg = new ConcurrentHashMap();

    public interface fxn {
        void fxn();

        void fxn(@Nullable com.bytedance.sdk.openadsdk.je.fxn.kg kgVar);
    }

    public interface gff {
        void fxn(Object obj);
    }

    public interface kg {
        void fxn();

        void fxn(int i, String str);
    }

    private bh(Context context) {
        if (context != null) {
            this.bh = context.getApplicationContext();
        } else {
            this.bh = rmu.fxn();
        }
        this.hm = new com.bytedance.sdk.openadsdk.kg.kg(10, 8, true);
        this.rb = rmu.gff();
        if (com.bytedance.sdk.openadsdk.jq.hm.kg()) {
            fxn += "_p";
            kg += "_p";
        }
        com.bytedance.sdk.openadsdk.common.fxn.fxn("tt_openad_materialMeta_new", new fxn.C0175fxn("tt_openad_materialMeta_new") { // from class: com.bytedance.sdk.openadsdk.component.bh.1
            @Override // com.bytedance.sdk.openadsdk.common.fxn.C0175fxn
            public String fxn(String str) {
                return "tt_openad_materialMeta_new";
            }

            @Override // com.bytedance.sdk.openadsdk.common.fxn.C0175fxn
            public String kg(String str) {
                return com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("tt_openad_materialMeta_new", "material".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.fxn.C0175fxn
            public void fxn(AdSlot adSlot, String str, String str2) {
                com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad_materialMeta_new", "material".concat(String.valueOf(adSlot.getCodeId())), str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.f20075sg.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.f20075sg.put(adSlot.getCodeId(), atomicInteger);
    }

    public void bh(int i) {
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad_materialMeta_new", "material".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad_materialMeta", "material".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "material_expiration_time".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "video_has_cached".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "image_has_cached".concat(String.valueOf(i)));
    }

    @Nullable
    public jz hm(int i) {
        jz jzVarRb = rb(i);
        long jFxn = com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1L);
        if (System.currentTimeMillis() / 1000 < jFxn && jzVarRb != null) {
            return jzVarRb;
        }
        if (jzVarRb == null && jFxn == -1) {
            return null;
        }
        bh(i);
        if (jzVarRb == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(jzVarRb);
        return null;
    }

    @Nullable
    public jz rb(int i) {
        String strKg = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("tt_openad_materialMeta", "material".concat(String.valueOf(i)), null);
        if (!TextUtils.isEmpty(strKg)) {
            try {
                JSONObject jSONObjectFxn = rmu.gff().fxn(new JSONObject(strKg));
                if (jSONObjectFxn == null || !jSONObjectFxn.has("creatives")) {
                    return com.bytedance.sdk.openadsdk.core.kg.fxn(jSONObjectFxn);
                }
                return null;
            } catch (Exception e) {
                dx.gff("TTAppOpenAdCacheManager", e.getMessage());
            }
        }
        return null;
    }

    public String gff(int i) {
        String strKg = com.bytedance.sdk.openadsdk.common.fxn.fxn("tt_openad_materialMeta_new").kg(String.valueOf(i));
        long jFxn = com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1L);
        if (System.currentTimeMillis() / 1000 < jFxn) {
            return strKg;
        }
        if (jFxn == -1) {
            return null;
        }
        bh(i);
        fxn(strKg);
        return null;
    }

    public static bh fxn(Context context) {
        if (gff == null) {
            synchronized (bh.class) {
                try {
                    if (gff == null) {
                        gff = new bh(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gff;
    }

    private void kg(@NonNull final jz jzVar, final AdSlot adSlot, final ci ciVar, final com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        final int iXs = jzVar.xs();
        fxn(jzVar, ciVar, new fxn() { // from class: com.bytedance.sdk.openadsdk.component.bh.10
            @Override // com.bytedance.sdk.openadsdk.component.bh.fxn
            public void fxn(com.bytedance.sdk.openadsdk.je.fxn.kg kgVar) throws JSONException {
                com.bytedance.sdk.openadsdk.component.rb.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.component.rb.fxn(iXs, jzVar, fxnVar);
                bh.this.fxn(fxnVar2);
                com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(fxnVar2.kg(), 1, ciVar);
                bh.this.kg(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.bh.fxn
            public void fxn() {
                bh.this.kg(adSlot);
            }
        });
    }

    public void kg(int i) {
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "image_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    private int gff(AdSlot adSlot) {
        StringBuilder sb = new StringBuilder("material_expiration_time");
        sb.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", sb.toString(), -1L) == -1 ? 0 : 1;
    }

    public String kg() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            return name + "/" + kg + "/";
        }
        return name + "/" + fxn + "/";
    }

    public static void fxn(jz jzVar, gff gffVar) {
        fxn(jzVar, gffVar, 0);
    }

    public static void fxn(jz jzVar, final gff gffVar, final int i) {
        String strHie = jzVar.zc().hie();
        if (TextUtils.isEmpty(strHie)) {
            return;
        }
        hie hieVarHm = com.bytedance.sdk.openadsdk.jq.hm.fxn(strHie).fxn(jzVar.zc().gff()).kg(jzVar.zc().kg()).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn()));
        if (i > 0 && Build.VERSION.SDK_INT >= 26) {
            hieVarHm.gff(2).fxn(new tw() { // from class: com.bytedance.sdk.openadsdk.component.bh.5
                @Override // com.bytedance.sdk.component.rb.tw
                public Bitmap fxn(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.hm.fxn.fxn(rmu.fxn(), bitmap, i);
                }
            });
        } else {
            hieVarHm.gff(1);
        }
        hieVarHm.fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, strHie, new xdg() { // from class: com.bytedance.sdk.openadsdk.component.bh.6
            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(int i2, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(dgx dgxVar) {
                gff gffVar2;
                if (dgxVar == null || dgxVar.kg() == null || dgxVar.gff() == null || (gffVar2 = gffVar) == null) {
                    return;
                }
                gffVar2.fxn(dgxVar.kg());
            }
        }));
    }

    public void fxn(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.f20075sg.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (atomicInteger.get() + gff(adSlot) > 0) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.f20075sg.put(adSlot.getCodeId(), atomicInteger);
        final ci ciVar = new ci();
        ciVar.fxn(swx.kg());
        mve mveVar = new mve();
        mveVar.dgx = ciVar;
        mveVar.hm = 2;
        mveVar.jq = 2;
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            this.rb.fxn(adSlot, mveVar, 3, (com.bytedance.sdk.openadsdk.core.dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.bh.7
                @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(int i, String str) {
                    bh.this.kg(adSlot);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                    bh.this.fxn(fxnVar, gffVar, adSlot, ciVar);
                }
            });
        } else {
            this.rb.fxn(adSlot, mveVar, 3, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.component.bh.8
                @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(int i, String str) {
                    bh.this.kg(adSlot);
                }

                @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                    bh.this.fxn(fxnVar, gffVar, adSlot, ciVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar, AdSlot adSlot, ci ciVar) throws JSONException {
        if (fxnVar != null && fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
            jz jzVar = fxnVar.hm().get(0);
            if (jzVar != null && jzVar.ke()) {
                com.bytedance.sdk.openadsdk.component.rb.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.component.rb.fxn(jzVar.xs(), jzVar, fxnVar);
                fxn(fxnVar2);
                com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(fxnVar2.kg(), 1, ciVar);
                kg(adSlot);
                return;
            }
            if (jz.rb(jzVar)) {
                fxn(jzVar, adSlot, ciVar, fxnVar);
                return;
            } else {
                kg(jzVar, adSlot, ciVar, fxnVar);
                return;
            }
        }
        gffVar.fxn(-3);
        gffVar.gff(2);
        com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
    }

    private void fxn(@NonNull final jz jzVar, final AdSlot adSlot, final ci ciVar, final com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        final int iXs = jzVar.xs();
        fxn(jzVar, adSlot, ciVar, new kg() { // from class: com.bytedance.sdk.openadsdk.component.bh.9
            @Override // com.bytedance.sdk.openadsdk.component.bh.kg
            public void fxn() throws JSONException {
                com.bytedance.sdk.openadsdk.component.rb.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.component.rb.fxn(iXs, jzVar, fxnVar);
                bh.this.fxn(fxnVar2);
                com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(fxnVar2.kg(), 1, ciVar);
                bh.this.kg(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.bh.kg
            public void fxn(int i, String str) {
                bh.this.kg(adSlot);
            }
        });
    }

    public void fxn(@NonNull final jz jzVar, AdSlot adSlot, final ci ciVar, final kg kgVar) {
        final swx swxVarKg = swx.kg();
        final int iXs = jzVar.xs();
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
        String strDgx = kgVarZc.dgx();
        String strZu = kgVarZc.zu();
        if (TextUtils.isEmpty(strZu)) {
            strZu = com.bytedance.sdk.component.utils.rb.fxn(strDgx);
        }
        final File fileFxn = com.bytedance.sdk.openadsdk.component.sg.fxn.fxn(strZu);
        if (fileFxn.exists()) {
            com.bytedance.sdk.openadsdk.component.sg.fxn.fxn(fileFxn);
            fxn(iXs);
            long jHm = swxVarKg.hm();
            if (ciVar != null) {
                ciVar.fxn(jHm);
                ciVar.fxn(1);
            }
            kgVar.fxn();
            fxn(jzVar, (gff) null);
            return;
        }
        if (rmu.hm().bx(String.valueOf(iXs)) && !je.hm(rmu.fxn())) {
            kgVar.fxn(100, "OnlyWifi");
            return;
        }
        com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(fileFxn.getParent(), jzVar);
        kgVarFxn.fxn("material_meta", jzVar);
        kgVarFxn.fxn("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, new fxn.InterfaceC0125fxn() { // from class: com.bytedance.sdk.openadsdk.component.bh.11
            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) throws JSONException {
                bh.this.fxn(iXs);
                long jHm2 = swxVarKg.hm();
                com.bytedance.sdk.openadsdk.component.hm.fxn.kg(jzVar, jHm2, true);
                ci ciVar2 = ciVar;
                if (ciVar2 != null) {
                    ciVar2.fxn(jHm2);
                    ciVar.fxn(2);
                }
                kgVar.fxn();
                bh.fxn(jzVar, (gff) null);
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) throws JSONException {
                long jHm2 = swxVarKg.hm();
                com.bytedance.sdk.openadsdk.component.hm.fxn.kg(jzVar, jHm2, false);
                ci ciVar2 = ciVar;
                if (ciVar2 != null) {
                    ciVar2.fxn(jHm2);
                }
                kgVar.fxn(i, str);
                try {
                    if (fileFxn.exists() && fileFxn.isFile()) {
                        com.bytedance.sdk.component.utils.sg.gff(fileFxn);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void fxn(final jz jzVar, final ci ciVar, final fxn fxnVar) {
        final swx swxVarKg = swx.kg();
        final int iXs = jzVar.xs();
        com.bytedance.sdk.openadsdk.core.model.je jeVar = jzVar.mq().get(0);
        String strSg = jeVar.sg();
        String strFxn = jeVar.fxn();
        int iKg = jeVar.kg();
        int iGff = jeVar.gff();
        String strFxn2 = TextUtils.isEmpty(strSg) ? com.bytedance.sdk.component.utils.rb.fxn(strFxn) : strSg;
        if (TextUtils.isEmpty(strFxn2)) {
            if (fxnVar != null) {
                fxnVar.fxn();
                return;
            }
            return;
        }
        File fileKg = com.bytedance.sdk.openadsdk.component.sg.fxn.kg(strFxn2);
        if (fxn(strFxn, strSg)) {
            kg(iXs);
            long jHm = swxVarKg.hm();
            if (ciVar != null) {
                ciVar.fxn(jHm);
                ciVar.fxn(1);
            }
            fxnVar.fxn(null);
            return;
        }
        com.bytedance.sdk.openadsdk.utils.rmu.fxn(new com.bytedance.sdk.openadsdk.je.fxn(strFxn, jeVar.sg()), iKg, iGff, new rmu.fxn() { // from class: com.bytedance.sdk.openadsdk.component.bh.12
            @Override // com.bytedance.sdk.openadsdk.utils.rmu.fxn
            @MainThread
            public void fxn(@NonNull com.bytedance.sdk.openadsdk.je.fxn.kg kgVar) throws JSONException {
                if (!kgVar.rb()) {
                    com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(jzVar, swxVarKg.hm(), false);
                    fxnVar.fxn();
                    return;
                }
                bh.this.kg(iXs);
                long jHm2 = swxVarKg.hm();
                com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(jzVar, jHm2, true);
                ci ciVar2 = ciVar;
                if (ciVar2 != null) {
                    ciVar2.fxn(jHm2);
                    ciVar.fxn(2);
                }
                fxnVar.fxn(kgVar);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.rmu.fxn
            @MainThread
            public void fxn() throws JSONException {
                com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(jzVar, swxVarKg.hm(), false);
                fxnVar.fxn();
            }
        }, fileKg.getParent());
    }

    public void fxn(int i) {
        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "video_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public void fxn(final com.bytedance.sdk.openadsdk.component.rb.fxn fxnVar) {
        zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.bh.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (fxnVar.kg() == null || jz.sg(fxnVar.kg()) || fxnVar.kg().xir()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad", "material_expiration_time" + fxnVar.fxn(), Long.valueOf(fxnVar.kg().cf()));
                    if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
                        com.bytedance.sdk.openadsdk.common.fxn.fxn("tt_openad_materialMeta_new").fxn(fxnVar.kg().rrd(), fxnVar.gff());
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad_materialMeta", "material" + fxnVar.fxn(), com.bytedance.sdk.component.utils.fxn.fxn(fxnVar.kg().jf()).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void fxn(final String str) {
        yws.fxn(new com.bytedance.sdk.component.tw.tw("opencache") { // from class: com.bytedance.sdk.openadsdk.component.bh.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.model.fxn fxnVarKg;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("cypher")) {
                        jSONObject = com.bytedance.sdk.openadsdk.core.rmu.gff().fxn(jSONObject);
                    }
                    if (jSONObject == null || !jSONObject.has("creatives") || (fxnVarKg = com.bytedance.sdk.openadsdk.core.model.fxn.kg(jSONObject)) == null || !fxnVarKg.rb()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(fxnVarKg.bh());
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Nullable
    public String fxn(jz jzVar) {
        if (jzVar != null && jzVar.zc() != null && !TextUtils.isEmpty(jzVar.zc().dgx())) {
            String strDgx = jzVar.zc().dgx();
            String strZu = jzVar.zc().zu();
            if (TextUtils.isEmpty(strZu)) {
                strZu = com.bytedance.sdk.component.utils.rb.fxn(strDgx);
            }
            File fileFxn = com.bytedance.sdk.openadsdk.component.sg.fxn.fxn(strZu);
            if (fileFxn.exists() && fileFxn.isFile()) {
                return fileFxn.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean fxn(String str, String str2) throws IOException {
        boolean z;
        File file;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.rb.fxn(str);
            }
            File fileKg = com.bytedance.sdk.openadsdk.component.sg.fxn.kg(str2);
            InputStream inputStreamFxn = com.bytedance.sdk.openadsdk.jq.hm.fxn(str, str2);
            if (inputStreamFxn != null) {
                try {
                    inputStreamFxn.close();
                } catch (IOException e) {
                    dx.gff("TTAppOpenAdCacheManager", e.getMessage());
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (com.bytedance.sdk.openadsdk.jq.hm.fxn(str, str2, fileKg.getParent())) {
                    return true;
                }
                if (com.bytedance.sdk.openadsdk.jq.hm.kg()) {
                    file = new File(fileKg.getPath());
                } else {
                    file = new File(fileKg.getPath() + ".0");
                }
                if (file.exists()) {
                    return true;
                }
            }
            return z;
        } catch (Exception e2) {
            dx.gff("TTAppOpenAdCacheManager", e2.getMessage());
            return false;
        }
    }

    public void fxn() {
        File[] fileArrListFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad_materialMeta_new");
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.bh.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.bh.4
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains(bh.kg) || name.contains("openad_video_cache");
                }
            })) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.sg.gff(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
