package com.bytedance.sdk.openadsdk.sg;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.ckl.gff;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.hm.gff;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    private static final String[] fxn = {"gecko16-normal-useast5.tiktokv.us"};

    public interface fxn {
        void fxn();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.sg.kg$kg, reason: collision with other inner class name */
    public static class C0228kg {
        private static final kg fxn = new kg();
    }

    public static void gff() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.sg.kg.2
                @Override // com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return yws.rb();
                }
            });
        } catch (Throwable th) {
            dx.fxn("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    private static String hm() {
        String[] strArrFsb = rmu.hm().fsb();
        if (strArrFsb == null) {
            strArrFsb = fxn;
        }
        String str = strArrFsb[new SecureRandom().nextInt(strArrFsb.length)];
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        SecureRandom secureRandom = new SecureRandom();
        String[] strArr = fxn;
        return strArr[secureRandom.nextInt(strArr.length)];
    }

    public ILoader kg() {
        try {
            return GeckoHubImp.inst(rmu.fxn()).getGeckoResLoader();
        } catch (Throwable th) {
            dx.fxn("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    private kg() {
        try {
            GeckoHubImp.inst(rmu.fxn());
        } catch (Throwable th) {
            dx.fxn("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    public static kg fxn() {
        return C0228kg.fxn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void kg(Map<String, jz> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put("msg", str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            Iterator<jz> it = map.values().iterator();
            while (it.hasNext()) {
                gff.fxn(it.next(), jSONObject);
            }
        } catch (Throwable th) {
            dx.fxn("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public void fxn(Map<String, jz> map) {
        fxn(map, (fxn) null, false);
    }

    public void fxn(final Map<String, jz> map, final fxn fxnVar, boolean z) {
        try {
            String strFxn = mvp.fxn(rmu.fxn());
            if (TextUtils.isEmpty(strFxn)) {
                return;
            }
            for (jz jzVar : map.values()) {
                if (jzVar != null) {
                    if (!z && jzVar.lte()) {
                        map.remove(jzVar.wh());
                    } else {
                        gff.kg(jzVar);
                    }
                }
            }
            if (map.isEmpty()) {
                return;
            }
            GeckoHubImp.setRandomHost(hm());
            GeckoHubImp.inst(rmu.fxn()).preload(strFxn, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.sg.kg.1
                @Override // com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        jz jzVar2 = (jz) map.get(jSONObject.optString("channel"));
                        if (jzVar2 != null) {
                            gff.fxn.fxn(str, jSONObject, jzVar2);
                            return;
                        }
                        return;
                    }
                    if ("download_gecko_end".equals(str)) {
                        fxn fxnVar2 = fxnVar;
                        if (fxnVar2 != null) {
                            fxnVar2.fxn();
                        }
                        kg.kg(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.sg.fxn());
        } catch (Throwable th) {
            kg(map, null, th.toString());
            dx.fxn("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    public void fxn(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(rmu.fxn()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                dx.fxn("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public WebResourceResponseModel fxn(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(rmu.fxn()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            dx.fxn("GeckoHub", "findRes error", th);
            return null;
        }
    }

    public int fxn(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(rmu.fxn()).getResCount(iLoader, str);
        } catch (Throwable th) {
            dx.fxn("GeckoHub", "getResCount error", th);
            return 0;
        }
    }
}
