package com.thinkup.core.common.on;

import android.text.TextUtils;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUAdAppInfo;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.n.mo;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0mm implements Comparable<o0mm> {
    public static final int om0 = 1;
    public static final int oom = 2;
    public static final int oon = 3;
    public static final int ooo = 1;
    double m0;
    private String m00;
    private int m000;
    private int m00m;
    private on0 m00n;
    private long m00o;
    private String m0m;
    private String m0n;
    private Map<String, Object> m0o;
    private long m0o0;
    private String m0om;
    private double m0on;
    double mm;
    private double mm0;
    private String mmm;
    private String mmn;
    private int mmo;
    String mn;
    private int mn0;
    private long mnm;
    private long mnn;
    private long mno;
    int mo;
    private long mo0;
    private int mom;
    private int mon;
    private String moo;
    int n;
    protected int n0;
    private long n00;
    private String n0m;
    private long n0n;
    private int n0o;
    int nm;
    private int nm0;
    private int nmm;
    private String nmn;
    private int nmo;
    int nn;
    private long nn0;
    private double nnm;
    private int nnn;
    private long nno;
    int no;
    private long no0;
    private long nom;
    private int non;
    private long noo;
    int o;
    int o0;
    private int o000;
    private int o00m;
    private int o00n;
    private int o00o;
    private String o0m0;
    private int o0mm;
    private long o0mn;
    private int o0mo;
    String o0n;
    private mm o0n0;
    private long o0nm;
    private long o0nn;
    private long o0no;
    private int o0o0;
    private int o0om;
    private int o0on;
    private on0 o0oo;
    int om;
    private double om00;
    private int om0m;
    private int om0n;
    private JSONObject om0o;
    double omm;
    private long omm0;
    private int ommm;
    private long ommn;
    private omo ommo;
    public String omn;
    private int omn0;
    private String omnm;
    private JSONArray omnn;
    private int omno;
    TUAdRequest omo;
    private Map<String, Object> omo0;
    private int omon;
    private mm0 omoo;
    int on;
    private int on0;
    private JSONArray on00;
    private int on0m;
    private JSONArray on0n;
    private JSONArray on0o;
    private int onm;
    private long onm0;
    private int onmm;
    private int onmn;
    private int onmo;
    private int onn;
    private String onn0;
    private int onnm;
    private int onnn;
    private int onno;
    private String ono;
    private JSONArray ono0;
    private long onom;
    private double onon;
    private int onoo;
    String oo;
    long oo0;
    private String oo00;
    private int oo0m;
    private JSONArray oom0;
    private int oomn;
    private int oomo;
    private int oon0;
    private int oonm;
    private double oonn;
    private int oono;
    private int[] oooo;
    private int oo0o = 1;
    int m = 0;
    private int oo0n = -1;
    private TUAdConst.CURRENCY ooo0 = TUAdConst.CURRENCY.USD;
    int o00 = 2;
    boolean o0o = false;
    double o0m = -1.0d;
    private int ooom = 1;
    private int ooon = 1;
    private int oomm = 1;
    private int omom = 2;
    private int m0oo = 0;

    public o0mm(int i) {
        this.o0mm = i;
    }

    private TUAdRequest m0m0() {
        return this.omo;
    }

    private int m0mm() {
        return this.nmo;
    }

    private int m0mn() {
        return this.nnn;
    }

    private long m0mo() {
        return this.n0n;
    }

    private int m0n0() {
        return this.oo0m;
    }

    private boolean m0nm() {
        return com.thinkup.core.common.ooo.o00.o0(this.o0mm);
    }

    private String m0nn() {
        return this.omnm;
    }

    private boolean m0no() {
        return this.ooon == 1;
    }

    private String mo00() {
        return this.omn;
    }

    private void nmn(int i) {
        this.nmo = i;
    }

    private void nn0(int i) {
        this.o0om = i;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(o0mm o0mmVar) {
        return com.thinkup.core.common.ooo.n0.o(this, o0mmVar);
    }

    public final long m() {
        return this.o0nm;
    }

    public final double m0() {
        return this.omm;
    }

    public final String m00() {
        return this.moo;
    }

    public final int m000() {
        return this.oo0o;
    }

    public final String m00m() {
        on0 on0Var = this.o0oo;
        return on0Var != null ? on0Var.getOriginRequestId() : "";
    }

    public final long m00n() {
        return this.m0o0;
    }

    public final String m00o() {
        on0 on0Var = this.o0oo;
        return on0Var != null ? on0Var.om0() : "";
    }

    public final int m0m() {
        return this.mon;
    }

    public final double m0n() {
        return this.mm0;
    }

    public final int m0o() {
        return this.mom;
    }

    public final int m0o0() {
        return this.m0oo;
    }

    public final String m0om() {
        return this.m0om;
    }

    public final mm m0on() {
        return this.o0n0;
    }

    public final double m0oo() {
        return this.m0on;
    }

    public final int mm() {
        return this.o00n;
    }

    public final int mm0() {
        return this.non;
    }

    public final int mmm() {
        return this.nmm;
    }

    public final String mmn() {
        return this.nmn;
    }

    public final int mmo() {
        return this.nm0;
    }

    public final void mn() {
        this.o00n = -1;
    }

    public final long mn0() {
        return this.nn0;
    }

    public final double mnm() {
        return this.nnm;
    }

    public final int mnn() {
        return this.o000;
    }

    public final long mno() {
        return this.nno;
    }

    public final int mo() {
        return this.o0mm;
    }

    public final String mo0() {
        return this.mmm;
    }

    public final long mom() {
        return this.no0;
    }

    public final long mon() {
        return this.noo;
    }

    public final String moo() {
        return this.mmn;
    }

    public final long n() {
        return this.o0nn;
    }

    public final int n0() {
        return this.on0;
    }

    public final boolean n00() {
        return this.o00o == 2;
    }

    public final on0 n0m() {
        return this.m00n;
    }

    public final int n0n() {
        return this.o0om;
    }

    public final on0 n0o() {
        return this.o0oo;
    }

    public final int nm() {
        return this.onm;
    }

    public final String nm0() {
        return this.oo00;
    }

    public final int nmm() {
        return this.n;
    }

    public final int nmo() {
        int i = this.m;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    public final int nn() {
        return this.onn;
    }

    public final int nnm() {
        return this.oo0n;
    }

    public final int nnn() {
        int i;
        on0 on0Var = this.o0oo;
        return (on0Var == null || (i = on0Var.nm) == 0) ? this.om : i;
    }

    public final int nno() {
        return this.o;
    }

    public final String no() {
        return this.ono;
    }

    public final int no0() {
        return this.o0on;
    }

    public final String nom() {
        return this.o0m0;
    }

    public final long non() {
        return this.o0mn;
    }

    public final void noo() {
        this.o0on = 1;
    }

    public final long o() {
        return this.o0no;
    }

    public final int o0() {
        return this.m000;
    }

    public final String o00() {
        return this.m00;
    }

    public final int o000() {
        return this.onmo;
    }

    public final int o00m() {
        return this.onmn;
    }

    public final String o00n() {
        return this.onn0;
    }

    public final int o00o() {
        return this.onmm;
    }

    public final String o0m() {
        return this.m0m;
    }

    public final int o0m0() {
        return this.o0mo;
    }

    public final int o0mm() {
        return this.on;
    }

    public final double o0mn() {
        return this.m0;
    }

    public final TUAdConst.CURRENCY o0mo() {
        return this.ooo0;
    }

    public final int o0n() {
        return this.mmo;
    }

    public final int o0n0() {
        return this.mo;
    }

    public final String o0nm() {
        return this.mn;
    }

    public final int o0nn() {
        return this.n0;
    }

    public final double o0no() {
        return this.mm;
    }

    public final Map<String, Object> o0o() {
        return this.m0o;
    }

    public final int o0o0() {
        return this.onno;
    }

    public final boolean o0om() {
        int i = this.on0;
        return i == 66 || i == 67;
    }

    public final boolean o0on() {
        return this.on0 == 1 && this.o0o0 == 1;
    }

    public final int o0oo() {
        return this.onnm;
    }

    public final long om() {
        return this.m00o;
    }

    public final long om0() {
        return this.nom;
    }

    public final int om00() {
        return this.oon0;
    }

    public final int om0m() {
        return this.oonm;
    }

    public final double om0n() {
        return this.oonn;
    }

    public final int om0o() {
        return this.oono;
    }

    public final long omm() {
        return com.thinkup.core.common.ooo.moo.n(this);
    }

    public final boolean omm0() {
        return com.thinkup.core.common.ooo.o00.m(this.o0mm);
    }

    public final mm0 ommm() {
        return this.omoo;
    }

    public final Map<String, Object> ommn() {
        return this.omo0;
    }

    public final boolean ommo() {
        return com.thinkup.core.common.ooo.o00.n(this.o0mm);
    }

    public final long omn() {
        return this.mnn;
    }

    public final int omn0() {
        return this.omom;
    }

    public final long omnm() {
        return this.omm0;
    }

    public final omo omnn() {
        return this.ommo;
    }

    public final int omno() {
        return this.omon;
    }

    public final int omo() {
        return this.mn0;
    }

    public final double omo0() {
        return this.om00;
    }

    public final int omom() {
        return this.om0m;
    }

    public final int omon() {
        return this.om0n;
    }

    public final JSONObject omoo() {
        return this.om0o;
    }

    public final int on() {
        return this.m00m;
    }

    public final long on0() {
        return this.n00;
    }

    public final boolean on00() {
        if (this.ommm != 2 || this.ommn <= 0 || this.omn0 != 4) {
            return false;
        }
        int i = this.oo0n;
        return i == -1 || i == 4;
    }

    public final long on0m() {
        return this.ommn;
    }

    public final int on0n() {
        return this.omn0;
    }

    public final int on0o() {
        return this.ommm;
    }

    public final long onm() {
        return this.mo0;
    }

    public final JSONArray onm0() {
        return this.on0n;
    }

    public final JSONArray onmm() {
        return this.omnn;
    }

    public final int onmn() {
        return this.onoo;
    }

    public final JSONArray onmo() {
        return this.ono0;
    }

    public final String onn() {
        return this.n0m;
    }

    public final long onn0() {
        return this.onom;
    }

    public final long onnm() {
        return this.onm0;
    }

    public final boolean onnn() {
        on0 on0Var = this.o0oo;
        if (on0Var != null) {
            return on0Var.o0n();
        }
        return false;
    }

    public final double onno() {
        return this.onon;
    }

    public final int ono() {
        return this.n0o;
    }

    public final int ono0() {
        return this.omno;
    }

    public final JSONArray onom() {
        return this.on0o;
    }

    public final int onon() {
        return this.on0m;
    }

    public final JSONArray onoo() {
        return this.on00;
    }

    public final int oo() {
        return this.onnn;
    }

    public final boolean oo0() {
        return this.mmo == 1;
    }

    public final int oo00() {
        return this.no;
    }

    public final int oo0m() {
        int i = this.nn;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    public final int oo0n() {
        return this.o00;
    }

    public final int oo0o() {
        return this.nm;
    }

    @Deprecated
    public final int oom() {
        return this.o0o0;
    }

    public final long oom0() {
        return this.oo0;
    }

    public final int oomm() {
        return this.ooom;
    }

    public final int oomn() {
        return this.ooon;
    }

    public final int[] oomo() {
        return this.oooo;
    }

    public final int oon() {
        return this.o00m;
    }

    public final JSONArray oon0() {
        return this.oom0;
    }

    public final int oonm() {
        return this.oomm;
    }

    public final int oonn() {
        return this.oomn;
    }

    public final int oono() {
        return this.oomo;
    }

    public final long ooo() {
        return this.mnm;
    }

    public final boolean ooo0() {
        return this.o0o;
    }

    public final double ooom() {
        return this.o0m;
    }

    public final String ooon() {
        return this.o0n;
    }

    public final void oooo() {
        this.o0o = true;
    }

    public String toString() {
        return super.toString();
    }

    public final void m(long j) {
        this.o0nm = j;
    }

    public final void m0(int i) {
        this.o0o0 = i;
    }

    public final void m00(int i) {
        this.o0mo = i;
    }

    public final void m0m(int i) {
        this.mo = i;
    }

    public final void m0n(int i) {
        this.n0 = i;
    }

    public final void m0o(int i) {
        this.on = i;
    }

    public final void mm(int i) {
        this.mn0 = i;
    }

    public final void mm0(int i) {
        this.ooom = i;
    }

    public final void mmm(int i) {
        this.oomo = i;
    }

    public final void mmn(int i) {
        this.oomm = i;
    }

    public final void mmo(int i) {
        this.ooon = i;
    }

    public final void mn(int i) {
        this.n0o = i;
    }

    public final void mn0(int i) {
        this.oomn = i;
    }

    public final void mnm(int i) {
        this.oono = i;
    }

    public final void mnn(int i) {
        this.oonm = i;
    }

    public final void mno(int i) {
        this.oon0 = i;
    }

    public final void mo(int i) {
        this.o00m = i;
    }

    public final void mo0(int i) {
        this.no = i;
    }

    public final void mom(int i) {
        this.nn = i;
    }

    public final void mon(int i) {
        this.o00 = i;
    }

    public final void moo(int i) {
        this.nm = i;
    }

    public final void n(long j) {
        this.o0nn = j;
    }

    public final void n0(int i) {
        this.mom = i;
    }

    public final void n00(int i) {
        this.om0m = i;
    }

    public final void n0m(int i) {
        this.omom = i;
    }

    public final void n0n(int i) {
        this.omon = i;
    }

    public final void n0o(int i) {
        this.om0n = i;
    }

    public final void nm(int i) {
        this.non = i;
    }

    public final void nm0(int i) {
        this.onoo = i;
    }

    public final void nmm(int i) {
        this.m0oo = i;
    }

    public final int nmn() {
        return this.o0;
    }

    public final void nmo(int i) {
        this.oo0o = i;
    }

    public final void nn(int i) {
        this.nm0 = i;
    }

    public final String nn0() {
        return this.oo;
    }

    public final void no(int i) {
        this.mon = i;
    }

    public final void no0(int i) {
        this.ommm = i;
    }

    public final void nom(int i) {
        this.omno = i;
    }

    public final void non(int i) {
        this.on0m = i;
    }

    public final void noo(int i) {
        this.omn0 = i;
    }

    public final void o(long j) {
        this.o0no = j;
    }

    public final void o0(long j) {
        this.m00o = j;
    }

    public final void o00(int i) {
        this.nmm = i;
    }

    public final void o0m(int i) {
        this.o000 = i;
    }

    public final void o0n(int i) {
        this.o00o = i;
    }

    public final void o0o(int i) {
        this.nnn = i;
    }

    public final void om(int i) {
        this.onn = i;
    }

    public final void om0(int i) {
        this.o = i;
    }

    public final void omm(int i) {
        this.om = i;
    }

    public final void omn(int i) {
        this.onmo = i;
    }

    public final void omo(int i) {
        this.oo0n = i;
    }

    public final void on(int i) {
        this.mmo = i;
    }

    public final void on0(int i) {
        this.onmm = i;
    }

    public final void onm(int i) {
        this.onno = i;
    }

    public final void onn(int i) {
        this.onnm = i;
    }

    public final void ono(int i) {
        this.onmn = i;
    }

    public final void oo(int i) {
        this.onm = i;
    }

    public final void oo0(int i) {
        this.oo0m = i;
    }

    public final void oom(int i) {
        this.n = i;
    }

    public final void oon(int i) {
        this.o0 = i;
    }

    public final void ooo(int i) {
        this.m = i;
    }

    private void o0o(String str) {
        this.o0m0 = str;
    }

    public final void m(int i) {
        this.onnn = i;
    }

    public final void m0(long j) {
        this.n00 = j;
    }

    public final void mm(long j) {
        this.n0n = j;
    }

    public final void mn(long j) {
        this.no0 = j;
    }

    public final void mo(long j) {
        this.mo0 = j;
    }

    public final void n(int i) {
        this.m00m = i;
    }

    public final void n0(long j) {
        this.noo = j;
    }

    public final void nm(long j) {
        this.nno = j;
    }

    public final void nn(long j) {
        this.o0mn = j;
    }

    public final void no(long j) {
        this.nn0 = j;
    }

    public final void o(int i) {
        this.m000 = i;
    }

    public final void o0(int i) {
        this.on0 = i;
    }

    public final void o00(long j) {
        this.oo0 = j;
    }

    public final void o0m(long j) {
        this.ommn = j;
    }

    public final void o0n(long j) {
        this.onom = j;
    }

    public final void om(long j) {
        this.nom = j;
    }

    public final void on(long j) {
        this.mnn = j;
    }

    public final void oo(long j) {
        this.mnm = j;
    }

    public final void oo0(long j) {
        this.onm0 = j;
    }

    public final void ooo(long j) {
        this.m0o0 = j;
    }

    private void o0m(String str) {
        this.omn = str;
    }

    public final void m(String str) {
        this.m00 = str;
    }

    public final void m0(String str) {
        this.mmn = str;
    }

    public final void mm(String str) {
        this.oo00 = str;
    }

    public final void mn(String str) {
        this.oo = str;
    }

    public final void mo(String str) {
        this.nmn = str;
    }

    public final void n(String str) {
        this.m0m = str;
    }

    public final void n0(String str) {
        this.onn0 = str;
    }

    public final void nm(String str) {
        this.o0n = str;
    }

    public final void nn(String str) {
        this.omnm = str;
    }

    public final void no(String str) {
        this.mn = str;
    }

    public final void o(double d) {
        this.omm = d;
    }

    public final void o0(String str) {
        this.m0n = str;
    }

    public final void o00(String str) {
        this.m0om = str;
    }

    public final void o0o(long j) {
        this.omm0 = j;
    }

    public final void om(String str) {
        this.moo = str;
    }

    public final void on(String str) {
        this.mmm = str;
    }

    public final void oo(String str) {
        this.n0m = str;
    }

    public final void m(double d) {
        this.mm0 = d;
    }

    public final void m0(double d) {
        this.om00 = d;
    }

    public final void mm(double d) {
        this.m0on = d;
    }

    public final void mo(double d) {
        this.onon = d;
    }

    public final void n(double d) {
        this.nnm = d;
    }

    public final void o(TUAdRequest tUAdRequest) {
        this.omo = tUAdRequest;
    }

    public final void o0(double d) {
        this.m0 = d;
    }

    public final void om(double d) {
        this.o0m = d;
    }

    public final void on(double d) {
        this.oonn = d;
    }

    public final void oo(double d) {
        this.mm = d;
    }

    private void m(on0 on0Var) {
        this.o0oo = on0Var;
    }

    public final void n(JSONArray jSONArray) {
        this.on0o = jSONArray;
    }

    public final void o(String str) {
        this.ono = str;
    }

    public final void o0(JSONArray jSONArray) {
        this.on0n = jSONArray;
    }

    public final void om(JSONArray jSONArray) {
        this.omnn = jSONArray;
    }

    public final void oo(JSONArray jSONArray) {
        this.ono0 = jSONArray;
    }

    public final void m(JSONArray jSONArray) {
        this.on00 = jSONArray;
    }

    public final void o(Map<String, Object> map) {
        this.m0o = map;
    }

    public final void o(on0 on0Var) {
        this.m00n = on0Var;
    }

    private int o(o0mm o0mmVar) {
        return com.thinkup.core.common.ooo.n0.o(this, o0mmVar);
    }

    public final synchronized void o(o0mm o0mmVar, int i, int i2, int i3) {
        try {
            if (o0mmVar.n0m.equals(this.n0m)) {
                this.mm0 = o0mmVar.mm0;
                this.mm = o0mmVar.mm;
                this.omm = o0mmVar.omm;
                this.ooo0 = o0mmVar.ooo0;
                this.mn0 = i2;
                this.mmm = o0mmVar.mmm;
                this.o0m0 = o0mmVar.o0m0;
                this.o00n = 0;
                if (i == 0) {
                    this.o0om = o0mmVar.o0om;
                } else {
                    this.o0om = i;
                }
                this.mmn = o0mmVar.mmn;
                this.o0oo = o0mmVar.o0oo;
                this.o0on = i3;
                this.omoo = o0mmVar.omoo;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void o(TUAdConst.CURRENCY currency) {
        this.ooo0 = currency;
    }

    public final void o(int[] iArr) {
        this.oooo = iArr;
    }

    public final void o(JSONArray jSONArray) {
        this.oom0 = jSONArray;
    }

    public final void o(JSONObject jSONObject) {
        this.om0o = jSONObject;
    }

    public final void o(mm0 mm0Var) {
        this.omoo = mm0Var;
    }

    public final void o(BaseAd baseAd) {
        int nativeAdInteractionType;
        String str;
        String appPackageName;
        int i = 0;
        String descriptionText = "";
        if (baseAd == null) {
            nativeAdInteractionType = 0;
            str = "";
            appPackageName = str;
        } else {
            String title = baseAd.getTitle();
            nativeAdInteractionType = baseAd.getNativeAdInteractionType();
            TUAdAppInfo adAppInfo = baseAd.getAdAppInfo();
            if (adAppInfo == null) {
                appPackageName = "";
            } else {
                descriptionText = adAppInfo.getPublisher();
                appPackageName = adAppInfo.getAppPackageName();
            }
            if (TextUtils.isEmpty(descriptionText)) {
                descriptionText = baseAd.getDescriptionText();
            }
            if (TextUtils.equals(baseAd.getAdType(), "1")) {
                i = baseAd.getVideoWidth() > baseAd.getVideoHeight() ? 3 : 4;
            } else if (TextUtils.equals(baseAd.getAdType(), "2")) {
                if (baseAd.getImageUrlList() != null && baseAd.getImageUrlList().size() > 1) {
                    i = 5;
                } else if (baseAd.getMainImageWidth() > baseAd.getMainImageHeight()) {
                    str = descriptionText;
                    descriptionText = title;
                    i = 1;
                } else {
                    i = 2;
                }
            }
            str = descriptionText;
            descriptionText = title;
        }
        HashMap map = new HashMap();
        this.omo0 = map;
        map.put(mo.oon.omm, Integer.valueOf(i));
        this.omo0.put(mo.oon.omn, descriptionText);
        this.omo0.put(mo.oon.on0, str);
        this.omo0.put(mo.oon.ono, appPackageName);
        this.omo0.put(mo.oon.onm, Integer.valueOf(nativeAdInteractionType));
    }

    public final void o(omo omoVar) {
        this.ommo = omoVar;
    }

    public final void o(mm mmVar) {
        this.o0n0 = mmVar;
    }

    public final void o(on0 on0Var, int i, int i2, int i3) {
        this.mn0 = i2;
        this.mm0 = on0Var.getPrice();
        this.mm = on0Var.getSortPrice();
        this.omm = on0Var.getRmbPrice();
        this.ooo0 = on0Var.getCurrency();
        this.mmm = on0Var.token;
        this.o0m0 = on0Var.no;
        this.o00n = 0;
        this.o0om = i;
        this.o0oo = on0Var;
        this.o0on = i3;
        if (i3 == 1) {
            this.mmn = "";
        }
        if (this.omoo != null) {
            String strNo = on0Var.no();
            int iNn = on0Var.nn();
            String strNm = on0Var.nm();
            this.omoo.m(strNo);
            this.omoo.o0(strNm);
            this.omoo.o(iNn);
        }
    }
}
