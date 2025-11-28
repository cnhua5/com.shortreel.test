package com.thinkup.expressad.mbbanner.o.m;

import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.nm;

/* loaded from: classes7.dex */
public final class n {
    public static final String m = "2000068";
    public static final String n = "2000069";
    public static final String o = "2000067";
    private String m0;
    private String mm;
    private String mn;
    private String mo;
    private int n0;
    private boolean no;
    private String o0;
    private String om;
    private String on;
    private String oo;

    private n() {
    }

    private String m() {
        return this.o0;
    }

    private String m0() {
        return this.mm;
    }

    private int mm() {
        return this.n0;
    }

    private String mn() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.oo)) {
            sb.append("unit_id=");
            sb.append(this.oo);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.on)) {
            sb.append("cid=");
            sb.append(this.on);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.m0)) {
            sb.append("rid=");
            sb.append(this.m0);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.mo)) {
            sb.append("rid_n=");
            sb.append(this.mo);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.mm)) {
            sb.append("creative_id=");
            sb.append(this.mm);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(this.mn)) {
            sb.append("reason=");
            sb.append(this.mn);
            sb.append("&");
        }
        if (this.n0 != 0) {
            sb.append("result=");
            sb.append(this.n0);
            sb.append("&");
        }
        if (this.no) {
            sb.append("hb=1&");
        }
        sb.append("network_type=");
        o0n.m().on();
        sb.append(nm.m());
        sb.append("&");
        if (!TextUtils.isEmpty(this.o0)) {
            sb.append("key=");
            sb.append(this.o0);
        }
        return sb.toString();
    }

    private String mo() {
        return this.mn;
    }

    private String n() {
        return this.oo;
    }

    private n o(boolean z) {
        this.no = z;
        return this;
    }

    private String o0() {
        return this.om;
    }

    private String om() {
        return this.m0;
    }

    private String on() {
        return this.mo;
    }

    private String oo() {
        return this.on;
    }

    private n m(String str) {
        this.oo = str;
        return this;
    }

    private n m0(String str) {
        this.mn = str;
        return this;
    }

    private n n(String str) {
        this.om = str;
        return this;
    }

    private static n o() {
        return new n();
    }

    private n o0(String str) {
        this.on = str;
        return this;
    }

    private n om(String str) {
        this.mo = str;
        return this;
    }

    private n on(String str) {
        this.mm = str;
        return this;
    }

    private n oo(String str) {
        this.m0 = str;
        return this;
    }

    private n o(String str) {
        this.o0 = str;
        return this;
    }

    private n o(int i) {
        this.n0 = i;
        return this;
    }
}
