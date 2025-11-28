package com.bytedance.sdk.openadsdk.core.mvp.gff;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.sg;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rb;
import com.bytedance.sdk.openadsdk.core.mvp.fxn.kg;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm {
    public static final List<String> fxn = Arrays.asList("video/mp4", "video/3gpp");
    private static final ConcurrentHashMap<String, Boolean> kg = new ConcurrentHashMap<>();

    private static double kg(String str) {
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1664118616) {
            return (iHashCode == 1331848029 && str.equals("video/mp4")) ? 1.5d : 1.0d;
        }
        str.equals("video/3gpp");
        return 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void kg(jz jzVar, File file, rb.fxn fxnVar, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb rbVar = new com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb(rmu.fxn(), 0, 0);
        com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVarFxn = rbVar.fxn((String) null, file, new ArrayList());
        if (fxnVarFxn != null) {
            fxnVar.fxn(fxnVarFxn.fxn());
            fxnVar.fxn(fxnVarFxn.rlu());
        }
        kg(jzVar, fxnVar.gff(), true, j);
        fxn(jzVar, "vast_url", fxnVarFxn, jElapsedRealtime, rbVar.bh);
        kg();
    }

    public static double fxn(int i, double d, int i2, int i3, int i4, @Nullable String str) {
        double dFxn = fxn(i, d, i2, i3);
        return kg(str) * (1.0d / ((dFxn + 1.0d) + fxn(i4)));
    }

    private static double fxn(int i, double d, int i2, int i3) {
        double dAbs = AudioStats.AUDIO_AMPLITUDE_NONE;
        double dAbs2 = d > AudioStats.AUDIO_AMPLITUDE_NONE ? Math.abs(d - (i3 > 0 ? i2 / i3 : 0.0d)) : 0.0d;
        if (i > 0) {
            dAbs = Math.abs((i - i2) / i);
        }
        return dAbs2 + dAbs;
    }

    private static double fxn(int i) {
        int iMax = Math.max(i, 0);
        return (700 > iMax || iMax > 1500) ? Math.min(Math.abs(700 - iMax) / 700.0f, Math.abs(1500 - iMax) / 1500.0f) : AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    private static void kg() {
        File[] fileArrListFiles;
        File fileFxn = fxn(rmu.fxn(), com.bytedance.sdk.openadsdk.multipro.kg.gff());
        if (fileFxn == null || (fileArrListFiles = fileFxn.listFiles()) == null || fileArrListFiles.length <= 5) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.core.mvp.gff.hm.2
            @Override // java.util.Comparator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public int compare(File file, File file2) {
                if (file.lastModified() < file2.lastModified()) {
                    return -1;
                }
                return file.lastModified() > file2.lastModified() ? 1 : 0;
            }
        });
        int length = fileArrListFiles.length - 5;
        for (int i = 0; i < fileArrListFiles.length && i < length; i++) {
            File file = fileArrListFiles[i];
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void fxn(jz jzVar) {
        rb rbVarMkj;
        ArrayList<rb.fxn> arrayListFxn;
        jz jzVar2;
        if (jzVar == null || !rb.fxn(jzVar) || (rbVarMkj = jzVar.mkj()) == null || (arrayListFxn = rbVarMkj.fxn()) == null || arrayListFxn.isEmpty()) {
            return;
        }
        Iterator<rb.fxn> it = arrayListFxn.iterator();
        while (it.hasNext()) {
            rb.fxn next = it.next();
            String strHm = next.hm();
            if (TextUtils.isEmpty(strHm)) {
                jzVar2 = jzVar;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb rbVar = new com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb(rmu.fxn(), 0, 0);
                com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVarFxn = rbVar.fxn(strHm, (File) null, new ArrayList());
                if (fxnVarFxn != null) {
                    next.fxn(fxnVarFxn.fxn());
                    next.fxn(fxnVarFxn.rlu());
                }
                jzVar2 = jzVar;
                fxn(jzVar2, "vast_content", fxnVarFxn, jElapsedRealtime, rbVar.bh);
            }
            fxn(jzVar2, next);
            jzVar = jzVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void kg(jz jzVar, final String str, final boolean z, final long j) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, jzVar.rb(), "track_url_request_result", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.mvp.gff.hm.3
            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", str);
                    jSONObject.put("duration", j);
                    jSONObject.put("success", z);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kg(final jz jzVar, final String str, final com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, final long j, final kg.fxn fxnVar2) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(new tw("vast_parser2") { // from class: com.bytedance.sdk.openadsdk.core.mvp.gff.hm.5
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar3 = fxnVar;
                    String str2 = "load_vast_fail";
                    if (fxnVar3 == null) {
                        kg.fxn fxnVar4 = fxnVar2;
                        if (fxnVar4 != null) {
                            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, fxnVar4.fxn);
                        }
                    } else if (TextUtils.isEmpty(fxnVar3.jq()) || TextUtils.isEmpty(fxnVar.bh()) || fxnVar.tw() <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, -3);
                    } else {
                        str2 = "load_vast_success";
                    }
                    com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar5 = fxnVar;
                    if (fxnVar5 == null || fxnVar5.kg() == null || !TextUtils.isEmpty(fxnVar.kg().bh())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, 1000);
                        jSONObject2.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "1000:Image url is null");
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str, "load_vast_icon_fail", jSONObject2);
                    fxnVar.fxn((com.bytedance.sdk.openadsdk.core.mvp.kg) null);
                } catch (Exception unused2) {
                }
            }
        });
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        List<jz> listHm = fxnVar.hm();
        if (listHm != null) {
            Iterator<jz> it = listHm.iterator();
            while (it.hasNext()) {
                fxn(it.next());
            }
        }
    }

    private static void fxn(final jz jzVar, final rb.fxn fxnVar) {
        File fileFxn;
        String strGff = fxnVar.gff();
        if (TextUtils.isEmpty(strGff)) {
            return;
        }
        final String str = strGff + jzVar.etc();
        ConcurrentHashMap<String, Boolean> concurrentHashMap = kg;
        if (concurrentHashMap.containsKey(str) || (fileFxn = fxn(str)) == null) {
            return;
        }
        if (fileFxn.exists() && fileFxn.length() > 0) {
            kg(jzVar, fileFxn, fxnVar, 0L);
            return;
        }
        concurrentHashMap.put(str, Boolean.TRUE);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.sg.kg.fxn fxnVarHm = com.bytedance.sdk.openadsdk.je.kg.kg().gff().hm();
        fxnVarHm.kg(strGff);
        fxnVarHm.fxn(fileFxn.getParent(), fileFxn.getName());
        fxnVarHm.gff(strGff);
        fxnVarHm.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.mvp.gff.hm.1
            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                if (kgVar.bh() && kgVar.rb() != null && kgVar.rb().exists()) {
                    hm.kg(jzVar, kgVar.rb(), fxnVar, SystemClock.elapsedRealtime() - jElapsedRealtime);
                } else {
                    hm.kg(jzVar, fxnVar.gff(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                hm.kg.remove(str);
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                hm.kg(jzVar, fxnVar.gff(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                hm.kg.remove(str);
            }
        });
    }

    public static File fxn(String str) {
        String strFxn = com.bytedance.sdk.component.utils.rb.fxn(str);
        if (strFxn == null) {
            return null;
        }
        return sg.fxn(rmu.fxn(), com.bytedance.sdk.openadsdk.multipro.kg.gff(), new File(CacheDirFactory.getRootDir()).getName() + "/vast/", strFxn);
    }

    private static File fxn(Context context, boolean z) {
        return sg.fxn(context, z, new File(CacheDirFactory.getRootDir()).getName() + "/vast/");
    }

    public static void fxn(final jz jzVar, final String str, final com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, final long j, final kg.fxn fxnVar2) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(new tw("vast_parser1") { // from class: com.bytedance.sdk.openadsdk.core.mvp.gff.hm.4
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    jSONObject.put("from", str);
                    if (fxnVar != null) {
                        jz jzVar2 = jzVar;
                        com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar2, jzVar2.rb(), "track_load_vast_success", jSONObject);
                        return;
                    }
                    kg.fxn fxnVar3 = fxnVar2;
                    if (fxnVar3 != null) {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, fxnVar3.fxn);
                    }
                    jz jzVar3 = jzVar;
                    com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar3, jzVar3.rb(), "track_load_vast_fail", jSONObject);
                } catch (Exception unused) {
                }
            }
        });
    }
}
