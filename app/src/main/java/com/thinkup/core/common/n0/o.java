package com.thinkup.core.common.n0;

import android.content.Context;
import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n0.o.mo;
import com.thinkup.core.common.n0.o.om;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class o {
    public static final int nm = 700;
    public static final int nn = 200;
    public static final int no = 699;
    private static final String o = "http.loader";
    public static final String o00 = "Content-Type";
    public static final String o0o = "application/json";
    private final com.thinkup.core.common.n0.n.mo m = com.thinkup.core.common.n.o0n.m().n0m();
    private com.thinkup.core.common.n0.m.o0 n;
    private com.thinkup.core.common.n0.o.m o0;
    protected o0o o0m;
    protected boolean o0n;
    private boolean om;
    private com.thinkup.core.common.n0.o.o.o on;
    private long oo;
    protected String oo0;

    /* renamed from: com.thinkup.core.common.n0.o$1 */
    public class AnonymousClass1 extends com.thinkup.core.common.ooo.m.o0 {
        final /* synthetic */ int o;

        public AnonymousClass1(int i) {
            this.o = i;
        }

        @Override // com.thinkup.core.common.ooo.m.o0
        public final void o() {
            com.thinkup.core.common.n0.m.om omVarO;
            try {
                o oVar = o.this;
                if (oVar.o0n) {
                    oVar.n(this.o);
                    return;
                }
                o.o(oVar);
                com.thinkup.core.common.n.o0n.m().mnm();
                o oVar2 = o.this;
                oVar2.oo0 = oVar2.m();
                int iOm0m = com.thinkup.core.o0.o0.o().om0m();
                String strM = o.m(o.this);
                o.this.getClass();
                String str = o.this.oo0;
                o0o o0oVar = o.this.o0m;
                if (o0oVar != null) {
                    o0oVar.onLoadStart(this.o);
                }
                if (o.this.n == null) {
                    o oVar3 = o.this;
                    oVar3.n = oVar3.no();
                }
                if (o.this.n != null && o.this.m != null && (omVarO = o.this.m.o(o.this.n)) != null && omVarO.oo()) {
                    int iOm = omVarO.om();
                    String strValueOf = String.valueOf(iOm);
                    if (iOm != 200) {
                        o.this.o(this.o, iOm, "", ErrorCode.getErrorCode(ErrorCode.statuError, strValueOf, ""), false);
                        return;
                    } else {
                        o.this.o(this.o, omVarO.on(), false);
                        return;
                    }
                }
                com.thinkup.core.common.n0.o.m ooVar = o.this.o0;
                if (ooVar == null) {
                    if (o.this.on == null) {
                        o.this.on = new com.thinkup.core.common.n0.o.o.o(o.this.getClass().getName(), o.this.oo0);
                    }
                    om.o oVarO = new om.o().o(com.thinkup.core.common.ooo.m.m.o().o0());
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    com.thinkup.core.common.n0.o.om omVarO2 = oVarO.o(timeUnit).n(timeUnit).m(timeUnit).o(o.this.on.o(o.this.n)).o(iOm0m).o();
                    ooVar = com.thinkup.core.o0.m.m(omVarO2.mm) ? new com.thinkup.core.common.n0.o.o.oo(omVarO2) : new com.thinkup.core.common.n0.o.o.m(omVarO2);
                    o.this.o0 = ooVar;
                }
                com.thinkup.core.common.n0.o.mm mmVarO = ooVar.o(new mo.o().o(o.this.oo0).m(strM).n(o.m0(o.this)).o(o.this.o0()).o(o.on(o.this)).o());
                int i = mmVarO.m;
                if (i != 200 && i != 201 && i != 204 && !o.this.m(i)) {
                    o.m(o.this, mmVarO, this.o);
                    return;
                }
                o.o(o.this, mmVarO, this.o);
            } catch (Throwable th) {
                o.this.o(0, 0, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, "0", th.getMessage()));
            }
        }
    }

    /* renamed from: com.thinkup.core.common.n0.o$2 */
    public class AnonymousClass2 implements com.thinkup.core.common.om.o0 {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.om.o0
        public final void o(String str) {
        }
    }

    public static /* synthetic */ String m0(o oVar) {
        Map<String, String> mapN = oVar.n();
        return (mapN == null || !mapN.containsKey("Content-Type")) ? o0o : mapN.get("Content-Type");
    }

    private void o0n() {
        this.o0n = true;
        com.thinkup.core.common.n0.o.m mVar = this.o0;
        if (mVar != null) {
            mVar.o();
        }
    }

    private boolean om0() {
        com.thinkup.core.common.n0.o.o.o oVar = this.on;
        com.thinkup.core.common.n0.m.o oVarO = oVar != null ? oVar.o() : null;
        return oVarO != null && oVarO.nn();
    }

    private String oo0() {
        int iO = o();
        if (iO != 1 && iO != 2) {
            iO = 2;
        }
        return iO == 2 ? ShareTarget.METHOD_GET : ShareTarget.METHOD_POST;
    }

    private String oom() {
        Map<String, String> mapN = n();
        return (mapN == null || !mapN.containsKey("Content-Type")) ? o0o : mapN.get("Content-Type");
    }

    private void oon() {
        com.thinkup.core.common.n0.o.o.o oVar;
        if (!om0() || (oVar = this.on) == null) {
            return;
        }
        com.thinkup.core.common.oo0.oo.o(oVar.o());
    }

    private Map<String, String> ooo() {
        Map<String, String> mapN = n();
        if (mapN == null) {
            mapN = new HashMap<>();
        }
        if (com.thinkup.core.common.n.o0n.m().n("ua")) {
            mapN.put(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.o00.o());
        }
        return mapN;
    }

    public boolean d_() {
        return false;
    }

    public abstract String m();

    public abstract void m(AdError adError);

    public boolean m(int i) {
        return false;
    }

    public abstract String m0();

    public abstract String mm();

    public abstract Map<String, Object> mn();

    public abstract Context mo();

    public abstract Map<String, String> n();

    @Deprecated
    public int n0() {
        return 0;
    }

    public String nn() {
        return "1.0";
    }

    public com.thinkup.core.common.n0.m.o0 no() {
        return null;
    }

    public abstract int o();

    public abstract Object o(Object obj);

    public void o(int i) {
    }

    public abstract void o(AdError adError);

    public abstract byte[] o0();

    public boolean o00() {
        return false;
    }

    public boolean o0m() {
        return false;
    }

    public List<String> o0o() {
        return null;
    }

    public String on() throws JSONException {
        HashMap map = new HashMap();
        String strO = com.thinkup.core.common.ooo.mn.o(oo().toString());
        String strO2 = com.thinkup.core.common.ooo.mn.o(om().toString());
        map.put(oo.mmm, nn());
        map.put("p", strO);
        map.put(oo.n0o, strO2);
        ArrayList<String> arrayList = new ArrayList(map.size());
        arrayList.addAll(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            sb.append(map.get(str));
        }
        map.put("sign", com.thinkup.core.common.ooo.nn.n(mm() + sb.toString()));
        if (mn() != null) {
            map.putAll(mn());
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : setKeySet) {
                jSONObject.put(str2, String.valueOf(map.get(str2)));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    public static byte[] m(String str) throws IOException {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(com.thinkup.expressad.foundation.on.o.moo0));
            gZIPOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void o0(int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        if (o00()) {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 1);
        } else {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 10);
        }
    }

    public final void n(int i) {
        o0o o0oVar = this.o0m;
        if (o0oVar != null) {
            o0oVar.onLoadCanceled(i);
        }
    }

    public JSONObject om() {
        return oo.m(n0(), o0o());
    }

    public JSONObject oo() {
        return oo.o(n0(), o0o());
    }

    public static /* synthetic */ boolean o(o oVar) {
        oVar.om = false;
        return false;
    }

    public void o(int i, o0o o0oVar) {
        this.o0n = false;
        this.o0m = o0oVar;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        if (o00()) {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 1);
        } else {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 10);
        }
    }

    private void m(int i, Object obj) {
        com.thinkup.core.common.n0.m.o0 o0Var;
        if (this.m == null || (o0Var = this.n) == null) {
            return;
        }
        String strO = o0Var.o();
        String strM = this.n.m();
        com.thinkup.core.common.n0.m.om omVarO = com.thinkup.core.common.n0.m.om.o();
        if (obj != null && (com.thinkup.core.common.n0.m.on.n.equals(strM) || com.thinkup.core.common.n0.m.on.o0.equals(strM))) {
            omVarO.o(obj);
        }
        long j = this.oo;
        if (j > 0) {
            omVarO.o(j);
        }
        omVarO.o(i);
        omVarO.o(strO);
        this.m.o(omVarO, this.n);
    }

    public void o(int i, int i2, String str, AdError adError) {
        o(i, i2, str, adError, true);
    }

    public final void o(int i, int i2, String str, AdError adError, boolean z) {
        o(i, i2, str, adError, z, false, false);
    }

    private void o(int i, int i2, String str, AdError adError, boolean z, boolean z2, boolean z3) {
        if (this.om) {
            return;
        }
        this.om = true;
        o0o o0oVar = this.o0m;
        if (o0oVar != null) {
            o0oVar.onLoadError(i, str, adError);
        }
        if (z3) {
            o(i2, str);
        }
        o(i2);
        if (z) {
            m(i2, (Object) null);
        }
        if (z2) {
            o(adError);
        }
        m(adError);
        oon();
    }

    private void m(com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strM;
        JSONObject jSONObject;
        int i2 = mmVar.m;
        try {
            com.thinkup.core.common.n0.o.mn mnVar = mmVar.oo;
            String strTrim = "";
            if (mnVar == null) {
                strM = "";
            } else if (o0m()) {
                strM = mnVar.n();
            } else {
                strM = mnVar.m();
            }
            if (!m(i2) && (i2 == 201 || i2 == 204)) {
                o(i, o((Object) null));
                return;
            }
            if (d_()) {
                if (!TextUtils.isEmpty(strM)) {
                    strTrim = strM.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(mo.oo.oo);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    o(i, o(jSONObjectOptJSONObject));
                    return;
                }
                o(i, -10000, strTrim, ErrorCode.getErrorCode(ErrorCode.statuError, String.valueOf(iOptInt), strTrim));
                return;
            }
            o(i, o(strM != null ? strM.trim() : null));
        } catch (Throwable th) {
            o(i, i2, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), th.getMessage()));
        }
    }

    public void o(int i, Object obj) {
        o(i, obj, true);
    }

    public void o(int i, Object obj, boolean z) {
        if (this.om) {
            return;
        }
        this.om = true;
        o0o o0oVar = this.o0m;
        if (o0oVar != null) {
            o0oVar.onLoadFinish(i, obj);
        }
        if (z) {
            m(200, obj);
            oon();
        }
    }

    public static /* synthetic */ Map on(o oVar) {
        Map<String, String> mapN = oVar.n();
        if (mapN == null) {
            mapN = new HashMap<>();
        }
        if (com.thinkup.core.common.n.o0n.m().n("ua")) {
            mapN.put(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.o00.o());
        }
        return mapN;
    }

    private void o(int i, String str) {
        int iN0 = n0();
        if (TUSDK.isCnSDK() || (iN0 & 8) != 8) {
            return;
        }
        com.thinkup.core.common.om.n.o().o(this.oo0, i, str, new com.thinkup.core.common.om.o0() { // from class: com.thinkup.core.common.n0.o.2
            public AnonymousClass2() {
            }

            @Override // com.thinkup.core.common.om.o0
            public final void o(String str2) {
            }
        });
    }

    private void o(com.thinkup.core.common.n0.o.mm mmVar) {
        Map<String, List<String>> map = mmVar.om;
        if (map == null || map.isEmpty() || mmVar.m != 699) {
            return;
        }
        try {
            List<String> list = map.get("Req-Next-Time");
            String str = (list == null || list.isEmpty()) ? "" : list.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.oo = Long.parseLong(str) * 1000;
        } catch (Throwable unused) {
        }
    }

    private void o(com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strConcat;
        int i2;
        boolean z;
        boolean z2;
        Throwable th = mmVar.o0;
        int i3 = mmVar.m;
        String str = "";
        String message = th != null ? th.getMessage() : "";
        if (th instanceof UnknownHostException) {
            strConcat = "UnknownHostException: ".concat(String.valueOf(message));
            i2 = -1000;
            z = true;
            z2 = false;
        } else {
            if (th instanceof ConnectException) {
                strConcat = "ConnectException: ".concat(String.valueOf(message));
                i2 = -1001;
                z = true;
            } else {
                if (th instanceof SSLException) {
                    strConcat = "SSLException: ".concat(String.valueOf(message));
                    i2 = -1006;
                } else if (th instanceof SocketException) {
                    strConcat = "SocketException: ".concat(String.valueOf(message));
                    i2 = -1007;
                } else if (th instanceof SocketTimeoutException) {
                    strConcat = "SocketTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1002;
                } else if (th instanceof ConnectTimeoutException) {
                    strConcat = "ConnectTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1003;
                } else {
                    if (th instanceof IOException) {
                        strConcat = "IOException: ".concat(String.valueOf(message));
                        i2 = -1008;
                    } else {
                        if (th == null) {
                            strConcat = mmVar.n;
                        } else if (!TextUtils.isEmpty(mmVar.n)) {
                            strConcat = "Msg: " + mmVar.n + "Exception: " + th + ", Message: " + message;
                        } else {
                            strConcat = "Exception: " + th + ", Message: " + message;
                        }
                        i2 = -9998;
                    }
                    z = false;
                }
                z2 = true;
                z = false;
            }
            z2 = z;
        }
        if (om0()) {
            strConcat = "cus-dns,".concat(String.valueOf(strConcat));
        }
        String str2 = strConcat;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), str2);
        Map<String, List<String>> map = mmVar.om;
        if (map != null && !map.isEmpty() && mmVar.m == 699) {
            try {
                List<String> list = map.get("Req-Next-Time");
                if (list != null && !list.isEmpty()) {
                    str = list.get(0);
                }
                if (!TextUtils.isEmpty(str)) {
                    this.oo = Long.parseLong(str) * 1000;
                }
            } catch (Throwable unused) {
            }
        }
        o(i, i3, str2, errorCode, true, z, z2);
    }

    public static /* synthetic */ String m(o oVar) {
        int iO = oVar.o();
        if (iO != 1 && iO != 2) {
            iO = 2;
        }
        if (iO == 2) {
            return ShareTarget.METHOD_GET;
        }
        return ShareTarget.METHOD_POST;
    }

    public static /* synthetic */ void m(o oVar, com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strConcat;
        int i2;
        boolean z;
        boolean z2;
        Throwable th = mmVar.o0;
        int i3 = mmVar.m;
        String str = "";
        String message = th != null ? th.getMessage() : "";
        if (th instanceof UnknownHostException) {
            strConcat = "UnknownHostException: ".concat(String.valueOf(message));
            i2 = -1000;
            z = true;
            z2 = false;
        } else {
            if (th instanceof ConnectException) {
                strConcat = "ConnectException: ".concat(String.valueOf(message));
                i2 = -1001;
                z = true;
            } else {
                if (th instanceof SSLException) {
                    strConcat = "SSLException: ".concat(String.valueOf(message));
                    i2 = -1006;
                } else if (th instanceof SocketException) {
                    strConcat = "SocketException: ".concat(String.valueOf(message));
                    i2 = -1007;
                } else if (th instanceof SocketTimeoutException) {
                    strConcat = "SocketTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1002;
                } else if (th instanceof ConnectTimeoutException) {
                    strConcat = "ConnectTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1003;
                } else {
                    if (th instanceof IOException) {
                        strConcat = "IOException: ".concat(String.valueOf(message));
                        i2 = -1008;
                    } else {
                        if (th == null) {
                            strConcat = mmVar.n;
                        } else if (!TextUtils.isEmpty(mmVar.n)) {
                            strConcat = "Msg: " + mmVar.n + "Exception: " + th + ", Message: " + message;
                        } else {
                            strConcat = "Exception: " + th + ", Message: " + message;
                        }
                        i2 = -9998;
                    }
                    z = false;
                }
                z2 = true;
                z = false;
            }
            z2 = z;
        }
        if (oVar.om0()) {
            strConcat = "cus-dns,".concat(String.valueOf(strConcat));
        }
        String str2 = strConcat;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), str2);
        Map<String, List<String>> map = mmVar.om;
        if (map != null && !map.isEmpty() && mmVar.m == 699) {
            try {
                List<String> list = map.get("Req-Next-Time");
                if (list != null && !list.isEmpty()) {
                    str = list.get(0);
                }
                if (!TextUtils.isEmpty(str)) {
                    oVar.oo = Long.parseLong(str) * 1000;
                }
            } catch (Throwable unused) {
            }
        }
        oVar.o(i, i3, str2, errorCode, true, z, z2);
    }

    public static /* synthetic */ void o(o oVar, com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strM;
        JSONObject jSONObject;
        int i2 = mmVar.m;
        try {
            com.thinkup.core.common.n0.o.mn mnVar = mmVar.oo;
            String strTrim = "";
            if (mnVar == null) {
                strM = "";
            } else if (oVar.o0m()) {
                strM = mnVar.n();
            } else {
                strM = mnVar.m();
            }
            if (!oVar.m(i2) && (i2 == 201 || i2 == 204)) {
                oVar.o(i, oVar.o((Object) null));
                return;
            }
            if (oVar.d_()) {
                if (!TextUtils.isEmpty(strM)) {
                    strTrim = strM.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(mo.oo.oo);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    oVar.o(i, oVar.o(jSONObjectOptJSONObject));
                    return;
                }
                oVar.o(i, -10000, strTrim, ErrorCode.getErrorCode(ErrorCode.statuError, String.valueOf(iOptInt), strTrim));
                return;
            }
            oVar.o(i, oVar.o(strM != null ? strM.trim() : null));
        } catch (Throwable th) {
            oVar.o(i, i2, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), th.getMessage()));
        }
    }
}
