package com.thinkup.core.common.on;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oon;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public abstract class ooo<T extends oon> implements Serializable {
    public static final int m0 = 1;
    public static final int mm = 3;
    public static final int mn = 4;
    public static final int mo = 2;
    public static final int n0 = 10;
    public static final int om = 1;
    public static final int on = 2;
    public static final int on0 = 1;
    public static final int ono = 2;
    private String m;
    protected String m00;
    protected String m0m;
    protected String m0n;
    protected int m0o;
    protected String mm0;
    protected oon mmm;
    protected String mmn;
    protected Bitmap mmo;
    protected String mn0;
    protected String mnm;
    protected String mnn;
    protected int mno;
    protected String mo0;
    protected String mom;
    protected String mon;
    protected String moo;
    private String n;
    protected String n00;
    protected int n0m;
    protected int n0n;
    protected String n0o;
    protected String nm;
    protected int nm0;
    protected int nmm;
    protected String nmn;
    protected long nmo;
    protected String nn;
    protected String nn0;
    private int nnn;
    protected String nno;
    protected String no;
    protected int nom;
    protected int non;
    protected int noo;
    private boolean o;
    private String o0;
    protected String o00;
    private String o000;
    protected String o0m;
    private String o0m0;
    private String o0mm;
    private String o0mn;
    private String o0mo;
    protected String o0n;
    protected String o0o;
    private String o0o0;
    private String o0om;
    private String o0on;
    private String o0oo;
    protected String om0;
    protected String omm;
    protected int omn;
    protected String omo;
    protected int onm;
    protected int onn;
    private int oo;
    protected String oo0;
    protected String oom;
    protected String oon;
    protected String ooo;
    protected int no0 = -1;
    protected boolean nnm = false;
    private String o00o = "";
    private String o00m = "";
    private String o00n = "";

    public static class o {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
    }

    public abstract int m();

    public abstract List<String> m(T t);

    public final String m0() {
        return this.mon;
    }

    public final String m00() {
        return this.oon;
    }

    public final String m0m() {
        return this.omo;
    }

    public final String m0n() {
        return this.omm;
    }

    public final String m0o() {
        return this.om0;
    }

    public final int mm() {
        return this.n0n;
    }

    public final String mm0() {
        return this.mo0;
    }

    public final String mmm() {
        return this.mom;
    }

    public final int mmn() {
        return this.nmm;
    }

    public final String mmo() {
        return this.moo;
    }

    public final String mn() {
        return this.n00;
    }

    public final String mn0() {
        return this.nmn;
    }

    public final boolean mnm() {
        return (TextUtils.isEmpty(this.mo0) || TextUtils.isEmpty(this.m0n) || TextUtils.isEmpty(this.moo) || TextUtils.isEmpty(this.mom)) ? false : true;
    }

    public final String mnn() {
        return this.mn0;
    }

    public final Bitmap mno() {
        return this.mmo;
    }

    public final int mo() {
        return this.n0m;
    }

    public final int mo0() {
        return this.omn;
    }

    public final boolean mom() {
        return !TextUtils.isEmpty(this.oom);
    }

    public final String mon() {
        return this.m0n;
    }

    public final int moo() {
        return this.onm;
    }

    public boolean n() {
        return false;
    }

    public final String n0() {
        return this.n0o;
    }

    public final int n00() {
        return this.non;
    }

    public final long n0m() {
        return this.nmo;
    }

    public final boolean n0n() {
        return this.o;
    }

    public final int n0o() {
        return this.nm0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:50:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean nm() {
        /*
            r6 = this;
            int r0 = r6.mno
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 2
            r3 = 0
            if (r0 != r2) goto L74
            com.thinkup.core.common.on.oon r0 = r6.mmm
            int r0 = r0.onm()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r0.getClass()
            int r4 = r0.hashCode()
            r5 = -1
            switch(r4) {
                case 48: goto L4b;
                case 49: goto L40;
                case 50: goto L37;
                case 51: goto L2c;
                case 52: goto L21;
                default: goto L1f;
            }
        L1f:
            r2 = r5
            goto L55
        L21:
            java.lang.String r2 = "4"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2a
            goto L1f
        L2a:
            r2 = 4
            goto L55
        L2c:
            java.lang.String r2 = "3"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L35
            goto L1f
        L35:
            r2 = 3
            goto L55
        L37:
            java.lang.String r4 = "2"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L55
            goto L1f
        L40:
            java.lang.String r2 = "1"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L49
            goto L1f
        L49:
            r2 = r1
            goto L55
        L4b:
            java.lang.String r2 = "0"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L54
            goto L1f
        L54:
            r2 = r3
        L55:
            switch(r2) {
                case 0: goto L63;
                case 1: goto L59;
                case 2: goto L63;
                case 3: goto L59;
                case 4: goto L63;
                default: goto L58;
            }
        L58:
            goto L74
        L59:
            java.lang.String r0 = r6.mnm
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L62
            return r1
        L62:
            return r3
        L63:
            java.lang.String r0 = r6.oom
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L74
            java.lang.String r0 = r6.mnm
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L74
            return r1
        L74:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.ooo.nm():boolean");
    }

    public final String nm0() {
        return this.nn0;
    }

    public final String nmm() {
        return this.nno;
    }

    public final boolean nmn() {
        return this.nnm;
    }

    public final boolean nmo() {
        return this.onm == 4;
    }

    public final String nn() {
        return this.mnm;
    }

    public final void nn0() {
        this.nnm = true;
    }

    public final String nnm() {
        return this.o000;
    }

    public final String nnn() {
        return this.o00o;
    }

    public final int nno() {
        return this.nnn;
    }

    public final int no() {
        return this.mno;
    }

    public final void no0() {
        this.o = true;
    }

    public final int nom() {
        return this.noo;
    }

    public final int non() {
        return this.nom;
    }

    public final int noo() {
        return this.no0;
    }

    public abstract String o();

    public abstract List<String> o(T t);

    public final void o(Bitmap bitmap) {
        this.mmo = bitmap;
    }

    public final void o0(int i) {
        this.n0n = i;
    }

    public final String o00() {
        return this.mnn;
    }

    public final String o000() {
        return this.o00m;
    }

    public final String o00m() {
        oon oonVar = this.mmm;
        return oonVar != null ? oonVar.m0m0() : "";
    }

    public final int o00n() {
        oon oonVar = this.mmm;
        if (oonVar == null || oonVar.m0o0() != 1 || TextUtils.isEmpty(this.mmm.m0m0()) || (this.mmm.onm() == 1 && TextUtils.isEmpty(this.oom))) {
            return nm() ? 2 : 1;
        }
        return 3;
    }

    public final String o00o() {
        return this.o00n;
    }

    public final oon o0m() {
        return this.mmm;
    }

    public final String o0m0() {
        return this.o0m0;
    }

    public final String o0mm() {
        return this.o0mo;
    }

    public final String o0mn() {
        return this.o0mm;
    }

    public final JSONArray o0mo() {
        if (TextUtils.isEmpty(this.o0mo)) {
            return null;
        }
        try {
            return new JSONArray(this.o0mo);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final String o0n() {
        return this.mm0;
    }

    public final String o0n0() {
        return this.o0mn;
    }

    public final String o0o() {
        return this.mmn;
    }

    public final String o0o0() {
        return this.o0o0;
    }

    public final String o0om() {
        return this.o0om;
    }

    public final String o0on() {
        return this.o0on;
    }

    public final String o0oo() {
        return this.o0oo;
    }

    public final void om(String str) {
        this.mnm = str;
    }

    public final String om0() {
        return this.nn;
    }

    public final String omm() {
        return this.o0o;
    }

    public final String omn() {
        return this.o0m;
    }

    public final String omo() {
        return this.o00;
    }

    public final void on(String str) {
        this.mnn = str;
    }

    public final String on0() {
        return this.o0n;
    }

    public final String onm() {
        return this.ooo;
    }

    public final String onn() {
        return this.oom;
    }

    public final String ono() {
        return this.oo0;
    }

    public final void oo(String str) {
        this.n0o = str;
    }

    public final int oo0() {
        return this.m0o;
    }

    public final String oom() {
        return this.no;
    }

    public final String oon() {
        return this.nm;
    }

    public final String ooo() {
        return this.m0m;
    }

    public final void m0(String str) {
        this.mmn = str;
    }

    public final void m00(String str) {
        this.n = str;
    }

    public final void m0m(String str) {
        this.mn0 = str;
    }

    public final boolean m0n(String str) {
        return TextUtils.equals(this.oom, str) && !TextUtils.isEmpty(str);
    }

    public final void m0o(String str) {
        this.o0 = str;
    }

    public final void mm(String str) {
        this.m0m = str;
    }

    public final void mm0(String str) {
        this.o00m = str;
    }

    public final void mmm(String str) {
        this.o0o0 = str;
    }

    public final void mmn(String str) {
        this.o0oo = str;
    }

    public final void mmo(String str) {
        this.o00n = str;
    }

    public final void mn(String str) {
        this.no = str;
    }

    public final void mn0(String str) {
        this.o0om = str;
    }

    public final void mnn(String str) {
        this.o0mo = str;
    }

    public final void mno(String str) {
        this.o0on = str;
    }

    public final void mo(String str) {
        this.mm0 = str;
    }

    public final void mo0(String str) {
        this.nn0 = str;
    }

    public final void mom(String str) {
        this.o000 = str;
    }

    public final void mon(String str) {
        this.o00o = str;
    }

    public final void moo(String str) {
        this.nno = str;
    }

    public final void n(String str) {
        this.mon = str;
    }

    public final void n0(String str) {
        this.nm = str;
    }

    public final void n00(String str) {
        this.o0mm = str;
    }

    public final void n0o(String str) {
        this.o0mn = str;
    }

    public final void nn(String str) {
        this.o0o = str;
    }

    public final void no(String str) {
        this.nn = str;
    }

    public final void o(long j) {
        this.nmo = j;
    }

    public final void o0(String str) {
        this.n00 = str;
    }

    public final void o00(String str) {
        this.o0m = str;
    }

    public final void o0m(String str) {
        this.oo0 = str;
    }

    public final void o0n(String str) {
        this.ooo = str;
    }

    public final void o0o(String str) {
        this.o0n = str;
    }

    public final void om(int i) {
        this.m0o = i;
    }

    public final void om0(String str) {
        this.omm = str;
    }

    public final void omm(String str) {
        this.m0n = str;
    }

    public final void omn(String str) {
        this.mo0 = str;
    }

    public final void omo(String str) {
        this.m00 = str;
    }

    public final void on(int i) {
        this.omn = i;
    }

    public final void on0(String str) {
        this.moo = str;
    }

    public final void onm(String str) {
        this.nmn = str;
    }

    public final void onn(String str) {
        this.m = str;
    }

    public final void ono(String str) {
        this.mom = str;
    }

    public final void oo(int i) {
        this.mno = i;
    }

    public final void oo0(String str) {
        this.oom = str;
    }

    public final void oom(String str) {
        this.om0 = str;
    }

    public final void oon(String str) {
        this.omo = str;
    }

    public final void ooo(String str) {
        this.oon = str;
    }

    private int o0() {
        return this.onn;
    }

    private int om() {
        return this.oo;
    }

    private String oo() {
        return this.m00;
    }

    public final void m0(int i) {
        this.onm = i;
    }

    public final void mm(int i) {
        this.nmm = i;
    }

    public final void mn(int i) {
        this.non = i;
    }

    public final void mo(int i) {
        this.onn = i;
    }

    public final void n(int i) {
        this.n0m = i;
    }

    public final void n0(int i) {
        this.nm0 = i;
    }

    public final void nn(int i) {
        this.nom = i;
    }

    public final void no(int i) {
        this.no0 = i;
    }

    public final void o00(int i) {
        this.oo = i;
    }

    public final void o0o(int i) {
        this.nnn = i;
    }

    public final void n(oon oonVar) {
        this.mmm = oonVar;
    }

    public String o0(T t) {
        return this.o0n;
    }

    public final List<String> oo(T t) {
        HashSet hashSet = new HashSet();
        if (t.o0on() == 1) {
            com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mo);
        }
        if (t.onm() == 1) {
            if (t.oono() == 3) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o);
            }
            if (t.oono() == 2) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mo);
            }
            if (t.oono() == 4) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o00);
            }
            if (t.o0on() == 1) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.om);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.on);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.m0);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mn);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.n0);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.no);
            }
            if (TextUtils.isEmpty(this.oom) && t.o00n() == 2) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mo);
            }
            if (t.o0n() == 1) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mo);
            }
            if (t.onm0() == 3) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mn);
            }
            if (t.onm0() == 2) {
                if (com.thinkup.core.common.ooo.o0o.m()) {
                    com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.nn);
                } else {
                    com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.nm);
                }
            }
        }
        if (t.onm() == 3) {
            if (t.oono() == 3) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o);
            }
            if (t.oono() == 2) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mo);
            }
            if (t.oono() == 4) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o00);
            }
            if (t.onn0() == 2) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.m);
            }
            if (t.o0om() == 1) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.n);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o0);
            }
            if (t.o0n() == 1) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mo);
            }
        }
        if (t.onm() == 4) {
            if (t.onn0() == 2) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.m);
            }
            if (t.onn0() == 3) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o0o);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o0n);
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.o0m);
            }
            if (t.oo00() > 0) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.oo);
            }
            if (t.o0n() == 1) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mo);
            }
            boolean z = (m() == 1 && (t instanceof n0n) && 2 != ((n0n) t).o()) ? false : true;
            if ((m() == 2 || m() == 4) && (this instanceof nn0)) {
                z = 1 == ((nn0) this).o00m;
            }
            if (!z && t.onno() == 2) {
                com.thinkup.core.common.ooo.on.o().o(hashSet, m.o0.mm);
            }
        }
        return new ArrayList(hashSet);
    }

    public final void mnm(String str) {
        this.o0m0 = str;
    }

    public final void nm(String str) {
        this.o00 = str;
    }

    public final void nm(int i) {
        this.noo = i;
    }
}
