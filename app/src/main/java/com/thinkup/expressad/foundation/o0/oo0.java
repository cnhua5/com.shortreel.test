package com.thinkup.expressad.foundation.o0;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.oom;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class oo0 {
    public static final String m = "2000021";
    public static final String m0 = "2000030";
    public static final String m00 = "1";
    public static final int m0m = 1;
    public static final int m0n = 2;
    public static final String m0o = "2";
    public static final String mm = "2000039";
    public static final int mm0 = 3;
    public static final int mmm = 5;
    public static final int mmn = 6;
    public static final int mmo = 4;
    public static final String mn = "2000043";
    public static final int mn0 = 1;
    public static final int mnm = 3;
    public static final int mnn = 4;
    public static final int mno = 2;
    public static final String mo = "2000037";
    public static final int mo0 = 3;
    public static final int mom = 1;
    public static final int mon = 2;
    public static final int moo = 0;
    public static final String n = "2000054";
    public static final String n0 = "2000044";
    public static final String n00 = "key";
    public static final String n0m = "network_str";
    public static final String n0n = "is_complete_view";
    public static final String n0o = "network_type";
    public static final String nm = "2000060";
    public static final String nm0 = "case";
    public static final String nmm = "platform";
    public static final String nmn = "duration";
    public static final String nmo = "time";
    public static final String nn = "2000059";
    public static final String nn0 = "result";
    public static final String nnm = "ctype";
    public static final String nnn = "unit_id";
    public static final String nno = "video_size";
    public static final String no = "2000045";
    public static final String no0 = "watched_millis";
    public static final String nom = "offer_url";
    public static final String non = "reason";
    public static final String noo = "video_length";
    public static final String o = "2000020";
    public static final String o0 = "2000022";
    public static final String o00 = "2000063";
    public static final String o000 = "cid";
    public static final String o00m = "error";
    public static final String o00n = "template_url";
    public static final String o00o = "endscreen_type";
    public static final String o0m = "2000062";
    public static final String o0m0 = "type";
    public static final String o0mm = "video_url";
    public static final String o0mn = "template_url";
    public static final String o0mo = "endcard_url";
    public static final String o0n = "2000073";
    public static final String o0n0 = "rid";
    public static final String o0nm = "image_url";
    public static final String o0nn = "ad_type";
    public static final String o0no = "rid_n";
    public static final String o0o = "2000061";
    public static final String o0o0 = "template";
    public static final String o0om = "event";
    public static final String o0on = "layout";
    public static final String o0oo = "aback";
    public static final String om = "2000024";
    public static final int om0 = 2;
    public static int om00 = 0;
    private static final String om0o = "VideoReportData";
    public static final int omm = 20;
    public static final int omn = 22;
    public static final int omo = 3;
    public static final String on = "2000025";
    public static final int on0 = 21;
    public static final int onm = 11;
    public static final int onn = 12;
    public static final int ono = 10;
    public static final String oo = "2000023";
    public static final String oo0 = "2000074";
    public static final String oo00 = "resource_type";
    public static final String oo0m = "creative";
    public static final String oo0n = "mraid_type";
    public static final String oo0o = "devid";
    public static final String oom = "2000076";
    public static final String oom0 = "2";
    public static final String oomm = "4";
    public static final String oomn = "5";
    public static final String oomo = "3";
    public static final int oon = 14;
    public static final String oon0 = "6";
    public static final String oonm = "8";
    public static int oonn = 1;
    public static final String oono = "7";
    public static final String ooo = "2000075";
    public static final String ooo0 = "adspace_t";
    public static final String ooom = "2";
    public static final String ooon = "1";
    public static final String oooo = "1";
    private String m000;
    private String m00m;
    private String m00n;
    private String m00o;
    private int m0o0;
    private int m0oo;
    private String om0m;
    private String om0n;
    private int omm0;
    private int ommm;
    private String ommn;
    private int ommo;
    private String omn0;
    private int omnm;
    private String omnn;
    private int omno;
    private String omo0;
    private int omom;
    private String omon;
    private String omoo;
    private long on00;
    private int on0m;
    private String on0n;
    private int on0o;
    private String onm0;
    private String onmm;
    private String onmn;
    private String onmo;
    private String onn0;
    private String onnm;
    private String onnn;
    private String onno;
    private String ono0;
    private String onom;
    private int onon;
    private String onoo;

    private oo0(String str, int i, int i2, int i3, int i4, String str2, String str3, int i5, String str4, int i6, String str5) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.omom = i;
        this.omon = str5;
        this.omm0 = i2;
        this.ommo = i3;
        this.ommm = i4;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.ommn = URLEncoder.encode(str2, com.thinkup.expressad.foundation.on.o.moo0);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.omn0 = str3;
        this.omnm = i5;
        this.omnn = str4;
        this.on00 = i6;
    }

    private String m() {
        return this.om0m;
    }

    private String m0() {
        return this.onnn;
    }

    private long m00() {
        return this.on00;
    }

    private String m0m() {
        return this.omon;
    }

    private int m0n() {
        return this.omm0;
    }

    private int m0o() {
        return this.omom;
    }

    private void mm(String str) {
        this.om0n = str;
    }

    private void mn(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.omo0 = URLEncoder.encode(str);
    }

    private void mo(String str) {
        this.om0m = str;
    }

    private int mo0() {
        return this.omnm;
    }

    private void n(int i) {
        this.omno = i;
    }

    private void n0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.m00m = URLEncoder.encode(str, com.thinkup.expressad.foundation.on.o.moo0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void nm(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.m000 = URLEncoder.encode(str, com.thinkup.expressad.foundation.on.o.moo0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void nn(String str) {
        this.onnn = str;
    }

    private void no(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.m00o = URLEncoder.encode(str, com.thinkup.expressad.foundation.on.o.moo0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int o() {
        return this.omno;
    }

    private String o0() {
        return this.omo0;
    }

    private void o00(String str) {
        this.m00n = str;
    }

    private void o0m(String str) {
        this.onmo = str;
    }

    private void o0n(String str) {
        this.onn0 = str;
    }

    private void o0o(String str) {
        this.onmn = str;
    }

    private String om() {
        return this.m00o;
    }

    private String om0() {
        return this.onom;
    }

    private String omm() {
        return this.omoo;
    }

    private int omn() {
        return this.ommo;
    }

    private int omo() {
        return this.onon;
    }

    private String on() {
        return this.m000;
    }

    private int on0() {
        return this.ommm;
    }

    private String onm() {
        return TextUtils.isEmpty(this.omn0) ? "" : this.omn0;
    }

    private String onn() {
        return this.omnn;
    }

    private String ono() {
        return this.ommn;
    }

    private String oo() {
        return this.m00m;
    }

    private void oo0(String str) {
        this.onno = str;
    }

    private String oom() {
        return this.ono0;
    }

    private String oon() {
        return this.onoo;
    }

    private void ooo(String str) {
        this.onnm = str;
    }

    public final String toString() {
        return "RewardReportData [key=" + this.omoo + ", networkType=" + this.omom + ", isCompleteView=" + this.omm0 + ", watchedMillis=" + this.ommo + ", videoLength=" + this.ommm + ", offerUrl=" + this.ommn + ", reason=" + this.omn0 + ", result=" + this.omnm + ", duration=" + this.omnn + ", videoSize=" + this.on00 + "]";
    }

    private void m0(int i) {
        this.ommo = i;
    }

    private int mm() {
        return this.on0m;
    }

    private String mo() {
        return this.m00n;
    }

    private String n() {
        return this.om0n;
    }

    private String nn() {
        return this.onmo;
    }

    private void o0(int i) {
        this.on0m = i;
    }

    private String o00() {
        return this.onn0;
    }

    private String o0m() {
        return this.onnm;
    }

    private int o0n() {
        return this.m0o0;
    }

    private String o0o() {
        return this.onno;
    }

    private void om(int i) {
        this.m0oo = i;
    }

    private void om0(String str) {
        this.omnn = str;
    }

    private void on(int i) {
        this.onon = i;
    }

    private void oo(int i) {
        this.on0o = i;
    }

    private int oo0() {
        return this.m0oo;
    }

    private void oom(String str) {
        this.ommn = str;
    }

    private void oon(String str) {
        this.omn0 = str;
    }

    private String ooo() {
        return this.on0n;
    }

    public final void m(String str) {
        this.onmm = str;
    }

    public final void o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.onm0 = URLEncoder.encode(str, com.thinkup.expressad.foundation.on.o.moo0);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private void mm(int i) {
        this.on00 = i;
    }

    private int mn() {
        return this.on0o;
    }

    private void mo(int i) {
        this.ommm = i;
    }

    public final void m(int i) {
        this.omom = i;
    }

    public final void m0(String str) {
        this.omon = str;
    }

    public final void n(String str) {
        this.on0n = str;
    }

    public final void o0(String str) {
        this.ono0 = str;
    }

    public final void om(String str) {
        this.onom = str;
    }

    public final void on(String str) {
        this.omoo = str;
    }

    public final void oo(String str) {
        this.onoo = str;
    }

    private static String m(oo0 oo0Var) {
        if (oo0Var == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + oo0Var.omoo + "&");
        stringBuffer.append("cid=" + oo0Var.onom + "&");
        stringBuffer.append("unit_id=" + oo0Var.onoo + "&");
        stringBuffer.append("network_type=" + oo0Var.omom + "&");
        stringBuffer.append("rid=" + oo0Var.on0n + "&");
        stringBuffer.append("rid_n=" + oo0Var.ono0 + "&");
        StringBuilder sb = new StringBuilder("reason=");
        sb.append(oo0Var.onm());
        stringBuffer.append(sb.toString());
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    private void mn(int i) {
        this.omm0 = i;
    }

    private static String n(oo0 oo0Var) {
        if (oo0Var == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + oo0Var.omoo + "&");
        stringBuffer.append("cid=" + oo0Var.onom + "&");
        stringBuffer.append("unit_id=" + oo0Var.onoo + "&");
        stringBuffer.append("network_type=" + oo0Var.omom + "&");
        stringBuffer.append("mraid_type=" + oo0Var.m0o0 + "&");
        stringBuffer.append("rid_n=" + oo0Var.ono0 + "&");
        StringBuilder sb = new StringBuilder("rid=");
        sb.append(oo0Var.on0n);
        stringBuffer.append(sb.toString());
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    private String n0() {
        return this.onm0;
    }

    private String nm() {
        return this.onmn;
    }

    private String no() {
        return this.onmm;
    }

    private static String o0(oo0 oo0Var) {
        if (oo0Var == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + oo0Var.omoo + "&");
        stringBuffer.append("result=" + oo0Var.omnm + "&");
        stringBuffer.append("duration=" + oo0Var.omnn + "&");
        stringBuffer.append("cid=" + oo0Var.onom + "&");
        stringBuffer.append("reason=" + oo0Var.onm() + "&");
        stringBuffer.append("ad_type=" + oo0Var.m00n + "&");
        stringBuffer.append("unit_id=" + oo0Var.onoo + "&");
        stringBuffer.append("devid=" + oo0Var.om0n + "&");
        stringBuffer.append("mraid_type=" + oo0Var.m0o0 + "&");
        stringBuffer.append("network_type=" + oo0Var.omom + "&");
        if (!TextUtils.isEmpty(oo0Var.m000)) {
            stringBuffer.append("endcard_url=" + oo0Var.m000 + "&");
        }
        if (!TextUtils.isEmpty(oo0Var.onnn)) {
            stringBuffer.append("type=" + oo0Var.onnn + "&");
        }
        if (oo0Var.om0m != null) {
            stringBuffer.append("resource_type=" + oo0Var.om0m + "&");
        }
        stringBuffer.append("rid_n=" + oo0Var.ono0 + "&");
        StringBuilder sb = new StringBuilder("rid=");
        sb.append(oo0Var.on0n);
        stringBuffer.append(sb.toString());
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    private static String om(oo0 oo0Var) {
        if (oo0Var != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=" + oo0Var.omoo + "&");
            stringBuffer.append("cid=" + oo0Var.onom + "&");
            stringBuffer.append("rid=" + oo0Var.on0n + "&");
            stringBuffer.append("rid_n=" + oo0Var.ono0 + "&");
            stringBuffer.append("unit_id=" + oo0Var.onoo + "&");
            stringBuffer.append("network_type=" + oo0Var.omom + "&");
            stringBuffer.append("mraid_type=" + oo0Var.m0o0 + "&");
            stringBuffer.append("platform=1");
            return stringBuffer.toString();
        }
        return "";
    }

    private static String on(oo0 oo0Var) {
        if (oo0Var != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=" + oo0Var.omoo + "&");
            stringBuffer.append("cid=" + oo0Var.onom + "&");
            stringBuffer.append("rid=" + oo0Var.on0n + "&");
            stringBuffer.append("rid_n=" + oo0Var.ono0 + "&");
            stringBuffer.append("unit_id=" + oo0Var.onoo + "&");
            stringBuffer.append("reason=" + oo0Var.onm() + "&");
            stringBuffer.append("case=" + oo0Var.omno + "&");
            StringBuilder sb = new StringBuilder("network_type=");
            sb.append(oo0Var.omom);
            stringBuffer.append(sb.toString());
            return stringBuffer.toString();
        }
        return "";
    }

    private static String oo(oo0 oo0Var) {
        if (oo0Var == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + oo0Var.omoo + "&");
        stringBuffer.append("result=" + oo0Var.omnm + "&");
        stringBuffer.append("duration=" + oo0Var.omnn + "&");
        stringBuffer.append("cid=" + oo0Var.onom + "&");
        stringBuffer.append("unit_id=" + oo0Var.onoo + "&");
        stringBuffer.append("reason=" + oo0Var.onm() + "&");
        stringBuffer.append("ad_type=" + oo0Var.m00n + "&");
        stringBuffer.append("rid=" + oo0Var.on0n + "&");
        stringBuffer.append("rid_n=" + oo0Var.ono0 + "&");
        stringBuffer.append("network_type=" + oo0Var.omom + "&");
        stringBuffer.append("mraid_type=" + oo0Var.m0o0 + "&");
        stringBuffer.append("devid=" + oo0Var.om0n + "&");
        if (oo0Var.om0m != null) {
            stringBuffer.append("resource_type=" + oo0Var.om0m + "&");
        }
        if (!TextUtils.isEmpty(oo0Var.m000)) {
            stringBuffer.append("endcard_url=" + oo0Var.m000 + "&");
        }
        stringBuffer.append("type=" + oo0Var.onnn);
        return stringBuffer.toString();
    }

    private void n0(int i) {
        this.omnm = i;
    }

    public final void o(int i) {
        this.m0o0 = i;
    }

    private static String o(List<oo0> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (oo0 oo0Var : list) {
            stringBuffer.append("key=" + oo0Var.omoo + "&");
            stringBuffer.append("result=" + oo0Var.omnm + "&");
            stringBuffer.append("duration=" + oo0Var.omnn + "&");
            stringBuffer.append("endcard_url=" + oo0Var.m000 + "&");
            stringBuffer.append("cid=" + oo0Var.onom + "&");
            stringBuffer.append("unit_id=" + oo0Var.onoo + "&");
            stringBuffer.append("reason=" + oo0Var.onm() + "&");
            stringBuffer.append("ad_type=" + oo0Var.m00n + "&");
            stringBuffer.append("rid=" + oo0Var.on0n + "&");
            stringBuffer.append("rid_n=" + oo0Var.ono0 + "&");
            stringBuffer.append("type=" + oo0Var.onnn + "&");
            StringBuilder sb = new StringBuilder("adspace_t=");
            sb.append(oo0Var.m0oo);
            stringBuffer.append(sb.toString());
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    public oo0() {
        this.on0m = 0;
        this.m0o0 = 0;
    }

    private oo0(String str, int i, int i2, String str2, int i3, int i4, String str3) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.omom = i;
        this.omon = str3;
        this.ommm = i2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.ommn = URLEncoder.encode(str2, com.thinkup.expressad.foundation.on.o.moo0);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.on0o = i3;
        this.on0m = i4;
    }

    private static String m(List<oo0> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<oo0> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next().onnm);
                stringBuffer.append("\n");
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private oo0(String str, int i, int i2, int i3, int i4, String str2, int i5, String str3) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.omon = str3;
        this.omom = i;
        this.omm0 = i2;
        this.ommo = i3;
        this.ommm = i4;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.ommn = URLEncoder.encode(str2, com.thinkup.expressad.foundation.on.o.moo0);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.on0m = i5;
    }

    public static String o(oo0 oo0Var) {
        String str;
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=" + oo0Var.omoo + "&");
            stringBuffer.append("error=" + oom.n(oo0Var.onmm) + "&");
            stringBuffer.append("template_url=" + oom.n(oo0Var.onm0) + "&");
            stringBuffer.append("unit_id=" + oom.n(oo0Var.onoo) + "&");
            stringBuffer.append("cid=" + oom.n(oo0Var.onom) + "&");
            String str2 = "";
            if (TextUtils.isEmpty(oo0Var.omon)) {
                str = "";
            } else {
                str = "network_str=" + oo0Var.omon + "&";
            }
            stringBuffer.append(str);
            if (!TextUtils.isEmpty(oo0Var.omon)) {
                str2 = "network_type=" + oo0Var.omom;
            }
            stringBuffer.append(str2);
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private oo0(String str, int i, String str2, String str3, String str4) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.omon = str4;
        this.omom = i;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.ommn = URLEncoder.encode(str2, com.thinkup.expressad.foundation.on.o.moo0);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.omn0 = str3;
    }

    private oo0(String str, int i, int i2, String str2, int i3, String str3, int i4, String str4) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.omom = i;
        this.omon = str4;
        this.ommm = i2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.ommn = URLEncoder.encode(str2, com.thinkup.expressad.foundation.on.o.moo0);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.omnm = i3;
        this.omnn = str3;
        this.on00 = i4;
    }

    private oo0(Context context, o0 o0Var, int i, String str, long j, int i2) {
        this.on0m = 0;
        this.m0o0 = 0;
        if (i2 == 1 || i2 == 287 || i2 == 94) {
            this.omoo = o0;
        } else if (i2 == 95) {
            this.omoo = on;
        }
        int iM = com.thinkup.expressad.foundation.m0.nm.m();
        this.omom = iM;
        this.omon = com.thinkup.expressad.foundation.m0.nm.o(context, iM);
        this.ommm = o0Var.onmo();
        this.on0n = o0Var.noo();
        this.ono0 = o0Var.non();
        if (!TextUtils.isEmpty(this.ommn)) {
            try {
                this.ommn = URLEncoder.encode(o0Var.nnm() == null ? o0Var.nmm() : o0Var.nnm(), com.thinkup.expressad.foundation.on.o.moo0);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        this.omnm = i;
        this.omnn = str;
        this.on00 = j == 0 ? o0Var.mnn() : j;
    }

    private oo0(String str, String str2, String str3, String str4, int i, String str5, int i2, String str6) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.on0n = str2;
        this.ono0 = str3;
        this.onoo = str4;
        this.omom = i;
        this.omon = str6;
        this.onom = str5;
        this.onon = i2;
    }

    public oo0(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.onn0 = str2;
        this.onmo = str3;
        this.onno = str4;
        this.onoo = str5;
        this.onom = str6;
        this.omom = i;
        this.omon = str7;
    }

    private oo0(String str) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.onnm = str;
    }

    private oo0(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.omnm = i;
        this.omnn = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.m000 = URLEncoder.encode(str3, com.thinkup.expressad.foundation.on.o.moo0);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.onom = str4;
        this.onoo = str5;
        this.omn0 = str6;
        this.onnn = str7;
        if (Integer.valueOf(str2).intValue() > com.thinkup.expressad.foundation.on.o.mn0o) {
            this.omnm = 2;
        }
    }

    public oo0(String str, String str2, String str3, String str4, String str5, int i) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.onom = str2;
        this.on0n = str3;
        this.ono0 = str4;
        this.onoo = str5;
        this.omom = i;
    }

    public oo0(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6) {
        this.on0m = 0;
        this.m0o0 = 0;
        this.omoo = str;
        this.onom = str2;
        this.on0n = str3;
        this.ono0 = str4;
        this.onoo = str5;
        this.omom = i;
        this.omn0 = str6;
        this.omno = i2;
    }
}
