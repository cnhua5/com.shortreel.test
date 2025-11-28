package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.f0;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.out.Frame;
import com.thinkup.expressad.foundation.m0.om0;
import com.thinkup.expressad.foundation.on.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class b {
    public static final String JSON_KEY_ADS = "ads";
    public static final String JSON_KEY_AD_HTML = "cam_html";
    public static final String JSON_KEY_AD_TYPE = "ad_type";
    public static final String JSON_KEY_AD_ZIP = "cam_tpl_url";
    public static final String JSON_KEY_BANNER_HTML = "cam_html";
    public static final String JSON_KEY_BANNER_URL = "cam_tpl_url";
    public static final String JSON_KEY_CSP = "csp";
    public static final String JSON_KEY_C_I = "c_i";
    public static final String JSON_KEY_DO = "do";
    public static final String JSON_KEY_ENCRYPT_PRICE = "encrypt_p";
    public static final String JSON_KEY_END_SCREEN_URL = "end_screen_url";
    public static final String JSON_KEY_FRAME_ADS = "frames";
    public static final String JSON_KEY_HTML_URL = "html_url";
    public static final String JSON_KEY_IA_EXT1 = "ia_all_ext1";
    public static final String JSON_KEY_IA_EXT2 = "ia_all_ext2";
    public static final String JSON_KEY_IA_ICON = "ia_icon";
    public static final String JSON_KEY_IA_ORI = "ia_ori";
    public static final String JSON_KEY_IA_RST = "ia_rst";
    public static final String JSON_KEY_IA_URL = "ia_url";
    public static final String JSON_KEY_JM_DO = "jm_do";
    public static final String JSON_KEY_MOF_TEMPLATE_URL = "mof_template_url";
    public static final String JSON_KEY_MOF_TPLID = "mof_tplid";
    public static final String JSON_KEY_NSCPT = "nscpt";
    public static final String JSON_KEY_ONLY_IMPRESSION_URL = "only_impression_url";
    public static final String JSON_KEY_PARENT_SESSION_ID = "parent_session_id";
    public static final String JSON_KEY_PV_URLS = "pv_urls";
    public static final String JSON_KEY_REPLACE_TMP = "replace_tmp";
    public static final String JSON_KEY_REQ_EXT_DATA = "req_ext_data";
    public static final String JSON_KEY_RKS = "rks";
    public static final String JSON_KEY_SECOND_REQUEST_INDEX = "r_index";
    public static final String JSON_KEY_SECOND_SHOW_INDEX = "s_show_index";
    public static final String JSON_KEY_SESSION_ID = "a";
    public static final String JSON_KEY_SH = "sh";
    public static final String JSON_KEY_TEMPLATE = "template";
    public static final String JSON_KEY_TK_TCP_PORT = "tk_tcp_port";
    public static final String JSON_KEY_TOKEN_RULE = "token_r";
    public static final String JSON_KEY_UNIT_SIZE = "unit_size";
    public static final String JSON_KEY_VCN = "vcn";
    public static final String KEY_IRLFA = "irlfa";
    private static final String TAG = "b";
    private String adHtml;
    private int adType;
    private String adZip;
    public ArrayList<CampaignEx> ads;
    private String bannerHtml;
    private String bannerUrl;
    private String csp;
    private String domain;
    private double ecppv;
    private HashMap<String, String> epMap;
    private String htmlUrl;
    private String ia_all_ext1;
    private String ia_all_ext2;
    private String ia_icon;
    private int ia_ori;
    private int ia_rst;
    private String ia_url;
    private int jmDo;
    private List<Frame> listFrames;
    private String localRequestId;
    private com.mbridge.msdk.foundation.same.report.metrics.c metricsData;
    private String onlyImpressionUrl;
    private String parentSessionId;
    private String requestId;
    private HashMap<String, String> rks;
    private String sessionId;
    private String sh;
    private int template;
    private int tokenRule;
    private String unitSize;
    private int vcn;
    protected StringBuffer cParams = new StringBuffer();
    private String encryptPrice = "";
    private String msg = "";
    private int activitySwitch = 1;
    private int secondRequestIndex = 0;
    private int secondShowIndex = 0;

    private static void getSysIDAndBKUPID(JSONObject jSONObject) {
        FastKV fastKVBuild = null;
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            try {
                fastKVBuild = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), j0.a(om0.o)).build();
            } catch (Exception unused) {
            }
        }
        if (fastKVBuild != null) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                if (jSONObject == null || contextD == null) {
                    return;
                }
                String strOptString = jSONObject.optString("b");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals(com.mbridge.msdk.foundation.same.a.V, strOptString)) {
                    com.mbridge.msdk.foundation.same.a.V = strOptString;
                    com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.V);
                    try {
                        fastKVBuild.putString(j0.a(o.mmmm), com.mbridge.msdk.foundation.same.a.V);
                    } catch (Exception unused2) {
                    }
                }
                String strOptString2 = jSONObject.optString("c");
                if (TextUtils.isEmpty(strOptString2) || TextUtils.equals(com.mbridge.msdk.foundation.same.a.g, strOptString2)) {
                    return;
                }
                com.mbridge.msdk.foundation.same.a.g = strOptString2;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c", com.mbridge.msdk.foundation.same.a.g);
                try {
                    fastKVBuild.putString(j0.a(o.mmno), com.mbridge.msdk.foundation.same.a.g);
                    return;
                } catch (Exception unused3) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        try {
            Context contextD2 = com.mbridge.msdk.foundation.controller.c.m().d();
            if (jSONObject == null || contextD2 == null) {
                return;
            }
            String strOptString3 = jSONObject.optString("b");
            if (!TextUtils.isEmpty(strOptString3) && !TextUtils.equals(com.mbridge.msdk.foundation.same.a.V, strOptString3)) {
                com.mbridge.msdk.foundation.same.a.V = strOptString3;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.V);
                SharedPreferences sharedPreferences = contextD2.getSharedPreferences(j0.a(om0.o), 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(j0.a(o.mmmm), com.mbridge.msdk.foundation.same.a.V);
                    editorEdit.apply();
                }
            }
            String strOptString4 = jSONObject.optString("c");
            if (TextUtils.isEmpty(strOptString4) || TextUtils.equals(com.mbridge.msdk.foundation.same.a.g, strOptString4)) {
                return;
            }
            com.mbridge.msdk.foundation.same.a.g = strOptString4;
            com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c", com.mbridge.msdk.foundation.same.a.g);
            SharedPreferences sharedPreferences2 = contextD2.getSharedPreferences(j0.a(om0.o), 0);
            if (sharedPreferences2 != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                editorEdit2.putString(j0.a(o.mmno), com.mbridge.msdk.foundation.same.a.g);
                editorEdit2.apply();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject) {
        return parseCampaignUnit(jSONObject, "");
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject) {
        return parseV5CampaignUnit(jSONObject, "");
    }

    public abstract String assembCParams();

    public int getActivitySwitch() {
        return this.activitySwitch;
    }

    public String getAdHtml() {
        return this.adHtml;
    }

    public int getAdType() {
        return this.adType;
    }

    public String getAdZip() {
        return this.adZip;
    }

    public ArrayList<CampaignEx> getAds() {
        return this.ads;
    }

    public String getBannerHtml() {
        return this.bannerHtml;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public String getCsp() {
        return this.csp;
    }

    public String getDomain() {
        return this.domain;
    }

    public double getEcppv() {
        return this.ecppv;
    }

    public String getEncryptPrice() {
        return this.encryptPrice;
    }

    public HashMap<String, String> getEpMap() {
        return this.epMap;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public String getIa_all_ext1() {
        return this.ia_all_ext1;
    }

    public String getIa_all_ext2() {
        return this.ia_all_ext2;
    }

    public String getIa_icon() {
        return this.ia_icon;
    }

    public int getIa_ori() {
        return this.ia_ori;
    }

    public int getIa_rst() {
        return this.ia_rst;
    }

    public String getIa_url() {
        return this.ia_url;
    }

    public int getJmDo() {
        return this.jmDo;
    }

    public List<Frame> getListFrames() {
        return this.listFrames;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public com.mbridge.msdk.foundation.same.report.metrics.c getMetricsData() {
        return this.metricsData;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOnlyImpressionUrl() {
        return this.onlyImpressionUrl;
    }

    public String getParentSessionId() {
        return this.parentSessionId;
    }

    public String getRequestId() {
        try {
            if (!TextUtils.isEmpty(this.requestId)) {
                return this.requestId;
            }
            if (TextUtils.isEmpty(this.onlyImpressionUrl)) {
                return "";
            }
            Uri uri = Uri.parse(this.onlyImpressionUrl);
            if (uri != null) {
                this.requestId = uri.getQueryParameter("k");
            }
            return this.requestId;
        } catch (Exception unused) {
            return "";
        }
    }

    public HashMap<String, String> getRks() {
        return this.rks;
    }

    public int getSecondRequestIndex() {
        return this.secondRequestIndex;
    }

    public int getSecondShowIndex() {
        return this.secondShowIndex;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSh() {
        return this.sh;
    }

    public int getTemplate() {
        return this.template;
    }

    public int getTokenRule() {
        int i = this.tokenRule;
        if (i == 1) {
            return i;
        }
        return 0;
    }

    public String getUnitSize() {
        return this.unitSize;
    }

    public int getVcn() {
        int i = this.vcn;
        if (i > 1) {
            return i;
        }
        return 1;
    }

    public Object nullToEmpty(Object obj) {
        return obj == null ? "" : obj;
    }

    public void setActivitySwitch(int i) {
        this.activitySwitch = i;
    }

    public void setAdHtml(String str) {
        this.adHtml = str;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public void setAdZip(String str) {
        this.adZip = str;
    }

    public void setAds(ArrayList<CampaignEx> arrayList) {
        this.ads = arrayList;
    }

    public void setBannerHtml(String str) {
        this.bannerHtml = str;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public void setCsp(String str) {
        this.csp = str;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setEcppv(double d) {
        this.ecppv = d;
    }

    public void setEncryptPrice(String str) {
        this.encryptPrice = str;
    }

    public void setEpMap(HashMap<String, String> map) {
        this.epMap = map;
    }

    public void setHtmlUrl(String str) {
        this.htmlUrl = str;
    }

    public void setIa_all_ext1(String str) {
        this.ia_all_ext1 = str;
    }

    public void setIa_all_ext2(String str) {
        this.ia_all_ext2 = str;
    }

    public void setIa_icon(String str) {
        this.ia_icon = str;
    }

    public void setIa_ori(int i) {
        this.ia_ori = i;
    }

    public void setIa_rst(int i) {
        this.ia_rst = i;
    }

    public void setIa_url(String str) {
        this.ia_url = str;
    }

    public void setJmDo(int i) {
        this.jmDo = i;
    }

    public void setListFrames(List<Frame> list) {
        this.listFrames = list;
    }

    public void setLocalRequestId(String str) {
        this.localRequestId = str;
        Iterator<CampaignEx> it = getAds().iterator();
        while (it.hasNext()) {
            it.next().setLocalRequestId(str);
        }
    }

    public void setMetricsData(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        this.metricsData = cVar;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOnlyImpressionUrl(String str) {
        this.onlyImpressionUrl = str;
    }

    public void setParentSessionId(String str) {
        this.parentSessionId = str;
    }

    public void setRks(HashMap<String, String> map) {
        this.rks = map;
    }

    public void setSecondRequestIndex(int i) {
        this.secondRequestIndex = i;
    }

    public void setSecondShowIndex(int i) {
        this.secondShowIndex = i;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setSh(String str) {
        this.sh = str;
    }

    public void setTemplate(int i) {
        this.template = i;
    }

    public void setTokenRule(int i) {
        this.tokenRule = i;
    }

    public void setUnitSize(String str) {
        this.unitSize = str;
    }

    public void setVcn(int i) {
        this.vcn = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.mbridge.msdk.foundation.entity.CampaignEx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39, types: [com.mbridge.msdk.foundation.entity.b] */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45, types: [com.mbridge.msdk.foundation.entity.b] */
    /* JADX WARN: Type inference failed for: r13v57 */
    /* JADX WARN: Type inference failed for: r13v58 */
    /* JADX WARN: Type inference failed for: r15v8, types: [com.mbridge.msdk.foundation.tools.f0] */
    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject, String str) throws JSONException {
        CampaignUnit campaignUnitOptString;
        int i;
        String str2;
        int i2;
        ArrayList arrayList;
        String str3;
        int i3;
        String str4 = "ads";
        String str5 = "a";
        String str6 = CampaignEx.JSON_KEY_ECPPV;
        String str7 = "only_impression_url";
        String str8 = "html_url";
        if (jSONObject != null) {
            try {
                CampaignUnit campaignUnit = new CampaignUnit();
                try {
                    String strOptString = jSONObject.optString("rks");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject2 = new JSONObject(strOptString);
                        Iterator<String> itKeys = jSONObject2.keys();
                        HashMap<String, String> map = new HashMap<>();
                        while (itKeys != null && itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObject2.optString(next));
                        }
                        campaignUnit.setRks(map);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.put("encrypt_p", "");
                        map2.put("irlfa", "");
                        campaignUnit.setEpMap(map2);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("req_ext_data");
                    int iOptInt = jSONObject.optInt("nscpt", 1);
                    String strOptString2 = jSONObject.optString("mof_template_url", "");
                    int iOptInt2 = jSONObject.optInt("mof_tplid", 0);
                    String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "";
                    new JSONArray();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pv_urls");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        i = iOptInt2;
                        str2 = "";
                        i2 = iOptInt;
                        arrayList = null;
                    } else {
                        i2 = iOptInt;
                        i = iOptInt2;
                        ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
                        str2 = "";
                        for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                            arrayList2.add(jSONArrayOptJSONArray.getString(i4));
                        }
                        arrayList = arrayList2;
                    }
                    com.mbridge.msdk.foundation.db.middle.b.a().a(jSONObject.optJSONObject("replace_tmp"), true);
                    getSysIDAndBKUPID(jSONObject);
                    campaignUnit.setSessionId(jSONObject.optString("a"));
                    campaignUnit.setParentSessionId(jSONObject.optString("parent_session_id"));
                    campaignUnit.setAdType(jSONObject.optInt("ad_type"));
                    campaignUnit.setUnitSize(jSONObject.optString("unit_size"));
                    campaignUnit.setHtmlUrl(jSONObject.optString("html_url"));
                    campaignUnit.setOnlyImpressionUrl(jSONObject.optString("only_impression_url"));
                    campaignUnit.setActivitySwitch(jSONObject.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH));
                    campaignUnit.setEcppv(jSONObject.optDouble(CampaignEx.JSON_KEY_ECPPV));
                    campaignUnit.setTemplate(jSONObject.optInt("template"));
                    campaignUnit.setJmDo(jSONObject.optInt("jm_do"));
                    campaignUnit.setIa_icon(jSONObject.optString("ia_icon"));
                    campaignUnit.setIa_rst(jSONObject.optInt("ia_rst"));
                    campaignUnit.setIa_url(jSONObject.optString("ia_url"));
                    campaignUnit.setIa_ori(jSONObject.optInt("ia_ori"));
                    campaignUnit.setIa_all_ext1(jSONObject.optString("ia_all_ext1"));
                    campaignUnit.setIa_all_ext2(jSONObject.optString("ia_all_ext2"));
                    campaignUnit.setVcn(jSONObject.optInt("vcn"));
                    campaignUnit.setTokenRule(jSONObject.optInt("token_r"));
                    campaignUnit.setEncryptPrice(jSONObject.optString("encrypt_p"));
                    campaignUnit.setSecondRequestIndex(jSONObject.optInt("r_index", 0));
                    campaignUnit.setSecondShowIndex(jSONObject.optInt("s_show_index", 0));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ads");
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("frames");
                    campaignUnitOptString = jSONObject.optString(JSON_KEY_C_I, str2);
                    f0.a().a(campaignUnitOptString);
                    String str9 = "web env is not support";
                    String str10 = "end_screen_url";
                    try {
                        try {
                            if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
                                String str11 = CampaignEx.JSON_KEY_ECPPV;
                                String str12 = "only_impression_url";
                                String str13 = "html_url";
                                String str14 = "end_screen_url";
                                String str15 = string;
                                int i5 = i2;
                                int i6 = i;
                                campaignUnitOptString = campaignUnit;
                                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                    ArrayList arrayList3 = new ArrayList();
                                    int i7 = 0;
                                    campaignUnitOptString = campaignUnitOptString;
                                    while (i7 < jSONArrayOptJSONArray2.length()) {
                                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i7);
                                        JSONArray jSONArray = jSONArrayOptJSONArray2;
                                        String str16 = str12;
                                        String strOptString3 = jSONObject.optString(str16);
                                        CampaignUnit campaignUnit2 = campaignUnitOptString;
                                        String str17 = str15;
                                        String str18 = str13;
                                        try {
                                            String strOptString4 = jSONObject.optString(str18);
                                            int i8 = i6;
                                            str13 = str18;
                                            String str19 = str14;
                                            String strOptString5 = jSONObject.optString(str19);
                                            String str20 = str11;
                                            str11 = str20;
                                            int i9 = i7;
                                            ?? campaign = CampaignEx.parseCampaign(jSONObjectOptJSONObject2, strOptString3, strOptString4, strOptString5, false, campaignUnit2, str, jSONObject.optString(str20));
                                            CampaignUnit campaignUnit3 = campaignUnit2;
                                            if (campaign != 0) {
                                                campaign.setNetAddress(campaignUnitOptString);
                                                campaign.setMof_tplid(i8);
                                                campaign.setMof_template_url(strOptString2);
                                                campaign.setNscpt(i5);
                                                campaign.setPv_urls(arrayList);
                                                campaign.setReq_ext_data(str17);
                                                campaign.setVcn(campaignUnit3.getVcn());
                                                campaign.setTokenRule(campaignUnit3.getTokenRule());
                                                campaign.setEncryptPrice(campaignUnit3.getEncryptPrice());
                                                campaign.setAc_s(jSONObject.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, 1));
                                                arrayList3.add(campaign);
                                            } else {
                                                campaignUnit3.setMsg(str9);
                                            }
                                            str15 = str17;
                                            str12 = str16;
                                            i6 = i8;
                                            i7 = i9 + 1;
                                            jSONArrayOptJSONArray2 = jSONArray;
                                            str14 = str19;
                                            campaignUnitOptString = campaignUnit3;
                                        } catch (Exception unused) {
                                            campaignUnitOptString = campaignUnit2;
                                        }
                                    }
                                    campaignUnitOptString.setAds(arrayList3);
                                }
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                String str21 = "template";
                                CampaignUnit campaignUnit4 = campaignUnit;
                                int i10 = 0;
                                String str22 = campaignUnitOptString;
                                while (i10 < jSONArrayOptJSONArray3.length()) {
                                    try {
                                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i10);
                                        int i11 = i10;
                                        JSONArray jSONArray2 = jSONObjectOptJSONObject3.getJSONArray(str4);
                                        String str23 = str4;
                                        ArrayList arrayList5 = new ArrayList();
                                        String str24 = str5;
                                        JSONObject jSONObject3 = jSONObjectOptJSONObject3;
                                        int i12 = 0;
                                        String str25 = str22;
                                        while (i12 < jSONArray2.length()) {
                                            JSONObject jSONObjectOptJSONObject4 = jSONArray2.optJSONObject(i12);
                                            ArrayList arrayList6 = arrayList4;
                                            String strOptString6 = jSONObject.optString(str7);
                                            String str26 = str25;
                                            String strOptString7 = jSONObject.optString(str8);
                                            JSONArray jSONArray3 = jSONArrayOptJSONArray3;
                                            String str27 = str10;
                                            String str28 = strOptString2;
                                            JSONArray jSONArray4 = jSONArray2;
                                            int i13 = i2;
                                            int i14 = i12;
                                            JSONObject jSONObject4 = jSONObject3;
                                            String str29 = str8;
                                            String str30 = str9;
                                            CampaignUnit campaignUnit5 = campaignUnit4;
                                            String str31 = str6;
                                            String str32 = str7;
                                            CampaignEx campaign2 = CampaignEx.parseCampaign(jSONObjectOptJSONObject4, strOptString6, strOptString7, jSONObject.optString(str10), false, campaignUnit5, str, jSONObject.optString(str6));
                                            if (campaign2 != null) {
                                                campaign2.setNetAddress(str26);
                                                campaign2.setKeyIaUrl(campaignUnit5.getIa_url());
                                                campaign2.setKeyIaOri(campaignUnit5.getIa_ori());
                                                campaign2.setKeyIaRst(campaignUnit5.getIa_rst());
                                                campaign2.setKeyIaIcon(campaignUnit5.getIa_icon());
                                                campaign2.setAdType(jSONObject.optInt("ad_type"));
                                                campaign2.setIa_ext1(jSONObject.optString("ia_ext1"));
                                                campaign2.setIa_ext2(jSONObject.optString("ia_ext2"));
                                                campaign2.setAc_s(jSONObject.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, 1));
                                                campaign2.setVcn(campaignUnit5.getVcn());
                                                campaign2.setTokenRule(campaignUnit5.getTokenRule());
                                                campaign2.setEncryptPrice(campaignUnit5.getEncryptPrice());
                                                i3 = i;
                                                campaign2.setMof_tplid(i3);
                                                campaign2.setMof_template_url(str28);
                                                campaign2.setNscpt(i13);
                                                campaign2.setPv_urls(arrayList);
                                                str3 = string;
                                                campaign2.setReq_ext_data(str3);
                                                arrayList5.add(campaign2);
                                            } else {
                                                str3 = string;
                                                i3 = i;
                                                campaignUnit5.setMsg(str30);
                                            }
                                            int i15 = i14 + 1;
                                            str25 = str26;
                                            str6 = str31;
                                            campaignUnit4 = campaignUnit5;
                                            i2 = i13;
                                            str9 = str30;
                                            i = i3;
                                            string = str3;
                                            jSONArray2 = jSONArray4;
                                            str8 = str29;
                                            str7 = str32;
                                            arrayList4 = arrayList6;
                                            jSONArrayOptJSONArray3 = jSONArray3;
                                            jSONObject3 = jSONObject4;
                                            str10 = str27;
                                            strOptString2 = str28;
                                            i12 = i15;
                                        }
                                        ArrayList arrayList7 = arrayList4;
                                        Frame frame = new Frame();
                                        frame.setParentSessionId(jSONObject.optString("parent_session_id"));
                                        frame.setSessionId(jSONObject.optString(str24));
                                        frame.setCampaigns(arrayList5);
                                        String str33 = str21;
                                        frame.setTemplate(jSONObject3.optInt(str33));
                                        arrayList7.add(frame);
                                        str22 = str25;
                                        str6 = str6;
                                        campaignUnit4 = campaignUnit4;
                                        str21 = str33;
                                        i2 = i2;
                                        strOptString2 = strOptString2;
                                        str9 = str9;
                                        i10 = i11 + 1;
                                        str5 = str24;
                                        i = i;
                                        string = string;
                                        str4 = str23;
                                        str8 = str8;
                                        jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                                        str10 = str10;
                                        arrayList4 = arrayList7;
                                        str7 = str7;
                                    } catch (Exception unused2) {
                                        campaignUnitOptString = campaignUnit4;
                                    }
                                }
                                campaignUnitOptString = campaignUnit4;
                                campaignUnitOptString.setListFrames(arrayList4);
                            }
                        } catch (Exception unused3) {
                        }
                    } catch (Exception unused4) {
                        campaignUnitOptString = str9;
                    }
                } catch (Exception unused5) {
                    campaignUnitOptString = campaignUnit;
                }
                return campaignUnitOptString;
            } catch (Exception unused6) {
            }
        }
        return null;
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject, String str) {
        return parseCampaignUnit(jSONObject, str);
    }
}
