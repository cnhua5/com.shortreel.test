package com.bytedance.sdk.openadsdk.core.rb;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.rb;
import com.bytedance.sdk.component.utils.sg;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.ckl.fxn.hm;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.gff.gff;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.multipro.kg;
import com.thinkup.expressad.foundation.on.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    private final List<String> fxn = new CopyOnWriteArrayList();
    private final gff kg = new gff(5, 5, true);
    private final ConcurrentHashMap<String, Long> gff = new ConcurrentHashMap<>();

    /* renamed from: com.bytedance.sdk.openadsdk.core.rb.fxn$fxn, reason: collision with other inner class name */
    public static class C0200fxn {
        private static final fxn fxn = new fxn();
    }

    private boolean gff(String str) {
        return !this.fxn.contains(str);
    }

    public File kg(String str) {
        String str2;
        String strFxn = rb.fxn(str);
        if (strFxn == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (kg.gff()) {
            str2 = name + "/music/";
        } else {
            str2 = name + "//music/";
        }
        return sg.fxn(rmu.fxn(), kg.gff(), str2, strFxn);
    }

    public void gff() {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("music_preload_start", false, new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.core.rb.fxn.2
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                hm hmVarFxn = hm.kg().fxn("music_preload_start");
                hmVarFxn.fxn();
                return hmVarFxn;
            }
        });
    }

    public static fxn fxn() {
        return C0200fxn.fxn;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) throws JSONException {
        List<jz> listHm = fxnVar.hm();
        if (listHm == null || listHm.size() == 0) {
            return;
        }
        for (int i = 0; i < listHm.size(); i++) {
            jz jzVar = listHm.get(i);
            if (jzVar != null) {
                fxn(jzVar);
            }
        }
    }

    public InputStream fxn(String str) {
        File fileKg = kg(str);
        if (fileKg == null || !fxn(fileKg)) {
            return null;
        }
        try {
            return new FileInputStream(fileKg);
        } catch (Exception e) {
            dx.gff("MusicCacheManager", e.getMessage());
            return null;
        }
    }

    public void kg() {
        File fileFxn = fxn(rmu.fxn(), kg.gff());
        fileFxn.getAbsolutePath();
        try {
            this.kg.fxn(fileFxn);
        } catch (IOException e) {
            dx.fxn("MusicCacheManager", "trimFileCache fail", e);
        }
    }

    private void fxn(jz jzVar) throws JSONException {
        jz.fxn fxnVarHx;
        String strJq;
        if (jzVar == null || (fxnVarHx = jzVar.hx()) == null || (strJq = fxnVarHx.jq()) == null || !strJq.contains("music_url")) {
            return;
        }
        gff();
        String strKg = fxnVarHx.kg();
        if (TextUtils.isEmpty(strKg)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e) {
                dx.gff("MusicCacheManager", e.getMessage());
            }
            fxn(0, -1L, 10001, "music url string is null");
            return;
        }
        File fileKg = kg(strKg);
        if (fileKg == null) {
            return;
        }
        fileKg.getPath();
        if (fxn(fileKg)) {
            fxn(2, -1L, -1, null);
        } else {
            fxn(jzVar, strKg, fileKg);
        }
    }

    private boolean fxn(File file) {
        return file.exists() && file.length() != 0;
    }

    private void fxn(jz jzVar, String str, File file) {
        if (gff(str)) {
            this.gff.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.sg.kg.fxn fxnVarHm = com.bytedance.sdk.openadsdk.je.kg.kg().gff().hm();
            fxnVarHm.kg(str);
            fxnVarHm.fxn(file.getParent(), file.getName());
            fxnVarHm.gff(str);
            this.fxn.add(str);
            fxnVarHm.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.rb.fxn.1
                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                    kgVar.gff();
                    kgVar.fxn();
                    String strGff = gffVar.gff();
                    Long l = (Long) fxn.this.gff.get(strGff);
                    if (kgVar.bh() && kgVar.rb() != null && kgVar.rb().exists()) {
                        kgVar.rb();
                        if (l != null) {
                            fxn.this.gff.remove(strGff);
                            fxn.this.fxn(1, SystemClock.elapsedRealtime() - l.longValue(), -1, null);
                        }
                        try {
                            sg.kg(kgVar.rb());
                        } catch (IOException e) {
                            dx.gff("MusicCacheManager", e.getMessage());
                        }
                    }
                    if (kgVar.bh() || l == null) {
                        return;
                    }
                    fxn.this.fxn(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                    Long l = (Long) fxn.this.gff.get(gffVar.gff());
                    if (l != null) {
                        fxn.this.fxn(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private File fxn(Context context, boolean z) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (kg.gff()) {
            str = name + "/music";
        } else {
            str = name + "//music";
        }
        return sg.fxn(context, z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final int i, final long j, final int i2, final String str) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("music_preload_finish", false, new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.core.rb.fxn.3
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i);
                long j2 = j;
                if (j2 != -1) {
                    jSONObject.put(o.oo0m, j2);
                }
                hm hmVarKg = hm.kg().fxn("music_preload_finish").kg(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    hmVarKg.kg(i2);
                    hmVarKg.bh(str);
                }
                hmVarKg.fxn();
                return hmVarKg;
            }
        });
    }

    public void fxn(final boolean z) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("music_cache", false, new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.core.rb.fxn.4
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z);
                hm hmVarKg = hm.kg().fxn("music_cache").kg(jSONObject.toString());
                hmVarKg.fxn();
                return hmVarKg;
            }
        });
    }
}
