package com.bytedance.sdk.openadsdk.dx.fxn;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.ggo;
import com.bytedance.sdk.component.utils.xdg;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.jq;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.dx.kg.fxn;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.kuaishou.weapon.p0.bg;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.io.FileInputStream;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class gff {
    private static volatile gff fxn;
    private String gff;
    private String hm;
    private String kg;
    private final Set<String> rb = Collections.synchronizedSet(new HashSet());

    private String bh() {
        if (TextUtils.isEmpty(this.hm)) {
            String str = hm() + File.separator + "pregames";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.hm = str;
        }
        return this.hm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff() {
        yws.fxn(new tw("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.dx.fxn.gff.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.dx.kg.fxn fxnVarKg = com.bytedance.sdk.openadsdk.dx.kg.fxn.kg(com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("pag_plb_config", "model", ""));
                if (fxnVarKg != null) {
                    gff.this.fxn(fxnVarKg, null, 0);
                }
            }
        });
    }

    private String hm() {
        if (TextUtils.isEmpty(this.kg)) {
            try {
                File file = new File(rmu.fxn().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.kg = file.getAbsolutePath();
            } catch (Throwable th) {
                dx.gff("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.kg;
    }

    private String rb() {
        if (TextUtils.isEmpty(this.gff)) {
            String str = hm() + File.separator + "common";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.gff = str;
        }
        return this.gff;
    }

    public void kg() {
        if (jq.fxn() && com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_res_enable", 0) == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("pag_plb_config", "last_update_time", 0L);
            final String strFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_res", "");
            long jFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_res_fetch_interval", Constants.ONE_HOUR);
            if (jFxn <= 0 || jFxn > 259200000) {
                jFxn = 3600000;
            }
            if (jCurrentTimeMillis < jFxn || TextUtils.isEmpty(strFxn)) {
                return;
            }
            int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_res_delay_fetch_time", 0);
            if (iFxn <= 0) {
                kg(strFxn);
            } else {
                zu.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.gff.3
                    @Override // java.lang.Runnable
                    public void run() {
                        gff.this.kg(strFxn);
                    }
                }, iFxn);
            }
        }
    }

    private static String gff(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(mo.on0);
        if (iLastIndexOf == -1) {
            return "";
        }
        return mo.on0 + str.substring(iLastIndexOf + 1);
    }

    public static gff fxn() {
        if (fxn == null) {
            synchronized (gff.class) {
                try {
                    if (fxn == null) {
                        fxn = new gff();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(final String str) {
        yws.fxn(new tw("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.dx.fxn.gff.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
                try {
                    kgVarGff.kg(com.bytedance.sdk.openadsdk.tw.hm.fxn(kgVarGff, str));
                    com.bytedance.sdk.component.sg.kg kgVarFxn = kgVarGff.fxn();
                    if (kgVarFxn == null || !kgVarFxn.bh()) {
                        return;
                    }
                    String strHm = kgVarFxn.hm();
                    com.bytedance.sdk.openadsdk.dx.kg.fxn fxnVarKg = com.bytedance.sdk.openadsdk.dx.kg.fxn.kg(strHm);
                    com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                    if (fxnVarKg != null) {
                        com.bytedance.sdk.openadsdk.dx.kg.fxn fxnVarKg2 = com.bytedance.sdk.openadsdk.dx.kg.fxn.kg(com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("pag_plb_config", "model", ""));
                        if (fxnVarKg2 != null && fxnVarKg.fxn().equals(fxnVarKg2.fxn())) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("pag_plb_config", "model", strHm);
                        gff.this.fxn(fxnVarKg, fxnVarKg2, 1);
                    }
                } catch (Exception e) {
                    dx.gff("PlayableResManager", e.getMessage());
                }
            }
        });
    }

    public void fxn(Map<String, String> map) {
        File[] fileArrListFiles;
        if (jq.fxn() && com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_res_enable", 0) == 1) {
            String strBh = bh();
            if (!TextUtils.isEmpty(strBh)) {
                File file = new File(strBh);
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null) {
                            try {
                                File fileFxn = com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn(file2);
                                if (fileFxn != null && fileFxn.exists()) {
                                    map.put(file2.getName(), fileFxn.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_res_delay_fetch_time", 0);
            if (iFxn <= 0) {
                gff();
            } else {
                zu.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dx.fxn.gff.1
                    @Override // java.lang.Runnable
                    public void run() {
                        gff.this.gff();
                    }
                }, iFxn);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void fxn(com.bytedance.sdk.openadsdk.dx.kg.fxn fxnVar, @Nullable com.bytedance.sdk.openadsdk.dx.kg.fxn fxnVar2, int i) {
        List<fxn.C0211fxn> listGff = null;
        fxn(fxnVar.kg(), fxnVar2 == null ? null : fxnVar2.kg(), 1, i);
        List<fxn.C0211fxn> listGff2 = fxnVar.gff();
        if (fxnVar2 != null) {
            listGff = fxnVar2.gff();
        }
        fxn(listGff2, listGff, 2, i);
    }

    private void fxn(@Nullable List<fxn.C0211fxn> list, @Nullable List<fxn.C0211fxn> list2, int i, int i2) throws NoSuchAlgorithmException {
        if (list == null || list.isEmpty()) {
            return;
        }
        String strRb = i == 1 ? rb() : bh();
        for (fxn.C0211fxn c0211fxn : list) {
            String strFxn = c0211fxn.fxn();
            String strFxn2 = xdg.fxn(strFxn);
            if (!TextUtils.isEmpty(strFxn2)) {
                if (i == 1) {
                    strFxn2 = strFxn2 + gff(strFxn);
                }
                String str = strFxn2;
                File file = new File(strRb, str);
                boolean zExists = file.exists();
                if (i2 == 1) {
                    if (zExists && list2 != null && list2.contains(c0211fxn)) {
                        com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.gff(file);
                    } else {
                        int i3 = i;
                        fxn(strFxn, strRb, str, i3, file, zExists);
                        i = i3;
                    }
                } else if (!zExists) {
                    int i32 = i;
                    fxn(strFxn, strRb, str, i32, file, zExists);
                    i = i32;
                }
            }
        }
    }

    private void fxn(final String str, final String str2, final String str3, final int i, final File file, final boolean z) {
        String strConcat;
        if (this.rb.contains(str)) {
            return;
        }
        if (i == 2) {
            strConcat = str3 + ".zip";
        } else {
            strConcat = z ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.rb.add(str);
        com.bytedance.sdk.component.sg.kg.fxn fxnVarHm = com.bytedance.sdk.openadsdk.je.kg.kg().gff().hm();
        fxnVarHm.kg(str);
        fxnVarHm.fxn(str2, strConcat);
        final com.bytedance.sdk.component.sg.kg kgVarFxn = fxnVarHm.fxn();
        this.rb.remove(str);
        if (kgVarFxn != null && kgVarFxn.bh() && kgVarFxn.rb() != null && kgVarFxn.rb().exists()) {
            if (i == 2) {
                yws.kg(new tw("downloadZip") { // from class: com.bytedance.sdk.openadsdk.dx.fxn.gff.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (z) {
                                file.delete();
                            }
                            String str4 = str2 + File.separator + str3;
                            ggo.fxn(kgVarFxn.rb().getAbsolutePath(), str4);
                            File file2 = new File(str4);
                            File fileFxn = com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn(file2);
                            if (fileFxn != null && fileFxn.exists()) {
                                com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().gff().put(file2.getName(), fileFxn.getAbsolutePath());
                            }
                            com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.kg(file2);
                        } catch (Throwable th) {
                            dx.gff("PlayableResManager", "unzip error: ", th, "tp=", Integer.valueOf(i), ", url=", str);
                        }
                        try {
                            kgVarFxn.rb().delete();
                        } catch (Throwable unused) {
                        }
                    }
                });
                return;
            } else {
                if (z) {
                    file.delete();
                    kgVarFxn.rb().renameTo(file);
                    return;
                }
                return;
            }
        }
        File file2 = new File(str2 + File.separator + str3 + bg.k);
        if (file2.exists()) {
            try {
                file2.delete();
            } catch (Throwable unused) {
            }
        }
    }

    public WebResourceResponse fxn(String str) throws NoSuchAlgorithmException {
        if (jq.fxn() && com.bytedance.sdk.openadsdk.ums.fxn.fxn("plb_res_enable", 0) == 1) {
            String strFxn = xdg.fxn(str);
            if (TextUtils.isEmpty(strFxn)) {
                return null;
            }
            File file = new File(rb(), strFxn + gff(str));
            if (file.exists()) {
                try {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
                    if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                        return null;
                    }
                    return new WebResourceResponse(mimeTypeFromExtension, "UTF-8", new FileInputStream(file));
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
