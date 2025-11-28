package com.bytedance.sdk.openadsdk.hm.rb.fxn;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.rb.kg.bh;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import com.bytedance.sdk.openadsdk.hm.rb.kg.hie;
import com.bytedance.sdk.openadsdk.hm.rb.kg.hm;
import com.bytedance.sdk.openadsdk.hm.rb.kg.jq;
import com.bytedance.sdk.openadsdk.hm.rb.kg.kg;
import com.bytedance.sdk.openadsdk.hm.rb.kg.rb;
import com.bytedance.sdk.openadsdk.hm.rb.kg.rlu;
import com.bytedance.sdk.openadsdk.hm.rb.kg.tw;
import com.bytedance.sdk.openadsdk.hm.rb.kg.zu;
import com.bytedance.sdk.openadsdk.hm.sg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    private static final Map<com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn, ckl> fxn = Collections.synchronizedMap(new WeakHashMap());

    public static void gff(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2) throws JSONException {
        ckl cklVar;
        if (fxnVar == null || fxnVar2 == null || (cklVar = fxn.get(fxnVar)) == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        long jKg = fxnVar2.kg();
        long jHm = fxnVar2.hm();
        zu zuVar = new zu(fxnVar2.rlu());
        zuVar.fxn(fxnVar2.gff());
        zuVar.kg(jHm);
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        int i = gffVarHm.rb;
        if (i > 0) {
            try {
                jSONObjectFxn.put("play_time", i);
            } catch (JSONException e) {
                dx.fxn("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, zuVar);
        fxnVar3.fxn(fxnVar2.dgx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jKg);
            jSONObject.put("percent", fxnVar2.sg());
            fxn(fxnVar3, "play_error", jSONObject);
        } catch (JSONException e2) {
            dx.fxn("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void hm(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2) throws JSONException {
        ckl cklVar;
        if (fxnVar == null || fxnVar2 == null || (cklVar = fxn.get(fxnVar)) == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        long jKg = fxnVar2.kg();
        long jHm = fxnVar2.hm();
        kg kgVar = new kg();
        kgVar.fxn(fxnVar2.gff());
        kgVar.kg(jHm);
        kgVar.fxn(fxnVar2.rb());
        kgVar.kg(fxnVar2.bh());
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm), kgVar);
        fxnVar3.fxn(fxnVar2.dgx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jKg);
            jSONObject.put("percent", fxnVar2.sg());
            fxn(fxnVar3, "endcard_skip", jSONObject);
        } catch (JSONException e) {
            dx.fxn("TTAD.VideoEventManager", "", e);
        }
        fxn.remove(fxnVar);
    }

    public static void rb(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2) throws JSONException {
        ckl cklVar;
        if (fxnVar == null || fxnVar2 == null || fxnVar2.hie() <= 0 || (cklVar = fxn.get(fxnVar)) == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        long jHm = fxnVar2.hm();
        rlu rluVar = new rlu();
        rluVar.fxn(fxnVar2.gff());
        rluVar.kg(jHm);
        rluVar.fxn(fxnVar2.hie());
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        int i = gffVarHm.rb;
        if (i > 0) {
            try {
                jSONObjectFxn.put("play_time", i);
            } catch (JSONException e) {
                dx.fxn("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, rluVar);
        fxnVar3.fxn(fxnVar2.dgx());
        fxn(fxnVar3, "play_buffer");
    }

    public static JSONObject fxn(jz jzVar, String str, int i, gff gffVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (jzVar != null) {
                com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
                if (kgVarZc != null) {
                    jSONObject.put("video_resolution", kgVarZc.jq());
                    jSONObject.put("video_size", Long.valueOf(kgVarZc.rb()));
                    jSONObject.put("video_url", kgVarZc.dgx());
                    jSONObject.put("player_type", gffVar.je());
                    jSONObject.put("video_encode_type", gffVar.zu() ? 1 : 0);
                }
                if (gffVar.fxn()) {
                    jSONObject.put("pag_json_data", new JSONObject(gffVar.gff().toString()).toString());
                }
                jSONObject.put("dp_creative_type", jzVar.bc());
            }
            return jSONObject;
        } catch (JSONException e) {
            dx.fxn("TTAD.VideoEventManager", "", e);
            return jSONObject;
        }
    }

    public static void kg(com.bytedance.sdk.openadsdk.hm.rb.kg.fxn<jq> fxnVar) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("load_video_cancel", fxnVar);
    }

    public static void kg(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2) throws JSONException {
        ckl cklVar;
        if (fxnVar == null || fxnVar2 == null || (cklVar = fxn.get(fxnVar)) == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        long jKg = fxnVar2.kg();
        long jHm = fxnVar2.hm();
        if (jHm <= 0 || jKg <= 0) {
            return;
        }
        rb rbVar = new rb();
        rbVar.fxn(fxnVar2.gff());
        rbVar.kg(jHm);
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        int i = gffVarHm.rb;
        if (i > 0) {
            try {
                jSONObjectFxn.put("play_time", i);
            } catch (JSONException e) {
                dx.fxn("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, rbVar);
        fxnVar3.fxn(fxnVar2.dgx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jKg);
            jSONObject.put("percent", fxnVar2.sg());
            fxn(fxnVar3, "feed_continue", jSONObject);
        } catch (JSONException e2) {
            dx.fxn("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void fxn(com.bytedance.sdk.openadsdk.hm.rb.kg.fxn<hie> fxnVar) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("load_video_error", fxnVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:6|(1:8)(2:10|(10:12|14|29|15|(1:17)|20|23|(1:26)|27|28)(1:13))|9|14|29|15|(0)|20|23|(0)|27|28) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        com.bytedance.sdk.component.utils.dx.fxn("TTAD.VideoEventManager", "", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[Catch: JSONException -> 0x004a, TryCatch #0 {JSONException -> 0x004a, blocks: (B:15:0x0040, B:17:0x0044, B:20:0x004d), top: B:29:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz r8, com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn r9, com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff r10) throws org.json.JSONException {
        /*
            if (r8 == 0) goto L75
            if (r9 == 0) goto L75
            if (r10 != 0) goto L8
            goto L75
        L8:
            java.lang.String r3 = com.bytedance.sdk.openadsdk.utils.uhw.fxn()
            boolean r0 = r10.uhw()
            r7 = 1
            if (r0 == 0) goto L16
            r0 = 3
        L14:
            r4 = r0
            goto L28
        L16:
            int r0 = r8.yhx()
            com.bykv.vk.openvk.fxn.fxn.fxn.fxn.kg r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            boolean r0 = r0.fxn(r10)
            if (r0 == 0) goto L26
            r4 = r7
            goto L28
        L26:
            r0 = 2
            goto L14
        L28:
            com.bytedance.sdk.openadsdk.hm.rb.kg.ckl r0 = new com.bytedance.sdk.openadsdk.hm.rb.kg.ckl
            long r1 = android.os.SystemClock.elapsedRealtime()
            r6 = r8
            r5 = r10
            r0.<init>(r1, r3, r4, r5, r6)
            java.util.Map<com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn, com.bytedance.sdk.openadsdk.hm.rb.kg.ckl> r8 = com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn
            r8.put(r9, r0)
            org.json.JSONObject r8 = fxn(r6, r3, r4, r5)
            java.lang.String r9 = com.bytedance.sdk.openadsdk.utils.qhf.fxn(r6)
            int r10 = r5.rb     // Catch: org.json.JSONException -> L4a
            if (r10 <= 0) goto L4d
            java.lang.String r0 = "play_time"
            r8.put(r0, r10)     // Catch: org.json.JSONException -> L4a
            goto L4d
        L4a:
            r0 = move-exception
            r10 = r0
            goto L57
        L4d:
            java.lang.String r10 = "is_mute"
            boolean r0 = r5.dgx()     // Catch: org.json.JSONException -> L4a
            r8.put(r10, r0)     // Catch: org.json.JSONException -> L4a
            goto L5e
        L57:
            java.lang.String r0 = "TTAD.VideoEventManager"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.dx.fxn(r0, r1, r10)
        L5e:
            com.bytedance.sdk.openadsdk.hm.rb.kg.fxn r10 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn
            r0 = 0
            r10.<init>(r6, r9, r8, r0)
            int r8 = r5.je()
            r9 = -1
            if (r8 != r9) goto L6c
            goto L6d
        L6c:
            r7 = 0
        L6d:
            r10.fxn(r7)
            java.lang.String r8 = "play_start"
            fxn(r10, r8)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.model.jz, com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn, com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long gff(gff gffVar) {
        if (gffVar == null) {
            return 0L;
        }
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarBx = gffVar.zu() ? gffVar.bx() : gffVar.jz();
        if (kgVarBx != null) {
            return Double.valueOf(kgVarBx.bh() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String hm(gff gffVar) {
        return new File(gffVar.rb(), gffVar.rmu()).getAbsolutePath();
    }

    public static void kg(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2, sg sgVar) throws JSONException {
        if (fxnVar == null || fxnVar2 == null) {
            return;
        }
        rb(fxnVar, fxnVar2);
        ckl cklVar = fxn.get(fxnVar);
        if (cklVar == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        long jKg = fxnVar2.kg();
        long jHm = fxnVar2.hm();
        bh bhVar = new bh();
        bhVar.kg(fxnVar2.gff());
        bhVar.fxn(jHm);
        bhVar.fxn(fxnVar2.jq());
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        int i = gffVarHm.rb;
        if (i > 0) {
            try {
                jSONObjectFxn.put("play_time", i);
            } catch (JSONException e) {
                dx.fxn("TTAD.VideoEventManager", "", e);
            }
        }
        fxn(fxnVar2, jzVarRb, jSONObjectFxn);
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, bhVar);
        fxnVar3.fxn(fxnVar2.dgx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jKg);
            jSONObject.put("percent", fxnVar2.sg());
            fxn(fxnVar3, "feed_over", jSONObject, sgVar);
        } catch (JSONException e2) {
            dx.fxn("TTAD.VideoEventManager", "", e2);
        }
        fxn.remove(fxnVar);
    }

    public static void fxn(Context context, com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2, sg sgVar) throws JSONException {
        ckl cklVar;
        if (context == null || fxnVar == null || fxnVar2 == null || (cklVar = fxn.get(fxnVar)) == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        if (!fxnVar2.dgx()) {
            fxn(jzVarRb, gffVarHm, fxnVar2);
        }
        tw twVar = new tw();
        twVar.fxn(fxnVar2.mvp() ? 1 : 0);
        twVar.kg(CacheDirFactory.getICacheDir(jzVarRb.yhx()).kg(gffVarHm));
        twVar.fxn(SystemClock.elapsedRealtime() - cklVar.fxn());
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        int i = gffVarHm.rb;
        if (i > 0) {
            try {
                jSONObjectFxn.put("play_time", i);
            } catch (JSONException e) {
                dx.fxn("TTAD.VideoEventManager", "", e);
            }
        }
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, twVar);
        fxnVar3.fxn(fxnVar2.dgx());
        fxn(fxnVar3, "feed_play", sgVar);
    }

    public static void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2) throws JSONException {
        ckl cklVar;
        if (fxnVar == null || fxnVar2 == null || (cklVar = fxn.get(fxnVar)) == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        long jKg = fxnVar2.kg();
        long jHm = fxnVar2.hm();
        if (jHm <= 0 || jKg <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.rb.kg.sg sgVar = new com.bytedance.sdk.openadsdk.hm.rb.kg.sg();
        sgVar.fxn(fxnVar2.gff());
        sgVar.kg(jHm);
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        int i = gffVarHm.rb;
        if (i > 0) {
            try {
                jSONObjectFxn.put("play_time", i);
            } catch (Throwable th) {
                dx.fxn("TTAD.VideoEventManager", "", th);
            }
        }
        fxn(fxnVar2, jzVarRb, jSONObjectFxn);
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, sgVar);
        fxnVar3.fxn(fxnVar2.dgx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jKg);
            jSONObject.put("percent", fxnVar2.sg());
            fxn(fxnVar3, "feed_pause", jSONObject);
        } catch (JSONException e) {
            dx.fxn("TTAD.VideoEventManager", "", e);
        }
    }

    private static void fxn(ckl.fxn fxnVar, jz jzVar, JSONObject jSONObject) {
        if (jzVar != null) {
            try {
                if (jzVar.msi() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("speed_type", jzVar.msi().kg());
                    jSONObject2.put("speed", jzVar.msi().fxn());
                    jSONObject2.put("speed_duration", fxnVar.fxn());
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                }
            } catch (Throwable th) {
                dx.fxn("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, ckl.fxn fxnVar2, sg sgVar) {
        if (fxnVar == null || fxnVar2 == null) {
            return;
        }
        rb(fxnVar, fxnVar2);
        ckl cklVar = fxn.get(fxnVar);
        if (cklVar == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        long jKg = fxnVar2.kg();
        long jHm = fxnVar2.hm();
        hm hmVar = new hm();
        hmVar.kg(fxnVar2.gff());
        hmVar.fxn(jHm);
        hmVar.fxn(fxnVar2.tw());
        hmVar.kg(fxnVar2.jq());
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        int i = gffVarHm.rb;
        if (i > 0) {
            try {
                jSONObjectFxn.put("play_time", i);
            } catch (JSONException e) {
                dx.fxn("TTAD.VideoEventManager", "", e);
            }
        }
        fxn(fxnVar2, jzVarRb, jSONObjectFxn);
        com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, hmVar);
        fxnVar3.fxn(fxnVar2.dgx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jKg);
            jSONObject.put("percent", fxnVar2.sg());
            fxn(fxnVar3, "feed_break", jSONObject, sgVar);
        } catch (JSONException e2) {
            dx.fxn("TTAD.VideoEventManager", "", e2);
        }
    }

    public static void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn fxnVar, boolean z, String str) throws JSONException {
        ckl cklVar;
        if (fxnVar == null || (cklVar = fxn.get(fxnVar)) == null) {
            return;
        }
        gff gffVarHm = cklVar.hm();
        jz jzVarRb = cklVar.rb();
        if (gffVarHm == null || jzVarRb == null) {
            return;
        }
        JSONObject jSONObjectFxn = fxn(jzVarRb, cklVar.kg(), cklVar.gff(), gffVarHm);
        try {
            int i = gffVarHm.rb;
            if (i > 0) {
                jSONObjectFxn.put("play_time", i);
            }
            jSONObjectFxn.put("is_mute", z ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", str);
            jSONObjectFxn.put("pag_json_data", jSONObject);
        } catch (JSONException e) {
            dx.fxn("TTAD.VideoEventManager", "", e);
        }
        fxn(new com.bytedance.sdk.openadsdk.hm.rb.kg.fxn(jzVarRb, qhf.fxn(jzVarRb), jSONObjectFxn, null), "mute_state_change");
    }

    private static void fxn(com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar, String str) {
        fxn(fxnVar, str, (JSONObject) null, (sg) null);
    }

    private static void fxn(com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar, String str, JSONObject jSONObject) {
        fxn(fxnVar, str, jSONObject, (sg) null);
    }

    private static void fxn(com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar, String str, sg sgVar) {
        fxn(fxnVar, str, (JSONObject) null, sgVar);
    }

    private static void fxn(final com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar, String str, final JSONObject jSONObject, final sg sgVar) {
        if (fxnVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (fxnVar.rb() && !TextUtils.isEmpty(fxnVar.kg())) {
            String strKg = fxnVar.kg();
            strKg.getClass();
            if (strKg.equals("stream") || strKg.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), fxnVar.fxn(), fxnVar.kg(), str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.1
            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                sg sgVar2;
                try {
                    JSONObject jSONObjectGff = fxnVar.gff();
                    if (fxnVar.hm() != null) {
                        fxnVar.hm().fxn(jSONObjectGff);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (sgVar2 = sgVar) != null) {
                        sgVar2.fxn(jSONObjectGff);
                    }
                    return jSONObjectGff;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                return jSONObject;
            }
        });
    }

    private static void fxn(final jz jzVar, final gff gffVar, final ckl.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn();
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.2
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", fxn.gff(gffVar));
                jSONObject.put("player_duration", fxnVar.hm());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", gffVar.xdg());
                jSONObject.put("path", fxn.hm(gffVar));
                jSONObject.put("player_type", gffVar.je());
                com.bytedance.sdk.openadsdk.ckl.fxn.hm hmVarFxn = com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("pangle_video_play_state");
                jz jzVar2 = jzVar;
                return hmVarFxn.fxn(jzVar2 != null ? jzVar2.md() : 0).kg(jSONObject.toString());
            }
        });
    }
}
