package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.chartboost.sdk.privacy.model.GDPR;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.foundation.download.Command;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.o0.on;
import com.thinkup.expressad.foundation.on.o;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class jz implements iwp<com.bytedance.sdk.openadsdk.hm.fxn> {
    private final Context fxn;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$1 */
    public class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ AdSlot fxn;
        final /* synthetic */ int gff;
        final /* synthetic */ iwp.fxn hm;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.mve kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.mve mveVar, int i, iwp.fxn fxnVar) {
            super(str);
            adSlot = adSlot;
            mveVar = mveVar;
            i = i;
            fxnVar = fxnVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            jz.this.kg(adSlot, mveVar, i, fxnVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$10 */
    public class AnonymousClass10 implements com.bytedance.sdk.openadsdk.rmu.hm {
        final /* synthetic */ AdSlot fxn;

        public AnonymousClass10(AdSlot adSlot) {
            adSlot = adSlot;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("get_ad");
            fxnVar.gff(adSlot.getCodeId());
            fxnVar.hm(com.bytedance.sdk.openadsdk.utils.qhf.gff(adSlot.getDurationSlotType()));
            fxnVar.fxn(BuildConfig.VERSION_NAME);
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$11 */
    public class AnonymousClass11 implements com.bytedance.sdk.openadsdk.rmu.hm {
        final /* synthetic */ AdSlot fxn;

        public AnonymousClass11(AdSlot adSlot) {
            adSlot = adSlot;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("get_ad");
            fxnVar.gff(adSlot.getCodeId());
            fxnVar.hm(com.bytedance.sdk.openadsdk.utils.qhf.gff(adSlot.getDurationSlotType()));
            fxnVar.fxn(BuildConfig.VERSION_NAME);
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$12 */
    public class AnonymousClass12 implements com.bytedance.sdk.openadsdk.rmu.hm {
        final /* synthetic */ AdSlot fxn;

        public AnonymousClass12(AdSlot adSlot) {
            adSlot = adSlot;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("get_ad");
            fxnVar.gff(adSlot.getCodeId());
            fxnVar.hm(com.bytedance.sdk.openadsdk.utils.qhf.gff(adSlot.getDurationSlotType()));
            fxnVar.fxn(BuildConfig.VERSION_NAME);
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$13 */
    public class AnonymousClass13 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.jz fxn;

        public AnonymousClass13(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_label", jzVar.zv().bh());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$14 */
    public class AnonymousClass14 implements com.bytedance.sdk.component.rb.xdg {
        public AnonymousClass14() {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$2 */
    public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.rmu.hm {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("dislike");
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$4 */
    public class AnonymousClass4 implements com.bytedance.sdk.openadsdk.rmu.hm {
        public AnonymousClass4() {
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("reward");
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$6 */
    public class AnonymousClass6 extends com.bytedance.sdk.component.sg.fxn.fxn {
        public AnonymousClass6() {
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            kgVar.hm();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$7 */
    public class AnonymousClass7 extends com.bytedance.sdk.component.sg.fxn.fxn {
        public AnonymousClass7() {
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            kgVar.hm();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$8 */
    public class AnonymousClass8 implements com.bytedance.sdk.openadsdk.rmu.hm {
        final /* synthetic */ AdSlot fxn;

        public AnonymousClass8(AdSlot adSlot) {
            adSlot = adSlot;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("get_ad");
            fxnVar.gff(adSlot.getCodeId());
            fxnVar.hm(com.bytedance.sdk.openadsdk.utils.qhf.gff(adSlot.getDurationSlotType()));
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$9 */
    public class AnonymousClass9 extends com.bytedance.sdk.component.sg.fxn.kg {
        final /* synthetic */ iwp.fxn bh;
        final /* synthetic */ boolean fxn;
        final /* synthetic */ com.bytedance.sdk.openadsdk.utils.swx gff;
        final /* synthetic */ AdSlot hm;
        final /* synthetic */ com.bytedance.sdk.component.sg.kg.hm jq;
        final /* synthetic */ Map kg;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.gff rb;

        /* renamed from: sg */
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.mve f20129sg;
        final /* synthetic */ int tw;

        public AnonymousClass9(boolean z, Map map, com.bytedance.sdk.openadsdk.utils.swx swxVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gff gffVar, iwp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.mve mveVar, int i, com.bytedance.sdk.component.sg.kg.hm hmVar) {
            z = z;
            map = map;
            swxVar = swxVar;
            adSlot = adSlot;
            gffVar = gffVar;
            fxnVar = fxnVar;
            mveVar = mveVar;
            i = i;
            hmVar = hmVar;
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            jz.this.fxn(gffVar, kgVar, z, (Map<String, Object>) map, swxVar, adSlot, gffVar, fxnVar, mveVar, i);
        }

        @Override // com.bytedance.sdk.component.sg.fxn.kg
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException, com.bytedance.sdk.component.sg.kg kgVar) {
            jz.this.fxn(hmVar, iOException, kgVar, adSlot, z, (Map<String, Object>) map, fxnVar, gffVar);
            if (gffVar != null) {
                com.bytedance.sdk.openadsdk.utils.ums.fxn(gffVar.hm());
            }
        }
    }

    public static class fxn {
        final int bh;
        final int fxn;
        final long gff;
        final ArrayList<Integer> hie;
        final int hm;
        final String jq;
        final long kg;
        final String rb;

        /* renamed from: sg */
        final String f20130sg;

        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.fxn tw;

        private fxn(String str, int i, int i2, String str2, int i3, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, long j, long j2, ArrayList<Integer> arrayList) {
            this.fxn = i;
            this.hm = i2;
            this.rb = str2;
            this.f20130sg = str3;
            this.tw = fxnVar;
            this.jq = str;
            this.bh = i3;
            this.kg = j;
            this.gff = j2;
            this.hie = arrayList;
        }

        public static fxn fxn(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.mve mveVar) {
            String strOptString = jSONObject.optString(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID);
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString("desc");
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.fxn, ArrayList<Integer>> pairFxn = com.bytedance.sdk.openadsdk.core.kg.fxn(jSONObject, adSlot, mveVar);
            return pairFxn == null ? new fxn(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new fxn(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.model.fxn) pairFxn.first, jOptLong, jOptLong2, (ArrayList) pairFxn.second);
        }
    }

    public static class kg {
        public final int fxn;
        public final com.bytedance.sdk.openadsdk.core.model.ils gff;
        public final boolean kg;

        private kg(int i, boolean z, com.bytedance.sdk.openadsdk.core.model.ils ilsVar) {
            this.fxn = i;
            this.kg = z;
            this.gff = ilsVar;
        }

        public static kg fxn(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.ils ilsVar = new com.bytedance.sdk.openadsdk.core.model.ils();
            if (jSONObjectOptJSONObject != null) {
                try {
                    ilsVar.fxn(jSONObjectOptJSONObject.optInt("reason"));
                    ilsVar.kg(jSONObjectOptJSONObject.optInt("corp_type"));
                    ilsVar.gff(jSONObjectOptJSONObject.optInt("reward_amount"));
                    ilsVar.fxn(jSONObjectOptJSONObject.optString("reward_name"));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", th.getMessage());
                }
            }
            return new kg(iOptInt, zOptBoolean, ilsVar);
        }
    }

    public jz(Context context) {
        this.fxn = context;
    }

    @DungeonFlag
    private void bh(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("package_name", com.bytedance.sdk.openadsdk.utils.qhf.bh());
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, com.bytedance.sdk.openadsdk.utils.qhf.sg());
            jSONObject.put("version", com.bytedance.sdk.openadsdk.utils.qhf.tw());
        } catch (Exception unused) {
        }
    }

    private boolean gff(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private boolean hm(String str) {
        if (com.bytedance.sdk.openadsdk.core.tw.kg.fxn()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.tw.kg.fxn(str)) {
            return false;
        }
        String strKg = com.bytedance.sdk.openadsdk.core.tw.kg.kg();
        if (!TextUtils.isEmpty(strKg)) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(strKg, System.currentTimeMillis());
        }
        return true;
    }

    public void kg(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.mve mveVar, int i, iwp.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2;
        if (!rmu.hm().hx()) {
            fxnVar.fxn(40060, tw.fxn(40060));
            return;
        }
        boolean zGff = com.bytedance.sdk.openadsdk.ums.fxn.gff();
        if (!zGff) {
            zu.bh();
        }
        com.bytedance.sdk.openadsdk.core.model.gff gffVar = new com.bytedance.sdk.openadsdk.core.model.gff();
        gffVar.fxn(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.jq.fxn()) {
            if (fxnVar != null) {
                fxnVar.fxn(1000, "Ad request is temporarily paused, Please contact your AM");
                gffVar.fxn(1000);
                com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
                return;
            }
            return;
        }
        if (!rmu.hm().swx()) {
            if (fxnVar != null) {
                fxnVar.fxn(-16, tw.fxn(-16));
                gffVar.fxn(1001);
                com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
                return;
            }
            return;
        }
        if (fxnVar == null) {
            return;
        }
        if (hm(adSlot.getCodeId())) {
            fxnVar.fxn(-8, tw.fxn(-8));
            return;
        }
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !mveVar.bh) {
            gffVar.kg(2);
            gffVar.fxn(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.ckl.hm()) {
                com.bykv.vk.openvk.fxn.fxn.fxn.sg.kg.fxn(adSlot.getBidAdm());
            }
            if (rmu.hm().kee() && ci.fxn().hm() == 1) {
                com.bytedance.sdk.openadsdk.utils.qhf.fxn("Pangle_Debug_Mode", adSlot.getBidAdm(), this.fxn);
            }
            try {
                JSONObject jSONObjectFxn = fxn(new JSONObject(adSlot.getBidAdm()));
                if (jSONObjectFxn == null) {
                    gffVar.gff(12);
                    fxn(fxnVar, gffVar);
                    return;
                }
                fxn fxnVarFxn = fxn.fxn(jSONObjectFxn, adSlot, mveVar);
                gffVar.fxn(fxnVarFxn.hie);
                mvp.fxn(fxnVarFxn.jq);
                int i2 = fxnVarFxn.hm;
                if (i2 != 20000) {
                    fxnVar.fxn(i2, fxnVarFxn.rb);
                    gffVar.fxn(fxnVarFxn.hm);
                    gffVar.gff(9);
                    com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.fxn fxnVar3 = fxnVarFxn.tw;
                if (fxnVar3 == null) {
                    gffVar.gff(13);
                    fxn(fxnVar, gffVar);
                    return;
                }
                if (fxnVar3.hm() != null && !fxnVarFxn.tw.hm().isEmpty()) {
                    com.bytedance.sdk.openadsdk.ckl.gff.fxn(fxnVarFxn.tw.hm().get(0));
                }
                fxn(fxnVarFxn.tw);
                if (fxn(fxnVarFxn.tw, fxnVar)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn(fxnVarFxn.tw);
                fxnVar.fxn(fxnVarFxn.tw, gffVar);
                Map<String, com.bytedance.sdk.openadsdk.core.model.jz> mapFxn = com.bytedance.sdk.openadsdk.core.model.fxn.fxn(fxnVarFxn.tw);
                if (mapFxn != null) {
                    com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(mapFxn);
                }
                kg(fxnVarFxn.tw);
                com.bytedance.sdk.openadsdk.core.rb.fxn.fxn().fxn(fxnVarFxn.tw);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.fxn("NetApiImpl", "get ad error: ", th);
                gffVar.gff(14);
                gffVar.kg(th.getMessage());
                fxn(fxnVar, gffVar);
                return;
            }
        }
        if (mveVar != null && !TextUtils.isEmpty(mveVar.mvp)) {
            try {
                JSONObject jSONObjectFxn2 = fxn(new JSONObject(mveVar.mvp));
                if (jSONObjectFxn2 != null) {
                    fxn fxnVarFxn2 = fxn.fxn(jSONObjectFxn2, adSlot, mveVar);
                    dx dxVar = mveVar.rlu;
                    if (dxVar != null && (fxnVar2 = fxnVarFxn2.tw) != null && dxVar.fxn(fxnVar2)) {
                        com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn(fxnVar2);
                        fxnVar.fxn(fxnVar2, gffVar);
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObjectFxn3 = fxn(adSlot, mveVar, i);
        if (jSONObjectFxn3 == null) {
            fxnVar.fxn(-9, tw.fxn(-9));
            gffVar.fxn(-9);
            com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
            return;
        }
        if (rmu.hm().kee() && ci.fxn().hm() == 1) {
            com.bytedance.sdk.openadsdk.utils.qhf.fxn("Pangle_Debug_Mode", jSONObjectFxn3.toString(), this.fxn);
        }
        String strFxn = com.bytedance.sdk.openadsdk.utils.qhf.fxn("/api/ad/union/sdk/get_ads/", true, false);
        com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
        try {
            hmVarKg.kg(com.bytedance.sdk.openadsdk.tw.hm.fxn(hmVarKg, strFxn));
        } catch (Exception unused2) {
        }
        hmVarKg.fxn(jSONObjectFxn3.toString(), rmu.hm().ckl());
        Map<String, String> mapFxn2 = com.bytedance.sdk.openadsdk.core.hie.gff.fxn(strFxn, jSONObjectFxn3.toString());
        if (mapFxn2 != null && mapFxn2.size() > 0) {
            for (String str : mapFxn2.keySet()) {
                try {
                    hmVarKg.kg(str, mapFxn2.get(str));
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e.getMessage());
                }
            }
        }
        try {
            hmVarKg.kg(Command.HTTP_HEADER_USER_AGENT, com.bytedance.sdk.openadsdk.utils.qhf.hm());
            fxn(hmVarKg, jSONObjectFxn3);
        } catch (Exception unused3) {
        }
        com.bytedance.sdk.openadsdk.utils.swx swxVarKg = com.bytedance.sdk.openadsdk.utils.swx.kg();
        Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
        boolean z = jq.kg().rmu() && requestExtraMap != null;
        if (z) {
            requestExtraMap.put("pgad_start", swxVarKg);
        }
        hmVarKg.fxn(10);
        hmVarKg.fxn("get_ad");
        com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.8
            final /* synthetic */ AdSlot fxn;

            public AnonymousClass8(AdSlot adSlot2) {
                adSlot = adSlot2;
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar4 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar4.kg("get_ad");
                fxnVar4.gff(adSlot.getCodeId());
                fxnVar4.hm(com.bytedance.sdk.openadsdk.utils.qhf.gff(adSlot.getDurationSlotType()));
                return fxnVar4;
            }
        });
        if (com.bytedance.sdk.component.utils.ckl.hm()) {
            Thread.currentThread().getName();
        }
        if (zGff) {
            Map<String, Object> map = requestExtraMap;
            try {
                com.bytedance.sdk.component.sg.kg kgVarFxn = hmVarKg.fxn();
                com.bytedance.sdk.component.sg.kg kgVar = kgVarFxn == null ? new com.bytedance.sdk.component.sg.kg(false, 5001, "response is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L) : kgVarFxn;
                if (kgVar.bh()) {
                    boolean z2 = z;
                    try {
                        fxn(hmVarKg, kgVar, z2, map, swxVarKg, adSlot2, gffVar, fxnVar, mveVar, i);
                    } catch (Throwable th2) {
                        th = th2;
                        z = z2;
                        map = map;
                        gffVar = gffVar;
                        fxn(hmVarKg, new IOException(th.getMessage()), new com.bytedance.sdk.component.sg.kg(false, 5002, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot2, z, map, fxnVar, gffVar);
                        com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
                    }
                } else {
                    fxn(hmVarKg, new IOException(kgVar.kg()), kgVar, adSlot2, z, map, fxnVar, gffVar);
                    com.bytedance.sdk.openadsdk.utils.ums.fxn(hmVarKg.hm());
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.kg() { // from class: com.bytedance.sdk.openadsdk.core.jz.9
                final /* synthetic */ iwp.fxn bh;
                final /* synthetic */ boolean fxn;
                final /* synthetic */ com.bytedance.sdk.openadsdk.utils.swx gff;
                final /* synthetic */ AdSlot hm;
                final /* synthetic */ com.bytedance.sdk.component.sg.kg.hm jq;
                final /* synthetic */ Map kg;
                final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.gff rb;

                /* renamed from: sg */
                final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.mve f20129sg;
                final /* synthetic */ int tw;

                public AnonymousClass9(boolean z3, Map requestExtraMap2, com.bytedance.sdk.openadsdk.utils.swx swxVarKg2, AdSlot adSlot2, com.bytedance.sdk.openadsdk.core.model.gff gffVar2, iwp.fxn fxnVar4, com.bytedance.sdk.openadsdk.core.model.mve mveVar2, int i3, com.bytedance.sdk.component.sg.kg.hm hmVarKg2) {
                    z = z3;
                    map = requestExtraMap2;
                    swxVar = swxVarKg2;
                    adSlot = adSlot2;
                    gffVar = gffVar2;
                    fxnVar = fxnVar4;
                    mveVar = mveVar2;
                    i = i3;
                    hmVar = hmVarKg2;
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar2, com.bytedance.sdk.component.sg.kg kgVar2) {
                    jz.this.fxn(gffVar2, kgVar2, z, (Map<String, Object>) map, swxVar, adSlot, gffVar, fxnVar, mveVar, i);
                }

                @Override // com.bytedance.sdk.component.sg.fxn.kg
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar2, IOException iOException, com.bytedance.sdk.component.sg.kg kgVar2) {
                    jz.this.fxn(hmVar, iOException, kgVar2, adSlot, z, (Map<String, Object>) map, fxnVar, gffVar);
                    if (gffVar2 != null) {
                        com.bytedance.sdk.openadsdk.utils.ums.fxn(gffVar2.hm());
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
    }

    private boolean rb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString(PglCryptUtils.KEY_MESSAGE).equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$15 */
    public class AnonymousClass15 extends com.bytedance.sdk.component.sg.fxn.fxn {
        public AnonymousClass15() {
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            if (kgVar == null || !kgVar.bh()) {
                return;
            }
            kgVar.hm();
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
            iOException.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x009e A[PHI: r2
  0x009e: PHI (r2v15 int) = (r2v14 int), (r2v18 int) binds: [B:41:0x0091, B:45:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONObject gff() throws org.json.JSONException {
        /*
            r8 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "appid"
            com.bytedance.sdk.openadsdk.core.jq r2 = com.bytedance.sdk.openadsdk.core.jq.kg()     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = r2.hm()     // Catch: org.json.JSONException -> Laf
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Laf
            java.lang.String r1 = "name"
            com.bytedance.sdk.openadsdk.core.jq r2 = com.bytedance.sdk.openadsdk.core.jq.kg()     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = r2.tw()     // Catch: org.json.JSONException -> Laf
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Laf
            r8.bh(r0)     // Catch: org.json.JSONException -> Laf
            android.content.Context r1 = com.bytedance.sdk.openadsdk.core.rmu.fxn()     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = ""
            if (r1 == 0) goto L47
            java.lang.String r2 = r1.getPackageResourcePath()     // Catch: java.lang.Throwable -> L2f
            goto L47
        L2f:
            r3 = move-exception
            java.lang.String r4 = "NetApiImpl"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> Laf
            java.lang.String r6 = "failed to get the application installation package path. error: "
            r5.<init>(r6)     // Catch: org.json.JSONException -> Laf
            java.lang.String r3 = r3.getMessage()     // Catch: org.json.JSONException -> Laf
            r5.append(r3)     // Catch: org.json.JSONException -> Laf
            java.lang.String r3 = r5.toString()     // Catch: org.json.JSONException -> Laf
            com.bytedance.sdk.component.utils.dx.gff(r4, r3)     // Catch: org.json.JSONException -> Laf
        L47:
            java.lang.String r3 = "package_install_path"
            r0.put(r3, r2)     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = "is_paid_app"
            r3 = 0
            r0.put(r2, r3)     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = "apk_sign"
            java.lang.String r4 = com.bytedance.sdk.openadsdk.common.kg.sg()     // Catch: org.json.JSONException -> Laf
            r0.put(r2, r4)     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = "app_running_time"
            long r4 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> Laf
            long r6 = com.bytedance.sdk.openadsdk.core.zu.fxn()     // Catch: org.json.JSONException -> Laf
            long r4 = r4 - r6
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r6
            r0.put(r2, r4)     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = "fmwname"
            java.lang.String r4 = com.bytedance.sdk.openadsdk.utils.DeviceUtils.hie()     // Catch: org.json.JSONException -> Laf
            r0.put(r2, r4)     // Catch: org.json.JSONException -> Laf
            java.lang.String r2 = "is_init"
            boolean r4 = com.bytedance.sdk.openadsdk.core.zu.rb()     // Catch: org.json.JSONException -> Laf
            r0.put(r2, r4)     // Catch: org.json.JSONException -> Laf
            if (r1 == 0) goto Laf
            java.lang.String r2 = "window"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: org.json.JSONException -> Laf
            android.view.WindowManager r1 = (android.view.WindowManager) r1     // Catch: org.json.JSONException -> Laf
            android.view.Display r1 = r1.getDefaultDisplay()     // Catch: org.json.JSONException -> Laf
            int r1 = r1.getRotation()     // Catch: org.json.JSONException -> Laf
            r2 = 1
            if (r1 == 0) goto L9e
            r4 = 3
            if (r1 == r2) goto La0
            r2 = 2
            if (r1 == r2) goto L9e
            if (r1 == r4) goto L9c
            goto La1
        L9c:
            r3 = 4
            goto La1
        L9e:
            r3 = r2
            goto La1
        La0:
            r3 = r4
        La1:
            java.lang.String r1 = "orientation_support"
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: org.json.JSONException -> Laf
            r2.<init>()     // Catch: org.json.JSONException -> Laf
            org.json.JSONArray r2 = r2.put(r3)     // Catch: org.json.JSONException -> Laf
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Laf
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jz.gff():org.json.JSONObject");
    }

    private byte[] rb(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream2.write(str.getBytes(o.moo0));
                        try {
                            gZIPOutputStream2.close();
                        } catch (IOException e) {
                            com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e.toString());
                        }
                    } catch (IOException e2) {
                        e = e2;
                        gZIPOutputStream = gZIPOutputStream2;
                        com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e.toString());
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e3) {
                                com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e3.toString());
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        }
                        return byteArray;
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream = gZIPOutputStream2;
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e4) {
                                com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e4.toString());
                            }
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException e5) {
                            com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e5.toString());
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e6) {
                e = e6;
            }
        } catch (IOException e7) {
            e = e7;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e8) {
            com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e8.toString());
        }
        return byteArray;
    }

    @DungeonFlag
    private JSONObject fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.mve mveVar, int i) {
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strRb = (mveVar == null || TextUtils.isEmpty(mveVar.fxn)) ? com.bytedance.sdk.openadsdk.utils.qhf.rb() : mveVar.fxn;
            if (i == 7) {
                if (mveVar != null && (i4 = mveVar.kg) > 0) {
                    jSONObject2.put("req_type", i4);
                }
            } else if (i == 8) {
                if (mveVar != null && (i3 = mveVar.gff) > 0) {
                    jSONObject2.put("req_type", i3);
                }
            } else if (i == 3 && mveVar != null && (i2 = mveVar.hm) > 0) {
                jSONObject2.put("req_type", i2);
            }
            try {
                String strJq = rmu.hm().jq();
                String strJe = rmu.hm().je();
                if (strJq != null && strJe != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("version", strJq);
                    jSONObject3.put("param", strJe);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            jSONObject2.put("request_id", strRb);
            com.bytedance.sdk.openadsdk.utils.qhf.fxn(jSONObject2);
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("js_render_ver", com.bytedance.sdk.openadsdk.core.jq.mvp.kg());
            jSONObject2.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.jq.mvp.gff());
            jSONObject2.put(ITTVideoEngineEventSource.KEY_SOURCE_TYPE, "app");
            jSONObject2.put("app", gff());
            jSONObject2.put("device", DeviceUtils.fxn(this.fxn, true));
            jSONObject2.put("user", fxn(adSlot));
            jSONObject2.put("ua", com.bytedance.sdk.openadsdk.utils.qhf.hm());
            jSONObject2.put("channel", "main");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(fxn(adSlot, i, mveVar));
            jSONObject2.put("adslots", jSONArray);
            fxn(jSONObject2, mveVar);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strRb != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strRb);
            }
            jSONObject2.put("req_sign", com.bytedance.sdk.component.utils.rb.fxn(strConcat));
            if (com.bytedance.sdk.openadsdk.core.hie.gff.rb() != 0) {
                jSONObject2.put("pglx", String.valueOf(com.bytedance.sdk.openadsdk.core.hie.gff.rb()));
            }
            jSONObject2.put("adx_id", jq.kg().bx());
            com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn(jSONObject2);
            jSONObject = fxn(PangleEncryptConstant.CryptDataScene.GET_ADS, jSONObject2);
            if (jSONObject != null) {
                jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
                jSONObject.put("oversea_version_type", 1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("body data exception", th);
        }
        return jSONObject;
    }

    @NonNull
    private Map<String, String> hm(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (gff(jSONObject)) {
            map.put("Content-Encoding", "union_sdk_encode");
        }
        return map;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3 */
    public class AnonymousClass3 extends com.bytedance.sdk.component.sg.fxn.fxn {
        final /* synthetic */ String fxn;

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$1 */
        public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("dislike");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$2 */
        public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("dislike");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$3 */
        public class C01953 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public C01953() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("dislike");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$4 */
        public class AnonymousClass4 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass4() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("dislike");
                return fxnVar;
            }
        }

        public AnonymousClass3(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            if (kgVar == null) {
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("dislike", str, -1, "response is null");
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.3
                    public C01953() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("dislike");
                        return fxnVar;
                    }
                });
            } else if (kgVar.bh()) {
                com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.1
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("dislike");
                        return fxnVar;
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.2
                    public AnonymousClass2() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("dislike");
                        return fxnVar;
                    }
                });
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("dislike", str, kgVar.fxn(), kgVar.kg());
            }
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
            com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("dislike", str, -1, iOException != null ? iOException.getMessage() : AbstractJsonLexerKt.NULL);
            if (gffVar != null) {
                com.bytedance.sdk.openadsdk.utils.ums.fxn(gffVar.hm());
            }
            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.4
                public AnonymousClass4() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("dislike");
                    return fxnVar;
                }
            });
        }
    }

    public static JSONArray gff(String str) throws JSONException {
        try {
            Set<com.bytedance.sdk.openadsdk.core.dgx.fxn.fxn> setFxn = com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn(str);
            if (setFxn != null && setFxn.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.dgx.fxn.fxn fxnVar : setFxn) {
                    if (fxnVar != null && !TextUtils.isEmpty(fxnVar.rb())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = fxnVar.fxn().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", fxnVar.kg());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.fxn("NetApiImpl", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5 */
    public class AnonymousClass5 extends com.bytedance.sdk.component.sg.fxn.fxn {
        final /* synthetic */ iwp.kg fxn;

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$1 */
        public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("reward");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$2 */
        public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("reward");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$3 */
        public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("reward");
                return fxnVar;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$4 */
        public class AnonymousClass4 implements com.bytedance.sdk.openadsdk.rmu.hm {
            public AnonymousClass4() {
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar.kg("reward");
                return fxnVar;
            }
        }

        public AnonymousClass5(iwp.kg kgVar) {
            kgVar = kgVar;
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            kg kgVarFxn;
            int i;
            if (kgVar == null) {
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.3
                    public AnonymousClass3() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("reward");
                        return fxnVar;
                    }
                });
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("reward", gffVar.hm(), -1, "response is null");
                jz.this.fxn(kgVar);
                return;
            }
            if (!kgVar.bh() || TextUtils.isEmpty(kgVar.hm())) {
                String strFxn = tw.fxn(-2);
                int iFxn = kgVar.fxn();
                if (!kgVar.bh() && !TextUtils.isEmpty(kgVar.kg())) {
                    strFxn = kgVar.kg();
                }
                kgVar.fxn(iFxn, strFxn);
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.2
                    public AnonymousClass2() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("reward");
                        return fxnVar;
                    }
                });
                if (kgVar.bh()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("reward", gffVar.hm(), iFxn, strFxn);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(kgVar.hm());
                String strKg = jz.kg(jSONObject.optInt("cypher", -1), jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
                if (!TextUtils.isEmpty(strKg)) {
                    try {
                        jSONObject = new JSONObject(strKg);
                    } catch (Throwable unused) {
                    }
                }
                kgVarFxn = kg.fxn(jSONObject);
                i = kgVarFxn.fxn;
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e.getMessage());
                jz.this.fxn(kgVar);
            }
            if (i != 20000) {
                kgVar.fxn(i, tw.fxn(i));
            } else if (kgVarFxn.gff == null) {
                jz.this.fxn(kgVar);
            } else {
                kgVar.fxn(kgVarFxn);
                com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.1
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("reward");
                        return fxnVar;
                    }
                });
            }
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
            String message;
            if (iOException != null) {
                message = iOException.getMessage();
            } else {
                message = "";
            }
            kgVar.fxn(-2, message);
            if (gffVar != null) {
                String strHm = gffVar.hm();
                com.bytedance.sdk.openadsdk.utils.ums.fxn(strHm);
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("reward", strHm, -1, message);
            }
            com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.4
                public AnonymousClass4() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("reward");
                    return fxnVar;
                }
            });
        }
    }

    private void fxn(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.mve mveVar) throws JSONException {
        JSONArray jSONArray;
        if (mveVar == null || (jSONArray = mveVar.rb) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public void fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.mve mveVar, int i, dx dxVar) {
        if (!mveVar.bh && TextUtils.isEmpty(adSlot.getBidAdm())) {
            if (!fxn(mveVar) && dxVar != null) {
                String strFxn = dxVar.fxn();
                if (!TextUtils.isEmpty(strFxn)) {
                    mveVar.mvp = strFxn;
                    mveVar.rlu = dxVar;
                }
            }
            fxn(adSlot, mveVar, i, (iwp.fxn) dxVar);
            return;
        }
        fxn(adSlot, mveVar, i, (iwp.fxn) dxVar);
    }

    private boolean fxn(com.bytedance.sdk.openadsdk.core.model.mve mveVar) {
        if (mveVar != null) {
            return mveVar.kg == 2 || mveVar.gff == 2 || mveVar.hm == 2;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public void fxn(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.mve mveVar, int i, iwp.fxn fxnVar) {
        if (mveVar != null && (mveVar.kg == 2 || mveVar.gff == 2 || mveVar.hm == 2)) {
            adSlot.setPreload(true);
        }
        com.bytedance.sdk.openadsdk.core.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.core.kg.fxn(fxnVar, adSlot, (adSlot.isPreload() || mveVar == null || mveVar.bh) ? false : true);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            zu.kg().post(new com.bytedance.sdk.component.tw.tw("getAd") { // from class: com.bytedance.sdk.openadsdk.core.jz.1
                final /* synthetic */ AdSlot fxn;
                final /* synthetic */ int gff;
                final /* synthetic */ iwp.fxn hm;
                final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.mve kg;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str, AdSlot adSlot2, com.bytedance.sdk.openadsdk.core.model.mve mveVar2, int i2, iwp.fxn fxnVar22) {
                    super(str);
                    adSlot = adSlot2;
                    mveVar = mveVar2;
                    i = i2;
                    fxnVar = fxnVar22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    jz.this.kg(adSlot, mveVar, i, fxnVar);
                }
            });
        } else {
            kg(adSlot2, mveVar2, i2, fxnVar22);
        }
        if (com.bytedance.sdk.openadsdk.ums.fxn.gff()) {
            zu.sg();
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVarBh;
        if (fxnVar == null || (jzVarBh = fxnVar.bh()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.settings.rlu.ggo(jzVarBh.unf());
    }

    public void fxn(com.bytedance.sdk.component.sg.kg.hm hmVar, IOException iOException, com.bytedance.sdk.component.sg.kg kgVar, AdSlot adSlot, boolean z, Map<String, Object> map, iwp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
        String message;
        int iFxn;
        com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.10
            final /* synthetic */ AdSlot fxn;

            public AnonymousClass10(AdSlot adSlot2) {
                adSlot = adSlot2;
            }

            @Override // com.bytedance.sdk.openadsdk.rmu.hm
            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                fxnVar2.kg("get_ad");
                fxnVar2.gff(adSlot.getCodeId());
                fxnVar2.hm(com.bytedance.sdk.openadsdk.utils.qhf.gff(adSlot.getDurationSlotType()));
                fxnVar2.fxn(BuildConfig.VERSION_NAME);
                return fxnVar2;
            }
        });
        if (kgVar != null) {
            message = kgVar.kg();
        } else if (iOException != null) {
            message = iOException.getMessage();
        } else {
            message = "";
        }
        com.bytedance.sdk.openadsdk.utils.swx swxVarKg = com.bytedance.sdk.openadsdk.utils.swx.kg();
        if (z) {
            map.put("pgad_end", Long.valueOf(swxVarKg.fxn));
        }
        if (rmu.hm().kee() && ci.fxn().hm() == 1) {
            com.bytedance.sdk.openadsdk.utils.qhf.fxn("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.fxn);
        }
        if (kgVar != null) {
            iFxn = kgVar.fxn();
        } else {
            iFxn = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? 601 : 602;
        }
        if (fxnVar != null) {
            fxnVar.fxn(iFxn, message);
        }
        gffVar.fxn(iFxn);
        gffVar.gff(10);
        gffVar.kg(message);
        com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
        com.bytedance.sdk.openadsdk.hm.fxn.bh.gff.incrementAndGet();
        com.bytedance.sdk.openadsdk.hm.fxn.bh.fxn.incrementAndGet();
        com.bytedance.sdk.openadsdk.hm.fxn.bh.f20193sg.incrementAndGet();
        com.bytedance.sdk.openadsdk.hm.fxn.bh.rb();
        com.bytedance.sdk.openadsdk.hm.fxn.bh.fxn(iFxn, message);
        com.bytedance.sdk.openadsdk.hm.fxn.bh.gff();
        com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("get_ad", hmVar.hm(), iFxn, message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01c5 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:107:0x0031, B:109:0x004c, B:111:0x0056, B:114:0x0065, B:116:0x006b, B:118:0x007c, B:120:0x0090, B:122:0x009d, B:124:0x00a4, B:126:0x00b5, B:125:0x00ae, B:128:0x00c6, B:130:0x00ca, B:132:0x00db, B:135:0x00e3, B:137:0x00ee, B:139:0x00f2, B:140:0x00f7, B:156:0x013e, B:158:0x0146, B:160:0x014c, B:162:0x0159, B:164:0x016a, B:163:0x0162, B:171:0x01ac, B:173:0x01c5, B:174:0x01cc, B:176:0x01d4, B:179:0x01e2, B:180:0x0201, B:181:0x0206), top: B:188:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01e2 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:107:0x0031, B:109:0x004c, B:111:0x0056, B:114:0x0065, B:116:0x006b, B:118:0x007c, B:120:0x0090, B:122:0x009d, B:124:0x00a4, B:126:0x00b5, B:125:0x00ae, B:128:0x00c6, B:130:0x00ca, B:132:0x00db, B:135:0x00e3, B:137:0x00ee, B:139:0x00f2, B:140:0x00f7, B:156:0x013e, B:158:0x0146, B:160:0x014c, B:162:0x0159, B:164:0x016a, B:163:0x0162, B:171:0x01ac, B:173:0x01c5, B:174:0x01cc, B:176:0x01d4, B:179:0x01e2, B:180:0x0201, B:181:0x0206), top: B:188:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(com.bytedance.sdk.component.sg.kg.gff r20, com.bytedance.sdk.component.sg.kg r21, boolean r22, java.util.Map<java.lang.String, java.lang.Object> r23, com.bytedance.sdk.openadsdk.utils.swx r24, com.bytedance.sdk.openadsdk.AdSlot r25, com.bytedance.sdk.openadsdk.core.model.gff r26, com.bytedance.sdk.openadsdk.core.iwp.fxn r27, com.bytedance.sdk.openadsdk.core.model.mve r28, int r29) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jz.fxn(com.bytedance.sdk.component.sg.kg.gff, com.bytedance.sdk.component.sg.kg, boolean, java.util.Map, com.bytedance.sdk.openadsdk.utils.swx, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.gff, com.bytedance.sdk.openadsdk.core.iwp$fxn, com.bytedance.sdk.openadsdk.core.model.mve, int):void");
    }

    private void kg(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        List<com.bytedance.sdk.openadsdk.core.model.jz> listHm = fxnVar.hm();
        if (listHm == null || listHm.size() == 0) {
            return;
        }
        for (int i = 0; i < listHm.size(); i++) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = listHm.get(i);
            if (jzVar != null && jzVar.pjf() == null) {
                fxn("", 0, 0, jzVar.ib(), jzVar);
                fxn("", 0, 0, jzVar.nu(), jzVar);
                List<com.bytedance.sdk.openadsdk.core.model.je> listMq = jzVar.mq();
                if (listMq != null && listMq.size() > 0) {
                    for (int i2 = 0; i2 < listMq.size(); i2++) {
                        fxn(jzVar, listMq.get(i2));
                    }
                }
                if (jzVar.zc() != null) {
                    fxn(jzVar.zc().hie(), jzVar.zc().gff(), jzVar.zc().kg(), (com.bytedance.sdk.openadsdk.core.model.je) null, jzVar);
                }
            }
        }
    }

    @DungeonFlag
    private JSONObject kg(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("timestamp", System.currentTimeMillis());
            jSONObject3.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            JSONObject jSONObject4 = new JSONObject(str);
            jSONObject4.put("gaid", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
            jSONObject3.put("extra", jSONObject4.toString());
            jSONObject3.put("filter_words", fxn(list));
            jSONObject3.put("dislike_source", str3);
            if (com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ei() && jSONObject != null && !TextUtils.isEmpty(str2)) {
                jSONObject3.put("creative_info", com.bytedance.sdk.component.utils.fxn.fxn(jSONObject).toString());
                jSONObject3.put("feedback_type", 1);
                jSONObject3.put("user_description", str2);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject3);
            jSONObject2.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    @NonNull
    private Map<String, String> kg() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/octet-stream;tt-data=a");
        return map;
    }

    private static String kg(AdSlot adSlot) {
        String strRlu = jq.kg().rlu();
        if (adSlot == null) {
            if (TextUtils.isEmpty(strRlu)) {
                return "";
            }
        } else {
            String userData = adSlot.getUserData();
            if (TextUtils.isEmpty(strRlu)) {
                return userData;
            }
            if (!TextUtils.isEmpty(userData)) {
                HashSet hashSet = new HashSet();
                try {
                    JSONArray jSONArray = new JSONArray(userData);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        if (jSONObject != null) {
                            hashSet.add(jSONObject.optString("name", null));
                        }
                    }
                    try {
                        JSONArray jSONArray2 = new JSONArray(strRlu);
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                            if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                                jSONArray.put(jSONObject2);
                            }
                        }
                        return jSONArray.toString();
                    } catch (Throwable unused) {
                        return userData;
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return strRlu;
    }

    @Nullable
    public static String kg(int i, String str) {
        Object obj;
        if (i == 3) {
            return com.bytedance.sdk.component.utils.fxn.gff(str);
        }
        if (i == 4) {
            Pair<Integer, String> pairDecryptType4 = PangleEncryptManager.decryptType4(str);
            if (pairDecryptType4 != null && (obj = pairDecryptType4.second) != null) {
                String str2 = (String) obj;
                uhw.fxn(true);
                return str2;
            }
            uhw.fxn(false);
            uhw.fxn(2, PangleEncryptConstant.CryptDataScene.GET_ADS, pairDecryptType4 != null ? ((Integer) pairDecryptType4.first).intValue() : 0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public com.bytedance.sdk.openadsdk.hm.rb kg(JSONObject jSONObject) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        String strKg = "error unknown";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!com.bytedance.sdk.openadsdk.core.settings.jq.fxn() || !rmu.hm().hx() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
        int iFxn = 0;
        try {
            JSONObject jSONObjectFxn = fxn(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
            hmVarKg.fxn(jSONObjectFxn.toString(), rmu.hm().ckl());
            hmVarKg.kg(com.bytedance.sdk.openadsdk.utils.qhf.hm("/api/ad/union/sdk/stats/batch/"));
            fxn(hmVarKg, jSONObjectFxn);
            hmVarKg.kg(Command.HTTP_HEADER_USER_AGENT, com.bytedance.sdk.openadsdk.utils.qhf.hm());
            if (com.bytedance.sdk.openadsdk.core.settings.rlu.jt().gaw()) {
                hmVarKg.kg("_disable_retry", "1");
            }
            com.bytedance.sdk.component.sg.kg kgVarFxn = hmVarKg.fxn();
            try {
            } catch (Throwable unused) {
                i = 0;
                z = false;
            }
            if (kgVarFxn == null) {
                return new com.bytedance.sdk.openadsdk.hm.rb(false, 0, "error unknown", false);
            }
            if (!kgVarFxn.bh() || TextUtils.isEmpty(kgVarFxn.hm())) {
                z3 = false;
                z = false;
            } else {
                JSONObject jSONObject2 = new JSONObject(kgVarFxn.hm());
                int iOptInt = jSONObject2.optInt("code", -1);
                strKg = jSONObject2.optString("data", "");
                z = true;
                boolean z4 = iOptInt == 20000;
                z3 = z4;
                if (iOptInt != 60005) {
                    z = false;
                    z3 = z4;
                }
            }
            try {
                iFxn = kgVarFxn.fxn();
                z2 = z3;
                if (!kgVarFxn.bh()) {
                    strKg = kgVarFxn.kg();
                    com.bytedance.sdk.openadsdk.utils.ums.fxn(hmVarKg.hm());
                    z2 = z3;
                }
            } catch (Throwable unused2) {
                i = iFxn;
                iFxn = z3 ? 1 : 0;
                z2 = iFxn;
                iFxn = i;
                com.bytedance.sdk.openadsdk.hm.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.hm.fxn.fxn.kg, z2, iFxn, System.currentTimeMillis() - jCurrentTimeMillis);
                return new com.bytedance.sdk.openadsdk.hm.rb(z2, iFxn, strKg, z);
            }
            com.bytedance.sdk.openadsdk.hm.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.hm.fxn.fxn.kg, z2, iFxn, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.hm.rb(z2, iFxn, strKg, z);
        } catch (Throwable unused3) {
            com.bytedance.sdk.openadsdk.hm.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.hm.fxn.fxn.kg, false, 0, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.hm.rb(false, 0, "error unknown", false);
        }
    }

    public static JSONArray kg(String str) throws JSONException {
        try {
            Set<String> setKg = com.bytedance.sdk.component.adexpress.fxn.kg.kg.kg(str);
            if (setKg != null && setKg.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = setKg.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.fxn.gff.kg kgVarFxn = com.bytedance.sdk.component.adexpress.fxn.kg.kg.fxn(it.next());
                    if (kgVarFxn != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", kgVarFxn.kg());
                        jSONObject.put("md5", kgVarFxn.gff());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.fxn("NetApiImpl", "getParentTplIds: ", e);
            return null;
        }
    }

    private boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, iwp.fxn fxnVar2) {
        if (fxnVar == null) {
            fxnVar2.fxn(40053, tw.fxn(40053));
            return true;
        }
        List<com.bytedance.sdk.openadsdk.core.model.jz> listHm = fxnVar.hm();
        if (listHm.isEmpty()) {
            return false;
        }
        for (com.bytedance.sdk.openadsdk.core.model.jz jzVar : listHm) {
            if (TextUtils.isEmpty(jzVar.zv().kg()) || TextUtils.isEmpty(jzVar.zv().gff())) {
                fxnVar2.fxn(40053, tw.fxn(40053));
                com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, com.bytedance.sdk.openadsdk.utils.qhf.fxn(jzVar), "material_error", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jz.13
                    final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.jz fxn;

                    public AnonymousClass13(com.bytedance.sdk.openadsdk.core.model.jz jzVar2) {
                        jzVar = jzVar2;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("ad_label", jzVar.zv().bh());
                            return jSONObject;
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                });
                return true;
            }
        }
        return false;
    }

    private void fxn(String str, int i, int i2, com.bytedance.sdk.openadsdk.core.model.je jeVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.jq.hm.fxn(str).fxn(i).kg(i2).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn())).gff(1).fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, str, null), 4);
        } else {
            if (jeVar == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.jq.hm.fxn(jeVar).gff(1).fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, jeVar.fxn(), null), 4);
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, com.bytedance.sdk.openadsdk.core.model.je jeVar) {
        if (jeVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jq.hm.fxn(jeVar).gff(1).fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, jeVar.fxn(), new com.bytedance.sdk.component.rb.xdg() { // from class: com.bytedance.sdk.openadsdk.core.jz.14
            public AnonymousClass14() {
            }

            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(int i, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.rb.xdg
            public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            }
        }), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(com.bytedance.sdk.component.kg.fxn.hie r13, com.bytedance.sdk.openadsdk.core.model.mve r14, com.bytedance.sdk.openadsdk.utils.swx r15, com.bytedance.sdk.openadsdk.utils.swx r16, int r17, com.bytedance.sdk.openadsdk.utils.swx r18, com.bytedance.sdk.openadsdk.core.model.jz r19, java.lang.String r20) {
        /*
            r12 = this;
            com.bytedance.sdk.openadsdk.core.settings.bh r0 = com.bytedance.sdk.openadsdk.core.rmu.hm()
            boolean r0 = r0.deg()
            if (r0 != 0) goto Lb
            goto L44
        Lb:
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            r2 = 0
            if (r14 == 0) goto L24
            com.bytedance.sdk.openadsdk.utils.swx r0 = r14.hie     // Catch: java.lang.Exception -> L44
            long r4 = r0.fxn     // Catch: java.lang.Exception -> L44
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L24
            r5 = r18
            long r2 = r5.fxn(r0)     // Catch: java.lang.Exception -> L44
        L22:
            r10 = r2
            goto L27
        L24:
            r5 = r18
            goto L22
        L27:
            r9 = 0
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r6 = r19
            r7 = r20
            fxn(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = "load_ad_time"
            r13 = r19
            r14 = r20
            r15 = r0
            r18 = r8
            r16 = r10
            com.bytedance.sdk.openadsdk.hm.gff.fxn(r13, r14, r15, r16, r18)     // Catch: java.lang.Exception -> L44
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jz.fxn(com.bytedance.sdk.component.kg.fxn.hie, com.bytedance.sdk.openadsdk.core.model.mve, com.bytedance.sdk.openadsdk.utils.swx, com.bytedance.sdk.openadsdk.utils.swx, int, com.bytedance.sdk.openadsdk.utils.swx, com.bytedance.sdk.openadsdk.core.model.jz, java.lang.String):void");
    }

    private static void fxn(com.bytedance.sdk.component.kg.fxn.hie hieVar, com.bytedance.sdk.openadsdk.core.model.mve mveVar, com.bytedance.sdk.openadsdk.utils.swx swxVar, com.bytedance.sdk.openadsdk.utils.swx swxVar2, int i, com.bytedance.sdk.openadsdk.utils.swx swxVar3, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, JSONObject jSONObject, boolean z) throws JSONException {
        if (mveVar != null) {
            com.bytedance.sdk.openadsdk.utils.swx swxVar4 = mveVar.hie;
            if (swxVar4.fxn > 0) {
                jSONObject.put("client_start_time", swxVar.fxn(swxVar4));
            }
        }
        jSONObject.put("network_time", swxVar2.fxn(swxVar));
        jSONObject.put("sever_time", i);
        jSONObject.put("client_end_time", swxVar3.fxn(swxVar2));
        if (str.equals("open_ad")) {
            jSONObject.put("is_icon_only", jzVar.ke() ? 1 : 0);
        }
        if (jzVar != null) {
            jSONObject.put("render_control_type", jzVar.qn());
        }
        jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.rb.rb.fxn().gff());
        jSONObject.put("sync_barrier_open", z ? 1 : 0);
        long j = hieVar.kg;
        if (j > 0) {
            jSONObject.put("enqueue_2_run_ts", hieVar.gff - j);
            jSONObject.put("run_2_connect_end_ts", hieVar.rb - hieVar.kg);
            jSONObject.put("connect_end_2_response_end_ts", hieVar.bh - hieVar.rb);
            jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - hieVar.bh);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    @WorkerThread
    @DungeonFlag
    public com.bytedance.sdk.openadsdk.hm.rb fxn(JSONObject jSONObject, String str, boolean z) {
        Object obj;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrEncryptV3 = null;
            if (!com.bytedance.sdk.openadsdk.core.settings.jq.fxn()) {
                return null;
            }
            com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
            hmVarKg.kg(str);
            if (com.bytedance.sdk.openadsdk.core.settings.rlu.jt().qn()) {
                hmVarKg.kg("_disable_retry", "1");
            }
            boolean z2 = true;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.bh bhVarJt = com.bytedance.sdk.openadsdk.core.settings.rlu.jt();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zFxn = bhVarJt.fxn(cryptDataScene);
                byte[] bArrRb = rb(jSONObject.toString());
                if (zFxn) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrRb);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        bArrEncryptV3 = (byte[]) obj;
                        uhw.kg(true);
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        uhw.kg(false);
                        uhw.fxn(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    hmVarKg.kg("Content-Encoding", "union_sdk_encode");
                    hmVarKg.kg("x-pgli18n", "4");
                    hmVarKg.fxn("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrRb);
                    if (bArrEncryptV3 != null) {
                        fxn(kg(), hmVarKg);
                        hmVarKg.fxn("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                try {
                    JSONObject jSONObjectFxn = com.bytedance.sdk.component.utils.fxn.fxn(jSONObject);
                    if (!gff(jSONObjectFxn)) {
                        jSONObjectFxn = jSONObject;
                    }
                    fxn(hm(jSONObjectFxn), hmVarKg);
                    hmVarKg.fxn(jSONObjectFxn.toString(), rmu.hm().ckl());
                } catch (OutOfMemoryError e) {
                    com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e.toString());
                    return new com.bytedance.sdk.openadsdk.hm.rb(false, -2, "encrypt_error", false);
                }
            }
            com.bytedance.sdk.component.sg.kg kgVarFxn = hmVarKg.fxn();
            boolean zRb = (kgVarFxn == null || !kgVarFxn.bh() || TextUtils.isEmpty(kgVarFxn.hm())) ? false : rb(new JSONObject(kgVarFxn.hm()));
            String strKg = "error unknown";
            int iFxn = kgVarFxn != null ? kgVarFxn.fxn() : 0;
            if (!zRb && iFxn == 200) {
                strKg = "server say not success";
            } else {
                if (kgVarFxn != null && kgVarFxn.kg() != null) {
                    strKg = kgVarFxn.kg();
                }
                z2 = false;
            }
            if (kgVarFxn == null) {
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("applog", str, -1, "response is null");
            } else if (!kgVarFxn.bh()) {
                com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("applog", str, iFxn, kgVarFxn.kg());
            }
            fxn(jSONObject, z);
            com.bytedance.sdk.openadsdk.hm.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.hm.fxn.fxn.fxn, zRb, iFxn, System.currentTimeMillis() - jCurrentTimeMillis);
            return new com.bytedance.sdk.openadsdk.hm.rb(zRb, iFxn, strKg, z2);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn("NetApiImpl", "uploadEvent error", th);
            return new com.bytedance.sdk.openadsdk.hm.rb(false, 509, "service_busy", false);
        }
    }

    private void fxn(Map<String, String> map, com.bytedance.sdk.component.sg.kg.hm hmVar) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    hmVar.kg(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", "ADD header exceptopn", e.getMessage());
                }
            }
        }
        try {
            hmVar.kg(Command.HTTP_HEADER_USER_AGENT, com.bytedance.sdk.openadsdk.utils.qhf.hm());
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", "ADD header exceptopn", e2.getMessage());
        }
    }

    private void fxn(JSONObject jSONObject, boolean z) throws Throwable {
        Object obj;
        if (jq.kg().je()) {
            try {
                jSONObject.getJSONObject(on.mm).put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "4562");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", "reportETEvent error", e.getMessage());
            }
            com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
            hmVarKg.kg(com.bytedance.sdk.openadsdk.utils.qhf.ums());
            byte[] bArrEncryptV3 = null;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.bh bhVarJt = com.bytedance.sdk.openadsdk.core.settings.rlu.jt();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean zFxn = bhVarJt.fxn(cryptDataScene);
                byte[] bArrRb = rb(jSONObject.toString());
                if (zFxn) {
                    Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(bArrRb);
                    if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        bArrEncryptV3 = (byte[]) obj;
                        uhw.kg(true);
                    } else {
                        int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                        uhw.kg(false);
                        uhw.fxn(1, cryptDataScene, iIntValue);
                    }
                }
                if (bArrEncryptV3 != null) {
                    hmVarKg.kg("Content-Encoding", "union_sdk_encode");
                    hmVarKg.kg("x-pgli18n", "4");
                    hmVarKg.fxn("application/octet-stream;tt-data=a", bArrEncryptV3);
                } else {
                    bArrEncryptV3 = PangleEncryptManager.encryptV3(bArrRb);
                    if (bArrEncryptV3 != null) {
                        fxn(kg(), hmVarKg);
                        hmVarKg.fxn("application/octet-stream;tt-data=a", bArrEncryptV3);
                    }
                }
            }
            if (bArrEncryptV3 == null) {
                JSONObject jSONObjectFxn = com.bytedance.sdk.component.utils.fxn.fxn(jSONObject);
                if (gff(jSONObjectFxn)) {
                    jSONObject = jSONObjectFxn;
                }
                fxn(hm(jSONObject), hmVarKg);
                hmVarKg.fxn(jSONObject.toString(), rmu.hm().ckl());
            }
            hmVarKg.fxn(7);
            hmVarKg.fxn("et_applog");
            hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jz.15
                public AnonymousClass15() {
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                    if (kgVar == null || !kgVar.bh()) {
                        return;
                    }
                    kgVar.hm();
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public void fxn(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObjectKg;
        if (com.bytedance.sdk.openadsdk.core.settings.jq.fxn() && (jSONObjectKg = kg(str, list, jSONObject, str2, str3)) != null) {
            com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
            String strHm = com.bytedance.sdk.openadsdk.utils.qhf.hm("/api/ad/union/dislike_event/");
            JSONObject jSONObjectFxn = fxn(PangleEncryptConstant.CryptDataScene.DISLIKE, jSONObjectKg);
            String string = jSONObjectFxn != null ? jSONObjectFxn.toString() : null;
            fxn(hmVarKg, jSONObjectFxn);
            hmVarKg.kg(strHm);
            hmVarKg.hm(string);
            hmVarKg.fxn(7);
            hmVarKg.fxn("dislike");
            com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.2
                public AnonymousClass2() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("dislike");
                    return fxnVar;
                }
            });
            hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jz.3
                final /* synthetic */ String fxn;

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$1 */
                public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("dislike");
                        return fxnVar;
                    }
                }

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$2 */
                public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public AnonymousClass2() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("dislike");
                        return fxnVar;
                    }
                }

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$3 */
                public class C01953 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public C01953() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("dislike");
                        return fxnVar;
                    }
                }

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$3$4 */
                public class AnonymousClass4 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public AnonymousClass4() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("dislike");
                        return fxnVar;
                    }
                }

                public AnonymousClass3(String strHm2) {
                    str = strHm2;
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                    if (kgVar == null) {
                        com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("dislike", str, -1, "response is null");
                        com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.3
                            public C01953() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("dislike");
                                return fxnVar;
                            }
                        });
                    } else if (kgVar.bh()) {
                        com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.1
                            public AnonymousClass1() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("dislike");
                                return fxnVar;
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.2
                            public AnonymousClass2() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("dislike");
                                return fxnVar;
                            }
                        });
                        com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("dislike", str, kgVar.fxn(), kgVar.kg());
                    }
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                    com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("dislike", str, -1, iOException != null ? iOException.getMessage() : AbstractJsonLexerKt.NULL);
                    if (gffVar != null) {
                        com.bytedance.sdk.openadsdk.utils.ums.fxn(gffVar.hm());
                    }
                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.3.4
                        public AnonymousClass4() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("dislike");
                            return fxnVar;
                        }
                    });
                }
            });
            try {
                String strOptString = new JSONObject(str).optString("cid", "");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("dislike", strOptString, (String) null, (String) null);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.dx.gff(e.getMessage(), new Object[0]);
            }
        }
    }

    private static JSONObject fxn(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.core.settings.rlu.jt().fxn(cryptDataScene)) {
            JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new bx(cryptDataScene));
            uhw.fxn(jSONObjectEncryptType4);
            return jSONObjectEncryptType4;
        }
        return com.bytedance.sdk.component.utils.fxn.fxn(jSONObject);
    }

    private JSONArray fxn(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private void fxn(iwp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
        fxnVar.fxn(-1, tw.fxn(-1));
        gffVar.fxn(-1);
        com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
    }

    public void fxn(iwp.kg kgVar) {
        kgVar.fxn(-1, tw.fxn(-1));
    }

    public static JSONObject fxn(AdSlot adSlot) throws JSONException {
        mve mveVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", rmu.hm().qhf());
            jSONObject.put("lmt", DeviceUtils.gff());
            jSONObject.put(GDPR.GDPR_STANDARD, jq.kg().hie());
            jSONObject.put("pa_consent", jq.kg().dgx());
            jSONObject.put("is_gdpr_user", rmu.hm().ij());
            if (adSlot != null && mve.fxn.containsKey(Integer.valueOf(adSlot.getCodeId())) && (mveVar = mve.fxn.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", mveVar.kg());
                jSONObject.put("lastbundle", mveVar.gff());
                jSONObject.put("lastclick", mveVar.hm());
                jSONObject.put("lastskip", mveVar.rb());
            }
            fxn(jSONObject, "data", kg(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void fxn(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject fxn(AdSlot adSlot, int i, com.bytedance.sdk.openadsdk.core.model.mve mveVar) throws JSONException {
        Object obj;
        Object obj2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put("creative_id", adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put("ext", adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (mveVar != null) {
                jSONObject.put("render_method", mveVar.jq);
                int i2 = mveVar.jq;
                if (i2 == 1) {
                    fxn(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i2 == 2) {
                    fxn(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                fxn(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", kg(adSlot.getCodeId()));
            jSONObject.put("ugen_ptpl_ids", gff(adSlot.getCodeId()));
            jSONObject.put("ptpl_ids_v3", gff(adSlot.getCodeId() + "_v3"));
            jSONObject.put("pos", AdSlot.getPosition(i));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (i == 1 || i == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            if (mveVar != null && (obj2 = mveVar.f20141sg) != null) {
                jSONObject.put("session_params", obj2);
            }
            if (mveVar != null && (obj = mveVar.tw) != null) {
                jSONObject.put("common_params", obj);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i == 7 || i == 8) {
                adCount = 1;
            }
            if (mveVar != null && mveVar.rb != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject3.put("type", adSlot.getBannerType());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void fxn(JSONObject jSONObject, String str, int i, int i2) throws JSONException {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void fxn(JSONObject jSONObject, String str, float f, float f2) throws JSONException {
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f);
            jSONObject2.put("height", (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public void fxn(JSONObject jSONObject, iwp.kg kgVar) {
        if (!com.bytedance.sdk.openadsdk.core.settings.jq.fxn()) {
            if (kgVar != null) {
                kgVar.fxn(1000, "Ad request is temporarily paused, Please contact your AM");
            }
        } else {
            if (jSONObject == null || kgVar == null) {
                return;
            }
            JSONObject jSONObjectFxn = fxn(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
            com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
            try {
                hmVarKg.kg(com.bytedance.sdk.openadsdk.tw.hm.fxn(hmVarKg, com.bytedance.sdk.openadsdk.utils.qhf.hm("/api/ad/union/sdk/reward_video/reward/")));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e.getMessage());
            }
            fxn(hmVarKg, jSONObjectFxn);
            hmVarKg.hm(jSONObjectFxn != null ? jSONObjectFxn.toString() : "");
            hmVarKg.fxn(10);
            hmVarKg.fxn("reward");
            com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.4
                public AnonymousClass4() {
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("reward");
                    return fxnVar;
                }
            });
            hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jz.5
                final /* synthetic */ iwp.kg fxn;

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$1 */
                public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public AnonymousClass1() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("reward");
                        return fxnVar;
                    }
                }

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$2 */
                public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public AnonymousClass2() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("reward");
                        return fxnVar;
                    }
                }

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$3 */
                public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public AnonymousClass3() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("reward");
                        return fxnVar;
                    }
                }

                /* renamed from: com.bytedance.sdk.openadsdk.core.jz$5$4 */
                public class AnonymousClass4 implements com.bytedance.sdk.openadsdk.rmu.hm {
                    public AnonymousClass4() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("reward");
                        return fxnVar;
                    }
                }

                public AnonymousClass5(iwp.kg kgVar2) {
                    kgVar = kgVar2;
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar2) {
                    kg kgVarFxn;
                    int i;
                    if (kgVar2 == null) {
                        com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.3
                            public AnonymousClass3() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("reward");
                                return fxnVar;
                            }
                        });
                        com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("reward", gffVar.hm(), -1, "response is null");
                        jz.this.fxn(kgVar);
                        return;
                    }
                    if (!kgVar2.bh() || TextUtils.isEmpty(kgVar2.hm())) {
                        String strFxn = tw.fxn(-2);
                        int iFxn = kgVar2.fxn();
                        if (!kgVar2.bh() && !TextUtils.isEmpty(kgVar2.kg())) {
                            strFxn = kgVar2.kg();
                        }
                        kgVar.fxn(iFxn, strFxn);
                        com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.2
                            public AnonymousClass2() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("reward");
                                return fxnVar;
                            }
                        });
                        if (kgVar2.bh()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("reward", gffVar.hm(), iFxn, strFxn);
                        return;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject(kgVar2.hm());
                        String strKg = jz.kg(jSONObject2.optInt("cypher", -1), jSONObject2.optString(PglCryptUtils.KEY_MESSAGE));
                        if (!TextUtils.isEmpty(strKg)) {
                            try {
                                jSONObject2 = new JSONObject(strKg);
                            } catch (Throwable unused) {
                            }
                        }
                        kgVarFxn = kg.fxn(jSONObject2);
                        i = kgVarFxn.fxn;
                    } catch (JSONException e2) {
                        com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", e2.getMessage());
                        jz.this.fxn(kgVar);
                    }
                    if (i != 20000) {
                        kgVar.fxn(i, tw.fxn(i));
                    } else if (kgVarFxn.gff == null) {
                        jz.this.fxn(kgVar);
                    } else {
                        kgVar.fxn(kgVarFxn);
                        com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.1
                            public AnonymousClass1() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.rmu.hm
                            public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                                com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                fxnVar.kg("reward");
                                return fxnVar;
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.component.sg.fxn.fxn
                public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                    String message;
                    if (iOException != null) {
                        message = iOException.getMessage();
                    } else {
                        message = "";
                    }
                    kgVar.fxn(-2, message);
                    if (gffVar != null) {
                        String strHm = gffVar.hm();
                        com.bytedance.sdk.openadsdk.utils.ums.fxn(strHm);
                        com.bytedance.sdk.openadsdk.ckl.fxn.rb.fxn("reward", strHm, -1, message);
                    }
                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.jz.5.4
                        public AnonymousClass4() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("reward");
                            return fxnVar;
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public JSONObject fxn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
            String strOptString2 = jSONObject.optString("auction_price", "");
            String strKg = kg(iOptInt, strOptString);
            if (TextUtils.isEmpty(strKg)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(strKg);
            try {
                jSONObject2.put("auction_price", strOptString2);
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private void fxn(com.bytedance.sdk.component.sg.kg.hm hmVar, JSONObject jSONObject) {
        try {
            if (gff(jSONObject) && jSONObject.optInt("cypher") == 4) {
                hmVar.kg("x-pgli18n", "4");
                hmVar.kg("Content-Type", "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxn() {
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarFxn = null;
        if (!com.bytedance.sdk.openadsdk.core.settings.jq.fxn()) {
            return null;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tpl_fetch_model", "date", 0L);
        String strRz = rmu.hm().rz();
        String strKg = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("tpl_fetch_model", on.om, "");
        if (jCurrentTimeMillis <= rmu.hm().bx() && jCurrentTimeMillis >= 0 && TextUtils.equals(strRz, strKg)) {
            String strKg2 = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("tpl_fetch_model", "model", "");
            try {
                if (!TextUtils.isEmpty(strKg2)) {
                    return com.bytedance.sdk.component.adexpress.fxn.gff.fxn.rb(strKg2);
                }
            } catch (Exception unused) {
            }
        }
        try {
            com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
            String strFxn = com.bytedance.sdk.openadsdk.tw.hm.fxn(kgVarGff, strRz);
            kgVarGff.kg(strFxn);
            com.bytedance.sdk.component.sg.kg kgVarFxn = kgVarGff.fxn();
            if (kgVarFxn == null || !kgVarFxn.bh()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(kgVarFxn.hm());
            jSONObject.put("template_fetch_url", strFxn);
            fxnVarFxn = com.bytedance.sdk.component.adexpress.fxn.gff.fxn.fxn(jSONObject);
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tpl_fetch_model", "model", jSONObject.toString());
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tpl_fetch_model", on.om, strRz);
            return fxnVarFxn;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("NetApiImpl", th.getMessage());
            return fxnVarFxn;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public void fxn(String str) {
        com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
        kgVarGff.kg(str);
        kgVarGff.fxn("upload_bidding");
        kgVarGff.fxn(7);
        kgVarGff.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jz.6
            public AnonymousClass6() {
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                kgVar.hm();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.iwp
    public void fxn(JSONObject jSONObject, String str) throws JSONException {
        com.bytedance.sdk.component.sg.kg.hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
        hmVarKg.kg(str);
        Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
        hmVarKg.kg("cypher", (String) pairGenerateRequestHeader.first);
        hmVarKg.kg("transfer-param", (String) pairGenerateRequestHeader.second);
        hmVarKg.kg("x-pangle-target-idc", rmu.hm().vkm());
        hmVarKg.fxn(jSONObject);
        hmVarKg.fxn(5);
        hmVarKg.fxn("apm_pv");
        hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jz.7
            public AnonymousClass7() {
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
                kgVar.hm();
            }
        });
    }
}
