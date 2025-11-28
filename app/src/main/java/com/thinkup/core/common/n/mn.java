package com.thinkup.core.common.n;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.alex.AlexMaxConst;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUCustomContentResult;
import com.thinkup.core.basead.adx.api.ITUAdxHandler;
import com.thinkup.core.o0.n0;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mn extends TUAdInfo {
    private String m0;
    private Map<String, Object> m0m;
    private int mo;
    private double moo;
    private Double no;
    private TUBaseAdAdapter o;
    private double om;
    private String on;
    private Map<String, Object> ono;
    private int m = -1;
    private String n = "";
    private int o0 = -1;
    private double oo = AudioStats.AUDIO_AMPLITUDE_NONE;
    private int mm = 0;
    private String mn = "";
    private Double n0 = Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
    private String nm = "";
    private String nn = "";
    private String o00 = "";
    private String o0o = "";
    private String o0m = "unknow";
    private String o0n = AndroidInitializeBoldSDK.MSG_NETWORK;
    private String oo0 = "";
    private int ooo = 1;
    private int oom = 0;
    private String oon = "";
    private String om0 = "";
    private int omo = 0;
    private String omm = "";
    private String omn = "";
    private Map<String, Object> on0 = null;
    private String onm = "";
    private int onn = 0;
    private String m00 = "";
    private int m0o = 0;
    private int m0n = 1;
    private String mo0 = "";
    private ITUAdxHandler mom = null;
    private int mon = -1;
    private String mm0 = "";
    private String mmm = "";
    private String mmn = "";
    private Map<String, String> mmo = new HashMap();
    private String mn0 = "";
    private TUCustomContentResult mnm = null;
    private int mno = 0;

    /* renamed from: com.thinkup.core.common.n.mn$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] o;

        static {
            int[] iArr = new int[TUAdConst.CURRENCY.values().length];
            o = iArr;
            try {
                iArr[TUAdConst.CURRENCY.RMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                o[TUAdConst.CURRENCY.RMB_CENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                o[TUAdConst.CURRENCY.USD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m(com.thinkup.core.common.n.mn r3, com.thinkup.core.common.on.n0 r4, int r5) {
        /*
            double r0 = r4.o00()
            r3.oo = r0
            double r0 = r4.o0o()
            r3.om = r0
            int r0 = r4.mo0()
            r1 = 1
            if (r0 == r1) goto L14
            return
        L14:
            com.thinkup.core.common.on.omo r0 = r4.o0o0()
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L4f
            r2 = 3
            if (r5 == 0) goto L42
            if (r5 == r1) goto L3d
            r1 = 2
            if (r5 == r1) goto L38
            if (r5 == r2) goto L33
            r1 = 4
            if (r5 == r1) goto L2e
            r1 = 5
            if (r5 == r1) goto L42
            goto L4f
        L2e:
            int r5 = r0.on
            if (r5 != r2) goto L4f
            goto L46
        L33:
            int r5 = r0.om
            if (r5 != r2) goto L4f
            goto L46
        L38:
            int r5 = r0.oo
            if (r5 != r2) goto L4f
            goto L46
        L3d:
            int r5 = r0.o0
            if (r5 != r2) goto L4f
            goto L46
        L42:
            int r5 = r0.m0
            if (r5 != r2) goto L4f
        L46:
            r4.mon()
            r0 = 0
            r3.oo = r0
            r3.om = r0
        L4f:
            r4.mon()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n.mn.m(com.thinkup.core.common.n.mn, com.thinkup.core.common.on.n0, int):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.thinkup.core.common.n.mn o(com.thinkup.core.common.n.mn r8, com.thinkup.core.common.on.n0 r9, int r10) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n.mn.o(com.thinkup.core.common.n.mn, com.thinkup.core.common.on.n0, int):com.thinkup.core.common.n.mn");
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getABTestId() {
        return this.m0o;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getAdNetworkType() {
        return this.o0n;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getAdSourceAdType() {
        return this.mon;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getAdSourceCustomExt() {
        return this.mm0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getAdsourceId() {
        return this.n;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getAdsourceIndex() {
        return this.o0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final ITUAdxHandler getAdxHandler() {
        return this.mom;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final double getBidFloor() {
        return this.moo;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getBidType() {
        return this.mno;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getChannel() {
        return this.omn;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getCountry() {
        return this.nn;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getCurrency() {
        return this.nm;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final TUCustomContentResult getCustomContentResult() {
        return this.mnm;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getCustomRule() {
        return this.on0 != null ? new JSONObject(this.on0).toString() : "";
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getDismissType() {
        return this.onn;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final double getEcpm() {
        return this.oo;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getEcpmLevel() {
        return this.ooo;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getEcpmPrecision() {
        return this.o0m;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    @Deprecated
    public final double getEcpmWithCurrency(TUAdConst.CURRENCY currency) {
        return com.thinkup.core.common.ooo.oo0.o(this.oo, com.thinkup.core.common.ooo.oo0.o(this.nm), currency);
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getEncEcpmInfo() {
        return this.on;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final Map<String, Object> getExtInfoMap() {
        return this.ono;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getFormat() {
        return this.o0o;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final Map<String, Object> getLocalExtra() {
        return this.m0m;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getNetworkFirmId() {
        return this.m;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getNetworkName() {
        return this.mmm;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getNetworkPlacementId() {
        return this.oo0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getPlacementId() {
        return this.o00;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getPlacementType() {
        return this.m0n;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final Double getPublisherRevenue() {
        return this.n0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getRequestId() {
        return this.mn0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getRewardUserCustomData() {
        TUBaseAdAdapter tUBaseAdAdapter = this.o;
        return tUBaseAdAdapter != null ? tUBaseAdAdapter.getUserCustomData() : "";
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getRmbEncEcpmInfo() {
        return this.m0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getScenarioId() {
        return this.oon;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getScenarioRewardName() {
        return this.om0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getScenarioRewardNumber() {
        return this.omo;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getSecretId() {
        return this.mo;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int getSegmentId() {
        return this.oom;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getSharedPlacementId() {
        return this.mo0;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getShowCustomExt() {
        return this.mmn;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getShowId() {
        return this.mn;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getSubChannel() {
        return this.omm;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getTopOnAdFormat() {
        return this.o0o;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getTopOnPlacementId() {
        return this.o00;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getTpBidId() {
        return this.onm;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final Map<String, String> getUrlTagParams() {
        return this.mmo;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final String getWaterfallId() {
        return this.m00;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final int isHeaderBiddingAdsource() {
        return this.mm;
    }

    public final String toString() {
        return o().toString();
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final double getEcpm(TUAdConst.CURRENCY currency) {
        int i = AnonymousClass1.o[currency.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? getEcpmWithCurrency(currency) : this.oo : this.om * 100.0d : this.om;
    }

    @Override // com.thinkup.core.api.TUAdInfo
    public final Double getPublisherRevenue(TUAdConst.CURRENCY currency) {
        int i = AnonymousClass1.o[currency.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? getPublisherRevenue() : this.n0 : Double.valueOf(this.no.doubleValue() * 100.0d) : this.no;
    }

    public final void m(double d) {
        this.om = d;
        this.no = Double.valueOf(d / 1000.0d);
    }

    public static mn o(BaseAd baseAd, TUBaseAdAdapter tUBaseAdAdapter) {
        return o(baseAd, tUBaseAdAdapter, 0);
    }

    public static mn o(BaseAd baseAd, TUBaseAdAdapter tUBaseAdAdapter, int i) {
        if (baseAd != null) {
            mn mnVarO = o(o(baseAd.getDetail(), i), tUBaseAdAdapter);
            mnVarO.ono = baseAd.getNetworkInfoMap();
            return mnVarO;
        }
        return new mn();
    }

    private static mn o(mn mnVar, TUBaseAdAdapter tUBaseAdAdapter) {
        if (tUBaseAdAdapter != null) {
            mnVar.o = tUBaseAdAdapter;
            mnVar.ono = tUBaseAdAdapter.getInternalNetworkInfoMap();
            mnVar.mon = mnVar.o.getTrackingInfo().nm0();
            mnVar.mm0 = tUBaseAdAdapter.getAdCustomExt();
            try {
                if (mnVar.o.getTrackingInfo().nn0()) {
                    mnVar.mom = mnVar.o.getUnitGroupInfo().n0o().mo();
                    return mnVar;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return mnVar;
    }

    public static mn o(TUBaseAdAdapter tUBaseAdAdapter) {
        return o(tUBaseAdAdapter, 0);
    }

    public static mn o(TUBaseAdAdapter tUBaseAdAdapter, int i) {
        if (tUBaseAdAdapter != null) {
            return o(o(tUBaseAdAdapter.getTrackingInfo(), i), tUBaseAdAdapter);
        }
        return new mn();
    }

    public static mn o(com.thinkup.core.common.on.n0 n0Var, TUBaseAdAdapter tUBaseAdAdapter, int i) {
        return o(o(n0Var, i), tUBaseAdAdapter);
    }

    public static mn o(com.thinkup.core.common.on.n0 n0Var, TUBaseAdAdapter tUBaseAdAdapter) {
        return o(n0Var, tUBaseAdAdapter, 0);
    }

    private static mn o(com.thinkup.core.common.on.n0 n0Var, int i) {
        mn mnVar = new mn();
        return n0Var != null ? o(mnVar, n0Var, i) : mnVar;
    }

    public final JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.mn);
            jSONObject.put("publisher_revenue", this.n0);
            jSONObject.put("publisher_revenue_cny", this.no);
            jSONObject.put("currency", this.nm);
            jSONObject.put("country", this.nn);
            jSONObject.put("adunit_id", this.o00);
            jSONObject.put("adunit_format", this.o0o);
            jSONObject.put(com.thinkup.core.common.mn.mnm, this.o0m);
            jSONObject.put("network_type", this.o0n);
            jSONObject.put(AlexMaxConst.KEY_NETWORK_PLACEMENT_ID, this.oo0);
            jSONObject.put(com.thinkup.core.common.mn.mno, this.ooo);
            jSONObject.put("segment_id", this.oom);
            if (!TextUtils.isEmpty(this.oon)) {
                jSONObject.put("scenario_id", this.oon);
            }
            if (!TextUtils.isEmpty(this.om0) && this.omo != 0) {
                jSONObject.put("scenario_reward_name", this.om0);
                jSONObject.put("scenario_reward_number", this.omo);
            }
            if (!TextUtils.isEmpty(this.omn)) {
                jSONObject.put("channel", this.omn);
            }
            if (!TextUtils.isEmpty(this.omm)) {
                jSONObject.put("sub_channel", this.omm);
            }
            Map<String, Object> map = this.on0;
            if (map != null && map.size() > 0) {
                jSONObject.put("custom_rule", new JSONObject(this.on0));
            }
            jSONObject.put("network_firm_id", this.m);
            jSONObject.put("adsource_id", this.n);
            jSONObject.put("adsource_index", this.o0);
            jSONObject.put("adsource_price", this.oo);
            jSONObject.put("adsource_price_cny", this.om);
            jSONObject.put("adsource_isheaderbidding", this.mm);
            Map<String, Object> map2 = this.ono;
            if (map2 != null && map2.size() > 0) {
                jSONObject.put("ext_info", new JSONObject(this.ono));
            }
            TUBaseAdAdapter tUBaseAdAdapter = this.o;
            if (tUBaseAdAdapter != null) {
                jSONObject.put("reward_custom_data", tUBaseAdAdapter.getUserCustomData());
            }
            if (!TextUtils.isEmpty(this.onm)) {
                jSONObject.put("tp_bid_id", this.onm);
            }
            int i = this.onn;
            if (i != 0) {
                jSONObject.put("dismiss_type", i);
            }
            if (!TextUtils.isEmpty(this.m00)) {
                jSONObject.put(n0.o.mnm, this.m00);
            }
            jSONObject.put(com.thinkup.core.common.n0.oo.mo0, this.m0o);
            Map<String, Object> map3 = this.m0m;
            if (map3 != null && map3.size() > 0) {
                jSONObject.put("user_load_extra_data", new JSONObject(this.m0m));
            }
            jSONObject.put("placement_type", this.m0n);
            if (!TextUtils.isEmpty(this.mo0)) {
                jSONObject.put("shared_placement_id", this.mo0);
            }
            jSONObject.put("bid_floor", this.moo);
            jSONObject.put("ad_source_type", this.mon);
            jSONObject.put("ad_source_custom_ext", this.mm0);
            jSONObject.put("url_tag_params", this.mmo);
            jSONObject.put("network_name", this.mmm);
            jSONObject.put("show_custom_ext", this.mmn);
            if (!TextUtils.isEmpty(this.on)) {
                jSONObject.put(com.thinkup.core.common.mn.om0o, this.on);
            }
            if (!TextUtils.isEmpty(this.m0)) {
                jSONObject.put(com.thinkup.core.common.mn.om0m, this.m0);
            }
            jSONObject.put(n0.o.oo0m, this.mo);
            jSONObject.put("req_id", this.mn0);
            jSONObject.put(com.thinkup.core.common.mn.mo0, this.mno);
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return jSONObject;
        }
    }

    public final void o(double d) {
        this.oo = d;
        this.n0 = Double.valueOf(d / 1000.0d);
    }
}
