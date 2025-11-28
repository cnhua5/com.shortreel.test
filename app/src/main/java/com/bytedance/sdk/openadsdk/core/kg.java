package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.mvp.fxn.kg;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {

    /* renamed from: com.bytedance.sdk.openadsdk.core.kg$1 */
    public static class AnonymousClass1 implements com.bytedance.sdk.openadsdk.ckl.kg {
        final /* synthetic */ ArrayList fxn;

        public AnonymousClass1(ArrayList arrayList) {
            arrayList = arrayList;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("material_error", arrayList.size());
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fxn fxnVar = (fxn) it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("cid", fxnVar.fxn);
                jSONObject2.put("error_msg", fxnVar.kg);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("error_cid_list", jSONArray);
            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("multiple_ads_parsing_error").kg(jSONObject.toString());
        }
    }

    public static class fxn {
        public String fxn;
        public int kg;

        public fxn(String str, int i) {
            this.fxn = str;
            this.kg = i;
        }
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.bh bh(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.bh bhVar = new com.bytedance.sdk.openadsdk.core.model.bh();
        bhVar.kg(jSONObject.optString("app_name"));
        bhVar.gff(jSONObject.optString("package_name"));
        bhVar.fxn(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        bhVar.fxn(jSONObject.optDouble("score", -1.0d));
        bhVar.fxn(jSONObject.optInt("comment_num", -1));
        bhVar.kg(jSONObject.optInt("app_size", 0));
        bhVar.hm(jSONObject.optString("app_category"));
        return bhVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.rlu dgx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.rlu rluVar = new com.bytedance.sdk.openadsdk.core.model.rlu();
        rluVar.fxn(jSONObject.optString("deeplink_url"));
        rluVar.kg(jSONObject.optString("fallback_url"));
        rluVar.fxn(jSONObject.optInt("fallback_type"));
        return rluVar;
    }

    private static boolean fxn(int i) {
        return i == 2 || i == 3 || i == 8;
    }

    private static com.bytedance.sdk.openadsdk.core.dgx.tw.fxn gff(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.dgx.tw.fxn();
        fxnVar.fxn(jSONObject.optString("id"));
        fxnVar.kg(jSONObject.optString("md5"));
        fxnVar.gff(jSONObject.optString("url"));
        return fxnVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.zu hie(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.zu zuVar = new com.bytedance.sdk.openadsdk.core.model.zu();
        zuVar.fxn(jSONObject.optInt("if_send_click", 0));
        return zuVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.sg hm(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("splash_clickarea", 2);
        int iOptInt2 = jSONObject.optInt("splash_layout_id", 1);
        long jOptLong = jSONObject.optLong("load_wait_time", 0L);
        long j = jOptLong >= 0 ? jOptLong : 0L;
        int iOptInt3 = jSONObject.optInt("skip_time", -1);
        com.bytedance.sdk.openadsdk.core.model.sg sgVar = new com.bytedance.sdk.openadsdk.core.model.sg();
        sgVar.kg(iOptInt);
        sgVar.gff(iOptInt2);
        sgVar.fxn(j);
        sgVar.fxn(iOptInt3);
        return sgVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.tw jq(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.tw twVar = new com.bytedance.sdk.openadsdk.core.model.tw();
        if (jSONObject == null) {
            twVar.gff(0);
            twVar.hm(0);
            twVar.kg(new ArrayList());
            twVar.rb(0);
            twVar.fxn(new ArrayList());
            twVar.kg(0);
            twVar.fxn(0);
            return twVar;
        }
        twVar.gff(jSONObject.optInt("interceptor_x", 0));
        twVar.hm(jSONObject.optInt("interceptor_y", 0));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
            }
        }
        twVar.kg(arrayList);
        twVar.rb(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
            }
        }
        twVar.fxn(arrayList2);
        twVar.kg(jSONObject.optInt("boc_index", 0));
        twVar.fxn(jSONObject.optInt("is_act", 0));
        return twVar;
    }

    public static AdSlot kg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", AudioStats.AUDIO_AMPLITUDE_NONE);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", AudioStats.AUDIO_AMPLITUDE_NONE);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int iOptInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String strOptString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setNativeAdType(iOptInt5).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(strOptString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    private static Map<String, Object> mvp(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    private static FilterWord rb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    FilterWord filterWordRb = rb(jSONArrayOptJSONArray.optJSONObject(i));
                    if (filterWordRb != null && filterWordRb.isValid()) {
                        filterWord.addOption(filterWordRb);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.ums sg(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.ums umsVar = new com.bytedance.sdk.openadsdk.core.model.ums();
        if (jSONObject == null) {
            umsVar.fxn(10L);
            umsVar.kg(20L);
            umsVar.gff(10L);
            umsVar.hm(20L);
            umsVar.fxn("");
            return umsVar;
        }
        umsVar.fxn(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        umsVar.kg(jSONObject.optLong("straight_lp_showtime", 20L));
        umsVar.gff(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        umsVar.hm(jSONObject.optLong("straight_agg_showtime", 20L));
        umsVar.fxn(jSONObject.optString("loading_text", ""));
        return umsVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.ud tw(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.ud udVar = new com.bytedance.sdk.openadsdk.core.model.ud();
        if (jSONObject == null) {
            udVar.hm(5);
            udVar.rb(30);
            udVar.bh(70);
            udVar.sg(1);
            udVar.tw(com.bytedance.sdk.openadsdk.core.model.ud.fxn);
            udVar.gff(0);
            udVar.kg(0);
            udVar.fxn(3);
            return udVar;
        }
        udVar.hm(jSONObject.optInt("ceiling_time", 5));
        udVar.rb(jSONObject.optInt("ceiling_ratio", 30));
        udVar.bh(jSONObject.optInt("expand_ratio", 70));
        udVar.sg(jSONObject.optInt("back_type", 1));
        udVar.tw(jSONObject.optInt("boc_return_type", com.bytedance.sdk.openadsdk.core.model.ud.fxn));
        udVar.gff(jSONObject.optInt("pre_render_status", 0));
        udVar.kg(jSONObject.optInt("pre_render_use_gecko", 0));
        udVar.fxn(jSONObject.optInt("pre_render_add_type", 3));
        return udVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [android.util.Pair<com.bytedance.sdk.openadsdk.core.model.fxn, java.util.ArrayList<java.lang.Integer>>] */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.fxn, ArrayList<Integer>> fxn(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.mve mveVar) {
        ?? r17;
        com.bytedance.sdk.openadsdk.core.model.jz jzVar;
        com.bytedance.sdk.openadsdk.core.model.jz jzVar2;
        com.bytedance.sdk.openadsdk.core.model.jz jzVar3 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.model.fxn();
            fxnVar.fxn(jSONObject.optString("request_id"));
            fxnVar.fxn(jSONObject.optInt("ret"));
            fxnVar.kg(jSONObject.optInt("multi_ad_style", 0));
            fxnVar.kg(jSONObject.optString(PglCryptUtils.KEY_MESSAGE));
            String strOptString = jSONObject.optString("gdid_encrypted");
            fxnVar.fxn(com.bytedance.sdk.openadsdk.core.model.iwp.fxn(jSONObject.optJSONObject("loop_config")));
            String strOptString2 = jSONObject.optString("auction_price");
            if (fxnVar.gff() != 0) {
                return null;
            }
            fxnVar.fxn(com.bytedance.sdk.openadsdk.core.model.uhw.fxn(jSONObject.optString("multi_ad_config")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                jSONArrayOptJSONArray.length();
                int i = 0;
                ArrayList arrayList2 = fxnVar.hie() ? new ArrayList() : null;
                while (i < jSONArrayOptJSONArray.length()) {
                    com.bytedance.sdk.openadsdk.core.model.jz jzVarFxn = fxn(jSONArrayOptJSONArray.optJSONObject(i), adSlot, mveVar, fxnVar, i);
                    ?? r9 = arrayList2;
                    if (!fxnVar.hie()) {
                        r9 = jzVar3;
                    }
                    int iFxn = fxn(jzVarFxn);
                    if (iFxn != 200) {
                        if (jzVarFxn != null) {
                            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVarFxn, com.bytedance.sdk.openadsdk.utils.qhf.gff(jzVarFxn.va()), iFxn);
                        } else {
                            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar3, "", iFxn);
                        }
                        arrayList.add(Integer.valueOf(iFxn));
                        if (r9 == 0 || jzVarFxn == null) {
                            jzVar2 = jzVar3;
                        } else {
                            jzVar = jzVar3;
                            try {
                                r9.add(new fxn(jzVarFxn.ei(), iFxn));
                                jzVar2 = jzVar;
                            } catch (Throwable th) {
                                th = th;
                                r17 = jzVar;
                                com.bytedance.sdk.component.utils.dx.gff("TTAD.AdInfoFactory", th.getMessage());
                                return r17;
                            }
                        }
                        if (jzVarFxn != null && (jzVarFxn.fe() == 39 || jzVarFxn.fe() == 41)) {
                            fxnVar.kg(0);
                        }
                        jSONArrayOptJSONArray.remove(i);
                        i--;
                    } else {
                        jzVar2 = jzVar3;
                        jzVarFxn.zu(strOptString2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            jzVarFxn.jq(strOptString);
                        }
                        fxnVar.fxn(jzVarFxn);
                    }
                    i++;
                    jzVar3 = jzVar2;
                    arrayList2 = r9;
                }
                jzVar = jzVar3;
                List<com.bytedance.sdk.openadsdk.core.model.jz> listHm = fxnVar.hm();
                fxn(listHm, fxnVar);
                if (listHm != null) {
                    if (fxnVar.hie() && listHm.size() == 1) {
                        fxnVar.kg(0);
                        com.bytedance.sdk.openadsdk.core.model.jz jzVar4 = listHm.get(0);
                        if (jzVar4 != null) {
                            jzVar4.tw(false);
                        }
                    }
                    int size = listHm.size();
                    jSONObject.put("creatives", jSONArrayOptJSONArray);
                    for (int i2 = 0; i2 < size; i2++) {
                        com.bytedance.sdk.openadsdk.core.model.jz jzVar5 = listHm.get(i2);
                        if (jzVar5 != null) {
                            if (i2 > 0) {
                                jzVar5.sx();
                            }
                            jzVar5.ils(jSONObject.toString());
                        }
                    }
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    fxn((ArrayList<fxn>) arrayList2);
                }
            } else {
                jzVar = null;
            }
            return new Pair<>(fxnVar, arrayList);
        } catch (Throwable th2) {
            th = th2;
            r17 = jzVar3;
        }
    }

    private static int gff(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        int iFxn;
        String strGff = com.bytedance.sdk.openadsdk.utils.qhf.gff(jzVar.va());
        if (jzVar.bc() == 0) {
            iFxn = fxn(jzVar.vd());
            if (iFxn != 200) {
                com.bytedance.sdk.openadsdk.hm.gff.gff(jzVar, strGff, iFxn);
                return iFxn;
            }
        } else {
            iFxn = 200;
        }
        int iLu = jzVar.lu();
        if (iLu != 2 && iLu != 3) {
            if (iLu == 4) {
                int iFxn2 = fxn(jzVar.bz());
                if (iFxn2 != 200) {
                    com.bytedance.sdk.openadsdk.hm.gff.gff(jzVar, strGff, iFxn2);
                }
                return iFxn2;
            }
            if (iLu != 8) {
                return iFxn;
            }
        }
        if (!hm(jzVar) || !TextUtils.isEmpty(jzVar.rhk())) {
            return iFxn;
        }
        com.bytedance.sdk.openadsdk.hm.gff.gff(jzVar, strGff, 406);
        return 406;
    }

    private static boolean hm(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        return (jzVar.ew() || jzVar.xa()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int kg(com.bytedance.sdk.openadsdk.core.model.jz r8) {
        /*
            int r0 = r8.va()
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.qhf.gff(r0)
            int r1 = r8.bc()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != 0) goto L1c
            com.bytedance.sdk.openadsdk.core.model.rlu r1 = r8.vd()
            int r1 = fxn(r1)
            com.bytedance.sdk.openadsdk.hm.gff.gff(r8, r0, r1)
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r3 = r8.lu()
            r4 = 2
            r5 = 406(0x196, float:5.69E-43)
            r6 = 417(0x1a1, float:5.84E-43)
            r7 = 407(0x197, float:5.7E-43)
            if (r3 == r4) goto L79
            r4 = 3
            if (r3 == r4) goto L79
            r4 = 4
            if (r3 == r4) goto L35
            r4 = 8
            if (r3 == r4) goto L79
            goto L8d
        L35:
            com.bytedance.sdk.openadsdk.core.model.bh r3 = r8.bz()
            if (r3 != 0) goto L40
            com.bytedance.sdk.openadsdk.hm.gff.gff(r8, r0, r7)
            r1 = r7
            goto L8d
        L40:
            java.lang.String r4 = r3.gff()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            java.lang.String r4 = r3.fxn()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            com.bytedance.sdk.openadsdk.hm.gff.gff(r8, r0, r6)
            r1 = r6
            goto L8d
        L59:
            java.lang.String r4 = r3.gff()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L69
            r1 = 416(0x1a0, float:5.83E-43)
            com.bytedance.sdk.openadsdk.hm.gff.gff(r8, r0, r1)
            goto L8d
        L69:
            java.lang.String r3 = r3.fxn()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            r1 = 408(0x198, float:5.72E-43)
            com.bytedance.sdk.openadsdk.hm.gff.gff(r8, r0, r1)
            goto L8d
        L79:
            boolean r3 = hm(r8)
            if (r3 == 0) goto L8d
            java.lang.String r3 = r8.rhk()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            com.bytedance.sdk.openadsdk.hm.gff.gff(r8, r0, r5)
            r1 = r5
        L8d:
            if (r1 == r6) goto L9a
            if (r1 == r7) goto L9a
            if (r1 != r5) goto L94
            goto L9a
        L94:
            if (r1 == r2) goto L99
            com.bytedance.sdk.openadsdk.hm.gff.kg(r8, r0, r1)
        L99:
            return r2
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.kg.kg(com.bytedance.sdk.openadsdk.core.model.jz):int");
    }

    private static void fxn(List<com.bytedance.sdk.openadsdk.core.model.jz> list, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = list.get(0);
        if (!fxnVar.hie() || jzVar == null || !jzVar.itd() || com.bytedance.sdk.openadsdk.utils.qhf.ax() == 0) {
            return;
        }
        fxnVar.kg(0);
        jzVar.tw(false);
    }

    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.jz fxn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return fxn(jSONObject, null, null, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:422:0x06a2 A[PHI: r0
  0x06a2: PHI (r0v86 int) = (r0v85 int), (r0v136 int) binds: [B:415:0x068e, B:420:0x069f] A[DONT_GENERATE, DONT_INLINE]] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.openadsdk.core.model.jz fxn(org.json.JSONObject r17, com.bytedance.sdk.openadsdk.AdSlot r18, com.bytedance.sdk.openadsdk.core.model.mve r19, com.bytedance.sdk.openadsdk.core.model.fxn r20, int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2085
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.kg.fxn(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.mve, com.bytedance.sdk.openadsdk.core.model.fxn, int):com.bytedance.sdk.openadsdk.core.model.jz");
    }

    private static void fxn(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("iv_skip_time", -1);
            int iOptInt2 = jSONObject.optInt("rv_skip_time", -1);
            if (iOptInt != -1) {
                jzVar.kwc(iOptInt);
            }
            if (iOptInt2 != -1) {
                jzVar.fqt(iOptInt2);
            }
        }
    }

    private static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, -1);
            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.mvp.fxn, kg.fxn> fxn(String str, int i, int i2) {
        int iGff;
        int iRb;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i2 == 1 || i2 == 5) {
            iGff = 0;
            iRb = 0;
        } else {
            iGff = wc.gff(rmu.fxn());
            iRb = wc.rb(rmu.fxn());
            if (i == 2) {
                iRb = iGff;
                iGff = iRb;
            }
        }
        com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb rbVar = new com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb(rmu.fxn(), iGff, iRb);
        return new Pair<>(rbVar.fxn(str, (File) null, new ArrayList()), rbVar.bh);
    }

    private static void fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        fxnVar.fxn(jzVar);
        if (!fxn(jzVar.lu())) {
            jzVar.ke(2);
        }
        jzVar.dgx(1);
        jzVar.fxn(fxnVar);
        if (!TextUtils.isEmpty(fxnVar.hm())) {
            jzVar.dx(fxnVar.hm());
        }
        if (!TextUtils.isEmpty(fxnVar.rb())) {
            jzVar.ums(fxnVar.rb());
        }
        jzVar.je(fxnVar.bh());
        jzVar.fxn((com.bytedance.sdk.openadsdk.core.model.bh) null);
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = jzVar.zc();
        if (kgVarZc == null) {
            kgVarZc = new com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg();
        }
        kgVarZc.gff(fxnVar.sg());
        kgVarZc.fxn(fxnVar.tw());
        kgVarZc.bh((String) null);
        kgVarZc.kg((String) null);
        kgVarZc.hm((String) null);
        jzVar.fxn(kgVarZc);
        if (fxnVar.kg() != null && !TextUtils.isEmpty(fxnVar.kg().rb())) {
            com.bytedance.sdk.openadsdk.core.model.je jeVar = new com.bytedance.sdk.openadsdk.core.model.je();
            jeVar.fxn(fxnVar.kg().rb());
            jeVar.fxn(fxnVar.kg().kg());
            jeVar.kg(fxnVar.kg().gff());
            jzVar.fxn(jeVar);
            return;
        }
        if (jzVar.ib() == null) {
            com.bytedance.sdk.openadsdk.core.model.je jeVar2 = new com.bytedance.sdk.openadsdk.core.model.je();
            jeVar2.fxn("https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/static/images/2023620white.jpeg");
            jeVar2.fxn(98);
            jeVar2.kg(98);
            jzVar.fxn(jeVar2);
        }
    }

    @Nullable
    private static com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg fxn(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.jz jzVar, boolean z) {
        int iOptInt;
        if (jSONObject == null) {
            return null;
        }
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar = new com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg();
        kgVar.kg(jSONObject.optInt("cover_height"));
        kgVar.gff(jSONObject.optInt("cover_width"));
        kgVar.fxn(jSONObject.optString(IVideoEventLogger.LOG_CALLBCK_RESOLUTION));
        kgVar.fxn(jSONObject.optLong("size"));
        double dOptDouble = jSONObject.optDouble("video_duration", AudioStats.AUDIO_AMPLITUDE_NONE);
        kgVar.fxn(dOptDouble);
        int i = 1;
        int iOptInt2 = jSONObject.optInt("replay_time", 1);
        if (dOptDouble <= 15.0d && jzVar.qn() != 1 && com.bytedance.sdk.openadsdk.core.model.jz.rb(jzVar)) {
            i = iOptInt2;
        }
        kgVar.hie(i);
        kgVar.kg(jSONObject.optString("cover_url"));
        kgVar.gff(jSONObject.optString("video_url"));
        kgVar.hm(jSONObject.optString("endcard"));
        kgVar.rb(jSONObject.optString("playable_download_url"));
        kgVar.bh(jSONObject.optString(BarrageMaskInfo.KEY_MASK_FILE_HASH));
        kgVar.tw(jSONObject.optInt("if_playable_loading_show", 0));
        kgVar.jq(jSONObject.optInt("remove_loading_page_type", 0));
        kgVar.fxn(jSONObject.optInt("fallback_endcard_judge", 0));
        kgVar.rb(jSONObject.optInt("video_preload_size", 307200));
        kgVar.bh(jSONObject.optInt("reward_video_cached_type", 0));
        kgVar.sg(jSONObject.optInt("execute_cached_type", 0));
        if (z) {
            iOptInt = jSONObject.optInt("endcard_render", 0);
        } else {
            iOptInt = jSONObject.optInt("endcard_render", -1);
        }
        kgVar.hm(iOptInt);
        return kgVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int fxn(com.bytedance.sdk.openadsdk.core.model.jz r5) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            r1 = 0
            if (r5 != 0) goto Lb
            java.lang.String r5 = ""
            com.bytedance.sdk.openadsdk.hm.gff.gff(r1, r5, r0)
            return r0
        Lb:
            int r2 = r5.va()
            java.lang.String r2 = com.bytedance.sdk.openadsdk.utils.qhf.gff(r2)
            java.lang.String r3 = r5.gq()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Lbd
            java.lang.String r3 = r5.gq()
            int r3 = r3.length()
            r4 = 1
            if (r3 > r4) goto L2a
            goto Lbd
        L2a:
            boolean r3 = r5.xa()
            if (r3 == 0) goto L64
            int r3 = r5.va()
            if (r3 >= 0) goto L47
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.rrd()
            if (r3 == 0) goto L44
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.rrd()
            r3.getDurationSlotType()
            goto L47
        L44:
            r5.md()
        L47:
            boolean r3 = r5.obr()
            if (r3 == 0) goto L4f
            java.lang.String r2 = "fullscreen_interstitial_ad"
        L4f:
            java.lang.String r3 = r5.vt()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L5f
            java.lang.String r3 = "load_html_fail"
            com.bytedance.sdk.openadsdk.hm.gff.kg(r5, r2, r3, r1)
            return r0
        L5f:
            java.lang.String r0 = "load_html_success"
            com.bytedance.sdk.openadsdk.hm.gff.kg(r5, r2, r0, r1)
        L64:
            int r0 = r5.bc()
            if (r0 != 0) goto La9
            int r0 = r5.pfi()
            r1 = 2
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto L9b
            r1 = 3
            if (r0 == r1) goto L9b
            r1 = 4
            if (r0 == r1) goto L9b
            r1 = 5
            if (r0 == r1) goto L89
            r1 = 15
            if (r0 == r1) goto L89
            r1 = 16
            if (r0 == r1) goto L9b
            r1 = 50
            if (r0 == r1) goto L89
            goto La9
        L89:
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg r0 = r5.zc()
            boolean r1 = r5.ew()
            int r0 = fxn(r0, r1)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.hm.gff.gff(r5, r2, r0)
            return r0
        L9b:
            java.util.List r0 = r5.mq()
            int r0 = fxn(r0)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.hm.gff.gff(r5, r2, r0)
            return r0
        La9:
            com.bytedance.sdk.openadsdk.core.settings.bh r0 = com.bytedance.sdk.openadsdk.core.settings.rlu.jt()
            boolean r0 = r0.lz()
            if (r0 == 0) goto Lb8
            int r5 = gff(r5)
            return r5
        Lb8:
            int r5 = kg(r5)
            return r5
        Lbd:
            r0 = 402(0x192, float:5.63E-43)
            com.bytedance.sdk.openadsdk.hm.gff.gff(r5, r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.kg.fxn(com.bytedance.sdk.openadsdk.core.model.jz):int");
    }

    private static int fxn(com.bytedance.sdk.openadsdk.core.model.rlu rluVar) {
        if (rluVar == null) {
            return 200;
        }
        if (TextUtils.isEmpty(rluVar.fxn())) {
            return 403;
        }
        if (TextUtils.isEmpty(rluVar.kg())) {
            return 404;
        }
        return (rluVar.gff() == 1 || rluVar.gff() == 2) ? 200 : 405;
    }

    private static int fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar, boolean z) {
        if (kgVar == null) {
            return 413;
        }
        if (TextUtils.isEmpty(kgVar.dgx())) {
            return 414;
        }
        return (z || !TextUtils.isEmpty(kgVar.hie())) ? 200 : 415;
    }

    private static int fxn(com.bytedance.sdk.openadsdk.core.model.bh bhVar) {
        if (bhVar == null) {
            return 407;
        }
        if (TextUtils.isEmpty(bhVar.fxn())) {
            return 408;
        }
        return TextUtils.isEmpty(bhVar.gff()) ? 416 : 200;
    }

    private static int fxn(List<com.bytedance.sdk.openadsdk.core.model.je> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (com.bytedance.sdk.openadsdk.core.model.je jeVar : list) {
            if (jeVar == null) {
                return 411;
            }
            if (TextUtils.isEmpty(jeVar.fxn())) {
                return 412;
            }
        }
        return 200;
    }

    private static void fxn(ArrayList<fxn> arrayList) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("multiple_ads_parsing_error", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.core.kg.1
            final /* synthetic */ ArrayList fxn;

            public AnonymousClass1(ArrayList arrayList2) {
                arrayList = arrayList2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    fxn fxnVar = (fxn) it.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cid", fxnVar.fxn);
                    jSONObject2.put("error_msg", fxnVar.kg);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("multiple_ads_parsing_error").kg(jSONObject.toString());
            }
        });
    }
}
