package com.thinkup.expressad.foundation.o0;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.basead.n.m;
import com.thinkup.core.common.n.mo;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.oom;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0 extends mm implements com.thinkup.expressad.on.o, Serializable {
    private static final int ay = 100;
    public static final String m = "ad_tpl_url";
    public static final String m0 = "imp_report_type";
    public static final int m00 = -2;
    public static final String m000 = "mp";
    public static final int m00m = 3;
    public static final int m00n = 4;
    public static final String m00o = "pv_urls";
    public static final int m0m = 1;
    public static final int m0m0 = 2;
    public static final int m0mm = 2;
    public static final int m0mn = 3;
    public static final int m0mo = 1;
    public static final String m0n = "id";
    public static final int m0n0 = 4;
    public static final int m0nm = 9;
    public static final int m0nn = 12;
    public static final int m0no = 8;
    public static final int m0o = -2;
    public static final int m0o0 = 1;
    public static final int m0om = 3;
    public static final int m0on = 1;
    public static final int m0oo = 2;
    public static final String mm = "plct";
    public static final String mm0 = "icon_url";
    public static final int mm00 = 1;
    public static final String mm0m = "impression";
    public static final String mm0n = "start";
    public static final int mm0o = 2;
    public static final String mmm = "image_size";
    public static final String mmm0 = "mute";
    public static final String mmmm = "click";
    public static final String mmmn = "pause";
    public static final String mmmo = "unmute";
    public static final String mmn = "app_size";
    public static final String mmn0 = "resume";
    public static final String mmnm = "endcard";
    public static final String mmnn = "close";
    public static final String mmno = "error";
    public static final String mmo = "image_url";
    public static final String mmo0 = "first_quartile";
    public static final String mmom = "third_quartile";
    public static final String mmon = "complete";
    public static final String mmoo = "midpoint";
    public static final String mn = "plctb";
    public static final String mn0 = "impression_url";
    public static final String mn00 = "video_click";
    public static final String mn0m = "play_percentage";
    public static final String mn0n = "ad_tracking";
    public static final String mn0o = "endcard_show";
    public static final String mnm = "wtick";
    public static final String mnn = "deep_link";
    public static final String mno = "click_url";
    public static final String mno0 = "rv";
    public static final int mnom = 1;
    public static final int mnon = 0;
    public static final int mnoo = -1;
    public static final String mo = "at_ac_b";
    public static final String mo0 = "unitId";
    public static final int mo00 = 0;
    public static final String mo0m = "video_end_type";
    public static final int mo0n = 1;
    public static final int mo0o = 0;
    public static final String mom = "desc";
    public static final int mom0 = 100;
    public static final String momn = "ready_rate";
    public static final int momo = 2;
    public static final String mon = "package_name";
    public static final String mon0 = "tmp_ids";
    public static final String monm = "endcard_url";
    public static final String monn = "playable_ads_without_video";
    public static final String mono = "ext_data";
    public static final String moo = "title";
    public static final int moo0 = 2;
    public static final int moom = 4;
    public static final int moon = 5;
    public static final int mooo = 3;
    public static final String n = "ad_html";
    public static final String n0 = "banner_url";
    public static final String n00 = "user_activation";
    public static final String n0m = "template";
    public static final String n0n = "ad_source_id";
    public static final String n0o = "notice_url";
    public static final String nm = "creative_id";
    public static final String nm0 = "link_type";
    public static final String nmm = "number_rating";
    public static final String nmn = "ctatext";
    public static final String nmo = "rating";
    public static final String nn = "vid_crtv_id";
    public static final String nn0 = "c_ct";
    public static final String nnm = "video_length";
    public static final String nnn = "video_size";
    public static final String nno = "video_url";
    public static final String no = "banner_html";
    public static final String no0 = "fca";
    public static final String nom = "click_mode";
    public static final String non = "landing_type";
    public static final String noo = "fcb";
    public static final String o = "o0";
    public static final String o0 = "cmpt=1";
    public static final String o00 = "ec_crtv_id";
    public static final String o000 = "video_resolution";
    public static final String o00m = "endcard_click_result";
    public static final String o00n = "ctype";
    public static final String o00o = "watch_mile";
    public static final String o0m = "ec_temp_id";
    public static final String o0m0 = "guidelines";
    public static final String o0mm = "reward_amount";
    public static final String o0mn = "reward_name";
    public static final String o0mo = "offer_type";
    public static final String o0n = "mraid";
    public static final String o0n0 = "use_skip_time";
    public static final String o0nm = "md5_file";
    public static final String o0nn = "c_toi";
    public static final String o0no = "prog_bar";
    public static final String o0o = "local_rid";
    public static final String o0o0 = "adv_imp";
    public static final String o0om = "sec";
    public static final String o0on = "url";
    public static final String o0oo = "t_imp";
    public static final String om = "fac";
    public static final String om0 = "maitve_src";
    public static final String om00 = "jm_pd";
    public static final String om0m = "oc_type";
    public static final String om0n = "oc_time";
    public static final String omm = "token_r";
    public static final String omm0 = "ia_rst";
    public static final String ommm = "ia_ori";
    public static final String ommn = "ad_type";
    public static final String ommo = "ia_url";
    public static final String omn = "encrypt_p";
    public static final String omn0 = "ia_ext1";
    public static final String omnm = "is_download_zip";
    public static final String omnn = "ia_cache";
    public static final String omno = "ia_ext2";
    public static final String omo = "vcn";
    public static final String omo0 = "t_list";
    public static final String omom = "omid";
    public static final String omon = "ia_icon";
    public static final String omoo = "adchoice";
    public static final String on = "at_cd_rate";
    public static final String on0 = "view_com_time";
    public static final String on00 = "imp_ua";
    public static final int on0m = 1;
    public static final int on0n = 1;
    public static final String on0o = "c_ua";
    public static final String onm = "cbd";
    public static final String onm0 = "gif_url";
    public static final String onmm = "plycmpt_track";
    public static final String onmn = "aks";
    public static final String onmo = "dropout_track";
    public static final String onn = "vst";
    public static final String onn0 = "k";
    public static final String onnm = "r";
    public static final String onnn = "al";
    public static final String onno = "q";
    public static final String ono = "adspace_t";
    public static final String ono0 = "iex";
    public static final String onom = "nv_t2";
    public static final String onon = "impression_t2";
    public static final String onoo = "ts";
    public static final String oo = "tp_offer";
    public static final String oo0 = "mraid_src";
    public static final int oo00 = 2;
    public static final String oo0m = "rtins_type";
    public static final String oo0n = "ad_url_list";
    public static final String oo0o = "5";
    public static final String oom = "hb";
    public static final String oom0 = "vck_t";
    public static final String oomm = "privacy_url";
    public static final String oomn = "show_privacy_btn";
    public static final String oomo = "rs_ignc_r";
    public static final String oon = "maitve";
    public static final String oon0 = "aab";
    public static final int oonm = 2;
    public static final String oonn = "rw_pl";
    public static final int oono = 1;
    public static final String ooo = "timestamp";
    public static final String ooo0 = "retarget_offer";
    public static final String ooom = "flb_skiptime";
    public static final String ooon = "vctn_t";
    public static final String oooo = "flb";
    private static final long u = 1;
    private int G;
    private int H;
    private int I;
    private String J;
    private String K;
    private String L;
    private String M;
    private String N;
    private int O;
    private boolean P;
    private boolean R;
    private int S;
    private int U;
    private String V;
    private int W;
    private int X;
    private String Y;
    private int Z;
    private int a;
    private String aB;
    private String aC;
    private int aD;
    private String aE;
    private String aH;
    private o00 aJ;
    private String aK;
    private String aL;
    private int aM;
    private long aN;
    private String aO;
    private String aP;
    private int aQ;
    private String aR;
    private int aS;
    private m aT;
    private n aU;
    private com.thinkup.expressad.m.o.m aV;
    private int aY;
    private int aa;
    private int ab;
    private String ac;
    private int ad;
    private String ae;
    private String af;
    private int ag;
    private String ah;
    private int ai;
    private String aj;
    private HashMap<String, String> ak;
    private String al;
    private String am;
    private String an;
    private String ao;
    private String ap;
    private boolean aq;
    private String as;
    private boolean at;
    private boolean au;
    private int aw;
    private String az;
    private String b;
    private ArrayList<Integer> ba;
    private com.thinkup.expressad.foundation.o0.o be;
    private String bh;
    private int bj;
    private int bl;
    private int bm;
    private int c;
    private String d;
    private int e;
    private int f;
    private String g;
    private String h;
    private int i;
    private String j;
    private o k;
    private long nm00;
    private int nmom;
    private boolean nn0o;
    private int nnmn;
    private int nnn0;
    private int nnnm;
    private int nnnn;
    private int nnno;
    private List<String> nonn;
    public o0m om0o;
    private int p;
    private String q;
    private String w;
    private int nomn = 1;
    private String non0 = "";
    private String nono = "";
    private boolean nonm = false;
    private int nm0o = 0;
    private int nm0m = 0;
    private int nm0n = 0;
    private int nmo0 = 0;
    private int nmoo = 0;
    private int nmon = -2;
    private int nmm0 = -2;
    private long nmmo = 0;
    private long nmmm = 0;
    private String nmmn = "";
    private String nmn0 = "";
    private long nmno = 0;
    private long nmnm = 0;
    private long nmnn = 0;
    private long nn00 = 0;
    private int nn0m = 0;
    private int nn0n = 0;
    private String nno0 = "";
    private boolean nnoo = false;
    private int nnom = 0;
    private boolean nnon = false;
    private String nnm0 = "";
    private int nnmo = 0;
    private int nnmm = -1;
    private int l = 0;
    private String r = "";
    private int s = 1;
    private int t = 1;
    private int v = 6;
    private int x = -1;
    private String y = "";
    private String z = "";
    private String A = "";
    private int B = 0;
    private String C = "";
    private boolean D = false;
    private String E = "";
    private String F = "";
    private boolean Q = false;
    private String T = "";
    private String ar = "";
    private int av = 2;
    public String momm = "";
    private int ax = -1;
    private int aA = 1;
    private int aF = 0;
    private int aG = 2;
    private int aI = 1;
    private boolean aW = false;
    private String aX = null;
    private String aZ = "";
    private int bb = 2;
    private int bc = 1;
    private int bd = -1;
    private boolean bf = false;
    private boolean bg = false;
    public boolean mnm0 = false;
    private int bi = 0;
    public boolean mnmo = false;
    private int bk = 0;
    private int bn = mo.on.m.o;
    private int bo = 1;

    public static final class m implements Serializable {
        public Map<Integer, String> n0;
        public boolean o = false;
        public boolean m = false;
        public boolean n = false;
        public boolean o0 = false;
        public boolean oo = false;
        public boolean om = false;
        public boolean on = false;
        public boolean m0 = false;
        public boolean mo = false;
        public boolean mm = false;
        public boolean mn = false;
    }

    public static final class n implements Serializable {
        public static final String m = "template_url";
        public static final String n = "orientation";
        public static final String o = "video_template";
        public static final String o0 = "paused_url";
        private static final int om = 1;
        public static final String oo = "image";
        private int m0;
        private String mm;
        private String mn;
        private int mo;
        private List<o> n0;
        private String on;

        public static final class o implements Serializable {
            public List<String> m = new ArrayList();
            public String o;
        }

        private n(String str) {
            this.on = str;
        }

        private void m(String str) {
            this.on = str;
        }

        public final int n() {
            return this.mo;
        }

        public final String o0() {
            return this.mm;
        }

        public final List<o> om() {
            return this.n0;
        }

        public final String oo() {
            return this.mn;
        }

        private void n(String str) {
            this.mm = str;
        }

        private static n o0(String str) {
            try {
                if (omo.m(str)) {
                    return o(new JSONObject(str));
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }

        public final int m() {
            return this.m0;
        }

        public final String o() {
            return this.on;
        }

        private void m(int i) {
            this.mo = i;
        }

        private void o(int i) {
            this.m0 = i;
        }

        public final void o(String str) {
            this.mn = omm.o0(str);
        }

        private void o(List<o> list) {
            this.n0 = list;
        }

        public static n o(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            try {
                if (!omo.m(jSONObject.toString())) {
                    return null;
                }
                n nVar = new n(jSONObject.toString());
                nVar.m0 = jSONObject.optInt(o, 1);
                nVar.o(jSONObject.optString("template_url"));
                nVar.mo = jSONObject.optInt("orientation");
                nVar.mm = jSONObject.optString(o0);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image");
                if (jSONObjectOptJSONObject != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        List<String> listO = oom.o(jSONObjectOptJSONObject.optJSONArray(next));
                        if (listO != null && listO.size() > 0) {
                            o oVar = new o();
                            oVar.o = next;
                            oVar.m.addAll(listO);
                            arrayList.add(oVar);
                        }
                    }
                    nVar.n0 = arrayList;
                }
                return nVar;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static final class o implements Serializable {
        public static final String m = "adchoice_link";
        public static final String m0 = "adv_logo";
        public static final String n = "adchoice_icon";
        public static final String o = "ad_logo_link";
        public static final String o0 = "adchoice_size";
        public static final String om = "platform_logo";
        public static final String on = "adv_name";
        public static final String oo = "platform_name";
        private String mo = "";
        private String mm = "";
        private String mn = "";
        private String n0 = "";
        private String no = "";
        private String nm = "";
        private String nn = "";
        private String o00 = "";
        private int o0o = 0;
        private int o0m = 0;
        private String o0n = "";

        private void m(int i) {
            this.o0m = i;
        }

        private String m0() {
            return this.no;
        }

        private String mm() {
            return this.nn;
        }

        private String mn() {
            return this.o00;
        }

        private String mo() {
            return this.nm;
        }

        private void n(String str) {
            this.o0n = str;
        }

        private boolean n0() {
            return (TextUtils.isEmpty(this.mm) || TextUtils.isEmpty(this.n0) || TextUtils.isEmpty(this.mn)) ? false : true;
        }

        private void o(int i) {
            this.o0o = i;
        }

        private void o0(String str) {
            this.mo = str;
        }

        private int om() {
            return this.o0m;
        }

        private String on() {
            return this.mo;
        }

        private int oo() {
            return this.o0o;
        }

        private void m0(String str) {
            this.nm = str;
        }

        private void mm(String str) {
            this.o00 = str;
        }

        private static int mn(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            try {
                if (str.contains(TextureRenderKeys.KEY_IS_X) && (strArrSplit = str.split(TextureRenderKeys.KEY_IS_X)) != null && strArrSplit.length > 1) {
                    return Integer.parseInt(strArrSplit[1]);
                }
            } catch (NumberFormatException | Exception unused) {
            }
            return 0;
        }

        private void mo(String str) {
            this.nn = str;
        }

        private void om(String str) {
            this.n0 = str;
        }

        private void on(String str) {
            this.no = str;
        }

        private void oo(String str) {
            this.mn = str;
        }

        public final String m() {
            return this.mm;
        }

        public final String n() {
            return this.mn;
        }

        public final String o() {
            return this.o0n;
        }

        public final String o0() {
            return this.n0;
        }

        public static o m(String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return o(new JSONObject(str));
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.printStackTrace();
                }
                return null;
            } catch (Throwable th) {
                if (com.thinkup.expressad.m.o) {
                    th.printStackTrace();
                }
                return null;
            }
        }

        private static int n0(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            try {
                if (str.contains(TextureRenderKeys.KEY_IS_X) && (strArrSplit = str.split(TextureRenderKeys.KEY_IS_X)) != null && strArrSplit.length > 0) {
                    return Integer.parseInt(strArrSplit[0]);
                }
            } catch (NumberFormatException | Exception unused) {
            }
            return 0;
        }

        public final void o(String str) {
            this.mm = str;
        }

        private static o o(JSONObject jSONObject) {
            o oVar;
            o oVar2 = null;
            try {
                oVar = new o();
            } catch (Exception e) {
                e = e;
            } catch (Throwable th) {
                th = th;
            }
            try {
                oVar.mn = jSONObject.optString("adchoice_icon");
                oVar.mm = jSONObject.optString("adchoice_link");
                String strOptString = jSONObject.optString("adchoice_size");
                oVar.n0 = strOptString;
                oVar.mo = jSONObject.optString(o);
                oVar.o00 = jSONObject.optString(m0);
                oVar.nn = jSONObject.optString(on);
                oVar.nm = jSONObject.optString("platform_logo");
                oVar.no = jSONObject.optString("platform_name");
                oVar.o0m = mn(strOptString);
                oVar.o0o = n0(strOptString);
                oVar.o0n = jSONObject.toString();
                return oVar;
            } catch (Exception e2) {
                e = e2;
                oVar2 = oVar;
                if (com.thinkup.expressad.m.o) {
                    e.printStackTrace();
                }
                return oVar2;
            } catch (Throwable th2) {
                th = th2;
                oVar2 = oVar;
                if (com.thinkup.expressad.m.o) {
                    th.printStackTrace();
                }
                return oVar2;
            }
        }
    }

    private void m00(String str) {
        this.j = str;
    }

    private int m000() {
        int i = this.nn0n;
        if (i == 1) {
            return i;
        }
        return 0;
    }

    private void m00m() {
        this.nnoo = true;
    }

    private long m00n() {
        return this.nmmm;
    }

    private int m00o() {
        int i = this.nn0m;
        if (i > 0) {
            return i;
        }
        return 1;
    }

    private void m0m(int i) {
        this.nnnn = i;
    }

    private int m0m0() {
        return this.p;
    }

    private String m0mm() {
        return this.j;
    }

    private int m0mn() {
        return this.i;
    }

    private String m0mo() {
        return this.q;
    }

    private void m0n(int i) {
        this.nnno = i;
    }

    private String m0n0() {
        return this.r;
    }

    private String m0nm() {
        return this.h;
    }

    private String m0nn() {
        return this.b;
    }

    private String m0no() {
        return this.g;
    }

    private void m0o(int i) {
        this.nnnm = i;
    }

    private long m0o0() {
        return this.nmnm;
    }

    private o0m m0om() {
        return this.om0o;
    }

    private int m0on() {
        return this.l;
    }

    private long m0oo() {
        return this.nmnn;
    }

    private void mm0(String str) {
        this.momm = str;
    }

    private String mm00() {
        return this.aO;
    }

    private int mm0m() {
        return this.aM;
    }

    private long mm0n() {
        return this.aN;
    }

    private String mm0o() {
        return this.aP;
    }

    private void mmm(String str) {
        this.aj = str;
    }

    private int mmm0() {
        return this.ag;
    }

    private int mmmm() {
        return this.X;
    }

    private String mmmn() {
        return this.Y;
    }

    private String mmmo() {
        return this.ah;
    }

    private void mmn(String str) {
        this.aO = str;
    }

    private int mmn0() {
        return this.Z;
    }

    private int mmnm() {
        return this.S;
    }

    private boolean mmnn() {
        return this.Q;
    }

    private int mmno() {
        return this.W;
    }

    private void mmo(int i) {
        this.aI = i;
    }

    private m mmo0() {
        return this.aT;
    }

    private String mmom() {
        return this.ac;
    }

    private String mmon() {
        return this.ae;
    }

    private int mmoo() {
        return this.ai;
    }

    private void mn0(String str) {
        this.aP = str;
    }

    private int mn00() {
        return this.O;
    }

    private int mn0m() {
        return this.I;
    }

    private int mn0n() {
        return this.x;
    }

    private int mn0o() {
        return this.H;
    }

    private void mnm(int i) {
        this.ag = i;
    }

    private String mnm0() {
        return this.aE;
    }

    private String mnmm() {
        return this.aR;
    }

    private String mnmn() {
        return this.aX;
    }

    private int mnmo() {
        return this.aQ;
    }

    private void mnn(int i) {
        this.aa = i;
    }

    private String mnn0() {
        return this.aZ;
    }

    private String mnnm() {
        ArrayList<Integer> arrayList = this.ba;
        if (arrayList == null || arrayList.size() <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            Iterator<Integer> it = this.ba.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(",");
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
            }
            return !TextUtils.isEmpty(sb) ? sb.toString() : "";
        } catch (Throwable th) {
            th.getMessage();
            return "";
        }
    }

    private int mnnn() {
        return this.bb;
    }

    private long mnno() {
        return this.nm00;
    }

    private void mno(String str) {
        this.ac = str;
    }

    private boolean mno0() {
        return this.D;
    }

    private String mnom() {
        return this.F;
    }

    private String mnon() {
        return this.az;
    }

    private int mnoo() {
        return this.G;
    }

    private void mo0(int i) {
        this.v = i;
    }

    private int mo00() {
        return this.c;
    }

    private int mo0m() {
        return this.e;
    }

    private int mo0n() {
        return this.a;
    }

    private String mo0o() {
        return this.d;
    }

    private void mom(String str) {
        this.ap = str;
    }

    private String mom0() {
        return this.al;
    }

    private String momm() {
        return this.an;
    }

    private String momn() {
        return this.ao;
    }

    private String momo() {
        return this.am;
    }

    private void mon(String str) {
        this.ar = str;
    }

    private String mon0() {
        return this.ap;
    }

    private String monm() {
        return this.aK;
    }

    private String monn() {
        return this.aj;
    }

    private String mono() {
        return this.momm;
    }

    private void moo(String str) {
        this.ao = str;
    }

    private int moo0() {
        return this.nnno;
    }

    private int moom() {
        return this.nnnn;
    }

    private int moon() {
        return this.ab;
    }

    private int mooo() {
        return this.nnnm;
    }

    private void n00(int i) {
        this.X = i;
    }

    private int n000() {
        return this.bd;
    }

    private int n00m() {
        return this.bj;
    }

    private boolean n00o() {
        return this.bg;
    }

    private void n0m(int i) {
        this.U = i;
    }

    private void n0n(int i) {
        this.W = i;
    }

    private void n0o(int i) {
        this.Z = i;
    }

    private void no0(int i) {
        this.S = i;
    }

    private void nom(int i) {
        this.aG = i;
    }

    private void noo(int i) {
        this.O = i;
    }

    private void o00m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length > 0) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (String str2 : strArrSplit) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
            }
            this.ba = arrayList;
        }
    }

    private void om0(int i) {
        this.nmom = i;
    }

    private void omm(int i) {
        this.nnom = oom.o(i);
    }

    private void omn(int i) {
        this.nnmn = i;
    }

    private void omo(int i) {
        this.nmon = i;
    }

    private void on0(int i) {
        this.nnn0 = i;
    }

    private void onm(String str) {
        this.nnm0 = str;
    }

    private int onmm() {
        return this.nm0n;
    }

    private int onmn() {
        return this.nmo0;
    }

    private void onn(String str) {
        this.q = str;
    }

    private int onn0() {
        return this.nm0o;
    }

    private int onnm() {
        return this.nomn;
    }

    private String onnn() {
        return this.nno0;
    }

    private int onno() {
        return this.nm0m;
    }

    private void ono(int i) {
        this.l = i;
    }

    private void oom(int i) {
        this.nm0o = i;
    }

    private void oon(int i) {
        this.nm0m = i;
    }

    private void ooo(int i) {
        this.nmoo = i;
    }

    public final void m(int i) {
        this.nmo0 = i;
    }

    public final String m0() {
        return this.nnm0;
    }

    public final boolean mm() {
        return this.nnoo;
    }

    public final int mn() {
        return this.nnom;
    }

    public final int mo() {
        return this.nnmo;
    }

    public final String n() {
        return this.nono;
    }

    public final boolean n0() {
        return this.nnon;
    }

    public final int nm() {
        return this.nnmm;
    }

    public final String nm0() {
        return this.J;
    }

    public final String nmm() {
        return this.A;
    }

    public final int nmn() {
        return this.B;
    }

    public final String nmo() {
        return this.K;
    }

    public final long nn() {
        return this.nmmo;
    }

    public final String nn0() {
        return this.C;
    }

    public final String nnm() {
        try {
            String str = this.z;
            StringBuilder sb = new StringBuilder();
            sb.append(com.thinkup.expressad.foundation.m0.nm.mn());
            String strO = oom.o(str, "&tun=", sb.toString());
            this.z = strO;
            return strO;
        } catch (Exception e) {
            e.getMessage();
            return this.z;
        }
    }

    public final String nnn() {
        try {
            String str = this.E;
            StringBuilder sb = new StringBuilder();
            sb.append(com.thinkup.expressad.foundation.m0.nm.mn());
            String strO = oom.o(str, "&tun=", sb.toString());
            this.E = strO;
            return strO;
        } catch (Exception e) {
            e.getMessage();
            return this.E;
        }
    }

    public final String nno() {
        try {
            String str = this.y;
            StringBuilder sb = new StringBuilder();
            sb.append(com.thinkup.expressad.foundation.m0.nm.mn());
            String strO = oom.o(str, "&tun=", sb.toString());
            this.y = strO;
            return strO;
        } catch (Exception e) {
            e.getMessage();
            return this.y;
        }
    }

    public final void no() {
        this.nnon = true;
    }

    public final String non() {
        try {
            if (!TextUtils.isEmpty(this.N)) {
                return this.N;
            }
            if (TextUtils.isEmpty(this.z)) {
                return "";
            }
            Uri uri = Uri.parse(this.z);
            if (uri != null) {
                this.N = uri.getQueryParameter("k");
            }
            return this.N;
        } catch (Exception unused) {
            return "";
        }
    }

    public final void o(int i) {
        this.nm0n = i;
    }

    public final List<String> o0() {
        return this.nonn;
    }

    public final String o00() {
        return this.nmmn;
    }

    @Override // com.thinkup.expressad.foundation.o0.mm
    public final com.thinkup.expressad.m.o.m o000() {
        return this.aV;
    }

    public final boolean o00n() {
        return this.au;
    }

    public final String o00o() {
        if (TextUtils.isEmpty(nnm())) {
            return "";
        }
        try {
            URL url = new URL(nnm());
            return url.getProtocol() + "://" + url.getHost();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final long o0m() {
        return this.nmno;
    }

    public final String o0m0() {
        return this.aC;
    }

    public final boolean o0mm() {
        return this.nonm;
    }

    public final void o0mn() {
        this.nonm = true;
    }

    public final int o0mo() {
        return this.aD;
    }

    public final long o0n() {
        return this.nn00;
    }

    public final int o0n0() {
        return this.aF;
    }

    public final void o0nm() {
        this.aW = true;
    }

    public final boolean o0nn() {
        return (TextUtils.isEmpty(this.aX) || TextUtils.isEmpty(com.thinkup.expressad.m.om0)) ? false : true;
    }

    public final boolean o0no() {
        return this.aW;
    }

    public final String o0o() {
        return this.nmn0;
    }

    public final void o0o0() {
        this.au = true;
    }

    public final int o0om() {
        return this.aA;
    }

    public final String o0on() {
        return this.aB;
    }

    public final int o0oo() {
        return this.ax;
    }

    public final int om() {
        return this.nmon;
    }

    public final int on() {
        return this.nmm0;
    }

    public final int oo() {
        return this.nmom;
    }

    public final boolean oo0() {
        return this.nn0o;
    }

    public final int oo00() {
        return this.aY;
    }

    public final com.thinkup.expressad.foundation.o0.o oo0m() {
        return this.be;
    }

    public final ArrayList<Integer> oo0n() {
        return this.ba;
    }

    public final boolean oo0o() {
        return super.m(this);
    }

    public final int oom0() {
        return this.bl;
    }

    public final int oomm() {
        return this.bk;
    }

    public final int oomn() {
        return this.bn;
    }

    public final int oomo() {
        return this.bm;
    }

    public final boolean oon0() {
        return this.bo == 1;
    }

    public final int ooo0() {
        return this.bc;
    }

    public final String ooom() {
        return this.bh;
    }

    public final int ooon() {
        return this.bi;
    }

    public final boolean oooo() {
        return this.bf;
    }

    private void m00(int i) {
        this.a = i;
    }

    private void m0m(String str) {
        this.al = str;
    }

    private void m0n(String str) {
        this.am = str;
    }

    private void m0o(String str) {
        this.w = str;
    }

    private void mm0(int i) {
        this.av = i;
    }

    private void mmm(int i) {
        this.aM = i;
    }

    private void mmn(int i) {
        this.aS = i;
    }

    private void mmo(String str) {
        this.aK = str;
    }

    private void mn0(int i) {
        this.ai = i;
    }

    private void mnm(String str) {
        this.ah = str;
    }

    private void mnn(String str) {
        this.Y = str;
    }

    private void mno(int i) {
        this.ad = i;
    }

    private void mo0(String str) {
        this.an = str;
    }

    private void mom(int i) {
        this.s = i;
    }

    private void mon(int i) {
        this.t = i;
    }

    private void moo(int i) {
        this.aw = i;
    }

    private void n00(String str) {
        this.T = str;
    }

    private void n0o(String str) {
        this.V = str;
    }

    private void nm0(int i) {
        this.I = i;
    }

    private void nmm(int i) {
        this.B = i;
    }

    private void nmn(int i) {
        this.G = i;
    }

    private void nmo(int i) {
        this.x = i;
    }

    private void nn0(int i) {
        this.ax = i;
    }

    public static String nom() {
        return "";
    }

    private void o000(String str) {
        this.aX = str;
    }

    private void o00n(int i) {
        this.bl = i;
    }

    private void o0o0(int i) {
        this.bm = i;
    }

    private void o0om(int i) {
        this.bn = i;
    }

    private void o0oo(int i) {
        this.bk = i;
        if (i == 1) {
            int i2 = this.f;
            if (i2 == 296 || i2 == 42) {
                String strNno = nno();
                String strNnn = nnn();
                if (!TextUtils.isEmpty(strNno) && !strNno.contains("imp_report_type")) {
                    this.y = strNno + "&imp_report_type=" + i;
                }
                if (TextUtils.isEmpty(strNnn) || strNnn.contains("imp_report_type")) {
                    return;
                }
                this.E = strNnn + "&imp_report_type=" + i;
            }
        }
    }

    private void onm(int i) {
        this.p = i;
    }

    private void onn(int i) {
        this.i = i;
    }

    public final String m() {
        return this.non0;
    }

    public final void m0(int i) {
        this.f = i;
    }

    public final void mm(int i) {
        this.e = i;
    }

    public final void mn(int i) {
        this.ab = i;
    }

    public final void mo(int i) {
        this.c = i;
    }

    public final void n(int i) {
        this.nmm0 = i;
    }

    public final void n0(String str) {
        this.aL = str;
    }

    public final boolean n0m() {
        return this.R;
    }

    public final void n0n() {
        this.R = true;
    }

    public final void nm(String str) {
        this.af = omm.o0(str);
    }

    @Override // com.thinkup.expressad.out.oo
    public final void nn(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.aa != 2 ? "Learn more" : "Install";
        }
        super.nn(str);
    }

    public final void no(String str) {
        this.ae = str;
    }

    public final int no0() {
        return this.aG;
    }

    public final String noo() {
        try {
            if (!TextUtils.isEmpty(this.L)) {
                return this.L;
            }
            if (TextUtils.isEmpty(this.E)) {
                return null;
            }
            Uri uri = Uri.parse(this.E);
            if (uri != null) {
                this.L = uri.getQueryParameter("k");
            }
            return this.L;
        } catch (Exception unused) {
            return null;
        }
    }

    public final int o() {
        return this.nmoo;
    }

    public final void o0(int i) {
        this.nnmo = i;
    }

    public final void o00(String str) {
        this.A = str;
    }

    public final void o0m(String str) {
        this.z = str;
    }

    public final void o0n(String str) {
        this.aB = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.aC = str;
        boolean zOo = oom.oo(str);
        int iOn = oom.on(str);
        if (zOo) {
            this.nnoo = true;
            omm(iOn);
        }
        this.bf = oom.o0(str);
    }

    public final void o0o(String str) {
        this.C = str;
    }

    public final void om(int i) {
        this.nn0m = i;
    }

    public final int om0() {
        return this.f;
    }

    public final String omm() {
        return this.w;
    }

    public final HashMap<String, String> omn() {
        return this.ak;
    }

    public final int omo() {
        return this.v;
    }

    public final void on(int i) {
        this.nnmm = i;
    }

    public final boolean on0() {
        return this.aq;
    }

    public final String ono() {
        return this.ar;
    }

    public final void oo(int i) {
        this.nn0n = i;
    }

    public final void oo0(String str) {
        this.aE = str;
    }

    public final int oom() {
        return this.nnn0;
    }

    public final o oon() {
        return this.k;
    }

    public final int ooo() {
        return this.nnmn;
    }

    private void n0m(String str) {
        this.L = str;
    }

    private void n0n(String str) {
        this.M = str;
    }

    private void nm0(String str) {
        this.E = str;
    }

    private static o00 nmm(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                o00 o00Var = new o00();
                o00Var.o0m(o(jSONObject.optJSONArray("impression")));
                o00Var.on(o(jSONObject.optJSONArray("start")));
                o00Var.m0(o(jSONObject.optJSONArray("first_quartile")));
                o00Var.mo(o(jSONObject.optJSONArray("midpoint")));
                o00Var.mm(o(jSONObject.optJSONArray("third_quartile")));
                o00Var.mn(o(jSONObject.optJSONArray("complete")));
                o00Var.o(m(jSONObject.optJSONArray("play_percentage")));
                o00Var.n0(o(jSONObject.optJSONArray("mute")));
                o00Var.no(o(jSONObject.optJSONArray("unmute")));
                o00Var.nm(o(jSONObject.optJSONArray("click")));
                o00Var.nn(o(jSONObject.optJSONArray("pause")));
                o00Var.o00(o(jSONObject.optJSONArray("resume")));
                o00Var.o0o(o(jSONObject.optJSONArray("error")));
                o00Var.o0n(o(jSONObject.optJSONArray("endcard")));
                o00Var.ooo(o(jSONObject.optJSONArray("close")));
                o00Var.oo0(o(jSONObject.optJSONArray("endcard_show")));
                o00Var.oom(o(jSONObject.optJSONArray("video_click")));
                o00Var.om(o(jSONObject.optJSONArray("impression_t2")));
                o00Var.o0(o(jSONObject.optJSONArray("dropout_track")));
                o00Var.oo(o(jSONObject.optJSONArray("plycmpt_track")));
                o00Var.o(o(jSONObject.optJSONArray(mm.no00)));
                o00Var.m(o(jSONObject.optJSONArray(mm.no0o)));
                o00Var.n(o(jSONObject.optJSONArray(mm.no0m)));
                return o00Var;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    private static Map<Integer, String> nmn(String str) {
        HashMap map = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    HashMap map2 = new HashMap();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            int iOptInt = jSONObjectOptJSONObject.optInt("sec");
                            map2.put(Integer.valueOf(iOptInt), jSONObjectOptJSONObject.optString("url"));
                        } catch (Exception e) {
                            e = e;
                            map = map2;
                            e.printStackTrace();
                            return map;
                        }
                    }
                    return map2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return map;
    }

    private void nmo(String str) {
        this.F = str;
    }

    private void nn0(String str) {
        this.az = str;
    }

    private void no0(String str) {
        this.N = str;
    }

    private void nom(String str) {
        this.K = str;
    }

    private void o000(int i) {
        if (i <= 2 && i > 0) {
            this.bc = i;
        } else {
            this.bc = 1;
        }
    }

    private void om(long j) {
        this.nmnn = j;
    }

    private void on(long j) {
        this.nn00 = j;
    }

    public final void m(String str) {
        this.nono = str;
    }

    public final void m0(String str) {
        this.b = str;
    }

    public final int m00() {
        return this.t;
    }

    public final String m0m() {
        return this.as;
    }

    public final boolean m0n() {
        return this.at;
    }

    public final int m0o() {
        return this.av;
    }

    public final void mm(String str) {
        this.as = str;
    }

    public final n mm0() {
        return this.aU;
    }

    public final int mmm() {
        return this.ad;
    }

    public final String mmn() {
        return this.af;
    }

    public final int mmo() {
        return this.aS;
    }

    public final void mn(String str) throws JSONException {
        n nVar;
        this.aH = str;
        if (TextUtils.isEmpty(this.aB) && (((nVar = this.aU) == null || TextUtils.isEmpty(nVar.mn)) && !TextUtils.isEmpty(str) && str.contains("cmpt=1"))) {
            this.aC = str;
        }
        this.bg = oom.o0(str);
        m(str, "endcard_url");
    }

    public final int mn0() {
        return this.aa;
    }

    public final String mnm() {
        return this.T;
    }

    public final int mnn() {
        return this.U;
    }

    public final Map<Integer, String> mno() {
        return nmn(this.Y);
    }

    public final void mo(String str) {
        this.d = str;
    }

    public final String mo0() {
        if (!TextUtils.isEmpty(this.aH)) {
            return this.aH + "&n_logo=0";
        }
        return this.aH;
    }

    public final String mom() {
        return this.aL;
    }

    public final o00 mon() {
        return this.aJ;
    }

    public final int moo() {
        return this.aI;
    }

    public final void n(String str) {
        this.nno0 = str;
    }

    public final void n0(int i) {
        this.aA = i;
    }

    public final String n00() {
        return this.V;
    }

    public final boolean n0o() {
        return this.P;
    }

    public final void nm(int i) {
        this.aF = i;
    }

    public final void no(int i) {
        this.aD = i;
    }

    public final void o(String str) {
        this.non0 = str;
        boolean zOo = oom.oo(str);
        int iOn = oom.on(str);
        if (zOo) {
            this.nnoo = true;
            omm(iOn);
        }
    }

    public final void o0(String str) {
        this.nmmn = omm.o0(str);
    }

    public final void o00(int i) {
        this.bi = i;
    }

    public final void o0o(int i) {
        this.bo = i;
    }

    public final int onm() {
        return this.aw;
    }

    public final int onn() {
        return this.s;
    }

    public final void oo(String str) {
        this.nmn0 = str;
    }

    public final void ooo(String str) {
        this.bh = str;
    }

    private void m(long j) {
        this.nmmo = j;
    }

    private void m0(long j) {
        this.aN = j;
    }

    private void mm(long j) {
        this.nm00 = j;
    }

    private boolean mo(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return this.nmmo > 0 ? onon() + (this.nmmo * 1000) >= jCurrentTimeMillis : onon() + j >= jCurrentTimeMillis;
    }

    private void n(long j) {
        this.nmmm = j;
    }

    private void nnm(String str) {
        this.aC = str;
    }

    private void nnn(String str) {
        this.aR = str;
    }

    private void nno(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals(this.aB) || !this.nnoo) {
            boolean zOo = oom.oo(str);
            int iOn = oom.on(str);
            if (zOo) {
                this.nnoo = true;
                omm(iOn);
            }
        }
    }

    private void o0(long j) {
        this.nmno = j;
    }

    private void oo(long j) {
        this.nmnm = j;
    }

    public final void om(String str) {
        this.g = str;
    }

    public final void on(String str) {
        this.h = str;
    }

    private void m0(boolean z) {
        this.bg = z;
    }

    private void nnm(int i) {
        this.aQ = i;
    }

    private void nnn(int i) {
        if (i <= 2 && i > 0) {
            this.bb = i;
        } else {
            this.bb = 2;
        }
    }

    private void o0(boolean z) {
        this.aq = z;
    }

    private void om(boolean z) {
        this.D = z;
    }

    private void on(boolean z) {
        this.bf = z;
    }

    private void oo(boolean z) {
        this.Q = z;
    }

    public final void m(boolean z) {
        this.at = z;
    }

    public final void n(boolean z) {
        this.P = z;
    }

    private void m(String str, String str2) throws JSONException {
        JSONObject jSONObject;
        try {
            int iM = oom.m(str, "admf");
            if (iM == 0) {
                return;
            }
            if (TextUtils.isEmpty(this.r)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(this.r);
            }
            int iM2 = oom.m(str, "admftm");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("admf", iM);
            jSONObject2.put("admftm", iM2);
            jSONObject.put(str2, jSONObject2);
            this.r = jSONObject.toString();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static JSONObject n(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (jSONObject.has("tmp_ids") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("tmp_ids")) != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObject.remove("tmp_ids");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectO = com.thinkup.expressad.foundation.n.o.o.o().o(jSONArrayOptJSONArray.getString(i));
                    if (jSONObjectO != null) {
                        Iterator<String> itKeys = jSONObjectO.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObjectO.opt(next));
                        }
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private void o00o(String str) {
        this.aZ = str;
    }

    private void o00o(int i) {
        this.bd = i;
    }

    public final void nn(int i) {
        this.aY = i;
    }

    private void o00m(int i) {
        this.bj = i;
    }

    public final void o(List<String> list) {
        this.nonn = list;
    }

    private void non(int i) {
        this.H = i;
    }

    private void noo(String str) {
        this.J = str;
    }

    public final void o(boolean z) {
        this.nn0o = z;
    }

    public final List<String> o00m() {
        Exception e;
        ArrayList arrayList;
        String str = this.aj;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    arrayList.add(jSONArray.optString(i));
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    return arrayList;
                }
            }
            return arrayList;
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
        }
    }

    private void nno(int i) {
        this.nomn = i;
    }

    private void non(String str) {
        this.y = str;
    }

    private void o(o oVar) {
        this.k = oVar;
    }

    private void o(o0m o0mVar) {
        this.om0o = o0mVar;
    }

    private void o(HashMap<String, String> map) {
        this.ak = map;
    }

    private void o(o00 o00Var) {
        this.aJ = o00Var;
    }

    private void o(m mVar) {
        this.aT = mVar;
    }

    private void o(n nVar) throws JSONException {
        this.aU = nVar;
        if (nVar == null || TextUtils.isEmpty(nVar.oo())) {
            return;
        }
        if (TextUtils.isEmpty(this.aB) && nVar.oo().contains("cmpt=1")) {
            this.aC = nVar.oo();
        }
        boolean zOo = oom.oo(nVar.oo());
        int iOn = oom.on(nVar.oo());
        if (zOo) {
            this.nnoo = true;
            omm(iOn);
        }
        m(nVar.oo(), "template_url");
    }

    public static o0 m(JSONObject jSONObject) {
        o0 o0Var;
        ArrayList arrayList;
        o0 o0VarO = null;
        if (jSONObject != null) {
            try {
                o0Var = new o0();
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                return o0VarO;
            }
            try {
                o0Var.oon(jSONObject.optString("id"));
                o0Var.omo(jSONObject.optString("title"));
                o0Var.omm(jSONObject.optString("desc"));
                o0Var.om0(jSONObject.optString("package_name"));
                o0Var.ab = jSONObject.optInt("rtins_type");
                o0Var.omn(jSONObject.optString("icon_url"));
                o0Var.on0(jSONObject.optString("image_url"));
                o0Var.ono(jSONObject.optString("app_size"));
                o0Var.F = jSONObject.optString("image_size");
                o0Var.y = jSONObject.optString("impression_url");
                o0Var.A = jSONObject.optString("click_url");
                o0Var.om0o = o0m.o(jSONObject.optString("rw_pl"));
                o0Var.B = jSONObject.optInt("wtick");
                o0Var.C = jSONObject.optString("deep_link");
                o0Var.D = jSONObject.optBoolean("user_activation", false);
                o0Var.z = jSONObject.optString("notice_url");
                o0Var.G = jSONObject.optInt("template");
                o0Var.o0n(jSONObject.optInt("ad_source_id", 1));
                o0Var.H = jSONObject.optInt("fca");
                o0Var.I = jSONObject.optInt("fcb");
                o0Var.aw = jSONObject.optInt("endcard_click_result");
                if (!TextUtils.isEmpty(jSONObject.optString("rating"))) {
                    o0Var.o(Double.parseDouble(jSONObject.optString("rating", "0")));
                }
                if (!TextUtils.isEmpty(jSONObject.optString("number_rating"))) {
                    o0Var.o0m(jSONObject.optInt("number_rating", 333333));
                }
                o0Var.J = jSONObject.optString("click_mode");
                o0Var.K = jSONObject.optString("landing_type");
                o0Var.aa = jSONObject.optInt("link_type", 4);
                o0Var.O = jSONObject.optInt("c_ct");
                o0Var.nn(jSONObject.optString("ctatext"));
                o0Var.aj = jSONObject.optString("ad_url_list");
                o0Var.aS = jSONObject.optInt("retarget_offer", 2);
                o0Var.T = jSONObject.optString("video_url");
                o0Var.oo0(jSONObject.optInt("video_length"));
                o0Var.U = jSONObject.optInt("video_size");
                o0Var.V = jSONObject.optString("video_resolution");
                o0Var.W = jSONObject.optInt("watch_mile");
                o0Var.o(System.currentTimeMillis());
                o0Var.X = jSONObject.optInt("ctype");
                o0Var.Y = jSONObject.optString("adv_imp");
                o0Var.Z = jSONObject.optInt("t_imp");
                o0Var.ae = jSONObject.optString("html_url");
                o0Var.nm(jSONObject.optString("end_screen_url"));
                o0Var.ac = jSONObject.optString("guidelines");
                o0Var.ad = jSONObject.optInt("offer_type");
                o0Var.ah = jSONObject.optString("reward_name");
                o0Var.ag = jSONObject.optInt("reward_amount");
                o0Var.bl = jSONObject.optInt("use_skip_time", 0);
                o0Var.bm = jSONObject.optInt("prog_bar", 0);
                try {
                    String strOptString = jSONObject.optString("ad_tracking");
                    if (!TextUtils.isEmpty(strOptString)) {
                        o0Var.aK = strOptString;
                        o0Var.aJ = nmm(strOptString);
                    }
                } catch (Exception unused) {
                }
                try {
                    o0Var.ax = jSONObject.optInt("ready_rate", -1);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_data");
                    if (jSONObjectOptJSONObject != null) {
                        o0Var.az = jSONObjectOptJSONObject.toString();
                    }
                    o0Var.aD = jSONObject.optInt("mof_tplid");
                    o0Var.o0n(jSONObject.optString("mof_template_url"));
                    o0Var.aA = jSONObject.optInt("nscpt");
                    new JSONArray();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pv_urls");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                    }
                    o0Var.nonn = arrayList;
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("req_ext_data");
                    if (jSONObjectOptJSONObject2 != null) {
                        o0Var.aE = jSONObjectOptJSONObject2.toString();
                    }
                } catch (Exception unused2) {
                }
                o0Var.av = jSONObject.optInt("video_end_type", 2);
                if (o(o0Var, jSONObject.optString("endcard_url"))) {
                    return null;
                }
                o0Var.aI = jSONObject.optInt("playable_ads_without_video", 1);
                o0Var.momm = "";
                if (jSONObject.has("nv_t2")) {
                    o0Var.v = jSONObject.optInt("nv_t2");
                }
                if (jSONObject.has("gif_url")) {
                    o0Var.w = jSONObject.optString("gif_url");
                }
                o0Var.o(n.o(jSONObject.optJSONObject("rv")));
                o0Var.aG = jSONObject.optInt("c_toi", 2);
                o0Var.s = jSONObject.optInt("imp_ua", 1);
                o0Var.t = jSONObject.optInt("c_ua", 1);
                o0Var.nnno = jSONObject.optInt("jm_pd");
                o0Var.b = jSONObject.optString("ia_icon");
                o0Var.c = jSONObject.optInt("ia_rst");
                o0Var.d = jSONObject.optString("ia_url");
                o0Var.e = jSONObject.optInt("ia_ori");
                o0Var.f = jSONObject.optInt("ad_type");
                o0Var.nm0o = jSONObject.optInt("tp_offer");
                o0Var.nm0m = jSONObject.optInt("fac");
                o0Var.g = jSONObject.optString("ia_ext1");
                o0Var.h = jSONObject.optString("ia_ext2");
                o0Var.i = jSONObject.optInt("is_download_zip");
                o0Var.j = jSONObject.optString("ia_cache");
                o0Var.p = jSONObject.optInt("oc_time");
                o0Var.l = jSONObject.optInt("oc_type");
                o0Var.q = jSONObject.optString("t_list");
                o0Var.k = o.m(jSONObject.optString("adchoice", ""));
                o0Var.nmmo = jSONObject.optLong("plct");
                o0Var.nmmm = jSONObject.optLong("plctb");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("omid");
                if (jSONArrayOptJSONArray2 == null) {
                    if (!TextUtils.isEmpty(jSONObject.optString("omid"))) {
                        o0Var.aX = jSONObject.optString("omid");
                    } else {
                        o0Var.aX = null;
                    }
                } else {
                    o0Var.aX = jSONArrayOptJSONArray2.toString();
                }
                o0Var.nmno = jSONObject.optInt("creative_id");
                o0Var.nmnm = jSONObject.optLong("vid_crtv_id");
                o0Var.nmnn = jSONObject.optLong("ec_crtv_id");
                o0Var.nn00 = jSONObject.optLong("ec_temp_id");
                o0Var.M = jSONObject.optString("local_rid", "");
                String strOptString2 = jSONObject.optString("cam_tpl_url");
                Uri uri = Uri.parse(strOptString2);
                if (!TextUtils.isEmpty(uri.getPath()) && (uri.getPath().endsWith(".zip") || uri.getPath().endsWith(".ZIP"))) {
                    o0Var.o(strOptString2);
                } else {
                    o0Var.o0(strOptString2);
                }
                o0Var.nmn0 = jSONObject.optString("cam_html");
                o0Var.nono = jSONObject.optString("cam_html");
                o0Var.aL = jSONObject.optString("unitId");
                String strOptString3 = jSONObject.optString("mraid");
                if (TextUtils.isEmpty(strOptString3)) {
                    strOptString3 = jSONObject.optString("mraid_src");
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    o0Var.at = true;
                    o0Var.as = strOptString3;
                } else if (!TextUtils.isEmpty(o0Var.nono) && !o0Var.nono.contains("<MBTPLMARK>")) {
                    o0Var.at = true;
                } else {
                    o0Var.at = false;
                }
                try {
                    String strOptString4 = jSONObject.optString("only_impression_url");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        o0Var.E = strOptString4;
                        Uri uri2 = Uri.parse(strOptString4);
                        if (uri2 != null) {
                            o0Var.L = uri2.getQueryParameter("k");
                        }
                    }
                    String strOptString5 = jSONObject.optString("notice_url");
                    if (!TextUtils.isEmpty(strOptString5)) {
                        o0Var.z = strOptString5;
                        Uri uri3 = Uri.parse(strOptString5);
                        if (uri3 != null) {
                            o0Var.N = uri3.getQueryParameter("k");
                        }
                    }
                } catch (Exception unused3) {
                }
                o0Var.aq = jSONObject.optBoolean("hb", false);
                o0Var.aQ = jSONObject.optInt("maitve");
                o0Var.aR = jSONObject.optString("maitve_src");
                o0Var.nnmn = jSONObject.optInt("flb");
                o0Var.nnn0 = jSONObject.optInt("flb_skiptime");
                o0Var.nmon = jSONObject.optInt("cbd", -2);
                o0Var.nmm0 = jSONObject.optInt("vst", -2);
                o0Var.nmom = jSONObject.optInt("adspace_t", 1);
                o0VarO = mm.o(jSONObject, o0Var);
                o0VarO.nn0m = jSONObject.optInt("vcn");
                o0VarO.nn0n = jSONObject.optInt("token_r");
                o0VarO.nno0 = jSONObject.optString("encrypt_p");
                o0VarO.nnmo = jSONObject.optInt("view_com_time");
                o0VarO.nnn(jSONObject.optInt("vck_t", 2));
                o0VarO.o000(jSONObject.optInt("vctn_t", 1));
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("rs_ignc_r");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    ArrayList<Integer> arrayList2 = new ArrayList<>();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray3.optInt(i2)));
                    }
                    if (arrayList2.size() > 0) {
                        o0VarO.ba = arrayList2;
                    }
                }
                if (jSONObject.has("aab")) {
                    o0VarO.be = com.thinkup.expressad.foundation.o0.o.o(jSONObject.getString("aab"));
                }
                try {
                    o0VarO.nnm0 = jSONObject.optString("privacy_url", "");
                    o0VarO.nmoo = jSONObject.optInt("show_privacy_btn", 0);
                } catch (Exception e2) {
                    e2.getMessage();
                }
                o0VarO.bj = jSONObject.optInt(on, 0);
                o0VarO.o0oo(jSONObject.optInt("imp_report_type", 0));
                o0VarO.bn = jSONObject.optInt("tk_tcp_port", mo.on.m.o);
                o0VarO.bo = jSONObject.optInt(mo, 1);
                return o0VarO;
            } catch (Exception e3) {
                e = e3;
                o0VarO = o0Var;
                e.printStackTrace();
                return o0VarO;
            }
        }
        return o0VarO;
    }

    @Override // com.thinkup.expressad.foundation.o0.mm
    public final void o(com.thinkup.expressad.m.o.m mVar) {
        this.aV = mVar;
    }

    public static o0 o(JSONObject jSONObject) {
        o0 o0Var = new o0();
        o0Var.oon(jSONObject.optString("campaignid"));
        o0Var.om0(jSONObject.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME));
        o0Var.omo(jSONObject.optString("title"));
        o0Var.nn(jSONObject.optString(m.o.mn));
        o0Var.omm(jSONObject.optString("desc"));
        o0Var.y = jSONObject.optString("impression_url");
        o0Var.on0(jSONObject.optString("image_url"));
        o0Var.nmmo = jSONObject.optLong("plct");
        o0Var.nmmm = jSONObject.optLong("plctb");
        o0Var.nono = jSONObject.optString("ad_html");
        o0Var.o(jSONObject.optString("ad_tpl_url"));
        o0Var.o0(jSONObject.optString("banner_url"));
        o0Var.nmn0 = jSONObject.optString("banner_html");
        o0Var.nmno = jSONObject.optInt("creative_id");
        o0Var.nmnm = jSONObject.optLong("vid_crtv_id");
        o0Var.nmnn = jSONObject.optLong("ec_crtv_id");
        o0Var.nn00 = jSONObject.optLong("ec_temp_id");
        return o0Var;
    }

    private static boolean o(o0 o0Var, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (com.thinkup.expressad.foundation.m.m.n().mo() == 2 && "1".equals(Uri.parse(str).getQueryParameter("dpwgl"))) {
            return true;
        }
        o0Var.mn(str);
        return false;
    }

    private static o0 o(JSONObject jSONObject, String str, String str2, String str3, boolean z, oo ooVar) {
        return o(jSONObject, str, str2, str3, z, ooVar, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    public static o0 o(JSONObject jSONObject, String str, String str2, String str3, boolean z, oo ooVar, String str4) throws JSONException {
        o0 o0Var;
        o0 o0Var2;
        ?? arrayList;
        JSONObject jSONObjectN = n(jSONObject);
        if (jSONObjectN == null) {
            return null;
        }
        try {
            o0 o0Var3 = new o0();
            try {
                String strOptString = jSONObjectN.optString("aks");
                if (TextUtils.isEmpty(strOptString)) {
                    o0Var2 = null;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap<String, String> map = new HashMap<>();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.optString(next));
                    }
                    o0Var2 = null;
                    o0Var3.ak = map;
                }
                if (!TextUtils.isEmpty(str4)) {
                    o0Var3.ar = str4;
                    o0Var3.aq = true;
                }
                try {
                    o0Var3.ax = jSONObjectN.optInt("ready_rate", -1);
                    JSONObject jSONObjectOptJSONObject = jSONObjectN.optJSONObject("ext_data");
                    if (jSONObjectOptJSONObject != null) {
                        o0Var3.az = jSONObjectOptJSONObject.toString();
                    }
                    o0Var3.aD = jSONObjectN.optInt("mof_tplid");
                    o0Var3.o0n(jSONObjectN.optString("mof_template_url"));
                    o0Var3.aA = jSONObjectN.optInt("nscpt");
                    new JSONArray();
                    JSONArray jSONArrayOptJSONArray = jSONObjectN.optJSONArray("pv_urls");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        arrayList = o0Var2;
                    } else {
                        arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                    }
                    o0Var3.nonn = arrayList;
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectN.optJSONObject("req_ext_data");
                    if (jSONObjectOptJSONObject2 != null) {
                        o0Var3.aE = jSONObjectOptJSONObject2.toString();
                    }
                } catch (Exception unused) {
                }
                o0Var3.oon(jSONObjectN.optString("id"));
                o0Var3.omo(jSONObjectN.optString("title"));
                o0Var3.aL = jSONObjectN.optString("unitId", "");
                o0Var3.omm(jSONObjectN.optString("desc"));
                o0Var3.om0(jSONObjectN.optString("package_name"));
                o0Var3.ab = jSONObjectN.optInt("rtins_type");
                o0Var3.omn(jSONObjectN.optString("icon_url"));
                o0Var3.on0(jSONObjectN.optString("image_url"));
                o0Var3.ono(jSONObjectN.optString("app_size"));
                o0Var3.F = jSONObjectN.optString("image_size");
                o0Var3.y = mm.o(ooVar, o0Var3, jSONObjectN.optString("impression_url"));
                o0Var3.A = mm.o(ooVar, o0Var3, jSONObjectN.optString("click_url"));
                o0Var3.om0o = o0m.o(jSONObjectN.optString("rw_pl"));
                o0Var3.B = jSONObjectN.optInt("wtick");
                o0Var3.C = mm.o(ooVar, o0Var3, jSONObjectN.optString("deep_link"));
                o0Var3.D = jSONObjectN.optBoolean("user_activation", false);
                o0Var3.z = mm.o(ooVar, o0Var3, jSONObjectN.optString("notice_url"));
                o0Var3.G = jSONObjectN.optInt("template");
                o0Var3.o0n(jSONObjectN.optInt("ad_source_id", 1));
                o0Var3.H = jSONObjectN.optInt("fca");
                o0Var3.I = jSONObjectN.optInt("fcb");
                o0Var3.aw = jSONObjectN.optInt("endcard_click_result");
                if (!TextUtils.isEmpty(jSONObjectN.optString("rating"))) {
                    o0Var3.o(Double.parseDouble(jSONObjectN.optString("rating", "0")));
                }
                if (!TextUtils.isEmpty(jSONObjectN.optString("number_rating"))) {
                    o0Var3.o0m(jSONObjectN.optInt("number_rating", 333333));
                }
                o0Var3.J = jSONObjectN.optString("click_mode");
                o0Var3.K = jSONObjectN.optString("landing_type");
                o0Var3.aa = jSONObjectN.optInt("link_type", 4);
                o0Var3.O = jSONObjectN.optInt("c_ct");
                o0Var3.nn(jSONObjectN.optString("ctatext"));
                o0Var3.aj = jSONObjectN.optString("ad_url_list");
                o0Var3.aS = jSONObjectN.optInt("retarget_offer", 2);
                o0Var3.bl = jSONObjectN.optInt("use_skip_time", 0);
                o0Var3.bm = jSONObjectN.optInt("prog_bar", 0);
                String strOptString2 = jSONObjectN.optString("video_url");
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (z) {
                        o0Var3.T = strOptString2;
                    } else {
                        o0Var3.T = com.thinkup.core.express.o.o.m(strOptString2);
                    }
                }
                o0Var3.nnmo = jSONObjectN.optInt("view_com_time");
                o0Var3.oo0(jSONObjectN.optInt("video_length"));
                o0Var3.U = jSONObjectN.optInt("video_size");
                o0Var3.V = jSONObjectN.optString("video_resolution");
                o0Var3.W = jSONObjectN.optInt("watch_mile");
                o0Var3.o(System.currentTimeMillis());
                o0Var3.E = mm.o(ooVar, o0Var3, str);
                o0Var3.X = jSONObjectN.optInt("ctype");
                o0Var3.Y = jSONObjectN.optString("adv_imp");
                o0Var3.Z = jSONObjectN.optInt("t_imp");
                o0Var3.ae = str2;
                o0Var3.nm(str3);
                o0Var3.ac = jSONObjectN.optString("guidelines");
                o0Var3.ad = jSONObjectN.optInt("offer_type");
                o0Var3.ah = jSONObjectN.optString("reward_name");
                o0Var3.ag = jSONObjectN.optInt("reward_amount");
                try {
                    String strO = mm.o(ooVar, o0Var3, jSONObjectN.optString("ad_tracking"));
                    if (!TextUtils.isEmpty(strO)) {
                        o0Var3.aK = strO;
                        o0Var3.aJ = nmm(strO);
                    }
                } catch (Exception unused2) {
                }
                o0Var3.av = jSONObjectN.optInt("video_end_type", 2);
                if (o(o0Var3, jSONObjectN.optString("endcard_url"))) {
                    return o0Var2;
                }
                o0Var3.aI = jSONObjectN.optInt("playable_ads_without_video", 1);
                o0Var3.momm = "";
                if (jSONObjectN.has("nv_t2")) {
                    o0Var3.v = jSONObjectN.optInt("nv_t2");
                }
                if (jSONObjectN.has("gif_url")) {
                    o0Var3.w = jSONObjectN.optString("gif_url");
                }
                o0Var3.o(n.o(jSONObjectN.optJSONObject("rv")));
                o0Var3.aG = jSONObjectN.optInt("c_toi", 2);
                o0Var3.s = jSONObjectN.optInt("imp_ua", 1);
                o0Var3.t = jSONObjectN.optInt("c_ua", 1);
                o0Var3.nnno = jSONObjectN.optInt("jm_pd");
                o0Var3.b = jSONObjectN.optString("ia_icon");
                o0Var3.c = jSONObjectN.optInt("ia_rst");
                o0Var3.d = jSONObjectN.optString("ia_url");
                o0Var3.e = jSONObjectN.optInt("ia_ori");
                o0Var3.f = ooVar.o0();
                o0Var3.nm0o = jSONObjectN.optInt("tp_offer");
                o0Var3.nm0m = jSONObjectN.optInt("fac");
                o0Var3.g = jSONObjectN.optString("ia_ext1");
                o0Var3.h = jSONObjectN.optString("ia_ext2");
                o0Var3.i = jSONObjectN.optInt("is_download_zip");
                o0Var3.j = jSONObjectN.optString("ia_cache");
                o0Var3.p = jSONObjectN.optInt("oc_time");
                o0Var3.l = jSONObjectN.optInt("oc_type");
                o0Var3.q = jSONObjectN.optString("t_list");
                o0Var3.k = o.m(jSONObjectN.optString("adchoice", ""));
                o0Var3.nmmo = jSONObjectN.optLong("plct");
                o0Var3.nmmm = jSONObjectN.optLong("plctb");
                o0Var3.nmno = jSONObjectN.optLong("creative_id");
                o0Var3.nmnm = jSONObjectN.optLong("vid_crtv_id");
                o0Var3.nmnn = jSONObjectN.optLong("ec_crtv_id");
                o0Var3.nn00 = jSONObjectN.optLong("ec_temp_id");
                String strOptString3 = jSONObjectN.optString("cam_tpl_url");
                Uri uri = Uri.parse(strOptString3);
                if (!TextUtils.isEmpty(uri.getPath()) && (uri.getPath().endsWith(".zip") || uri.getPath().endsWith(".ZIP"))) {
                    o0Var3.o(strOptString3);
                } else {
                    o0Var3.o0(strOptString3);
                }
                o0Var3.nmn0 = jSONObjectN.optString("cam_html");
                o0Var3.nono = jSONObjectN.optString("cam_html");
                String strOptString4 = jSONObjectN.optString("mraid");
                if (!TextUtils.isEmpty(strOptString4)) {
                    o0Var3.at = true;
                    o0Var3.as = strOptString4;
                } else if (!TextUtils.isEmpty(o0Var3.nono) && !o0Var3.nono.contains("<MBTPLMARK>")) {
                    o0Var3.at = true;
                } else {
                    o0Var3.at = false;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectN.optJSONArray("omid");
                if (jSONArrayOptJSONArray2 == null) {
                    if (!TextUtils.isEmpty(jSONObjectN.optString("omid"))) {
                        o0Var3.aX = jSONObjectN.optString("omid");
                    } else {
                        o0Var3.aX = o0Var2;
                    }
                } else {
                    o0Var3.aX = jSONArrayOptJSONArray2.toString();
                }
                o0Var3.aQ = jSONObjectN.optInt("maitve");
                o0Var3.aR = jSONObjectN.optString("maitve_src");
                o0Var3.nnmn = jSONObjectN.optInt("flb");
                o0Var3.nmon = jSONObjectN.optInt("cbd", -2);
                o0Var3.nmm0 = jSONObjectN.optInt("vst", -2);
                o0Var3.nmom = jSONObjectN.optInt("adspace_t", 1);
                o0Var3.nnn0 = jSONObjectN.optInt("flb_skiptime");
                o0 o0VarM = mm.m(jSONObjectN, o0Var3);
                try {
                    try {
                        o0VarM.y = oom.o(com.thinkup.core.common.n.o0n.m().on(), o0VarM.on0o(), o0VarM.nno());
                    } catch (Exception e) {
                        e = e;
                        o0Var = o0VarM;
                        e.printStackTrace();
                        return o0Var;
                    }
                } catch (Exception e2) {
                    e2.getMessage();
                }
                o0VarM.nnn(jSONObjectN.optInt("vck_t", 2));
                o0VarM.o000(jSONObjectN.optInt("vctn_t", 1));
                JSONArray jSONArrayOptJSONArray3 = jSONObjectN.optJSONArray("rs_ignc_r");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    ArrayList<Integer> arrayList2 = new ArrayList<>();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray3.optInt(i2)));
                    }
                    if (arrayList2.size() > 0) {
                        o0VarM.ba = arrayList2;
                    }
                }
                if (jSONObjectN.has("aab")) {
                    o0VarM.be = com.thinkup.expressad.foundation.o0.o.o(jSONObjectN.getString("aab"));
                }
                try {
                    o0VarM.nnm0 = jSONObjectN.optString("privacy_url", "");
                    o0VarM.nmoo = jSONObjectN.optInt("show_privacy_btn", 0);
                } catch (Exception e3) {
                    e3.getMessage();
                }
                o0VarM.bj = jSONObjectN.optInt(on, 0);
                o0VarM.o0oo(jSONObjectN.optInt("imp_report_type", 0));
                o0VarM.bn = jSONObjectN.optInt("tk_tcp_port", mo.on.m.o);
                o0VarM.bo = jSONObjectN.optInt(mo, 1);
                return o0VarM;
            } catch (Exception e4) {
                e = e4;
                o0Var = o0Var3;
            }
        } catch (Exception e5) {
            e = e5;
            o0Var = null;
        }
    }

    public static JSONArray m(List<o0> list) {
        JSONArray jSONArray = null;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray jSONArray2 = new JSONArray();
                    try {
                        Iterator<o0> it = list.iterator();
                        while (it.hasNext()) {
                            try {
                                jSONArray2.put(o(it.next()));
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        return jSONArray2;
                    } catch (Exception e) {
                        e = e;
                        jSONArray = jSONArray2;
                        e.printStackTrace();
                        return jSONArray;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return jSONArray;
    }

    private static List<Map<Integer, String>> m(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = jSONArray.getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject = new JSONObject(string);
                        HashMap map = new HashMap();
                        int i2 = jSONObject.getInt("rate");
                        map.put(Integer.valueOf(i2), jSONObject.getString("url"));
                        arrayList.add(map);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }

    private static o00 o(JSONObject jSONObject, o00 o00Var) {
        o00Var.o(o(jSONObject.optJSONArray(mm.no00)));
        o00Var.m(o(jSONObject.optJSONArray(mm.no0o)));
        o00Var.n(o(jSONObject.optJSONArray(mm.no0m)));
        return o00Var;
    }

    private static String[] o(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            strArr[i] = jSONArray.optString(i);
        }
        return strArr;
    }

    public static JSONObject o(o0 o0Var, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObjectO = o(o0Var);
        jSONObjectO.put("isReady", z);
        jSONObjectO.put("expired", z2);
        return jSONObjectO;
    }

    public static JSONObject o(o0 o0Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", o0Var.on00());
        jSONObject.put("flb", o0Var.nnmn);
        jSONObject.put("flb_skiptime", o0Var.nnn0);
        jSONObject.put("adspace_t", o0Var.nmom);
        jSONObject.put("vst", o0Var.nmm0);
        jSONObject.put("cbd", o0Var.nmon);
        if (!TextUtils.isEmpty(o0Var.aL)) {
            jSONObject.put("unitId", o0Var.aL);
        }
        if (!TextUtils.isEmpty(o0Var.az)) {
            try {
                jSONObject.put("ext_data", new JSONObject(o0Var.az));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(o0Var.aE)) {
            try {
                jSONObject.put("req_ext_data", new JSONObject(o0Var.aE));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        List<String> list = o0Var.nonn;
        if (list != null && list.size() > 0) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = o0Var.nonn.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("pv_urls", jSONArray);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(o0Var.aB)) {
            jSONObject.put("mof_tplid", o0Var.aD);
            jSONObject.put("mof_template_url", o0Var.aB);
            jSONObject.put("nscpt", o0Var.aA);
        }
        jSONObject.put("ready_rate", o0Var.ax);
        jSONObject.put("title", o0Var.on0m());
        jSONObject.put("desc", o0Var.on0n());
        jSONObject.put("package_name", o0Var.on0o());
        jSONObject.put("rtins_type", o0Var.ab);
        jSONObject.put("icon_url", o0Var.ono0());
        jSONObject.put("image_url", o0Var.onoo());
        jSONObject.put("app_size", o0Var.onm0());
        jSONObject.put("image_size", o0Var.F);
        jSONObject.put("impression_url", o0Var.nno());
        jSONObject.put("click_url", o0Var.A);
        o0m o0mVar = o0Var.om0o;
        if (o0mVar != null) {
            jSONObject.put("rw_pl", o0mVar.n());
        }
        jSONObject.put("wtick", o0Var.B);
        jSONObject.put("deep_link", o0Var.C);
        jSONObject.put("user_activation", o0Var.D);
        jSONObject.put("notice_url", o0Var.nnm());
        jSONObject.put("template", o0Var.G);
        jSONObject.put("ad_source_id", o0Var.onom());
        jSONObject.put("fca", o0Var.H);
        jSONObject.put("fcb", o0Var.I);
        StringBuilder sb = new StringBuilder();
        sb.append(o0Var.omnm());
        jSONObject.put("rating", sb.toString());
        jSONObject.put("number_rating", o0Var.omnn());
        jSONObject.put("click_mode", o0Var.J);
        jSONObject.put("landing_type", o0Var.K);
        jSONObject.put("link_type", o0Var.aa);
        jSONObject.put("c_ct", o0Var.O);
        jSONObject.put("ctatext", o0Var.nomm);
        jSONObject.put("endcard_click_result", o0Var.aw);
        jSONObject.put("retarget_offer", o0Var.aS);
        jSONObject.put("video_url", o0Var.T);
        jSONObject.put("video_length", o0Var.onmo());
        jSONObject.put("video_size", o0Var.U);
        jSONObject.put("video_resolution", o0Var.V);
        jSONObject.put("watch_mile", o0Var.W);
        jSONObject.put("ad_url_list", o0Var.aj);
        jSONObject.put("only_impression_url", o0Var.nnn());
        jSONObject.put("ctype", o0Var.X);
        jSONObject.put("t_imp", o0Var.Z);
        jSONObject.put("adv_imp", o0Var.Y);
        jSONObject.put("html_url", o0Var.ae);
        jSONObject.put("end_screen_url", o0Var.af);
        jSONObject.put("guidelines", o0Var.ac);
        jSONObject.put("offer_type", o0Var.ad);
        jSONObject.put("reward_amount", o0Var.ag);
        jSONObject.put("reward_name", o0Var.ah);
        jSONObject.put("gif_url", o0Var.w);
        if (omo.m(o0Var.aK)) {
            jSONObject.put("ad_tracking", new JSONObject(o0Var.aK));
        }
        jSONObject.put("video_end_type", o0Var.av);
        jSONObject.put("endcard_url", o0Var.mo0());
        jSONObject.put("playable_ads_without_video", o0Var.aI);
        n nVar = o0Var.aU;
        if (nVar != null && omo.m(nVar.o())) {
            jSONObject.put("rv", new JSONObject(o0Var.aU.o()));
        }
        jSONObject.put("md5_file", o0Var.momm);
        jSONObject.put("c_toi", o0Var.aG);
        jSONObject.put("c_ua", o0Var.t);
        jSONObject.put("imp_ua", o0Var.s);
        jSONObject.put("jm_pd", o0Var.nnno);
        jSONObject.put("ia_icon", o0Var.b);
        jSONObject.put("ia_rst", o0Var.c);
        jSONObject.put("ia_url", o0Var.d);
        jSONObject.put("ia_ori", o0Var.e);
        jSONObject.put("ad_type", o0Var.f);
        jSONObject.put("ia_ext1", o0Var.g);
        jSONObject.put("ia_ext2", o0Var.h);
        jSONObject.put("is_download_zip", o0Var.i);
        jSONObject.put("ia_cache", o0Var.j);
        jSONObject.put("oc_type", o0Var.l);
        jSONObject.put("oc_time", o0Var.p);
        jSONObject.put("t_list", o0Var.q);
        o oVar = o0Var.k;
        if (oVar != null) {
            jSONObject.put("adchoice", new JSONObject(oVar.o()));
        }
        jSONObject.put("plct", o0Var.nmmo);
        jSONObject.put("plctb", o0Var.nmmm);
        jSONObject.put("omid", o0Var.aX);
        jSONObject.put("creative_id", o0Var.nmno);
        jSONObject.put("cam_html", o0Var.nmn0);
        String str = o0Var.nmmn;
        if (str == null) {
            str = o0Var.non0;
        }
        jSONObject.put("cam_tpl_url", str);
        jSONObject.put("mraid", o0Var.as);
        jSONObject.put("mraid_src", o0Var.as);
        jSONObject.put("timestamp", o0Var.onon());
        jSONObject.put("hb", o0Var.aq);
        jSONObject.put("maitve", o0Var.aQ);
        jSONObject.put("maitve_src", o0Var.aR);
        int i = o0Var.nn0m;
        if (i <= 0) {
            i = 1;
        }
        jSONObject.put("vcn", i);
        int i2 = o0Var.nn0n;
        if (i2 != 1) {
            i2 = 0;
        }
        jSONObject.put("token_r", i2);
        jSONObject.put("encrypt_p", o0Var.nno0);
        jSONObject.put("view_com_time", o0Var.nnmo);
        jSONObject.put("rs_ignc_r", o0Var.ba);
        jSONObject.put("vck_t", o0Var.bb);
        jSONObject.put("vctn_t", o0Var.bc);
        jSONObject.put("tp_offer", o0Var.nm0o);
        jSONObject.put("fac", o0Var.nm0m);
        jSONObject.put("local_rid", "");
        jSONObject.put("privacy_url", o0Var.nnm0);
        jSONObject.put("show_privacy_btn", o0Var.nmoo);
        try {
            jSONObject.put("misk_spt", com.thinkup.core.common.nn.o().n());
            com.thinkup.core.common.nn.o();
            jSONObject.put("misk_spt_det", com.thinkup.core.common.nn.m());
        } catch (JSONException unused) {
        }
        com.thinkup.expressad.foundation.o0.o oVar2 = o0Var.be;
        if (oVar2 != null) {
            jSONObject.put("aab", oVar2.o());
        }
        jSONObject.put("vid_crtv_id", o0Var.nmnm);
        jSONObject.put("ec_crtv_id", o0Var.nmnn);
        jSONObject.put("ec_temp_id", o0Var.nn00);
        jSONObject.put("local_rid", "");
        jSONObject.put(on, o0Var.bj);
        jSONObject.put("imp_report_type", o0Var.bk);
        jSONObject.put(mo, o0Var.bo);
        jSONObject.put(mm.n00m, o0Var.omno());
        jSONObject.put(mm.n00n, o0Var.omn0());
        jSONObject.put(mm.n0om, o0Var.ommn());
        jSONObject.put("ttc_type", o0Var.ommm());
        jSONObject.put(mm.n0m0, o0Var.ommo());
        jSONObject.put("gh_id", o0Var.omo0());
        jSONObject.put("gh_path", com.thinkup.core.express.o.o.o(o0Var.omoo()));
        jSONObject.put("bind_id", o0Var.omom());
        jSONObject.put(mm.mnmn, o0Var.oonn());
        jSONObject.put(mm.mnn0, o0Var.oonm());
        if (o0Var.oono() != null) {
            jSONObject.put(mm.mnno, o0Var.oono().on());
        }
        jSONObject.put(mm.n0n0, o0Var.omon());
        jSONObject.put(mm.n0no, o0Var.omm0());
        jSONObject.put("nv_t2", o0Var.v);
        jSONObject.put(mm.mnnn, o0Var.om0o());
        jSONObject.put(mm.mnnm, o0Var.om00());
        jSONObject.put(mm.n000, o0Var.om0m());
        jSONObject.put(mm.n00o, o0Var.om0n());
        return jSONObject;
    }

    private void o(com.thinkup.expressad.foundation.o0.o oVar) {
        this.be = oVar;
    }

    private void o(ArrayList<Integer> arrayList) {
        this.ba = arrayList;
    }

    public final boolean o(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.nmmo <= 0 ? onon() + j >= jCurrentTimeMillis : onon() + (this.nmmo * 1000) >= jCurrentTimeMillis) {
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        return this.nmmm > 0 ? onon() + (this.nmmm * 1000) >= jCurrentTimeMillis2 : onon() + j2 >= jCurrentTimeMillis2;
    }
}
