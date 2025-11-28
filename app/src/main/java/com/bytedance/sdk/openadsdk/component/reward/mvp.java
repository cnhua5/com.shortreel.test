package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.common.fxn;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import java.io.File;
import java.io.FileFilter;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class mvp {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile mvp fxn;
    private final fxn.C0175fxn gff;
    private final Context kg;

    private mvp(Context context) {
        this.kg = context == null ? rmu.fxn() : context.getApplicationContext();
        this.gff = new fxn.C0175fxn("sp_reward_video");
    }

    public void fxn(String str, jz jzVar) {
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            com.bytedance.sdk.openadsdk.common.fxn.fxn("sp_reward_video_new").fxn(str, jzVar);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strGff = this.gff.gff(str);
        String strEtc = jzVar != null ? jzVar.etc() : "";
        if (TextUtils.isEmpty(strGff) || TextUtils.isEmpty(strEtc) || strGff.equals(strEtc)) {
            this.gff.tw(str);
        }
    }

    public com.bytedance.sdk.openadsdk.core.model.fxn kg(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarKg;
        long jHm = this.gff.hm(str);
        boolean zRb = this.gff.rb(str);
        boolean zSg = this.gff.sg(str);
        int iKg = rb.kg();
        if (System.currentTimeMillis() - jHm < 10500000 && !zRb && (!z || iKg != 2 || !zSg)) {
            try {
                String strKg = this.gff.kg(str);
                if (!TextUtils.isEmpty(strKg)) {
                    JSONObject jSONObject = new JSONObject(strKg);
                    if (jSONObject.has("cypher")) {
                        jSONObject = rmu.gff().fxn(jSONObject);
                    }
                    if (jSONObject.has("creatives")) {
                        fxnVarKg = com.bytedance.sdk.openadsdk.core.model.fxn.kg(jSONObject);
                    } else {
                        jz jzVarFxn = com.bytedance.sdk.openadsdk.core.kg.fxn(jSONObject);
                        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.model.fxn();
                        fxnVar.fxn(jzVarFxn);
                        fxnVarKg = fxnVar;
                    }
                    if (fxnVarKg != null && fxnVarKg.rb()) {
                        Iterator<jz> it = fxnVarKg.hm().iterator();
                        while (it.hasNext()) {
                            if (!fxn(it.next())) {
                                it.remove();
                            }
                        }
                        if (fxnVarKg.rb() && fxnVarKg.bh() != null) {
                            if (fxnVarKg.bh().rrd() != null) {
                                return fxnVarKg;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void fxn() {
        File[] fileArrListFiles;
        String str;
        File[] fileArrListFiles2;
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            com.bytedance.sdk.openadsdk.common.fxn.fxn("sp_reward_video_new").fxn();
            return;
        }
        try {
            boolean zSg = com.bytedance.sdk.openadsdk.core.jq.sg("sp_reward_video");
            if (zSg) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            File file = new File(this.kg.getDataDir(), str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.mvp.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_reward_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles2) {
                    if (zSg) {
                        try {
                            com.bytedance.sdk.component.utils.sg.gff(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        this.kg.deleteSharedPreferences(file2.getName().replace(".xml", ""));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.kg.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.mvp.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("reward_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.sg.gff(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        jz jzVarBh;
        if (fxnVar == null || fxnVar.bh() == null || !fxnVar.bh().xir()) {
            if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
                com.bytedance.sdk.openadsdk.common.fxn.fxn("sp_reward_video_new").fxn(adSlot, fxnVar);
                return;
            }
            if (fxnVar == null || fxnVar.tw() || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (jzVarBh = fxnVar.bh()) == null || jzVarBh.rnc() == 2) {
                return;
            }
            String strKg = fxnVar.kg();
            synchronized (fxnVar) {
                try {
                    if (!fxnVar.tw()) {
                        try {
                            this.gff.fxn(adSlot, fxnVar.rlu().toString(), strKg);
                        } catch (Throwable unused) {
                            fxnVar.jq();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static mvp fxn(Context context) {
        if (fxn == null) {
            synchronized (mvp.class) {
                try {
                    if (fxn == null) {
                        fxn = new mvp(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public String fxn(String str, boolean z) {
        com.bytedance.sdk.openadsdk.common.fxn fxnVarFxn = com.bytedance.sdk.openadsdk.common.fxn.fxn("sp_reward_video_new");
        String strFxn = fxnVarFxn.fxn(str, 10500000L);
        if (z && !TextUtils.isEmpty(strFxn) && rb.kg() == 2 && fxnVarFxn.hm(str)) {
            return null;
        }
        return strFxn;
    }

    public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        return com.bytedance.sdk.openadsdk.common.fxn.fxn("sp_reward_video_new").fxn(fxnVar, true);
    }

    private boolean fxn(jz jzVar) {
        if (jzVar != null) {
            return ggo.gff(jzVar) || jzVar.zc() != null;
        }
        return false;
    }

    public void fxn(String str) {
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            com.bytedance.sdk.openadsdk.common.fxn.fxn("sp_reward_video_new").gff(str);
        } else {
            this.gff.bh(str);
        }
    }
}
