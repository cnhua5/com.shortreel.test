package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.applovin.impl.AbstractC2617oO00ooO00o;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.swx;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.basead.n.m;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.common.o0.on;
import com.thinkup.expressad.foundation.on.o;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class jz {
    private zn amy;
    private JSONObject an;
    private int asy;
    private volatile boolean au;
    private String auv;
    private int bfa;
    private com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg bgy;
    private String bx;
    private String bz;
    private String cut;
    private String de;
    private String deg;
    private String di;
    private boolean dpn;
    private boolean dsy;
    private bx dx;
    private int en;
    private boolean fa;
    private int fco;
    private rlu fe;
    private bh fqt;
    private int fsb;
    private String gb;
    private int gi;
    private ums gq;
    private boolean gs;
    private String hb;
    private String hwa;
    private sg hyg;
    private zu ib;
    private boolean ibh;
    private com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg ig;
    private int ij;
    private int ils;
    private String iqs;
    private String iwp;
    private int izz;
    private rb je;
    private String jf;
    protected long jq;
    private int jt;
    private com.bytedance.sdk.openadsdk.core.model.fxn jz;
    private int ke;
    private String kwn;
    private String kz;
    private boolean lmy;
    private int ln;
    private JSONObject lu;
    private int lz;
    private com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg mcr;
    private String mq;
    private boolean mve;
    private int ncz;
    private String np;
    private int of;
    private int ojs;
    private int on;
    private fxn oot;
    private AdSlot oox;
    private String op;
    private JSONObject opx;
    private ke oqb;
    private ckl pbp;
    private boolean pc;
    private int pek;
    private int pfi;
    private int pgj;
    private String pjf;
    private String ps;
    private je qhf;
    private ud ri;
    public long rlu;
    private boolean rmu;
    private String rni;
    private long rns;
    private int rrd;
    private tw rvq;
    private je swx;
    private boolean tj;
    private ax tut;
    protected int tw;
    private JSONObject tyi;
    private String ud;
    private String uhw;
    private int ul;
    private int um;
    private com.bytedance.sdk.openadsdk.core.mvp.fxn unf;
    private String uz;
    private JSONObject vd;
    private com.bytedance.sdk.openadsdk.core.dgx.tw.fxn vrf;
    private boolean vt;
    private com.bytedance.sdk.openadsdk.core.dgx.tw.fxn wb;
    private String wc;
    private String wj;
    private boolean xa;
    private ggo xga;
    private String xtn;
    private PAGBannerSize yhx;
    private rz ync;
    private rmu yup;
    private int yws;
    private Map<String, Object> yx;
    private String zk;
    private int zn;
    private String zz;
    public static final String kg = AbstractC2617oO00ooO00o.m6333oOooOoOooO("_", new CharSequence[]{"is", qhf.ggo()});
    public static final String gff = AbstractC2617oO00ooO00o.m6333oOooOoOooO("_", new CharSequence[]{"is", qhf.ggo(), "sample"});
    public static final String hm = AbstractC2617oO00ooO00o.m6333oOooOoOooO("_", new CharSequence[]{qhf.ggo(), "strategy"});
    protected static int dgx = 330;
    private long xdg = 0;
    protected boolean fxn = false;
    protected boolean rb = com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn;
    protected int bh = com.bytedance.sdk.openadsdk.bx.fxn.gff.kg;

    /* renamed from: sg */
    protected String f20139sg = com.bytedance.sdk.openadsdk.bx.fxn.gff.gff;
    private int ums = -1;
    protected int hie = 0;
    private final List<je> ggo = new ArrayList();
    private final List<String> ax = new ArrayList();
    private final List<FilterWord> ci = new ArrayList();
    private final swx rz = swx.gff();
    public boolean mvp = false;
    private List<String> ei = new ArrayList();
    private List<String> kee = new ArrayList();
    private String kwc = "0";
    private String uws = "";
    private int qn = 0;
    private int gaw = 2;
    private int vts = -1;
    private int afz = 0;
    private int qu = 0;
    private int fqm = 1;
    private dgx hx = new dgx();
    private int bmc = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private int vkm = 0;
    private int cj = 1;
    private int zc = 0;
    private int qx = 0;
    private int jch = 0;
    private int jg = 1;
    private int nu = 1;
    private float rhk = 100.0f;
    private int ta = 2;
    private int ctw = 1;
    private int rp = 0;
    private int wh = -1;
    private long cf = -1;
    private int ly = 0;
    private int ew = Integer.MIN_VALUE;
    private boolean jv = false;
    private int jpi = 0;
    private int qgl = 50;
    private int yd = -1;
    private final kg ii = new kg();
    private boolean yo = false;
    private com.bytedance.sdk.openadsdk.bx.fxn.kg md = null;
    protected int zu = -1;
    protected int ckl = -1;
    private float va = -1.0f;

    public static class fxn {
        private String bh;
        private String dgx;
        private String fxn;
        private String gff;
        private String hie;
        private String hm;
        private String jq;
        private String kg;
        private String mvp;
        private String rb;
        private String rlu;

        /* renamed from: sg */
        private String f20140sg;
        private List<Integer> tw;
        private String zu;

        @NonNull
        public static com.bytedance.sdk.component.adexpress.fxn.gff.hm fxn(fxn fxnVar, String str) {
            return com.bytedance.sdk.component.adexpress.fxn.gff.hm.fxn().fxn(fxnVar.hm()).kg(fxnVar.rb()).gff(fxnVar.bh()).hm(fxnVar.sg()).rb(fxnVar.gff()).bh(str);
        }

        @NonNull
        public static com.bytedance.sdk.openadsdk.core.dgx.tw.fxn kg(fxn fxnVar, String str) {
            return new com.bytedance.sdk.openadsdk.core.dgx.tw.fxn().fxn(fxnVar.hm()).kg(fxnVar.zu()).gff(fxnVar.rlu()).hm(fxnVar.ckl()).rb(str);
        }

        public String bh() {
            return this.gff;
        }

        public String ckl() {
            return this.zu;
        }

        public String dgx() {
            return this.hie;
        }

        public String gff() {
            return this.bh;
        }

        public String hie() {
            return this.dgx;
        }

        public String hm() {
            return this.fxn;
        }

        public String jq() {
            return this.f20140sg;
        }

        public boolean mvp() {
            return !TextUtils.isEmpty(this.hie) && this.hie.equals(o.mn);
        }

        public String rb() {
            return this.kg;
        }

        public String rlu() {
            return this.mvp;
        }

        public String sg() {
            return this.hm;
        }

        public String tw() {
            return this.rb;
        }

        public String zu() {
            return this.rlu;
        }

        public void bh(String str) {
            this.hm = str;
        }

        public void dgx(String str) {
            this.mvp = str;
        }

        public void gff(String str) {
            this.fxn = str;
        }

        public void hie(String str) {
            this.hie = str;
        }

        public void hm(String str) {
            this.kg = str;
        }

        public void jq(String str) {
            this.dgx = str;
        }

        public void mvp(String str) {
            this.rlu = str;
        }

        public void rb(String str) {
            this.gff = str;
        }

        public void rlu(String str) {
            this.zu = str;
        }

        public void sg(String str) {
            this.rb = str;
        }

        public void tw(String str) {
            this.f20140sg = str;
        }

        public String kg() {
            return this.jq;
        }

        public List<Integer> fxn() {
            return this.tw;
        }

        public void kg(String str) {
            this.bh = str;
        }

        public void fxn(List<Integer> list) {
            this.tw = list;
        }

        public void fxn(String str) {
            this.jq = str;
        }
    }

    public jz() {
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.model.fxn();
        this.jz = fxnVar;
        fxnVar.fxn(this);
    }

    public static boolean fe(int i) {
        return i == 44 || i == 43 || i == 30 || i == 40 || i == 41 || i == 39;
    }

    private com.bytedance.sdk.openadsdk.core.dgx.tw.fxn gd() {
        fxn fxnVarHx = hx();
        if (fxnVarHx == null) {
            return null;
        }
        return fxn.kg(fxnVarHx, String.valueOf(xs()));
    }

    private static double jq(JSONObject jSONObject) {
        return jSONObject != null ? jSONObject.optDouble("pack_time", AudioStats.AUDIO_AMPLITUDE_NONE) : AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    private com.bytedance.sdk.openadsdk.core.dgx.tw.fxn xk() {
        rz rzVarJt = jt();
        if (rzVarJt == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.dgx.tw.fxn().fxn(rzVarJt.fxn()).kg(rzVarJt.kg()).gff(rzVarJt.gff()).hm(rzVarJt.hm()).rb(xs() + "_v3");
    }

    public boolean ab() {
        return md() == 8;
    }

    public zn ae() {
        return this.amy;
    }

    public String afz() {
        return this.mq;
    }

    public int amy() {
        return this.asy;
    }

    public String an() {
        return this.uz;
    }

    public String asy() {
        return this.np;
    }

    public List<FilterWord> au() {
        return this.ci;
    }

    public int auv() {
        return this.ncz;
    }

    public com.bytedance.sdk.openadsdk.core.dgx.tw.fxn ax() {
        return this.vrf;
    }

    public int bc() {
        return this.ly;
    }

    public int bfa() {
        return this.qu;
    }

    public int bgy() {
        return this.fqm;
    }

    public boolean bh() {
        ke keVar;
        int iFe = fe();
        if (!wc() || !ggo.gff(this) || iFe == 43 || iFe == 44) {
            return ((!wc() && fe(iFe) && (keVar = this.oqb) != null && keVar.fxn() == 1) || qn() != 2 || iFe == 33 || iFe == 5 || iFe == 6 || iFe == 19 || iFe == 12) ? false : true;
        }
        return false;
    }

    public boolean bmc() {
        fxn fxnVar = this.oot;
        if (fxnVar != null) {
            return !TextUtils.isEmpty(fxnVar.dgx());
        }
        int i = this.qu;
        return i == 9 || i == 10;
    }

    public String bx() {
        return this.rni;
    }

    public bh bz() {
        return this.fqt;
    }

    public long cf() {
        return this.rns;
    }

    public int ci() {
        return this.jpi;
    }

    public com.bytedance.sdk.component.adexpress.fxn.gff.hm cj() {
        fxn fxnVarHx = hx();
        if (fxnVarHx == null) {
            return null;
        }
        return fxn.fxn(fxnVarHx, String.valueOf(xs()));
    }

    public boolean cjr() {
        return md() == 3 || md() == 4;
    }

    public boolean ckl() {
        return this.gs;
    }

    public String clb() {
        return this.iwp;
    }

    public String ctw() {
        return this.deg;
    }

    public boolean cut() {
        return this.pfi == 1;
    }

    public long cxi() {
        return this.rlu;
    }

    public int de() {
        return this.afz;
    }

    public boolean deg() {
        if (this.wh <= 0) {
            this.wh = md();
        }
        int i = this.wh;
        return (i == 7 || i == 8) && !rb(this) && ln() != 21 && this.ojs == 1;
    }

    public int dgx() {
        return this.ke;
    }

    public String di() {
        return this.op;
    }

    public boolean dn() {
        return this.jv;
    }

    public int dpn() {
        return this.jt;
    }

    public JSONObject dsy() {
        return this.vd;
    }

    public ums dx() {
        return this.gq;
    }

    public String ei() {
        JSONObject jSONObjectWj;
        if (this.cut == null && (jSONObjectWj = wj()) != null) {
            this.cut = jSONObjectWj.optString("cid", "");
        }
        return this.cut;
    }

    public ckl en() {
        return this.pbp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jz.class == obj.getClass()) {
            jz jzVar = (jz) obj;
            if (this.kwc.equals(jzVar.gq()) && this.zz.equals(jzVar.yup())) {
                return true;
            }
        }
        return false;
    }

    public float esq() {
        float f = this.va;
        if (f > 0.0f) {
            return f;
        }
        rz rzVar = this.ync;
        if (rzVar != null) {
            String strHm = rzVar.hm();
            if (TextUtils.isEmpty(strHm)) {
                strHm = com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn("adv3", this.ync.fxn(), this.ync.kg());
            }
            if (strHm != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(strHm).optJSONObject("body");
                    if (jSONObjectOptJSONObject != null) {
                        float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("ratio");
                        this.va = fOptDouble;
                        return fOptDouble;
                    }
                } catch (JSONException unused) {
                }
            }
        }
        this.va = 0.0f;
        return 0.0f;
    }

    public String etc() {
        JSONObject jSONObjectWj;
        String strOptString = this.auv;
        if (TextUtils.isEmpty(strOptString) && (jSONObjectWj = wj()) != null) {
            strOptString = jSONObjectWj.optString("req_id", "");
            rz(strOptString);
        }
        return strOptString == null ? "" : strOptString;
    }

    public long evf() {
        return this.jq;
    }

    public boolean ew() {
        int i = this.ly;
        return (i == 1 || i == 3) && jpi() != null;
    }

    public int fa() {
        if (ew()) {
            return 5;
        }
        if (tj() != 100.0f || qn() == 2) {
            return 0;
        }
        return this.vkm;
    }

    public boolean fco() {
        return this.dpn;
    }

    public int fp() {
        return this.ckl;
    }

    public int fqm() {
        return this.lz;
    }

    public ggo fqt() {
        return this.xga;
    }

    public int fsb() {
        if (ke()) {
            return 5;
        }
        if (xa()) {
            return 4;
        }
        sg sgVar = this.hyg;
        if (sgVar == null) {
            return 1;
        }
        return sgVar.gff();
    }

    public bx fxn() {
        return this.dx;
    }

    public int fy() {
        return this.tw;
    }

    public int gaw() {
        return this.vts;
    }

    public boolean gaz() {
        ke keVar = this.oqb;
        if (keVar == null || keVar.kg() != 1) {
            return false;
        }
        bx bxVar = this.dx;
        return bxVar == null || bxVar.fxn() <= 0;
    }

    public int gb() {
        return this.en;
    }

    public int gff() {
        return this.zn;
    }

    public com.bytedance.sdk.openadsdk.core.dgx.tw.fxn ggo() {
        return this.wb;
    }

    public int gi() {
        return this.rrd;
    }

    public int gjo() {
        int i = this.zu;
        return i >= 0 ? i : com.bytedance.sdk.openadsdk.core.rmu.hm().je(String.valueOf(xs()));
    }

    public String gq() {
        return this.kwc;
    }

    public int gs() {
        return this.cj;
    }

    public int hb() {
        return this.ta;
    }

    public String hie() {
        return this.uhw;
    }

    public com.bytedance.sdk.openadsdk.core.model.fxn hm() {
        return this.jz;
    }

    public boolean htt() {
        int i = this.ij;
        return (i == 2 || i == 1) && 3 == this.ils;
    }

    public com.bytedance.sdk.openadsdk.bx.fxn.kg hu() {
        return this.md;
    }

    public void hwa() {
        this.au = true;
    }

    public fxn hx() {
        return this.oot;
    }

    public int hyg() {
        if (this.nu != 2) {
            this.nu = 1;
        }
        return this.nu;
    }

    public boolean hz() {
        return true;
    }

    public je ib() {
        return this.swx;
    }

    public dgx ibh() {
        return this.hx;
    }

    public PAGBannerSize iek() {
        return this.yhx;
    }

    public String ig() {
        return this.gb;
    }

    public String ii() {
        return this.pjf;
    }

    public void ij() {
        this.vt = true;
    }

    public boolean ils() {
        return this.xa;
    }

    public int iqs() {
        return this.gi;
    }

    public boolean itd() {
        int i = this.yws;
        return i == 44 || i == 43;
    }

    public ud iwp() {
        return this.ri;
    }

    public String izz() {
        return this.zk;
    }

    public String jch() {
        return this.xtn;
    }

    public String je() {
        return this.di;
    }

    public JSONObject jf() throws JSONException {
        JSONObject jSONObjectRb;
        JSONObject jSONObjectHie;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("raw_response_info", kut());
            jSONObject.put("interaction_type", lu());
            jSONObject.put("iv_skip_time", this.zu);
            jSONObject.put("rv_skip_time", this.ckl);
            jSONObject.put(gff, jg());
            jSONObject.put("interaction_method", ln());
            jSONObject.put("lp_click_type", fy());
            jSONObject.put("lp_click_interval", evf());
            jSONObject.put("proportion_watching", gaw());
            jSONObject.put(kg, gb());
            jSONObject.put(hm, iqs());
            jSONObject.put("target_url", rhk());
            jSONObject.put("app_log_url", xga());
            jSONObject.put("settings_url", this.ud);
            jSONObject.put("gecko_id", wh());
            jSONObject.put("extension", dsy());
            jSONObject.put("ad_id", gq());
            jSONObject.put("source", qx());
            jSONObject.put("app_name", jch());
            jSONObject.put("screenshot", fco());
            jSONObject.put("dislike_control", de());
            jSONObject.put("play_bar_show_time", lz());
            jSONObject.put("play_bar_style", fa());
            jSONObject.put("if_block_lp", vts());
            jSONObject.put("cache_sort", yx());
            jSONObject.put("if_sp_cache", oot());
            jSONObject.put("render_control", qn());
            jSONObject.put("mrc_report", this.pfi);
            jSONObject.put("isMrcReportFinish", this.au);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m.o.mn, hb());
            jSONObject2.put("other", kwn());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("reward_name", zz());
            jSONObject3.put("reward_amount", uws());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(rmu()) && !TextUtils.isEmpty(je())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", rmu());
                jSONObject4.put("adchoices_url", je());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            je jeVarIb = ib();
            if (jeVarIb != null && !TextUtils.isEmpty(jeVarIb.fxn())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", jeVarIb.fxn());
                jSONObject5.put("height", jeVarIb.gff());
                jSONObject5.put("width", jeVarIb.kg());
                jSONObject.put("icon", jSONObject5);
            }
            je jeVarNu = nu();
            if (jeVarNu != null && !TextUtils.isEmpty(jeVarNu.fxn())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", jeVarNu.fxn());
                jSONObject6.put("height", jeVarNu.gff());
                jSONObject6.put("width", jeVarNu.kg());
                jSONObject.put("cover_image", jSONObject6);
            }
            JSONObject jSONObjectPbp = pbp();
            if (jSONObjectPbp != null) {
                jSONObject.put("session_params", jSONObjectPbp);
            }
            JSONObject jSONObjectKz = kz();
            if (jSONObjectKz != null) {
                jSONObject.put("dynamic_configs", jSONObjectKz);
            }
            dgx dgxVarIbh = ibh();
            if (dgxVarIbh != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", dgxVarIbh.fxn);
                jSONObject7.put("click_upper_non_content_area", dgxVarIbh.kg);
                jSONObject7.put("click_lower_content_area", dgxVarIbh.gff);
                jSONObject7.put("click_lower_non_content_area", dgxVarIbh.hm);
                jSONObject7.put("click_button_area", dgxVarIbh.rb);
                jSONObject7.put("click_video_area", dgxVarIbh.bh);
                jSONObject.put(om.o.on, jSONObject7);
            }
            tw twVarUms = ums();
            if (twVarUms != null) {
                jSONObject.put("arbitrage_interceptor_params", twVarUms.tw());
            }
            AdSlot adSlotRrd = rrd();
            if (adSlotRrd != null) {
                jSONObject.put("adslot", adSlotRrd.toJsonObj());
            }
            fxn(this, jSONObject);
            List<String> listUl = ul();
            if (listUl != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = listUl.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("show_url", jSONArray);
            }
            List<String> listPek = pek();
            if (listPek != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = listPek.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray2);
            }
            List<String> listUm = um();
            if (listUm != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it3 = listUm.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(it3.next());
                }
                jSONObject.put("play_start", jSONArray3);
            }
            jSONObject.put("phone_num", izz());
            jSONObject.put("title", ta());
            jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, ctw());
            jSONObject.put("ext", yup());
            jSONObject.put("image_mode", pfi());
            jSONObject.put("cover_click_area", uz());
            jSONObject.put("intercept_flag", dpn());
            jSONObject.put("button_text", rp());
            jSONObject.put("ad_logo", gs());
            jSONObject.put("video_adaptation", mcr());
            jSONObject.put("feed_video_opentype", ncz());
            jSONObject.put("orientation", hyg());
            jSONObject.put(TextureRenderKeys.KEY_IS_ASPECT_RATIO, tj());
            kg(this, jSONObject);
            rlu rluVarVd = vd();
            if (rluVarVd != null) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("deeplink_url", rluVarVd.fxn());
                jSONObject8.put("fallback_url", rluVarVd.kg());
                jSONObject8.put("fallback_type", rluVarVd.gff());
                jSONObject.put("deep_link", jSONObject8);
            }
            jSONObject.put("is_web_jump_ip", this.hie);
            zn znVarAe = ae();
            if (znVarAe != null && (jSONObjectHie = znVarAe.hie()) != null) {
                jSONObject.put("oem", jSONObjectHie);
            }
            ke keVarUs = us();
            if (keVarUs != null && (jSONObjectRb = keVarUs.rb()) != null) {
                jSONObject.put("multi_ad_scene", jSONObjectRb);
            }
            List<FilterWord> listAu = au();
            if (listAu != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<FilterWord> it4 = listAu.iterator();
                while (it4.hasNext()) {
                    JSONObject jSONObjectKg = kg(it4.next());
                    if (jSONObjectKg != null) {
                        jSONArray4.put(jSONObjectKg);
                    }
                }
                jSONObject.put("filter_words", jSONArray4);
            }
            fqt().fxn(jSONObject);
            jSONObject.put("count_down", auv());
            jSONObject.put("expiration_time", cf());
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarOqb = oqb();
            if (kgVarOqb != null) {
                jSONObject.put("video", kgVarOqb.je());
            }
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarTut = tut();
            if (kgVarTut != null) {
                jSONObject.put("h265_video", kgVarTut.je());
            }
            jSONObject.put("video_encode_type", amy());
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("if_send_click", op());
            jSONObject.put("download_conf", jSONObject9);
            if (of() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = of().entrySet();
                if (!setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject10.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject10);
            }
            fxn fxnVarHx = hx();
            if (fxnVarHx != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("id", fxnVarHx.hm());
                jSONObject11.put("md5", fxnVarHx.rb());
                jSONObject11.put("url", fxnVarHx.bh());
                jSONObject11.put("data", fxnVarHx.sg());
                jSONObject11.put("diff_data", fxnVarHx.tw());
                jSONObject11.put("version", fxnVarHx.gff());
                jSONObject11.put("dynamic_creative", fxnVarHx.jq());
                jSONObject11.put("engine_version", fxnVarHx.dgx());
                jSONObject11.put("ugen_data", fxnVarHx.ckl());
                jSONObject11.put("ugen_md5", fxnVarHx.zu());
                jSONObject11.put("ugen_url", fxnVarHx.rlu());
                jSONObject.put("tpl_info", jSONObject11);
            }
            rz rzVar = this.ync;
            if (rzVar != null) {
                jSONObject.put("tpl_info_v3", rzVar.sg());
            }
            jSONObject.put("dynamic_creative", oox());
            jSONObject.put("creative_extra", an());
            jSONObject.put("market_url", di());
            jSONObject.put("auction_price", ig());
            jSONObject.put("ad_info", afz());
            jSONObject.put("is_package_open", wb());
            jSONObject.put("playable_duration_time", vrf());
            jSONObject.put("playable_endcard_close_time", ync());
            jSONObject.put("endcard_close_time", tyi());
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put("render_sequence", bfa());
            jSONObject12.put("backup_render_control", bgy());
            jSONObject12.put("reserve_time", ojs());
            jSONObject12.put("render_thread", pgj());
            jSONObject.put("render", jSONObject12);
            if (this.gq == null) {
                ums umsVar = new ums();
                this.gq = umsVar;
                umsVar.fxn("");
                this.gq.fxn(10L);
                this.gq.kg(20L);
                this.gq.gff(10L);
                this.gq.hm(20L);
            }
            JSONObject jSONObject13 = new JSONObject();
            jSONObject13.put("onlylp_loading_maxtime", this.gq.fxn());
            jSONObject13.put("straight_lp_showtime", this.gq.kg());
            jSONObject13.put("onlyagg_loading_maxtime", this.gq.gff());
            jSONObject13.put("straight_agg_showtime", this.gq.hm());
            jSONObject13.put("loading_text", this.gq.rb());
            ud udVar = this.ri;
            if (udVar != null) {
                jSONObject13 = udVar.fxn(jSONObject13);
            }
            jSONObject.put("interaction_method_params", jSONObject13);
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("splash_clickarea", xtn());
            jSONObject14.put("splash_layout_id", fsb());
            jSONObject14.put("load_wait_time", kwc());
            sg sgVar = this.hyg;
            jSONObject14.put("skip_time", sgVar != null ? sgVar.fxn() : 0);
            jSONObject.put("splash_control", jSONObject14);
            if (xa()) {
                jSONObject.put("dsp_html", this.bz);
            }
            if (ew()) {
                jSONObject.put("vast_json", this.unf.hie());
            }
            jSONObject.put("dsp_material_type", bc());
            jSONObject.put("deep_link_appname", this.pjf);
            jSONObject.put("landing_page_download_clicktype", this.fsb);
            ckl cklVar = this.pbp;
            if (cklVar != null) {
                jSONObject.put("dsp_style", cklVar.gff());
            }
            jSONObject.put("identificationOverlayContent", this.de);
            if (this.wb != null) {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put("endcard", this.wb.fxn(this.vrf));
                jSONObject.put("ugen", jSONObject15);
            }
            jSONObject.put("preload_h5_type", ci());
            jSONObject.put("hasReportShow", this.lmy);
            jSONObject.put("endcard_creative", this.hwa);
            jSONObject.put("image_stay", this.ojs);
            jSONObject.put("ad_label", this.ii.bh());
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("enable", this.rb);
            jSONObject16.put("wait_time", this.bh);
            jSONObject16.put("label", this.f20139sg);
            jSONObject.put("ev", jSONObject16);
            jSONObject.put("ad_label", this.ii.bh());
            if (this.yhx != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("width", this.yhx.getWidth());
                jSONObject17.put("height", this.yhx.getHeight());
                jSONObject.put("banner", jSONObject17);
            }
            if (!TextUtils.isEmpty(this.rni)) {
                jSONObject.put("gdid_encrypted", this.rni);
            }
            rb rbVar = this.je;
            if (rbVar != null) {
                jSONObject.put("ad_tracks", rbVar.kg());
            }
            bx bxVar = this.dx;
            if (bxVar != null) {
                jSONObject.put("popup", bxVar.hm());
            }
            jSONObject.put("playable_close_time", this.ums);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int jg() {
        return this.pgj;
    }

    public com.bytedance.sdk.openadsdk.core.mvp.fxn jpi() {
        return this.unf;
    }

    public rz jt() {
        return this.ync;
    }

    public boolean jv() {
        return ew() || this.je != null;
    }

    public boolean jz() {
        return this.tj;
    }

    public boolean kaj() {
        return md() == 1;
    }

    public boolean ke() {
        List<Integer> listFxn;
        return (hx() == null || (listFxn = hx().fxn()) == null || !listFxn.contains(57)) ? false : true;
    }

    public String kee() {
        return this.hwa;
    }

    public int kg() {
        sg sgVarPjf = pjf();
        if (sgVarPjf != null) {
            return sgVarPjf.fxn();
        }
        return -1;
    }

    public String kut() {
        return this.wj;
    }

    public long kwc() {
        sg sgVar = this.hyg;
        if (sgVar == null) {
            return 0L;
        }
        return sgVar.hm();
    }

    public int kwn() {
        return this.ctw;
    }

    public JSONObject kz() {
        return this.opx;
    }

    public int lmy() {
        JSONObject jSONObject = this.vd;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public int ln() {
        return this.yws;
    }

    public boolean lte() {
        ud udVar;
        if (this.oox == null || (udVar = this.ri) == null) {
            return false;
        }
        return udVar.fxn(!TextUtils.isEmpty(r0.getBidAdm()));
    }

    public int lu() {
        return this.ils;
    }

    public boolean ly() {
        return !ew() && de() == 1;
    }

    public int lz() {
        return this.bmc;
    }

    public int mcr() {
        return this.qx;
    }

    public int md() {
        if (this.wh < 0) {
            JSONObject jSONObjectWj = wj();
            if (jSONObjectWj != null) {
                this.wh = jSONObjectWj.optInt("ad_slot_type", 0);
            } else {
                this.wh = 0;
            }
        }
        return this.wh;
    }

    @Nullable
    public rb mkj() {
        return this.je;
    }

    public List<je> mq() {
        return this.ggo;
    }

    public boolean mr() {
        return this.rz.fxn > 0;
    }

    public ax msi() {
        return this.tut;
    }

    public String mve() {
        return this.jf;
    }

    @Nullable
    public String mvk() {
        bh bhVarBz = bz();
        if (bhVarBz == null || TextUtils.isEmpty(bhVarBz.fxn())) {
            return null;
        }
        return bhVarBz.fxn();
    }

    public boolean mvp() {
        return this.rmu;
    }

    public int my() {
        int i = this.ums;
        return i >= 0 ? i : xap() ? 20 : 5;
    }

    public int nc() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarHm = hm();
        if (fxnVarHm != null && fxnVarHm.mvp() != null) {
            return fxnVarHm.mvp().jq();
        }
        if (rrd() != null) {
            strValueOf = rrd().getCodeId();
        } else {
            int iXs = xs();
            strValueOf = iXs != 0 ? String.valueOf(iXs) : null;
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.rmu.hm().hie(strValueOf);
        }
        return 30;
    }

    public int ncz() {
        return this.jch;
    }

    public void np() {
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar = this.bgy;
        if (kgVar == null || TextUtils.isEmpty(kgVar.mvp())) {
            return;
        }
        try {
            if (!this.bgy.mvp().contains("style_id")) {
                this.pc = false;
            } else {
                this.pc = true;
                this.jf = Uri.parse(this.bgy.mvp()).getQueryParameters("style_id").get(0);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff(th.getMessage(), new Object[0]);
        }
    }

    public je nu() {
        return this.qhf;
    }

    public String ob() {
        return this.f20139sg;
    }

    public boolean obr() {
        return rrd() != null && rrd().getDurationSlotType() == 8 && xa();
    }

    public Map<String, Object> of() {
        return this.yx;
    }

    public int ojs() {
        return this.fco;
    }

    public boolean on() {
        return this.en == 1;
    }

    public int oot() {
        return this.on;
    }

    public JSONObject oox() {
        return this.tyi;
    }

    public int op() {
        zu zuVar = this.ib;
        if (zuVar == null) {
            return 0;
        }
        return zuVar.fxn();
    }

    public boolean opx() {
        return this.pgj == 1;
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg oqb() {
        return this.mcr;
    }

    public JSONObject pbp() {
        return this.lu;
    }

    public JSONObject pc() throws JSONException {
        JSONObject jSONObjectJf = jf();
        JSONObject jSONObjectRmu = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().rmu(String.valueOf(xs()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObjectJf);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put("request_id", "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", jSONObjectRmu);
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("MaterialMeta", "toJsonObjPlus", e.getMessage());
            return jSONObject;
        }
    }

    public List<String> pek() {
        return this.kee;
    }

    public int pfi() {
        return this.ln;
    }

    public int pgj() {
        return this.of;
    }

    public sg pjf() {
        return this.hyg;
    }

    public void pq() {
        this.rz.rb();
        bh(false);
    }

    public int ps() {
        if (this.yd < 0) {
            try {
                JSONObject jSONObjectWj = wj();
                if (jSONObjectWj != null) {
                    this.yd = jSONObjectWj.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.yd = 0;
                }
            } catch (Throwable unused) {
                this.yd = 0;
            }
        }
        return this.yd;
    }

    public boolean pu() {
        return md() == 5;
    }

    public rmu qgl() {
        return this.yup;
    }

    public boolean qhf() {
        return this.lmy;
    }

    @NonNull
    public List<jz> qm() {
        return this.jz.hm();
    }

    public int qn() {
        int i = this.ij;
        if (i == 5 || i == 6 || i == 33) {
            return 1;
        }
        if (obr()) {
            return 2;
        }
        return this.gaw;
    }

    public boolean qu() {
        return uz() == 100 || this.ij == 20;
    }

    public boolean qwj() {
        return this.mvp;
    }

    public String qx() {
        return this.kwn;
    }

    public String rb() {
        int iVa = va();
        return iVa != 1 ? iVa != 3 ? iVa != 5 ? iVa != 7 ? iVa != 8 ? "unknown" : "fullscreen_interstitial_ad" : "rewarded_video" : "embeded_ad" : "open_ad" : "banner_ad";
    }

    public double rg() {
        return jq(wj());
    }

    public String rhk() {
        return this.wc;
    }

    public boolean ri() {
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar = this.bgy;
        return kgVar == null || kgVar.ud() != 1;
    }

    public boolean rlu() {
        return this.mve;
    }

    public boolean rmf() {
        return this.rb;
    }

    public String rmu() {
        return this.kz;
    }

    public int rnc() {
        Map<String, Object> map = this.yx;
        if (map == null) {
            return 0;
        }
        try {
            Object obj = map.get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null) {
                return Integer.parseInt(obj.toString());
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public boolean rni() {
        if (this.ggo.isEmpty()) {
            return false;
        }
        if (this.ln == 4 && this.ggo.size() < 3) {
            return false;
        }
        Iterator<je> it = this.ggo.iterator();
        while (it.hasNext()) {
            if (!it.next().rb()) {
                return false;
            }
        }
        return true;
    }

    public boolean rns() {
        return this.zc == 1;
    }

    public String rp() {
        if (!TextUtils.isEmpty(this.np)) {
            return this.np;
        }
        Context contextFxn = com.bytedance.sdk.openadsdk.core.rmu.fxn();
        int iLu = lu();
        if (iLu != 2 && iLu != 3) {
            if (iLu == 4) {
                return contextFxn != null ? com.bytedance.sdk.component.utils.jz.fxn(contextFxn, "tt_video_download_apk") : this.np;
            }
            if (iLu != 8) {
                return this.np;
            }
        }
        return contextFxn != null ? com.bytedance.sdk.component.utils.jz.fxn(contextFxn, "tt_video_mobile_go_detail") : this.np;
    }

    public int rqh() {
        int i = this.ckl;
        return i >= 0 ? i : com.bytedance.sdk.openadsdk.core.rmu.hm().jq(String.valueOf(xs()));
    }

    public AdSlot rrd() {
        return this.oox;
    }

    public swx rt() {
        return this.rz;
    }

    public com.bytedance.sdk.component.jq.kg.fxn rvq() {
        com.bytedance.sdk.component.jq.kg.fxn fxnVar = new com.bytedance.sdk.component.jq.kg.fxn();
        fxnVar.fxn(this.lz);
        fxnVar.kg(this.kwc);
        fxnVar.fxn(yup());
        return fxnVar;
    }

    public void rz() {
        this.xa = true;
    }

    public String sg() {
        uhw uhwVarMvp;
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarHm = hm();
        if (fxnVarHm == null || (uhwVarMvp = fxnVarHm.mvp()) == null) {
            return null;
        }
        return uhwVarMvp.sg();
    }

    public int sje() {
        return this.bh;
    }

    public long sp() {
        if (this.cf < 0) {
            JSONObject jSONObjectWj = wj();
            if (jSONObjectWj != null) {
                this.cf = jSONObjectWj.optLong("ad_id", 0L);
            } else {
                this.cf = 0L;
            }
        }
        return this.cf;
    }

    public boolean sr() {
        return this.fxn;
    }

    public int swx() {
        try {
            JSONObject jSONObjectWj = wj();
            if (jSONObjectWj != null) {
                return jSONObjectWj.optInt("rec_clk", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public void sx() {
        if (!TextUtils.isEmpty(ig())) {
            zu("0");
        }
        Map<String, Object> mapOf = of();
        if (mapOf == null || !mapOf.containsKey("price")) {
            return;
        }
        mapOf.put("price", "0");
    }

    public String ta() {
        return this.ps;
    }

    public float tj() {
        if (this.rhk <= 0.0f) {
            this.rhk = 100.0f;
        }
        return (this.rhk * 1000.0f) / 1000.0f;
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg tut() {
        return this.ig;
    }

    public long tw() {
        return this.xdg;
    }

    public int tyi() {
        return this.um;
    }

    @Nullable
    public hm tz() {
        hm hmVarZu;
        rb rbVar = this.je;
        if (rbVar != null) {
            hmVarZu = rbVar.gff();
        } else {
            com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar = this.unf;
            hmVarZu = fxnVar != null ? fxnVar.zu() : null;
        }
        if (hmVarZu != null) {
            hmVarZu.fxn(this);
        }
        return hmVarZu;
    }

    public boolean uc() {
        ckl cklVar;
        return ew() && !mr() && (cklVar = this.pbp) != null && cklVar.fxn() == 1;
    }

    public boolean ud() {
        return (TextUtils.isEmpty(rmu()) || TextUtils.isEmpty(je())) ? false : true;
    }

    public String uhw() {
        return this.de;
    }

    public List<String> ul() {
        return this.ei;
    }

    public List<String> um() {
        return this.ax;
    }

    public tw ums() {
        return this.rvq;
    }

    public String unf() {
        return this.ud;
    }

    public ke us() {
        return this.oqb;
    }

    public int uws() {
        return this.qn;
    }

    public int uz() {
        return this.bfa;
    }

    public int va() {
        return this.wh;
    }

    public boolean vak() {
        bx bxVar = this.dx;
        return bxVar != null && bxVar.fxn() > 0;
    }

    public rlu vd() {
        return this.fe;
    }

    public int vkm() {
        JSONObject jSONObject;
        int i = this.ew;
        return (Integer.MIN_VALUE != i || (jSONObject = this.tyi) == null) ? i : jSONObject.optInt("click_trigger_type", 0);
    }

    public int vrf() {
        int i = this.ul;
        if (i > 0) {
            return i;
        }
        return 20;
    }

    public String vt() {
        return this.bz;
    }

    public int vts() {
        return this.zc;
    }

    public int wb() {
        return this.izz;
    }

    public boolean wc() {
        return this.dsy;
    }

    public String wh() {
        return this.iqs;
    }

    public JSONObject wj() {
        if (this.an == null) {
            try {
                if (!TextUtils.isEmpty(this.zz)) {
                    this.an = new JSONObject(this.zz);
                }
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.dx.gff("MaterialMeta", e.getMessage());
            }
        }
        return this.an;
    }

    public boolean xa() {
        return this.ly == 2;
    }

    public boolean xap() {
        return md() == 7;
    }

    public boolean xdg() {
        return this.fa;
    }

    public String xga() {
        return this.hb;
    }

    public boolean xir() {
        return this.yo;
    }

    public int xs() {
        JSONObject jSONObjectWj = wj();
        if (jSONObjectWj != null) {
            return jSONObjectWj.optInt("rit", 0);
        }
        return 0;
    }

    public int xtn() {
        sg sgVar = this.hyg;
        if (sgVar == null) {
            return 2;
        }
        return sgVar.kg();
    }

    public boolean yd() {
        return this.au;
    }

    public int yhx() {
        return this.rp;
    }

    public int ync() {
        return this.pek;
    }

    public int yo() {
        return this.fsb;
    }

    public String yup() {
        return this.zz;
    }

    public int yvh() {
        String strValueOf;
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarHm = hm();
        if (fxnVarHm != null && fxnVarHm.mvp() != null) {
            return fxnVarHm.mvp().jq();
        }
        if (rrd() != null) {
            strValueOf = rrd().getCodeId();
        } else {
            int iXs = xs();
            strValueOf = iXs != 0 ? String.valueOf(iXs) : null;
        }
        if (strValueOf != null) {
            return com.bytedance.sdk.openadsdk.core.rmu.hm().je(strValueOf);
        }
        return 5;
    }

    public boolean yws() {
        return this.vt;
    }

    public int yx() {
        return this.jg;
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg zc() {
        return this.bgy;
    }

    public int zk() {
        return this.qgl;
    }

    public boolean zn() {
        return this.pc;
    }

    public int zu() {
        return this.hie;
    }

    public kg zv() {
        return this.ii;
    }

    public String zz() {
        return this.uws;
    }

    public static boolean gff(jz jzVar) {
        return (jzVar == null || jzVar.zc() == null || jzVar.zc().hm() != 7 || ggo.kg(jzVar)) ? false : true;
    }

    public static boolean hm(jz jzVar) {
        return (jzVar == null || jzVar.zc() == null || jzVar.zc().fxn() != 1) ? false : true;
    }

    private static long tw(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    public void ax(int i) {
        this.ncz = i;
    }

    public void bx(int i) {
        this.lz = i;
    }

    public void ci(int i) {
        this.nu = i;
    }

    public void ckl(int i) {
        this.fqm = i;
    }

    public void dgx(String str) {
        this.hwa = str;
    }

    public void dx(int i) {
        this.bmc = i;
    }

    public int fe() {
        return this.ij;
    }

    public void fqt(int i) {
        this.ckl = i;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        if (fxnVar != null) {
            this.jz = fxnVar;
        }
    }

    public void ggo(int i) {
        this.ln = i;
    }

    public void hie(String str) {
        this.de = str;
    }

    public void ij(int i) {
        this.ul = i;
    }

    public void ils(int i) {
        this.izz = i;
    }

    public void iwp(int i) {
        this.on = i;
    }

    public void je(int i) {
        this.vkm = i;
    }

    public String jq() {
        return this.bx;
    }

    public void jz(int i) {
        this.bfa = i;
    }

    public void kee(int i) {
        this.rrd = i;
    }

    public void kwc(int i) {
        this.zu = i;
    }

    public void mve(int i) {
        this.en = i;
    }

    public void mvp(String str) {
        this.uws = str;
    }

    public void pjf(int i) {
        this.ly = i;
    }

    public void qhf(int i) {
        this.um = i;
    }

    public void rlu(String str) {
        this.mq = str;
    }

    public void rmu(int i) {
        this.cj = i;
    }

    public void rz(int i) {
        this.afz = i;
    }

    public void ud(int i) {
        this.jt = i;
    }

    public void uhw(int i) {
        this.pgj = i;
    }

    public void ums(int i) {
        this.jg = i;
    }

    public void wc(int i) {
        this.pfi = i;
    }

    public void xdg(int i) {
        this.qx = i;
    }

    public void xtn(int i) {
        this.tw = i;
    }

    public void yws(int i) {
        this.ums = i;
    }

    public void zk(int i) {
        this.fco = Math.max(0, i);
    }

    public void zn(int i) {
        this.gi = i;
    }

    public void zu(int i) {
        this.qu = i;
    }

    public static JSONObject gff(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.dx.gff("MaterialMeta", e.getMessage());
            return null;
        }
    }

    public static boolean kg(jz jzVar) {
        return (fxn(jzVar) || gff(jzVar)) ? false : true;
    }

    private String swx(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return com.bytedance.sdk.component.utils.xdg.fxn(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("MaterialMeta", "generate icon key error", th.getMessage());
            return null;
        }
    }

    public void ax(String str) {
        this.pjf = str;
    }

    public void bx(String str) {
        this.hb = str;
    }

    public String ci(String str) {
        JSONObject jSONObjectWj = wj();
        return jSONObjectWj != null ? jSONObjectWj.optString("rit", str) : str;
    }

    public void ckl(String str) {
        this.uz = str;
    }

    public void dgx(int i) {
        this.gaw = i;
    }

    public void dx(String str) {
        this.ps = str;
    }

    public void fxn(int i) {
        this.zn = i;
    }

    public void ggo(String str) {
        this.bz = str;
    }

    public void hie(int i) {
        this.vts = i;
    }

    public void ij(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f20139sg = com.bytedance.sdk.openadsdk.bx.fxn.gff.gff;
        } else {
            this.f20139sg = str;
        }
    }

    public void ils(String str) {
        this.wj = str;
    }

    public void iwp(String str) {
        this.np = str;
    }

    public void je(String str) {
        this.wc = str;
    }

    public void jq(String str) {
        this.rni = str;
    }

    public void jz(String str) {
        this.kwc = str;
    }

    public void mve(String str) {
        this.iqs = str;
    }

    public void mvp(int i) {
        this.zc = i;
    }

    public void rlu(int i) {
        this.jch = i;
    }

    public void rmu(String str) {
        this.xtn = str;
    }

    public void rz(String str) {
        this.auv = str;
    }

    public void tw(String str) {
        this.di = str;
    }

    public void ud(String str) {
        this.zk = str;
    }

    public void uhw(String str) {
        this.ud = str;
    }

    public void ums(String str) {
        this.deg = str;
    }

    public void xdg(String str) {
        this.kwn = str;
    }

    public void yws(String str) {
        this.iwp = str;
    }

    public void zn(String str) {
        this.op = str;
    }

    public void zu(String str) {
        this.gb = str;
    }

    public static int hm(String str) {
        return fxn(gff(str));
    }

    public static double kg(String str) {
        return jq(gff(str));
    }

    public static boolean sg(jz jzVar) {
        Object obj;
        if (jzVar == null) {
            return false;
        }
        try {
            Map<String, Object> mapOf = jzVar.of();
            if (mapOf == null || (obj = mapOf.get(TTAdConstant.SDK_BIDDING_TYPE)) == null) {
                return false;
            }
            return 2 == Integer.parseInt(obj.toString());
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void dgx(boolean z) {
        this.jv = z;
    }

    public void fsb(int i) {
        if (i < 0 || i > 30) {
            i = 6;
        }
        this.bh = i;
    }

    public void fxn(long j) {
        this.xdg = j;
    }

    public void hie(boolean z) {
        this.mvp = z;
    }

    public void jq(int i) {
        this.qn = i;
    }

    public void ke(int i) {
        this.ils = i;
    }

    public void mvp(boolean z) {
        this.fxn = z;
    }

    public void rlu(boolean z) {
        this.yo = z;
    }

    public void tw(boolean z) {
        this.dsy = z;
    }

    public void zu(boolean z) {
        this.rb = z;
    }

    public static boolean fxn(jz jzVar, boolean z, boolean z2, boolean z3, boolean z4) {
        if (fxn(jzVar) || z4 || jzVar == null || jzVar.zc() == null || TextUtils.isEmpty(jzVar.zc().mvp())) {
            return false;
        }
        return gff(jzVar) ? z3 : (jzVar.zc() == null || jzVar.zc().fxn() != 1) ? z : z2;
    }

    public void ei(int i) {
        this.of = i;
    }

    public void hm(boolean z) {
        this.fa = z;
    }

    public void jq(boolean z) {
        this.dpn = z;
    }

    public void ke(String str) {
        this.zz = str;
    }

    public void tw(int i) {
        this.ij = i;
    }

    public static boolean bh(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        int iPfi = jzVar.pfi();
        return iPfi == 5 || iPfi == 15 || iPfi == 50;
    }

    public static String kg(Context context, jz jzVar) {
        if (context != null && jzVar != null) {
            try {
                if (jzVar.lu() != 8) {
                    if (jzVar.ums().fxn()) {
                    }
                }
                String strFxn = com.bytedance.sdk.openadsdk.core.fxn.fxn.fxn(context);
                if (TextUtils.isEmpty(strFxn)) {
                    return null;
                }
                return strFxn;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("MaterialMeta", th.getMessage());
            }
        }
        return null;
    }

    public void deg(int i) {
        this.asy = i;
    }

    public void gff(int i) {
        this.hie = i;
    }

    public void hm(int i) {
        this.jpi = i;
    }

    public void swx(int i) {
        this.pek = i;
    }

    public void bh(String str) {
        this.uhw = str;
    }

    public void gff(boolean z) {
        this.gs = z;
    }

    public void hm(JSONObject jSONObject) {
        this.opx = jSONObject;
    }

    public void ps(int i) {
        this.rp = i;
    }

    public static boolean rb(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        int iPfi = jzVar.pfi();
        return jzVar.ew() || iPfi == 5 || iPfi == 15 || iPfi == 50;
    }

    public void bh(boolean z) {
        this.tj = z;
    }

    public void gff(je jeVar) {
        this.ggo.add(jeVar);
    }

    public void hm(long j) {
        this.jq = j;
    }

    public void np(int i) {
        this.fsb = i;
    }

    public void sg(String str) {
        this.kz = str;
    }

    public static boolean fxn(jz jzVar) {
        return (jzVar == null || jzVar.zc() == null || jzVar.zc().hm() != 1) ? false : true;
    }

    public void bh(int i) {
        this.ojs = i;
    }

    public void gff(JSONObject jSONObject) {
        this.lu = jSONObject;
    }

    public void sg(boolean z) {
        this.lmy = z;
    }

    public static com.bytedance.sdk.openadsdk.core.rlu.fxn.kg fxn(String str, jz jzVar) {
        jzVar.ps(0);
        int iMd = jzVar.md();
        int i = 3;
        if (iMd == 3) {
            i = 4;
        } else if (iMd == 7) {
            i = 1;
        } else if (iMd == 8) {
            i = 2;
        }
        com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVar = new com.bytedance.sdk.openadsdk.core.rlu.fxn.kg(str, jzVar.oqb(), jzVar.tut(), jzVar.yhx(), jzVar.amy(), i);
        kgVar.fxn(com.bytedance.sdk.openadsdk.ums.fxn.fxn("video_error_conf", 0));
        return kgVar;
    }

    public void bh(JSONObject jSONObject) {
        this.vd = jSONObject;
    }

    public void gff(com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar) {
        this.ig = kgVar;
    }

    public void kg(int i) {
        this.ke = i;
    }

    public void rb(String str) {
        this.bx = str;
    }

    public void sg(int i) {
        fxn(i, -1);
    }

    public void gff(long j) {
        this.rlu = j;
    }

    public void kg(boolean z) {
        this.mve = z;
    }

    public void rb(boolean z) {
        this.ibh = z;
    }

    public void sg(JSONObject jSONObject) {
        this.ii.fxn(jSONObject);
    }

    public void kg(com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVar) {
        this.vrf = fxnVar;
        com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn(fxnVar, "endcard");
    }

    public void rb(int i) {
        this.qgl = i;
    }

    public void rb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.ils = 4;
        this.kwc = jSONObject.optString("id");
        this.kwn = jSONObject.optString("source");
        bh bhVar = new bh();
        this.fqt = bhVar;
        bhVar.gff(jSONObject.optString(on.o.on));
        this.fqt.kg(jSONObject.optString("name"));
        this.fqt.fxn(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    public static long fxn(String str) {
        return tw(gff(str));
    }

    public void kg(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.ta = 2;
        } else {
            this.ta = (int) d;
        }
    }

    public static int fxn(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public void kg(JSONObject jSONObject) {
        this.tyi = jSONObject;
    }

    public static String fxn(Context context, jz jzVar) {
        if (context == null || jzVar == null || !((jzVar.md() == 8 || jzVar.md() == 7) && jzVar.qu())) {
            return null;
        }
        String strKg = kg(context, jzVar);
        if (TextUtils.isEmpty(strKg) || com.bytedance.sdk.openadsdk.core.fxn.fxn.fxn() != 1) {
            return null;
        }
        return strKg;
    }

    public void kg(je jeVar) {
        this.qhf = jeVar;
    }

    public void kg(long j) {
        this.rns = j;
    }

    private JSONObject kg(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(kg(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public void fxn(boolean z) {
        this.rmu = z;
    }

    public void fxn(tw twVar) {
        this.rvq = twVar;
    }

    public void fxn(ums umsVar) {
        this.gq = umsVar;
    }

    public void fxn(ud udVar) {
        this.ri = udVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.dgx.tw.fxn fxnVar) {
        this.wb = fxnVar;
        com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn(fxnVar, "endcard");
    }

    public void fxn(sg sgVar) {
        this.hyg = sgVar;
    }

    public void fxn(ggo ggoVar) {
        this.xga = ggoVar;
    }

    public void fxn(int i, int i2) {
        this.yws = i;
        this.ij = i;
        if (this.oox == null) {
            this.ij = 0;
            return;
        }
        if (i2 <= 0) {
            i2 = md();
        }
        if (this.oox.getDurationSlotType() != 3 && i2 != 3) {
            if (this.oox.getDurationSlotType() != 7 && this.oox.getDurationSlotType() != 8 && i2 != 7 && i2 != 8) {
                if (!this.dsy && ggo.kg(this)) {
                    this.ij = 4;
                    return;
                }
                if (this.yws == 4 && !ggo.kg(this)) {
                    this.ij = 0;
                }
                int i3 = this.yws;
                if (i3 == 41) {
                    this.ij = 41;
                    return;
                }
                if (i >= 5) {
                    this.ij = 0;
                    return;
                }
                if (i3 == 2 && lu() != 3) {
                    this.ij = 0;
                    return;
                } else {
                    if (i == 0 || (i == 1 && lu() != 3)) {
                        this.ij = 0;
                        return;
                    }
                    return;
                }
            }
            if (!this.dsy) {
                if (ggo.gff(this)) {
                    this.ij = 12;
                    return;
                } else if (ggo.kg(this)) {
                    this.ij = 9;
                    return;
                }
            }
            if (this.yws == 5 && !dx.hm(this)) {
                this.ij = 7;
            }
            if (this.yws == 6 && !dx.kg(this)) {
                this.ij = 7;
            }
            if (this.yws == 8 && uz() != 100) {
                this.ij = 7;
            }
            if (this.yws == 19 && TextUtils.isEmpty(this.wc)) {
                this.ij = 7;
            }
            if (this.yws == 20 && TextUtils.isEmpty(this.wc)) {
                this.ij = 7;
            }
            if (this.yws == 38 && !dx.gff(this)) {
                this.ij = 7;
            }
            if (i < 5) {
                this.ij = 7;
                return;
            }
            return;
        }
        this.ij = 14;
    }

    public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar) {
        this.mcr = kgVar;
    }

    public static void kg(jz jzVar, JSONObject jSONObject) throws JSONException {
        bh bhVarBz = jzVar.bz();
        if (bhVarBz != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("app_name", bhVarBz.kg());
            jSONObject2.put("package_name", bhVarBz.gff());
            jSONObject2.put(DownloadModel.DOWNLOAD_URL, bhVarBz.fxn());
            jSONObject2.put("score", bhVarBz.hm());
            jSONObject2.put("comment_num", bhVarBz.rb());
            jSONObject2.put("app_size", bhVarBz.bh());
            jSONObject2.put("app_category", bhVarBz.sg());
            jSONObject.put("app", jSONObject2);
        }
    }

    public void fxn(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.ctw = 1;
        } else {
            this.ctw = (int) d;
        }
    }

    public void fxn(dgx dgxVar) {
        this.hx = dgxVar;
    }

    public void fxn(AdSlot adSlot) {
        this.oox = adSlot;
    }

    public void fxn(fxn fxnVar) {
        this.oot = fxnVar;
        com.bytedance.sdk.component.adexpress.fxn.gff.hm hmVarCj = cj();
        if (hmVarCj != null && !bmc()) {
            com.bytedance.sdk.component.adexpress.fxn.kg.kg.fxn(hmVarCj);
        }
        if (fxnVar == null || TextUtils.isEmpty(fxnVar.rlu())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn(gd(), "ad");
    }

    public void fxn(rz rzVar) {
        this.ync = rzVar;
        if (rzVar == null || TextUtils.isEmpty(rzVar.gff())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.dgx.fxn.kg.fxn().fxn(xk(), "adv3");
    }

    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar) {
        this.bgy = kgVar;
    }

    public void fxn(zu zuVar) {
        this.ib = zuVar;
    }

    public void fxn(je jeVar) {
        fxn(jeVar, dgx);
        String strSwx = swx(jeVar.fxn());
        if (!TextUtils.isEmpty(strSwx)) {
            jeVar.kg(strSwx);
        }
        this.swx = jeVar;
    }

    private void fxn(je jeVar, int i) {
        if (jeVar != null) {
            try {
                if (TextUtils.isEmpty(jeVar.fxn())) {
                    return;
                }
                if (jeVar.kg() == 0 && jeVar.gff() == 0) {
                    jeVar.fxn(i);
                    jeVar.kg(i);
                    return;
                }
                if (jeVar.kg() == 0) {
                    if (jeVar.gff() > i) {
                        jeVar.kg(i);
                        jeVar.fxn(i);
                        return;
                    } else {
                        jeVar.fxn(jeVar.gff());
                        return;
                    }
                }
                if (jeVar.gff() == 0) {
                    if (jeVar.kg() > i) {
                        jeVar.kg(i);
                        jeVar.fxn(i);
                        return;
                    } else {
                        jeVar.kg(jeVar.kg());
                        return;
                    }
                }
                if (jeVar.kg() > jeVar.gff()) {
                    if (jeVar.kg() > i) {
                        jeVar.kg((int) (i / (jeVar.kg() / jeVar.gff())));
                        jeVar.fxn(i);
                        return;
                    }
                    return;
                }
                if (jeVar.gff() > i) {
                    jeVar.fxn((int) (i * (jeVar.kg() / jeVar.gff())));
                    jeVar.kg(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void fxn(bh bhVar) {
        this.fqt = bhVar;
    }

    public void fxn(rlu rluVar) {
        this.fe = rluVar;
    }

    public void fxn(FilterWord filterWord) {
        this.ci.add(filterWord);
    }

    public void fxn(Map<String, Object> map) {
        this.yx = map;
    }

    public void fxn(float f) {
        this.rhk = f;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar) {
        this.unf = fxnVar;
    }

    public void fxn(rmu rmuVar) {
        this.yup = rmuVar;
    }

    public void fxn(ckl cklVar) {
        this.pbp = cklVar;
    }

    public void fxn(zn znVar) {
        this.amy = znVar;
    }

    public void fxn(PAGBannerSize pAGBannerSize) {
        this.yhx = pAGBannerSize;
    }

    public void fxn(ke keVar) {
        this.oqb = keVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.bx.fxn.kg kgVar) {
        this.md = kgVar;
    }

    public void fxn(ax axVar) {
        this.tut = axVar;
    }

    public void fxn(rb rbVar) {
        this.je = rbVar;
    }

    public void fxn(bx bxVar) {
        this.dx = bxVar;
    }

    public static void fxn(jz jzVar, JSONObject jSONObject) throws JSONException {
        List<je> listMq = jzVar.mq();
        if (listMq != null) {
            JSONArray jSONArray = new JSONArray();
            for (je jeVar : listMq) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", jeVar.fxn());
                jSONObject2.put("height", jeVar.gff());
                jSONObject2.put("width", jeVar.kg());
                jSONObject2.put("image_preview", jeVar.bh());
                jSONObject2.put("image_key", jeVar.sg());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("image", jSONArray);
        }
    }
}
