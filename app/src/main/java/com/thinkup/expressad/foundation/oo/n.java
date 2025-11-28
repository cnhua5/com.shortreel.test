package com.thinkup.expressad.foundation.oo;

import android.text.TextUtils;
import com.thinkup.expressad.foundation.o0.o0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n implements Serializable {
    private static final String o = "FailureReason";
    private int m;
    private String m0;
    private int mm = -1;
    private String mn;
    private boolean mo;
    private int n;
    private HashMap<Object, Object> n0;
    private String nm;
    private String nn;
    private int no;
    private String o0;
    private String o00;
    private String o0m;
    private String o0n;
    private boolean o0o;
    private o0 om;
    private String on;
    private Throwable oo;

    public n(int i) {
        this.m = i;
        this.n = m.m(i);
    }

    private Throwable m0() {
        return this.oo;
    }

    private String mm() {
        return this.m0;
    }

    private String mn() throws JSONException {
        if (this.n0 == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<Object, Object> entry : this.n0.entrySet()) {
                jSONObject.put(entry.getKey().toString(), entry.getValue());
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return "";
    }

    private String mo() {
        return TextUtils.isEmpty(this.on) ? "" : this.on;
    }

    private int n0() {
        return this.no;
    }

    private String nm() {
        return this.nn;
    }

    private String nn() {
        return this.o00;
    }

    private String no() {
        return this.nm;
    }

    private void o(int i) {
        this.m = i;
    }

    private String o0(String str) {
        String strO = this.m + " # ";
        int i = this.m;
        if (i != -1) {
            strO = m.o(i);
        }
        if (!TextUtils.isEmpty(this.o0)) {
            strO = strO + " # " + this.o0;
        }
        Throwable th = this.oo;
        if (th != null) {
            String message = th.getMessage();
            if (!TextUtils.isEmpty(message)) {
                strO = strO + " # " + message;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return strO;
        }
        return strO + " # " + str;
    }

    private boolean o00() {
        return this.o0o;
    }

    private String o0m() {
        return this.o0n;
    }

    private String o0o() {
        return this.o0m;
    }

    private void om(String str) {
        this.m0 = str;
    }

    private int on() {
        return this.m;
    }

    private void oo(String str) {
        this.on = str;
    }

    public final o0 m() {
        return this.om;
    }

    public final boolean n() {
        return this.mo;
    }

    public final String toString() {
        return "MBFailureReason{errorCode=" + this.m + ", errorSubType=" + this.n + ", message='" + this.o0 + "', cause=" + this.oo + ", campaign=" + this.om + ", requestId='" + this.on + "', localRequestId='" + this.m0 + "', isHeaderBidding=" + this.mo + ", typeD=" + this.mm + ", reasonD='" + this.mn + "', extraMap=" + this.n0 + ", serverErrorCode=" + this.no + ", errorUrl='" + this.nm + "', serverErrorResponse='" + this.nn + "', unitId='" + this.o0m + "', placementId='" + this.o0n + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    private void m(int i) {
        this.n = i;
    }

    private void m0(String str) {
        this.nm = str;
    }

    private void mm(String str) {
        this.o00 = str;
    }

    private void n(int i) {
        this.mm = i;
    }

    private void on(String str) {
        this.mn = str;
    }

    public final String o() {
        int i;
        String strO = !TextUtils.isEmpty(this.o0) ? this.o0 : "";
        if (TextUtils.isEmpty(strO) && (i = this.m) != -1) {
            strO = m.o(i);
        }
        Throwable th = this.oo;
        if (th == null) {
            return strO;
        }
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return strO;
        }
        return strO + " # " + message;
    }

    public final String om() {
        return this.mn;
    }

    public final int oo() {
        return this.mm;
    }

    private void m(boolean z) {
        this.o0o = z;
    }

    public final void n(String str) {
        this.o0n = str;
    }

    private void mo(String str) {
        this.nn = str;
    }

    public final void m(String str) {
        this.o0m = str;
    }

    public n(int i, String str) {
        this.m = i;
        if (!TextUtils.isEmpty(str)) {
            o(com.thinkup.expressad.foundation.on.on.o.m.mon, str);
        }
        this.o0 = str;
        this.n = m.m(i);
    }

    public n(int i, int i2, String str) {
        if (!TextUtils.isEmpty(str)) {
            o(com.thinkup.expressad.foundation.on.on.o.m.mon, str);
            this.o0 = str;
        } else {
            this.o0 = m.o(i2);
        }
        this.no = i;
        this.n = m.m(i2);
    }

    public final void o(String str) {
        this.o0 = str;
    }

    public final void o(Throwable th) {
        this.oo = th;
    }

    public final void o(o0 o0Var) {
        this.om = o0Var;
    }

    public final int o0() {
        return this.n;
    }

    private void o0(int i) {
        this.no = i;
    }

    public final void o(boolean z) {
        this.mo = z;
    }

    private void o(Object obj, Object obj2) {
        if (this.n0 == null) {
            this.n0 = new HashMap<>();
        }
        this.n0.put(obj, obj2);
    }

    private Object o(Object obj) {
        HashMap<Object, Object> map = this.n0;
        if (map != null && map.containsKey(obj)) {
            return this.n0.get(obj);
        }
        return null;
    }

    private n(int i, Throwable th, o0 o0Var) {
        this.m = i;
        this.oo = th;
        this.om = o0Var;
        this.n = m.m(i);
    }

    private n(int i, String str, Throwable th, o0 o0Var) {
        this.m = i;
        this.o0 = str;
        this.oo = th;
        this.om = o0Var;
        this.n = m.m(i);
    }
}
