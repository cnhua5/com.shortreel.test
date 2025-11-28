package com.thinkup.core.o0;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.work.PeriodicWorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.api.TURewardInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.oom;
import com.thinkup.core.common.on.m0o;
import com.thinkup.core.common.on.mm0;
import com.thinkup.core.common.on.n0n;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.o0m0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.oon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n0 extends oo {
    public static final int m = 0;
    public static final int m0 = 3;
    public static final int n = 1;
    public static final String o = "Placement";
    public static final int om = 1;
    public static final int on = 2;
    public static final int oo = 2;
    private o0m0 m00;
    private int m000;
    private int m00m;
    private int m00n;
    private int m00o;
    private String m0m;
    private JSONObject m0mm;
    private int m0n;
    private long m0n0;
    private int m0nn;
    private int m0no;
    private int m0o;
    private m0o m0o0;
    private JSONObject m0om;
    private List<String> m0oo;
    private String mm;
    private TURewardInfo mm0;
    private String mmm;
    private long mmn;
    private String mmo;
    private long mn;
    private String mn0;
    private int mnm;
    private long mnn;
    private long mno;
    TUAdRequest mo;
    private int mo0;
    private String mo00;
    private long mo0m;
    private double mo0n;
    private String mo0o;
    private Map<String, Object> mom;
    private JSONObject mom0;
    private Map<String, TURewardInfo> mon;
    private String moo;
    private int moo0;
    private int moom;
    private int moon;
    private int mooo;
    private long n0;
    private int n00;
    private n0n n0m;
    private long n0n;
    private List<n0o> n0o;
    private int nm;
    private String nm0;
    private String nmm;
    private long nmn;
    private String nmo;
    private int nn;
    private String nn0;
    private double nnm;
    private long nnn;
    private String nno;
    private int no;
    private double no0;
    private List<String> nom;
    private String non;
    private String noo;
    private long o00;
    private long o000;
    private long o00m;
    private int o00n;
    private long o00o;
    private long o0m;
    private JSONObject o0m0;
    private String o0mm;
    private int o0mn;
    private String o0mo;
    private int o0n;
    private int o0n0;
    private int o0nm;
    private int o0nn;
    private List<Integer> o0no;
    private long o0o;
    private int o0o0;
    private long o0om;
    private JSONObject o0on;
    private int o0oo;
    private Map<String, o0mm> om0;
    private long om00;
    private int om0m;
    private int om0n;
    private long om0o;
    private int omm;
    private JSONArray omm0;
    private JSONArray ommm;
    private JSONArray ommn;
    private JSONArray ommo;
    private long omn;
    private JSONArray omn0;
    private JSONArray omnm;
    private JSONArray omnn;
    private JSONArray omno;
    private int omo;
    private JSONArray omo0;
    private JSONArray omom;
    private JSONArray omon;
    private JSONArray omoo;
    private long on0;
    private long on00;
    private int on0m;
    private int on0n;
    private int on0o;
    private int onm;
    private int onm0;
    private int[] onmm;
    private int onmo;
    private String onn;
    private Boolean onn0;
    private String onnm;
    private mm0 onnn;
    private int onno;
    private long ono;
    private List<Integer> ono0;
    private int onom;
    private String onon;
    private int oo0;
    private int oo00;
    private int oo0m;
    private int oom;
    private int oom0;
    private boolean oomn;
    private om oomo;
    private List<o0mm> oon;
    private int oon0;
    private int oonm;
    private long oonn;
    private int oono;
    private int ooo;
    private double[][] ooom;
    private int oo0o = 0;
    private int oo0n = 10;
    private int ooo0 = 10;
    private int oooo = 2;
    private int ooon = 1;
    private com.thinkup.core.common.on.nn oomm = new com.thinkup.core.common.on.nn();
    private int onoo = 2;
    private int onmn = 2;
    private int m0on = 1;
    private int m0m0 = 10000;
    private int m0mo = 3000;
    private int m0mn = 1;
    private int m0nm = 2;

    public static class o {
        public static final String m = "addr_bid";
        public static final String m0 = "adx_st";
        public static final String m00 = "hb_start_time";
        private static final String m000 = "m_o_ks";
        private static final String m00m = "callback";
        private static final String m00n = "sc_list";
        private static final String m00o = "p_m_o";
        public static final String m0m = "bid_floor";
        private static final String m0m0 = "cc";
        private static final String m0mm = "acct_cy";
        private static final String m0mn = "req_ug_type_v2";
        private static final String m0mo = "exch_r";
        public static final String m0n = "max_unit_ids";
        private static final String m0n0 = "device_perf_sw";
        private static final String m0nm = "wf_req_wait_t";
        private static final String m0nn = "c2s_req_wait_t";
        private static final String m0no = "max_cached_num";
        public static final String m0o = "dsp_list";
        private static final String m0o0 = "rw_n";
        private static final String m0om = "reward";
        private static final String m0on = "currency";
        private static final String m0oo = "rw_num";
        public static final String mm = "hb_list";
        public static final String mm0 = "install_id_max";
        public static final String mmm = "exclude_ids";
        public static final String mmn = "is_test";
        public static final String mmo = "install_ids";
        public static final String mn = "inh_list";
        public static final String mn0 = "gsp_rates";
        public static final String mnm = "wf_id";
        public static final String mnn = "sysh_mtg_sw";
        public static final String mno = "adx_ext";
        public static final String mo = "ilrd";
        public static final String mo0 = "xdb_list";
        private static final String mo00 = "s2s_req_wait_t";
        private static final String mo0m = "auto_refresh_type_v2";
        private static final String mo0o = "auto_req_type";
        public static final String mom = "req_merge";
        public static final String mon = "exclude_id_max";
        public static final String moo = "s2s_bd_max";
        public static final String n = "load_fail_wtime";
        public static final String n0 = "fbhb_bid_wtime";
        public static final String n00 = "mid_gdt_sw";
        public static final String n0m = "wf_lscb_type";
        public static final String n0n = "reqid_pg_sw";
        public static final String n0o = "lm_lrqf_interval_sws";
        public static final String nm = "wf_bid_addr";
        public static final String nm0 = "upd_type";
        public static final String nmm = "value_n";
        public static final String nmn = "bid_value_n";
        public static final String nmo = "upd_th";
        public static final String nn = "ss_data";
        public static final String nn0 = "sto_stg";
        public static final String nnm = "wf2_mode_sw";
        public static final String nnn = "wf2_req_ug_type";
        public static final String nno = "lf_rt_itr";
        public static final String no = "burl_nt_firm";
        public static final String no0 = "sr_sw";
        public static final String nom = "has_1st_rl";
        public static final String non = "updateTime";
        public static final String noo = "p_c";
        public static final String o = "hb_bid_timeout";
        public static final String o0 = "load_cap";
        public static final String o00 = "cn_addr_bid";
        public static final String o000 = "wf2_mode_req_num";
        public static final String o00m = "share_pl_id";
        public static final String o00n = "s2s_sw";
        public static final String o00o = "am_est_num";
        public static final String o0m = "byuid_wt";
        public static final String o0m0 = "wf_sw";
        public static final String o0mm = "pl_wf_st_type";
        public static final String o0mn = "presetwf_reload_sw";
        public static final String o0mo = "wf_obj";
        public static final String o0n = "addr_bks";
        public static final String o0n0 = "wf2_nf_sw";
        public static final String o0nm = "adx_dsp";
        public static final String o0nn = "unique_id";
        public static final String o0no = "ps_ct_max";
        public static final String o0o = "cn_wf_bid_addr";
        public static final String o0o0 = "bd_req_bid_sw";
        public static final String o0om = "mix_click_type";
        public static final String o0on = "auto_refresh_type";
        public static final String o0oo = "bn_template_id";
        public static final String om = "cached_offers_num";
        public static final String om0 = "bottom_list";
        public static final String om00 = "addr_st";
        private static final String om0m = "ps_id_timeout";
        private static final String om0n = "ps_ct";
        public static final String om0o = "i_r_sw";
        public static final String omm = "cb_w_time";
        private static final String omm0 = "unit_caps_d";
        private static final String ommm = "unit_pacing";
        private static final String ommn = "wifi_auto_sw";
        private static final String ommo = "unit_caps_h";
        public static final String omn = "req_w_time";
        private static final String omn0 = "show_type";
        private static final String omnm = "ug_list";
        private static final String omnn = "ol_list";
        private static final String omno = "refresh";
        public static final String omo = "bottom_reqts";
        private static final String omo0 = "ps_ct_out";
        private static final String omom = "ad_delivery_sw";
        private static final String omon = "req_ug_num";
        private static final String omoo = "pucs";
        public static final String on = "adx_list";
        public static final String on0 = "wf_loadts";
        private static final String on00 = "gro_id";
        private static final String on0m = "s2shb_list";
        private static final String on0n = "format";
        private static final String on0o = "hb_list";
        public static final String onm = "req_ug_numsp";
        private static final String onm0 = "ra";
        private static final String onmm = "tp_ps";
        private static final String onmn = "t_g_id";
        private static final String onmo = "asid";
        public static final String onn = "bf_ldf_rf_sw";
        private static final String onn0 = "s_id";
        private static final String onnm = "m_o";
        private static final String onnn = "m_o_s";
        private static final String onno = "u_n_f_sw";
        public static final String ono = "req_ug_type";
        private static final String ono0 = "auto_refresh";
        private static final String onom = "s_t";
        private static final String onon = "l_s_t";
        private static final String onoo = "auto_refresh_time";
        public static final String oo = "load_cap_time";
        public static final String oo0 = "addr_subbks";
        public static final String oo00 = "e_key_data";
        public static final String oo0m = "s_id";
        public static final String oo0n = "c_id";
        public static final String oo0o = "c_pub_key";
        public static final String oom = "exch_rate_c2u";
        public static final String oom0 = "h_s_t_auto_sdk_to_time";
        public static final String oomm = "autoload_t";
        public static final String oomn = "ads_lg_st";
        public static final String oomo = "ps_ct_out_cus";
        public static final String oon = "doffer_list";
        public static final String oon0 = "rotation_num";
        public static final String oonm = "rotation_cache_ts";
        public static final String oonn = "adx_id_b_sw";
        public static final String oono = "rotation_inter";
        public static final String ooo = "s2sbks_list";
        public static final String ooo0 = "sp_sdk_pri_timeout";
        public static final String ooom = "dn_s2shb_list";
        public static final String ooon = "bid_wait_other_time";
        public static final String oooo = "dn_c2shb_list";
    }

    private n0(String str) {
        this.mm = str;
    }

    private JSONObject m0n0() {
        return this.o0on;
    }

    private String m0nm() {
        return this.mn0;
    }

    private int m0nn() {
        return this.onm;
    }

    private String m0no() {
        return this.mo0o;
    }

    private void m0o(int i) {
        this.mnm = i;
    }

    private int mo00() {
        return this.nm;
    }

    private int mo0m() {
        return this.oo0;
    }

    private int mo0n() {
        return this.ooo;
    }

    private int mo0o() {
        return this.o0n;
    }

    private long mom0() {
        return this.o00o;
    }

    private int momm() {
        return this.o0nn;
    }

    private int[] momn() {
        return this.onmm;
    }

    private int momo() {
        return this.o0n0;
    }

    private int mon0() {
        return this.onoo;
    }

    private String monm() {
        return this.onnm;
    }

    private o0mm mono() {
        List<o0mm> listO = ooo.o(this, this.omon);
        if (listO.size() > 0) {
            return listO.get(0);
        }
        return null;
    }

    private o0m0 moo0() {
        return this.m00;
    }

    private String moom() {
        return this.nmo;
    }

    private long moon() {
        return this.o000;
    }

    private long mooo() {
        return this.mo0m;
    }

    private void n(int i) {
        this.oon0 = i;
    }

    private void o0(int i) {
        this.oono = i;
    }

    private void o0o(int i) {
        this.o0oo = i;
    }

    private void oo(int i) {
        this.oonm = i;
    }

    public final int m() {
        return this.oono;
    }

    public final int m0() {
        return this.om0n;
    }

    public final int m00() {
        return this.o0oo;
    }

    public final m0o m000() {
        return this.m0o0;
    }

    public final JSONObject m00m() {
        return this.m0om;
    }

    public final int m00n() {
        return this.m0on;
    }

    public final List<String> m00o() {
        return this.m0oo;
    }

    public final int m0m() {
        int i = this.o00n;
        if (i == 1) {
            return this.nn;
        }
        if (i != 2) {
            return 1;
        }
        return this.o0o0;
    }

    public final int m0m0() {
        return this.m0mn;
    }

    public final int m0mm() {
        return this.m0no;
    }

    public final boolean m0mn() {
        int i = this.m0no;
        return i == 2 || i == 5;
    }

    public final long m0mo() {
        return this.m0n0;
    }

    public final long m0n() {
        return this.o00m;
    }

    public final int m0o0() {
        return this.m0m0;
    }

    public final int m0om() {
        return this.m0nm;
    }

    public final JSONObject m0on() {
        return this.m0mm;
    }

    public final int m0oo() {
        return this.m0mo;
    }

    public final om mm() {
        return this.oomo;
    }

    public final String mm0() {
        return this.nno;
    }

    public final long mmm() {
        return this.nmn;
    }

    public final String mmn() {
        return this.nm0;
    }

    public final JSONArray mmo() {
        return this.ommm;
    }

    public final int mn() {
        return this.oom0;
    }

    public final String mn0() {
        return this.non;
    }

    public final double mnm() {
        return this.no0;
    }

    public final String mnn() {
        return this.noo;
    }

    public final List<String> mno() {
        return this.nom;
    }

    public final String mo() {
        return this.mm;
    }

    public final JSONArray mo0() {
        return this.omno;
    }

    public final double mom() {
        return this.nnm;
    }

    public final String mon() {
        return this.nn0;
    }

    public final long moo() {
        return this.nnn;
    }

    public final int n0() {
        return this.oo00;
    }

    public final long n00() {
        return this.n0n;
    }

    public final String n0m() {
        return this.mo00;
    }

    public final JSONArray n0n() {
        return this.omon;
    }

    public final JSONArray n0o() {
        return this.ommo;
    }

    public final int nm() {
        return this.on0m;
    }

    public final String nm0() {
        return this.mmo;
    }

    public final TURewardInfo nmm() {
        return this.mm0;
    }

    public final Map<String, Object> nmn() {
        return this.mom;
    }

    public final String nmo() {
        return this.mmm;
    }

    public final int nn() {
        return this.on0n;
    }

    public final int nn0() {
        return this.mo0;
    }

    public final String nnm() {
        return this.m0m;
    }

    public final int nnn() {
        return this.m0n;
    }

    public final int nno() {
        return this.m0o;
    }

    public final List<Integer> no() {
        return this.ono0;
    }

    public final n0n no0() {
        return this.n0m;
    }

    public final long nom() {
        return this.mmn;
    }

    public final Map<String, TURewardInfo> non() {
        return this.mon;
    }

    public final List<n0o> noo() {
        return this.n0o;
    }

    public final int o() {
        return this.oon0;
    }

    public final int o00() {
        return this.on0o;
    }

    public final long o000() {
        return this.on0;
    }

    public final String o00m() {
        return this.onn;
    }

    public final int o00n() {
        return this.omm;
    }

    public final long o00o() {
        return this.ono;
    }

    public final long o0m() {
        return this.on00;
    }

    public final int o0m0() {
        return this.no;
    }

    public final long o0mm() {
        return this.o00;
    }

    public final long o0mn() {
        return this.o0o;
    }

    public final int o0mo() {
        return this.nn;
    }

    public final TUAdRequest o0n() {
        return this.mo;
    }

    public final long o0n0() {
        return this.o0m;
    }

    public final JSONArray o0nm() {
        return this.omo0;
    }

    public final JSONArray o0nn() {
        return this.omoo;
    }

    public final int o0no() {
        return this.oom;
    }

    public final long o0o0() {
        return this.omn;
    }

    public final long o0om() {
        return this.mn;
    }

    public final long o0on() {
        return this.n0;
    }

    public final int o0oo() {
        return this.omo;
    }

    public final long om() {
        return this.om0o;
    }

    public final List<o0mm> om0() {
        return this.oon;
    }

    public final boolean om00() {
        return this.oo0o == 1;
    }

    public final boolean om0m() {
        return this.oo0o == 2;
    }

    public final boolean om0n() {
        return this.oo0o == 0;
    }

    public final boolean om0o() {
        return this.oo0m == 1;
    }

    public final List<Integer> omm() {
        return this.o0no;
    }

    public final int omm0() {
        return this.oo0o;
    }

    public final int ommo() {
        return this.ooon;
    }

    public final String omn() {
        return this.o0mm;
    }

    public final int omn0() {
        return this.onmo;
    }

    public final com.thinkup.core.common.on.nn omnm() {
        return this.oomm;
    }

    public final boolean omnn() {
        return this.on0o == 1;
    }

    public final boolean omno() {
        return this.onmn == 1;
    }

    public final int omo() {
        return this.o0nm;
    }

    public final int omo0() {
        return this.oo0n;
    }

    public final int omom() {
        return this.oooo;
    }

    public final double[][] omon() {
        return this.ooom;
    }

    public final int omoo() {
        return this.ooo0;
    }

    public final int on() {
        return this.om0m;
    }

    public final String on0() {
        return this.o0mo;
    }

    public final boolean on00() {
        return this.onoo == 1;
    }

    public final boolean on0m() {
        return this.nm == 1;
    }

    public final boolean on0n() {
        System.currentTimeMillis();
        return System.currentTimeMillis() - this.mo0m > this.mn;
    }

    public final mm0 on0o() {
        return this.onnn;
    }

    public final int onm() {
        return this.m0nn;
    }

    public final int onm0() {
        return this.m000;
    }

    public final void onmm() {
        this.oomn = true;
    }

    public final JSONArray onmn() {
        return this.omnm;
    }

    public final boolean onmo() {
        return this.oomn;
    }

    public final long onn() {
        return this.o0om;
    }

    public final JSONArray onn0() {
        return this.omnn;
    }

    public final int onnm() {
        return this.m00m;
    }

    public final int onnn() {
        return this.m00n;
    }

    public final int onno() {
        return this.m00o;
    }

    public final JSONObject ono() {
        return this.o0m0;
    }

    public final boolean ono0() {
        System.currentTimeMillis();
        return System.currentTimeMillis() - this.mo0m > ((long) this.onno);
    }

    public final Boolean onom() {
        return this.onn0;
    }

    public final int onon() {
        return this.onno;
    }

    public final boolean onoo() {
        return !TextUtils.isEmpty(this.onon);
    }

    public final int oo0() {
        return this.onom;
    }

    public final JSONArray oo00() {
        return this.omom;
    }

    public final long oo0m() {
        return this.mno;
    }

    public final int oo0n() {
        return this.mnm;
    }

    public final JSONArray oo0o() {
        return this.omm0;
    }

    public final int oom() {
        return this.onm0;
    }

    public final JSONArray oom0() {
        return this.omn0;
    }

    public final int oomm() {
        return this.moo0;
    }

    public final double oomn() {
        return this.mo0n;
    }

    public final int oomo() {
        return this.mooo;
    }

    public final Map<String, o0mm> oon() {
        return this.om0;
    }

    public final int oon0() {
        return this.moom;
    }

    public final int oonm() {
        return this.o0mn;
    }

    public final JSONObject oonn() {
        return this.mom0;
    }

    public final int oono() {
        return this.moon;
    }

    public final String ooo() {
        return this.onon;
    }

    public final long ooo0() {
        return this.mnn;
    }

    public final String ooom() {
        return this.nmm;
    }

    public final JSONArray ooon() {
        return this.ommn;
    }

    public final int oooo() {
        return this.n00;
    }

    private void m(long j) {
        this.om00 = j;
    }

    private void m0(int i) {
        this.oom0 = i;
    }

    private void m00(int i) {
        this.oom = i;
    }

    private void m0n(int i) {
        this.mooo = i;
    }

    private void mm(int i) {
        this.on0m = i;
    }

    private void mm0(int i) {
        this.o0n0 = i;
    }

    private void mmm(int i) {
        this.oo0m = i;
    }

    private void mmn(int i) {
        this.oo0n = i;
    }

    private void mmo(int i) {
        this.o0nn = i;
    }

    private void mn(int i) {
        this.on0n = i;
    }

    private void mn0(int i) {
        this.ooo0 = i;
    }

    private void mnm(int i) {
        this.ooon = i;
    }

    private void mnn(int i) {
        this.onmo = i;
    }

    private void mno(int i) {
        this.oooo = i;
    }

    private void mo(int i) {
        this.oo00 = i;
    }

    private void mo0(int i) {
        this.moo0 = i;
    }

    private void mom(int i) {
        this.moon = i;
    }

    private void mon(int i) {
        this.o0mn = i;
    }

    private void moo(int i) {
        this.moom = i;
    }

    private void n0(int i) {
        this.on0o = i;
    }

    private void n00(int i) {
        this.onmn = i;
    }

    private void n0m(int i) {
        this.onno = i;
    }

    private void n0n(int i) {
        this.m000 = i;
    }

    private void n0o(int i) {
        this.onoo = i;
    }

    private void nm(int i) {
        this.onm0 = i;
    }

    private void nm0(int i) {
        this.m0m0 = i;
    }

    private void nmm(int i) {
        this.m0nm = i;
    }

    private void nmn(int i) {
        this.m0mn = i;
    }

    private void nmo(int i) {
        this.m0mo = i;
    }

    private void nn(int i) {
        this.o0nm = i;
    }

    private void no(int i) {
        this.onom = i;
    }

    private void no0(int i) {
        this.m00o = i;
    }

    private void nom(int i) {
        this.m00n = i;
    }

    private void non(int i) {
        this.m0on = i;
    }

    private void noo(int i) {
        this.m00m = i;
    }

    private void o(long j) {
        this.oonn = j;
    }

    private void o00(int i) {
        this.m0nn = i;
    }

    private void o0m(int i) {
        this.o00n = i;
    }

    private void o0n(int i) {
        this.o0o0 = i;
    }

    private void o0o(String str) {
        this.onn = str;
    }

    private void om(int i) {
        this.om0m = i;
    }

    private void om0(int i) {
        this.omm = i;
    }

    private void omm(int i) {
        this.no = i;
    }

    private void omn(int i) {
        this.nm = i;
    }

    private void omo(int i) {
        this.omo = i;
    }

    private void on(int i) {
        this.om0n = i;
    }

    private void on0(int i) {
        this.nn = i;
    }

    private void onm(int i) {
        this.oo0 = i;
    }

    private void onn(int i) {
        this.ooo = i;
    }

    private void ono(int i) {
        this.o0n = i;
    }

    private void oo0(int i) {
        this.mo0 = i;
    }

    private void oom(int i) {
        this.m0n = i;
    }

    private void oon(int i) {
        this.onm = i;
    }

    private void ooo(int i) {
        this.m0o = i;
    }

    public final int m0o() {
        int i = this.oon0;
        if (i != -1 && this.oono == 1) {
            this.o00n = i;
        }
        return this.o00n;
    }

    public final int n() {
        return this.oonm;
    }

    public final long o0() {
        return this.oonn;
    }

    public final long oo() {
        return this.om00;
    }

    private static n0 m(String str, JSONObject jSONObject) throws JSONException {
        n0 n0Var;
        long jOptLong;
        n0 n0Var2;
        int i;
        JSONArray jSONArrayOptJSONArray;
        int length;
        if (jSONObject == null) {
            return null;
        }
        try {
            n0 n0Var3 = new n0(str);
            n0Var3.m0n0 = System.currentTimeMillis();
            n0Var3.m(jSONObject);
            n0Var3.n(jSONObject);
            n0Var3.o0(jSONObject);
            if (jSONObject.isNull("ps_ct")) {
                n0Var3.mn = 0L;
            } else {
                n0Var3.mn = jSONObject.optLong("ps_ct");
            }
            if (jSONObject.isNull("ps_ct_out")) {
                n0Var3.n0 = 0L;
            } else {
                n0Var3.n0 = jSONObject.optLong("ps_ct_out");
            }
            if (jSONObject.isNull("pucs")) {
                n0Var3.no = 1;
            } else {
                n0Var3.no = jSONObject.optInt("pucs");
            }
            if (jSONObject.isNull("ad_delivery_sw")) {
                n0Var3.nm = 1;
            } else {
                n0Var3.nm = jSONObject.optInt("ad_delivery_sw");
            }
            if (jSONObject.isNull("req_ug_num")) {
                n0Var3.nn = 1;
            } else {
                int iOptInt = jSONObject.optInt("req_ug_num", 1);
                if (iOptInt <= 0) {
                    iOptInt = 1;
                }
                n0Var3.nn = iOptInt;
            }
            if (jSONObject.isNull("unit_caps_d")) {
                n0Var3.o00 = -1L;
            } else {
                n0Var3.o00 = jSONObject.optLong("unit_caps_d");
            }
            if (jSONObject.isNull("unit_caps_h")) {
                n0Var3.o0o = -1L;
            } else {
                n0Var3.o0o = jSONObject.optLong("unit_caps_h");
            }
            if (jSONObject.isNull("unit_pacing")) {
                n0Var3.o0m = -1L;
            } else {
                n0Var3.o0m = jSONObject.optLong("unit_pacing");
            }
            if (jSONObject.isNull("wifi_auto_sw")) {
                n0Var3.o0n = 0;
            } else {
                n0Var3.o0n = jSONObject.optInt("wifi_auto_sw");
            }
            if (jSONObject.isNull(CampaignEx.KEY_SHOW_TYPE)) {
                n0Var3.oo0 = 0;
            } else {
                n0Var3.oo0 = jSONObject.optInt(CampaignEx.KEY_SHOW_TYPE);
            }
            if (jSONObject.isNull("refresh")) {
                n0Var3.ooo = 0;
            } else {
                n0Var3.ooo = jSONObject.optInt("refresh");
            }
            if (jSONObject.isNull("gro_id")) {
                n0Var3.oom = 0;
            } else {
                n0Var3.oom = jSONObject.optInt("gro_id");
            }
            if (jSONObject.isNull("format")) {
                n0Var3.omo = 0;
            } else {
                n0Var3.omo = jSONObject.optInt("format");
            }
            if (jSONObject.isNull("auto_refresh")) {
                n0Var3.omm = 0;
            } else {
                n0Var3.omm = jSONObject.optInt("auto_refresh");
            }
            if (jSONObject.isNull("auto_refresh_time")) {
                n0Var3.omn = 0L;
            } else {
                n0Var3.omn = jSONObject.optLong("auto_refresh_time");
            }
            if (jSONObject.isNull("s_t")) {
                n0Var3.on0 = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;
            } else {
                n0Var3.on0 = jSONObject.optLong("s_t");
            }
            if (jSONObject.isNull(com.thinkup.core.common.mn.mm0)) {
                n0Var3.ono = 1800000L;
            } else {
                n0Var3.ono = jSONObject.optLong(com.thinkup.core.common.mn.mm0);
            }
            if (jSONObject.isNull("ra")) {
                n0Var3.onm = -1;
            } else {
                n0Var3.onm = jSONObject.optInt("ra");
            }
            if (jSONObject.isNull("asid")) {
                n0Var3.onn = "";
            } else {
                n0Var3.onn = jSONObject.optString("asid");
            }
            if (jSONObject.isNull("tp_ps")) {
                n0Var = null;
                try {
                    n0Var3.m00 = null;
                } catch (Exception unused) {
                    return n0Var;
                }
            } else {
                try {
                    o0m0 o0m0Var = new o0m0();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tp_ps");
                    o0m0Var.o = jSONObjectOptJSONObject.optInt("pucs") == 1;
                    o0m0Var.m = jSONObjectOptJSONObject.optLong("apdt");
                    o0m0Var.n = jSONObjectOptJSONObject.optInt("aprn");
                    o0m0Var.o0 = jSONObjectOptJSONObject.optInt("puas") == 1;
                    o0m0Var.oo = jSONObjectOptJSONObject.optLong("cdt");
                    o0m0Var.om = jSONObjectOptJSONObject.optInt("ski_swt") == 1;
                    o0m0Var.on = jSONObjectOptJSONObject.optInt("aut_swt") == 1;
                    n0Var3.m00 = o0m0Var;
                } catch (Exception unused2) {
                }
            }
            if (jSONObject.isNull("ug_list")) {
                n0Var3.omo0 = new JSONArray();
            } else {
                n0Var3.omo0 = jSONObject.optJSONArray("ug_list");
            }
            if (jSONObject.isNull("ol_list")) {
                n0Var3.omoo = new JSONArray();
            } else {
                n0Var3.omoo = jSONObject.optJSONArray("ol_list");
            }
            if (jSONObject.isNull("s2shb_list")) {
                n0Var3.omom = new JSONArray();
            } else {
                n0Var3.omom = jSONObject.optJSONArray("s2shb_list");
            }
            if (jSONObject.isNull(o.on)) {
                n0Var3.omon = new JSONArray();
            } else {
                n0Var3.omon = jSONObject.optJSONArray(o.on);
            }
            if (jSONObject.isNull(o.mm)) {
                n0Var3.omm0 = new JSONArray();
            } else {
                n0Var3.omm0 = jSONObject.optJSONArray(o.mm);
            }
            if (jSONObject.isNull(o.mn)) {
                n0Var3.ommo = new JSONArray();
            } else {
                n0Var3.ommo = jSONObject.optJSONArray(o.mn);
            }
            if (jSONObject.isNull(o.ooo)) {
                n0Var3.ommm = new JSONArray();
            } else {
                n0Var3.ommm = jSONObject.optJSONArray(o.ooo);
            }
            if (jSONObject.isNull(o.oon)) {
                n0Var3.ommn = new JSONArray();
            } else {
                n0Var3.ommn = jSONObject.optJSONArray(o.oon);
            }
            if (jSONObject.isNull(o.non)) {
                n0Var3.mo0m = 0L;
                jOptLong = 0;
            } else {
                jOptLong = jSONObject.optLong(o.non);
                n0Var3.mo0m = jOptLong;
            }
            if (jSONObject.isNull("t_g_id")) {
                n0Var3.m0o = -1;
            } else {
                n0Var3.m0o = jSONObject.optInt("t_g_id");
            }
            if (jSONObject.isNull(o.oo0m)) {
                n0Var3.m0m = "";
            } else {
                n0Var3.m0m = jSONObject.optString(o.oo0m);
            }
            if (jSONObject.isNull("u_n_f_sw")) {
                n0Var3.m0n = 0;
            } else {
                n0Var3.m0n = jSONObject.optInt("u_n_f_sw");
            }
            if (!jSONObject.isNull("m_o_s")) {
                n0Var3.n0m = n0n.ooo(jSONObject.optString("m_o_s"));
            }
            if (jSONObject.isNull("m_o")) {
                n0Var2 = null;
                try {
                    n0Var3.n0o = null;
                } catch (Exception unused3) {
                    return n0Var2;
                }
            } else {
                n0Var3.n0o = o(jSONObject.optString("m_o"), jSONObject.optString("m_o_ks"), jOptLong, n0Var3.n0m);
            }
            if (jSONObject.isNull("p_m_o")) {
                n0Var3.mo0 = 0;
            } else {
                n0Var3.mo0 = jSONObject.optInt("p_m_o");
            }
            if (jSONObject.isNull(com.thinkup.core.common.n0.o0n.m)) {
                n0Var = null;
                n0Var3.mom = null;
            } else {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString(com.thinkup.core.common.n0.o0n.m));
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.opt(next));
                }
                n0Var3.mom = map;
            }
            if (!jSONObject.isNull(TextureRenderKeys.KEY_IS_CALLBACK)) {
                JSONObject jSONObject3 = new JSONObject(jSONObject.optString(TextureRenderKeys.KEY_IS_CALLBACK));
                if (!jSONObject3.isNull("sc_list")) {
                    JSONObject jSONObject4 = new JSONObject(jSONObject3.optString("sc_list"));
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys2 = jSONObject4.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        JSONObject jSONObject5 = new JSONObject(jSONObject4.optString(next2));
                        TURewardInfo tURewardInfo = new TURewardInfo();
                        tURewardInfo.rewardName = jSONObject5.optString("rw_n");
                        tURewardInfo.rewardNumber = jSONObject5.optInt("rw_num");
                        map2.put(next2, tURewardInfo);
                    }
                    n0Var3.mon = map2;
                }
                if (!jSONObject3.isNull("reward")) {
                    JSONObject jSONObject6 = new JSONObject(jSONObject3.optString("reward"));
                    TURewardInfo tURewardInfo2 = new TURewardInfo();
                    if (!jSONObject6.isNull("rw_n")) {
                        tURewardInfo2.rewardName = jSONObject6.optString("rw_n");
                    }
                    if (!jSONObject6.isNull("rw_num")) {
                        tURewardInfo2.rewardNumber = jSONObject6.optInt("rw_num");
                    }
                    n0Var3.mm0 = tURewardInfo2;
                }
                if (!jSONObject3.isNull("currency")) {
                    n0Var3.mmo = jSONObject3.optString("currency");
                }
                if (!jSONObject3.isNull(com.thinkup.expressad.om.o.m.m0)) {
                    n0Var3.mmm = jSONObject3.optString(com.thinkup.expressad.om.o.m.m0);
                }
                if (!jSONObject3.isNull("exch_r")) {
                    n0Var3.no0 = jSONObject3.optDouble("exch_r", AudioStats.AUDIO_AMPLITUDE_NONE);
                }
                if (!jSONObject3.isNull("acct_cy")) {
                    n0Var3.noo = jSONObject3.optString("acct_cy");
                }
            }
            if (jSONObject.isNull(o.o)) {
                n0Var3.mmn = 10000L;
            } else {
                n0Var3.mmn = jSONObject.optLong(o.o);
            }
            if (jSONObject.isNull(o.m)) {
                n0Var3.mn0 = "";
            } else {
                n0Var3.mn0 = jSONObject.optString(o.m);
            }
            if (jSONObject.isNull(o.n)) {
                n0Var3.mno = 10000L;
            } else {
                n0Var3.mno = jSONObject.optLong(o.n);
            }
            if (jSONObject.isNull(o.o0)) {
                n0Var3.mnm = -1;
            } else {
                n0Var3.mnm = jSONObject.optInt(o.o0);
            }
            if (jSONObject.isNull(o.oo)) {
                n0Var3.mnn = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;
            } else {
                n0Var3.mnn = jSONObject.optLong(o.oo);
            }
            if (jSONObject.isNull(o.om)) {
                n0Var3.n00 = 2;
            } else {
                int iOptInt2 = jSONObject.optInt(o.om, 1);
                if (iOptInt2 <= 0) {
                    iOptInt2 = 1;
                }
                n0Var3.n00 = iOptInt2;
            }
            if (jSONObject.isNull(o.mo)) {
                n0Var3.mo00 = null;
            } else {
                n0Var3.mo00 = jSONObject.optString(o.mo);
            }
            if (jSONObject.isNull(o.m0)) {
                n0Var3.mo0o = "";
            } else {
                n0Var3.mo0o = jSONObject.optString(o.m0);
            }
            if (jSONObject.isNull(o.n0)) {
                n0Var3.n0n = 4000L;
            } else {
                n0Var3.n0n = jSONObject.optLong(o.n0);
            }
            if (jSONObject.isNull(o.no)) {
                n0Var3.nom = null;
            } else {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(o.no);
                ArrayList arrayList = new ArrayList(3);
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    arrayList.add(jSONArrayOptJSONArray2.optString(i2));
                }
                n0Var3.nom = arrayList;
            }
            if (jSONObject.isNull(o.nm)) {
                n0Var3.non = "";
            } else {
                n0Var3.non = jSONObject.optString(o.nm);
            }
            if (jSONObject.isNull(o.nn)) {
                n0Var3.nm0 = "";
            } else {
                n0Var3.nm0 = jSONObject.optString(o.nn);
            }
            if (jSONObject.isNull(o.o00)) {
                n0Var3.nmo = "";
            } else {
                n0Var3.nmo = jSONObject.optString(o.o00);
            }
            if (jSONObject.isNull(o.o0o)) {
                n0Var3.nmm = "";
            } else {
                n0Var3.nmm = jSONObject.optString(o.o0o);
            }
            if (jSONObject.isNull(o.o0m)) {
                n0Var3.nmn = 500L;
            } else {
                n0Var3.nmn = jSONObject.optLong(o.o0m);
            }
            if (jSONObject.isNull(o.o0n)) {
                n0Var3.nn0 = "";
            } else {
                n0Var3.nn0 = jSONObject.optString(o.o0n);
            }
            if (jSONObject.isNull(o.oo0)) {
                n0Var3.nno = "";
            } else {
                n0Var3.nno = jSONObject.optString(o.oo0);
            }
            if (jSONObject.isNull(o.oom)) {
                n0Var3.nnm = 0.1614d;
            } else {
                n0Var3.nnm = jSONObject.optDouble(o.oom);
            }
            if (jSONObject.isNull(o.om0)) {
                n0Var3.omno = new JSONArray();
            } else {
                n0Var3.omno = jSONObject.optJSONArray(o.om0);
            }
            if (jSONObject.isNull(o.omo)) {
                n0Var3.nnn = 1000L;
            } else {
                n0Var3.nnn = jSONObject.optLong(o.omo);
            }
            if (jSONObject.isNull(o.omm)) {
                n0Var3.o000 = 0L;
            } else {
                n0Var3.o000 = jSONObject.optLong(o.omm);
            }
            if (jSONObject.isNull(o.omn)) {
                n0Var3.o00o = 2000L;
            } else {
                n0Var3.o00o = jSONObject.optLong(o.omn);
            }
            if (jSONObject.isNull(o.on0)) {
                n0Var3.o00m = -1L;
            } else {
                n0Var3.o00m = jSONObject.optLong(o.on0);
            }
            if (jSONObject.isNull(o.ono)) {
                n0Var3.o00n = 1;
            } else {
                int iOptInt3 = jSONObject.optInt(o.ono);
                if (iOptInt3 != 1 && iOptInt3 != 2) {
                    iOptInt3 = 1;
                }
                n0Var3.o00n = iOptInt3;
            }
            if (jSONObject.isNull(o.onm)) {
                n0Var3.o0o0 = 1;
            } else {
                n0Var3.o0o0 = jSONObject.optInt(o.onm);
            }
            if (jSONObject.isNull(o.onn)) {
                n0Var3.o0oo = 2;
            } else {
                n0Var3.o0oo = jSONObject.optInt(o.onn);
            }
            if (jSONObject.isNull(o.m00)) {
                n0Var3.o0om = 2000L;
            } else {
                n0Var3.o0om = jSONObject.optLong(o.m00);
            }
            if (jSONObject.isNull(o.m0o)) {
                n0Var3.omn0 = new JSONArray();
            } else {
                n0Var3.omn0 = jSONObject.optJSONArray(o.m0o);
            }
            if (jSONObject.isNull("bid_floor")) {
                n0Var3.mo0n = AudioStats.AUDIO_AMPLITUDE_NONE;
            } else {
                n0Var3.mo0n = jSONObject.optDouble("bid_floor");
            }
            if (jSONObject.isNull(o.m0n)) {
                n0Var3.o0on = null;
            } else {
                n0Var3.o0on = jSONObject.optJSONObject(o.m0n);
            }
            if (jSONObject.isNull(o.moo)) {
                n0Var3.moo0 = 0;
            } else {
                n0Var3.moo0 = jSONObject.optInt(o.moo);
            }
            if (jSONObject.isNull(o.mom)) {
                n0Var3.mooo = 2;
            } else {
                n0Var3.mooo = jSONObject.optInt(o.mom);
            }
            if (jSONObject.isNull(o.mon)) {
                n0Var3.moon = 0;
            } else {
                n0Var3.moon = jSONObject.optInt(o.mon);
            }
            if (jSONObject.isNull(o.mm0)) {
                n0Var3.moom = 0;
            } else {
                n0Var3.moom = jSONObject.optInt(o.mm0);
            }
            if (jSONObject.isNull("is_test")) {
                n0Var3.m0nn = 2;
            } else {
                n0Var3.m0nn = jSONObject.optInt("is_test");
            }
            n0Var3.o0m0 = jSONObject.optJSONObject(o.mn0);
            if (jSONObject.isNull(o.mno)) {
                n0Var3.o0mo = "";
            } else {
                n0Var3.o0mo = jSONObject.optString(o.mno);
            }
            if (jSONObject.isNull(o.mnm)) {
                n0Var3.o0mm = "";
            } else {
                n0Var3.o0mm = jSONObject.optString(o.mnm);
            }
            if (!jSONObject.isNull(o.mnn)) {
                n0Var3.o0mn = jSONObject.optInt(o.mnn);
            } else {
                n0Var3.o0mn = 2;
            }
            if (!jSONObject.isNull(o.n00)) {
                n0Var3.o0n0 = jSONObject.optInt(o.n00);
                i = 1;
            } else {
                i = 1;
                n0Var3.o0n0 = 1;
            }
            if (jSONObject.isNull(o.n0o)) {
                n0Var3.o0no = new ArrayList(i);
            } else {
                ArrayList arrayList2 = new ArrayList(3);
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(o.n0o);
                if (jSONArrayOptJSONArray3 != null) {
                    int length2 = jSONArrayOptJSONArray3.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray3.optInt(i3)));
                    }
                }
                n0Var3.o0no = arrayList2;
            }
            if (jSONObject.isNull(o.n0m)) {
                n0Var3.o0nm = 2;
            } else {
                n0Var3.o0nm = jSONObject.optInt(o.n0m);
            }
            if (!jSONObject.isNull(o.n0n)) {
                n0Var3.o0nn = jSONObject.optInt(o.n0n);
            } else {
                n0Var3.o0nn = 1;
            }
            if (jSONObject.isNull(o.no0)) {
                n0Var3.oo00 = 2;
            } else {
                n0Var3.oo00 = jSONObject.optInt(o.no0);
            }
            if (!jSONObject.isNull(o.noo)) {
                n0Var3.mom0 = jSONObject.optJSONObject(o.noo);
            }
            if (!jSONObject.isNull(o.nom)) {
                n0Var3.oo0m = jSONObject.optInt(o.nom);
            }
            if (!jSONObject.isNull(o.nmm)) {
                n0Var3.oo0n = jSONObject.optInt(o.nmm);
            }
            if (!jSONObject.isNull(o.nmn)) {
                n0Var3.ooo0 = jSONObject.optInt(o.nmn);
            }
            if (!jSONObject.isNull(o.nm0)) {
                n0Var3.oooo = jSONObject.optInt(o.nm0);
            }
            if (!jSONObject.isNull(o.nmo)) {
                try {
                    JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray(o.nmo);
                    if (jSONArrayOptJSONArray4 != null) {
                        double[][] dArr = new double[jSONArrayOptJSONArray4.length()][];
                        for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                            Object obj = jSONArrayOptJSONArray4.get(i4);
                            if (obj instanceof JSONArray) {
                                JSONArray jSONArray = (JSONArray) obj;
                                dArr[i4] = new double[]{Double.parseDouble(String.valueOf(jSONArray.get(0))), Double.parseDouble(String.valueOf(jSONArray.get(1)))};
                            }
                        }
                        n0Var3.ooom = dArr;
                    }
                } catch (Exception unused4) {
                }
            }
            if (!jSONObject.isNull(o.nn0)) {
                n0Var3.ooon = jSONObject.optInt(o.nn0);
            }
            n0Var3.on00 = jSONObject.optLong(o.nno, 2000L);
            n0Var3.on0o = jSONObject.optInt(o.nnm, 2);
            int iOptInt4 = jSONObject.optInt(o.nnn, 1);
            if (iOptInt4 != 1 && iOptInt4 != 2) {
                iOptInt4 = 1;
            }
            n0Var3.on0m = iOptInt4;
            int iOptInt5 = jSONObject.optInt(o.o000, 1);
            if (iOptInt5 <= 0) {
                iOptInt5 = 1;
            }
            n0Var3.on0n = iOptInt5;
            n0Var3.onom = jSONObject.optInt(o.o00o, 0);
            n0Var3.onon = jSONObject.optString(o.o00m, "");
            n0Var3.onm0 = jSONObject.optInt("s2s_sw", 2);
            JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray(o.o0o0);
            if (jSONArrayOptJSONArray5 != null && (length = jSONArrayOptJSONArray5.length()) > 0) {
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < length; i5++) {
                    Object obj2 = jSONArrayOptJSONArray5.get(i5);
                    if (obj2 instanceof Integer) {
                        arrayList3.add((Integer) obj2);
                    }
                }
                n0Var3.ono0 = arrayList3;
            }
            n0Var3.onmo = jSONObject.optInt(o.o0oo, 1);
            int[] iArr = {1, 2, 3, 4, 5};
            if (!jSONObject.isNull(o.o0om) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(o.o0om)) != null && jSONArrayOptJSONArray.length() > 0) {
                try {
                    iArr = new int[jSONArrayOptJSONArray.length()];
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray.length(); i6++) {
                        iArr[i6] = jSONArrayOptJSONArray.getInt(i6);
                    }
                } catch (Exception unused5) {
                    iArr = new int[]{1, 2, 3, 4, 5};
                }
            }
            n0Var3.onmm = iArr;
            n0Var3.oom0 = jSONObject.optInt(o.o0on, 1);
            if (jSONObject.optInt(o.o0m0, 2) == 1) {
                n0Var3.oomo = om.o(jSONObject.optString(o.o0mo));
            } else {
                n0Var2 = null;
                n0Var3.oomo = null;
            }
            n0Var3.oo0o = jSONObject.optInt(o.o0mm, 0);
            n0Var3.onmn = jSONObject.optInt(o.o0mn, 2);
            n0Var3.onoo = jSONObject.optInt(o.o0n0);
            n0Var3.onno = jSONObject.optInt(o.o0no, 604800000);
            n0Var3.onnm = jSONObject.optString(o.o0nm);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(o.oo00);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                mm0 mm0Var = new mm0();
                mm0Var.o(jSONObject.optString("unique_id"));
                mm0Var.n(jSONObjectOptJSONObject2.optString(o.oo0o));
                mm0Var.o(jSONObjectOptJSONObject2.optInt(o.oo0m));
                mm0Var.m(jSONObjectOptJSONObject2.optInt(o.oo0n));
                n0Var3.onnn = mm0Var;
            }
            com.thinkup.core.common.ooo.oo0.o(n0Var3.nnm);
            n0Var3.m000 = jSONObject.optInt(o.ooo0, -1);
            JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray(o.oooo);
            if (jSONArrayOptJSONArray6 == null) {
                jSONArrayOptJSONArray6 = new JSONArray();
            }
            n0Var3.omnm = jSONArrayOptJSONArray6;
            JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray(o.ooom);
            if (jSONArrayOptJSONArray7 == null) {
                jSONArrayOptJSONArray7 = new JSONArray();
            }
            n0Var3.omnn = jSONArrayOptJSONArray7;
            n0Var3.m00o = jSONObject.optInt(o.ooon, -1);
            n0Var3.m00m = jSONObject.optInt(o.oom0, -1);
            n0Var3.m00n = jSONObject.optInt(o.oomo, 2000);
            n0Var3.m0o0 = m0o.o(jSONObject);
            n0Var3.m0oo = com.thinkup.core.common.ooo.o0o.m(jSONObject.optJSONArray(o.oomm));
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(o.oomn);
            if (jSONObjectOptJSONObject3 != null) {
                n0Var3.m0om = jSONObjectOptJSONObject3;
            }
            n0Var3.m0on = jSONObject.optInt(o.oon0, 1);
            n0Var3.m0m0 = jSONObject.optInt(o.oono, 10000);
            n0Var3.m0mo = jSONObject.optInt(o.oonm, 3000);
            n0Var3.m0nm = jSONObject.optInt(o.oonn, 2);
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(o.om00);
            if (jSONObjectOptJSONObject4 != null) {
                n0Var3.m0mm = jSONObjectOptJSONObject4;
            }
            n0Var3.m0mn = jSONObject.optInt(o.om0o, 2);
            n0Var3.oon0 = jSONObject.optInt("req_ug_type_v2", -1);
            n0Var3.oono = jSONObject.optInt("device_perf_sw", 0);
            n0Var3.oonm = jSONObject.optInt("max_cached_num", -1);
            n0Var3.oonn = jSONObject.optLong("wf_req_wait_t", 0L);
            n0Var3.om00 = jSONObject.optLong("c2s_req_wait_t", 0L);
            n0Var3.om0o = jSONObject.optLong("s2s_req_wait_t", 0L);
            n0Var3.om0m = jSONObject.optInt("auto_req_type", -1);
            n0Var3.om0n = jSONObject.optInt("auto_refresh_type_v2", -1);
            return n0Var3;
        } catch (Exception unused6) {
            return null;
        }
    }

    private void m0(long j) {
        this.nmn = j;
    }

    private void mm(String str) {
        this.noo = str;
    }

    private void mn(String str) {
        this.mo00 = str;
    }

    private void mo(String str) {
        this.non = str;
    }

    private void n(long j) {
        this.om0o = j;
    }

    private void n0(String str) {
        this.mo0o = str;
    }

    private void nm(String str) {
        this.mmo = str;
    }

    private void nn(String str) {
        this.mmm = str;
    }

    private void no(String str) {
        this.mn0 = str;
    }

    private void o(om omVar) {
        this.oomo = omVar;
    }

    private void o0(long j) {
        this.on00 = j;
    }

    private void o00(String str) {
        this.m0m = str;
    }

    private void o0m(long j) {
        this.o0m = j;
    }

    private void o0n(long j) {
        this.mo0m = j;
    }

    private void o0o(long j) {
        this.o0o = j;
    }

    private void om(long j) {
        this.o00m = j;
    }

    private void on(long j) {
        this.nnn = j;
    }

    private void oo(String str) {
        this.o0mo = str;
    }

    private void oo0(long j) {
        this.mno = j;
    }

    private void oom(long j) {
        this.o000 = j;
    }

    private void oon(long j) {
        this.o00o = j;
    }

    private void ooo(long j) {
        this.mnn = j;
    }

    private void m0(String str) {
        this.nm0 = str;
    }

    private void m0m(int i) {
        this.n00 = i;
    }

    private void mm(long j) {
        this.mmn = j;
    }

    private void mn(long j) {
        this.on0 = j;
    }

    private void mo(long j) {
        this.n0n = j;
    }

    private void n(String str) {
        this.onon = str;
    }

    private void n0(long j) {
        this.ono = j;
    }

    private void nm(long j) {
        this.mn = j;
    }

    private void nn(long j) {
        this.n0 = j;
    }

    private void no(long j) {
        this.omn = j;
    }

    private void o(List<Integer> list) {
        this.ono0 = list;
    }

    private void o0(String str) {
        this.o0mm = str;
    }

    private void o00(long j) {
        this.o00 = j;
    }

    private void o0m(String str) {
        this.nmo = str;
    }

    private void o0n(String str) {
        this.nmm = str;
    }

    private void om(String str) {
        this.nn0 = str;
    }

    private void on(String str) {
        this.nno = str;
    }

    private void oo(JSONObject jSONObject) {
        this.o0on = jSONObject;
    }

    private void oo0(String str) {
        this.onnm = str;
    }

    public final int o0o() {
        return this.on0o == 1 ? 2 : 1;
    }

    private void m0(JSONArray jSONArray) {
        this.omm0 = jSONArray;
    }

    private void mm(JSONArray jSONArray) {
        this.omn0 = jSONArray;
    }

    private void mn(JSONArray jSONArray) {
        this.omnm = jSONArray;
    }

    private void mo(JSONArray jSONArray) {
        this.ommn = jSONArray;
    }

    private void n(List<Integer> list) {
        this.o0no = list;
    }

    private void n0(JSONArray jSONArray) {
        this.omnn = jSONArray;
    }

    private void o0(List<String> list) {
        this.nom = list;
    }

    private void om(JSONArray jSONArray) {
        this.omoo = jSONArray;
    }

    private void on(JSONArray jSONArray) {
        this.omom = jSONArray;
    }

    private void oo(long j) {
        this.o0om = j;
    }

    public final void o(TUAdRequest tUAdRequest) {
        this.mo = tUAdRequest;
    }

    private void m0(JSONObject jSONObject) {
        this.m0mm = jSONObject;
    }

    private void n(JSONArray jSONArray) {
        this.ommo = jSONArray;
    }

    private void o(Map<String, o0mm> map) {
        this.om0 = map;
    }

    private void o0(JSONArray jSONArray) {
        this.omon = jSONArray;
    }

    private void om(JSONObject jSONObject) {
        this.mom0 = jSONObject;
    }

    private void on(JSONObject jSONObject) {
        this.m0om = jSONObject;
    }

    private void oo(List<n0o> list) {
        this.n0o = list;
    }

    private void n(Map<String, Object> map) {
        this.mom = map;
    }

    private void om(List<String> list) {
        this.m0oo = list;
    }

    private void oo(JSONArray jSONArray) {
        this.omo0 = jSONArray;
    }

    public final o0mm o(String str) {
        Map<String, o0mm> map = this.om0;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    private void n(double d) {
        this.mo0n = d;
    }

    private void o(JSONObject jSONObject) {
        this.o0m0 = jSONObject;
    }

    private void o(JSONArray jSONArray) {
        this.omno = jSONArray;
    }

    private void o(double d) {
        this.nnm = d;
    }

    private void o(n0n n0nVar) {
        this.n0m = n0nVar;
    }

    private void o(TURewardInfo tURewardInfo) {
        this.mm0 = tURewardInfo;
    }

    private void o(o0m0 o0m0Var) {
        this.m00 = o0m0Var;
    }

    private void o(double[][] dArr) {
        this.ooom = dArr;
    }

    public final void o(int i) {
        this.oo0o = i;
    }

    private void o(int[] iArr) {
        this.onmm = iArr;
    }

    public static n0 o(String str, JSONObject jSONObject) throws JSONException {
        n0 n0VarM = m(str, jSONObject);
        if (n0VarM != null) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            ArrayList arrayList = new ArrayList();
            ooo.o(n0VarM, concurrentHashMap, arrayList);
            n0VarM.oon = arrayList;
            n0VarM.om0 = concurrentHashMap;
        }
        return n0VarM;
    }

    private static List<n0o> o(String str, String str2, long j, n0n n0nVar) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                n0o n0oVar = new n0o();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                n0oVar.mn(jSONObjectOptJSONObject.optString("o_id"));
                n0oVar.n0(jSONObjectOptJSONObject.optString(o.oo0n));
                n0oVar.no(jSONObjectOptJSONObject.optString(IVideoEventLogger.LOG_CALLBACK_TIME));
                n0oVar.om0(jSONObjectOptJSONObject.optString("p_g"));
                n0oVar.nm(jSONObjectOptJSONObject.optString("d"));
                n0oVar.nn(jSONObjectOptJSONObject.optString("ic_u"));
                n0oVar.o00(jSONObjectOptJSONObject.optString("im_u"));
                n0oVar.o0o(jSONObjectOptJSONObject.optString("f_i_u"));
                n0oVar.o0m(jSONObjectOptJSONObject.optString("a_c_u"));
                n0oVar.o0n(jSONObjectOptJSONObject.optString("c_t"));
                n0oVar.oo0(jSONObjectOptJSONObject.optString("v_u"));
                n0oVar.m0(jSONObjectOptJSONObject.optInt("l_t"));
                n0oVar.ooo(jSONObjectOptJSONObject.optString("p_u"));
                n0oVar.oom(jSONObjectOptJSONObject.optString(CmcdConfiguration.KEY_DEADLINE));
                n0oVar.oon(jSONObjectOptJSONObject.optString("c_u"));
                n0oVar.noo(jSONObjectOptJSONObject.optString("ip_u"));
                n0oVar.nom(jSONObjectOptJSONObject.optString("t_u"));
                n0oVar.non(jSONObjectOptJSONObject.optString("t_u_25"));
                n0oVar.nm0(jSONObjectOptJSONObject.optString("t_u_50"));
                n0oVar.nmo(jSONObjectOptJSONObject.optString("t_u_75"));
                n0oVar.nmm(jSONObjectOptJSONObject.optString("t_u_100"));
                n0oVar.nmn(jSONObjectOptJSONObject.optString("s_e_c_t_u"));
                n0oVar.nn0(jSONObjectOptJSONObject.optString("c_t_u"));
                n0oVar.nno(jSONObjectOptJSONObject.optString("ip_n_u"));
                n0oVar.nnm(jSONObjectOptJSONObject.optString("c_n_u"));
                n0oVar.n = jSONObjectOptJSONObject.optInt("o_a_d_c");
                n0oVar.o0 = jSONObjectOptJSONObject.optLong("o_a_p");
                n0oVar.m(j);
                n0oVar.on(jSONObjectOptJSONObject.optInt("unit_type"));
                n0oVar.o(jSONObjectOptJSONObject.optInt("c_m"));
                n0oVar.m(jSONObjectOptJSONObject.optString("ext_h_pic"));
                n0oVar.n0m(jSONObjectOptJSONObject.optString("ext_big_h_pic"));
                n0oVar.n0n(jSONObjectOptJSONObject.optString("ext_rect_h_pic"));
                n0oVar.no0(jSONObjectOptJSONObject.optString("ext_home_h_pic"));
                n0oVar.o(str2);
                n0oVar.omm(jSONObjectOptJSONObject.optString("pub"));
                n0oVar.omn(jSONObjectOptJSONObject.optString("app_vc"));
                n0oVar.on0(jSONObjectOptJSONObject.optString("pvc"));
                n0oVar.ono(jSONObjectOptJSONObject.optString("pms"));
                n0oVar.n((oon) n0nVar);
                arrayList.add(n0oVar);
            }
            return arrayList;
        } catch (Throwable th) {
            th.printStackTrace();
            return arrayList;
        }
    }

    public final Map<String, Object> o(String str, String str2, o0mm o0mmVar, TUAdRequest tUAdRequest) throws JSONException {
        String str3;
        com.thinkup.core.common.on.nn nnVar;
        on0 on0VarN0o;
        int iO;
        Map<String, Object> mapO0o = o0mmVar.o0o();
        boolean zM = com.thinkup.core.common.ooo.o00.m();
        m mVarM = o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (!TextUtils.isEmpty(o0mmVar.mo0())) {
            mapO0o.put("payload", o0mmVar.mo0());
            if (o0mmVar.n0o() != null && !TextUtils.isEmpty(o0mmVar.n0o().o0m())) {
                mapO0o.put(mo.oon.n, o0mmVar.n0o().o0m());
            }
        }
        if (!TextUtils.isEmpty(o0mmVar.nom())) {
            mapO0o.put("custom_inhouse_bid_result", o0mmVar.nom());
        }
        boolean z = false;
        mapO0o.put(mo.oon.o0, Boolean.valueOf(mVarM.on0() == 3));
        if (mVarM.ono() == 2 && zM) {
            z = true;
        }
        mapO0o.put(mo.oon.oo, Boolean.valueOf(z));
        mapO0o.put(mo.oon.om, Boolean.valueOf(oom.o(com.thinkup.core.common.n.o0n.m().on()).m(o0mmVar.n0())));
        if (o0mmVar.n0() == 66 && o0mmVar.n0o() != null && (iO = o0mmVar.n0o().o(this.omo)) >= 0) {
            mapO0o.put("ad_type", Integer.valueOf(iO));
        } else {
            mapO0o.put("ad_type", Integer.valueOf(o0mmVar.nnm()));
        }
        if (this.o0n0 == 1) {
            mapO0o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.MEDIATION_WF_ID, str + "_" + this.m0o + "_" + this.oom + "_" + str2);
        }
        mapO0o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.STACK_INFO, com.thinkup.core.common.ooo.o().om(str));
        if (o0mmVar.n0() == 28 && (on0VarN0o = o0mmVar.n0o()) != null) {
            mapO0o.put(mo.oon.no, Double.valueOf(com.thinkup.core.common.ooo.o00.o(o0mmVar) * on0VarN0o.n0));
        }
        String strNo = com.thinkup.core.common.ooo.no.no();
        if (!TextUtils.isEmpty(strNo)) {
            mapO0o.put(TUAdConst.KEY.WECHAT_APPID, strNo);
        }
        if (o0mmVar.n0() == 35 || o0mmVar.oom() == 3 || o0mmVar.oom() == 4 || o0mmVar.oom() == 7) {
            com.thinkup.core.common.on.oom oomVar = new com.thinkup.core.common.on.oom();
            oomVar.o = o0mmVar.mo0();
            oomVar.om = o0mmVar.n0();
            oomVar.n = o0mmVar.onn();
            oomVar.o0 = str2;
            oomVar.m = str;
            oomVar.m0 = this.m0o;
            oomVar.mo = this.oom;
            oomVar.mm = this.omo;
            oomVar.on = o0mmVar.no();
            if (tUAdRequest != null) {
                oomVar.ooo = tUAdRequest.getChannelSource();
            }
            oomVar.oom = o0mmVar.o00();
            on0 on0VarN0o2 = o0mmVar.n0o();
            if (on0VarN0o2 != null) {
                oomVar.mn = on0VarN0o2.o(this.omo);
                oomVar.o0n = on0VarN0o2.om0();
                oomVar.oo0 = on0VarN0o2.getOriginRequestId();
            } else {
                oomVar.mn = -1;
            }
            oomVar.n0 = on0VarN0o2 != null ? on0VarN0o2.on : "";
            if (on0VarN0o2 == null) {
                str3 = "";
            } else {
                str3 = on0VarN0o2.m0;
            }
            oomVar.no = str3;
            if (o0mmVar.n0() == 35) {
                oomVar.nn = this.n0m;
            } else {
                oomVar.nn = nno.ooo(this.mo0o);
            }
            oon oonVar = oomVar.nn;
            if (oonVar != null) {
                oonVar.o0n(this.omo);
            }
            oomVar.nm = on0VarN0o2 != null ? on0VarN0o2.om : 0L;
            if (TextUtils.equals(String.valueOf(this.omo), "0")) {
                oomVar.o00 = TextUtils.equals(TUInitMediation.getStringFromMap(mapO0o, MBridgeConstans.PROPERTIES_LAYOUT_TYPE, ""), "1");
                oomVar.o0o = mVarM.omom();
            }
            oomVar.o0m = this.onnm;
            mapO0o.put(mo.oon.o, oomVar);
        }
        if (o0mmVar.n0() == 50 && this.o0nn == 1) {
            mapO0o.put(mo.oon.nn, str2);
        }
        TUAdConst.CURRENCY currency = TUAdConst.CURRENCY.RMB;
        if (TextUtils.equals(o0mmVar.o0nm(), "USD")) {
            currency = TUAdConst.CURRENCY.USD;
        }
        mapO0o.put(mo.oon.o00, currency);
        if (o0mmVar.n0() == 2) {
            mapO0o.put(mo.oon.o0m, o0mmVar.ooon());
            mapO0o.put(mo.oon.m0o, Integer.valueOf(mVarM.ooo0()));
            mapO0o.put(mo.oon.m0m, o0mmVar.onn());
            if (o0mmVar.om0o() == 1 && (nnVar = this.oomm) != null) {
                mapO0o.put(mo.oon.oo0, Boolean.valueOf(nnVar.o()));
                if (this.oomm.o() || this.oomm.m) {
                    mapO0o.put(mo.oon.o0n, str2);
                }
            }
        }
        if (o0mmVar.nnm() == 0) {
            mapO0o.put(o.o0oo, Integer.valueOf(this.onmo));
            if (o0mmVar.oomo() == null) {
                mapO0o.put(o.o0om, this.onmm);
            } else {
                mapO0o.put(o.o0om, o0mmVar.oomo());
            }
            mapO0o.put("nw_firm_id", Integer.valueOf(o0mmVar.n0()));
        }
        JSONObject jSONObjectNon = mVarM.non();
        if (jSONObjectNon != null) {
            try {
                String string = jSONObjectNon.getString(String.valueOf(o0mmVar.n0()));
                if (!TextUtils.isEmpty(string)) {
                    mapO0o.put("network_ext", string);
                }
            } catch (Exception unused) {
            }
        }
        JSONArray jSONArrayOon0 = o0mmVar.oon0();
        if (jSONArrayOon0 != null && jSONArrayOon0.length() > 0) {
            mapO0o.put("web_content_urls", jSONArrayOon0);
        }
        int iOono = o0mmVar.oono();
        if (iOono > 0) {
            mapO0o.put(com.thinkup.core.common.mn.o0nm, Integer.valueOf(iOono));
        }
        mapO0o.put("ad_s_reqf_mode", Integer.valueOf(o0mmVar.oonm()));
        mapO0o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, Integer.valueOf(this.omo));
        mapO0o.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.GM_REFRESH_KEY, Boolean.valueOf(mVarM.oo0o()));
        if (o0mmVar.n0() == 8) {
            mapO0o.put(mo.oon.omo, Integer.valueOf(o0mmVar.omon()));
        }
        if (o0mmVar.n0() == 39) {
            mapO0o.put(mo.oon.m0n, Long.valueOf(o0mmVar.omnm()));
            mapO0o.put(mo.oon.mo0, Integer.valueOf(o0mmVar.on0o()));
        }
        if (o0mmVar.n0() == 77) {
            mapO0o.put(mo.oon.o0n, str2);
        }
        if (o0mmVar.n0() == 22) {
            mapO0o.put(mo.oon.moo, Integer.valueOf(o0mmVar.o0oo()));
        }
        return mapO0o;
    }

    public final void o(Boolean bool) {
        this.onn0 = bool;
    }

    private void o(mm0 mm0Var) {
        this.onnn = mm0Var;
    }

    private void o(m0o m0oVar) {
        this.m0o0 = m0oVar;
    }

    private boolean o(n0 n0Var) {
        if (n0Var == null) {
            return true;
        }
        return (TextUtils.equals(this.onn, n0Var.onn) || ommm()) ? false : true;
    }

    private void m(List<o0mm> list) {
        this.oon = list;
    }

    private void m(JSONArray jSONArray) {
        this.ommm = jSONArray;
    }

    private void m(double d) {
        this.no0 = d;
    }

    private void m(Map<String, TURewardInfo> map) {
        this.mon = map;
    }

    public final n0o m(String str) {
        List<n0o> list = this.n0o;
        if (list == null) {
            return null;
        }
        for (n0o n0oVar : list) {
            if (n0oVar.o0m() == null) {
                n0oVar.n((oon) this.n0m);
            }
            if (TextUtils.equals(str, n0oVar.oom()) && !n0oVar.o(this.n0m)) {
                return n0oVar;
            }
        }
        return null;
    }

    public final void m(int i) {
        this.m0no = i;
    }
}
