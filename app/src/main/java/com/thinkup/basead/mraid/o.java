package com.thinkup.basead.mraid;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o implements Handler.Callback {
    MraidBaseWebView n;
    Context o;
    protected Pattern o0;
    protected String oo;
    List<String> om = new ArrayList(Arrays.asList("open", "close", "unload", "useCustomClose", "expand"));
    Handler m = new Handler(Looper.getMainLooper(), this);

    /* renamed from: com.thinkup.basead.mraid.o$o */
    public class C0492o {
        public String m;
        public String n;
        public Object o;
        public String o0;
        public String om;
        public String oo;

        public C0492o() {
        }
    }

    public o(Context context) {
        this.o = context;
    }

    private void n(String str) {
        this.oo = str;
    }

    private void o(Pattern pattern) {
        this.o0 = pattern;
    }

    private C0492o o0(String str) throws JSONException {
        Set<String> setUnmodifiableSet;
        if (str == null) {
            return null;
        }
        C0492o c0492o = new C0492o();
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.contains("mraid")) {
            return null;
        }
        String host = uri.getHost();
        c0492o.n = host;
        if (!this.om.contains(host) && this.n != null) {
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(this.n, host);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(this.n, host, "Specified command is not implemented");
            return null;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            setUnmodifiableSet = Collections.EMPTY_SET;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            do {
                int iIndexOf = encodedQuery.indexOf(38, i);
                if (iIndexOf == -1) {
                    iIndexOf = encodedQuery.length();
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i);
                if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                    iIndexOf2 = iIndexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i, iIndexOf2)));
                i = iIndexOf + 1;
            } while (i < encodedQuery.length());
            setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str2 : setUnmodifiableSet) {
                jSONObject.put(str2, uri.getQueryParameter(str2));
            }
            c0492o.o0 = jSONObject.toString();
            return c0492o;
        } catch (Exception e) {
            e.printStackTrace();
            return c0492o;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void m(String str) {
        C0492o c0492oO0;
        Object jsObject;
        if (TextUtils.isEmpty(str) || (c0492oO0 = o0(str)) == null || (jsObject = this.n.getJsObject(c0492oO0.m)) == null || !(jsObject instanceof m0)) {
            return;
        }
        try {
            String str2 = c0492oO0.n;
            int iHashCode = str2.hashCode();
            String str3 = JsonUtils.EMPTY_JSON;
            switch (iHashCode) {
                case -1289167206:
                    if (str2.equals("expand")) {
                        m0 m0Var = (m0) jsObject;
                        if (!TextUtils.isEmpty(c0492oO0.o0)) {
                            str3 = c0492oO0.o0;
                        }
                        m0Var.n(str3);
                        break;
                    }
                    break;
                case -840442113:
                    if (str2.equals("unload")) {
                        TextUtils.isEmpty(c0492oO0.o0);
                        ((m0) jsObject).m();
                        break;
                    }
                    break;
                case 3417674:
                    if (str2.equals("open")) {
                        m0 m0Var2 = (m0) jsObject;
                        if (!TextUtils.isEmpty(c0492oO0.o0)) {
                            str3 = c0492oO0.o0;
                        }
                        m0Var2.o(str3);
                        break;
                    }
                    break;
                case 94756344:
                    if (str2.equals("close")) {
                        TextUtils.isEmpty(c0492oO0.o0);
                        ((m0) jsObject).o();
                        break;
                    }
                    break;
                case 1614272768:
                    if (str2.equals("useCustomClose")) {
                        m0 m0Var3 = (m0) jsObject;
                        if (!TextUtils.isEmpty(c0492oO0.o0)) {
                            str3 = c0492oO0.o0;
                        }
                        m0Var3.m(str3);
                        break;
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    private void o(MraidBaseWebView mraidBaseWebView) {
        this.n = mraidBaseWebView;
    }

    public final boolean o(String str) {
        if (!com.thinkup.core.express.o0.o0.o(str)) {
            return false;
        }
        this.o0 = com.thinkup.core.express.o0.o0.m(str);
        this.oo = str;
        return true;
    }

    private String o() {
        return this.oo;
    }

    private static Set<String> o(Uri uri) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        do {
            int iIndexOf = encodedQuery.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = encodedQuery.length();
            }
            int iIndexOf2 = encodedQuery.indexOf(61, i);
            if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                iIndexOf2 = iIndexOf;
            }
            linkedHashSet.add(Uri.decode(encodedQuery.substring(i, iIndexOf2)));
            i = iIndexOf + 1;
        } while (i < encodedQuery.length());
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void o(C0492o c0492o) {
        Object jsObject = this.n.getJsObject(c0492o.m);
        if (jsObject != null && (jsObject instanceof m0)) {
            try {
                String str = c0492o.n;
                int iHashCode = str.hashCode();
                String str2 = JsonUtils.EMPTY_JSON;
                switch (iHashCode) {
                    case -1289167206:
                        if (str.equals("expand")) {
                            m0 m0Var = (m0) jsObject;
                            if (!TextUtils.isEmpty(c0492o.o0)) {
                                str2 = c0492o.o0;
                            }
                            m0Var.n(str2);
                            break;
                        }
                        break;
                    case -840442113:
                        if (str.equals("unload")) {
                            TextUtils.isEmpty(c0492o.o0);
                            ((m0) jsObject).m();
                            break;
                        }
                        break;
                    case 3417674:
                        if (str.equals("open")) {
                            m0 m0Var2 = (m0) jsObject;
                            if (!TextUtils.isEmpty(c0492o.o0)) {
                                str2 = c0492o.o0;
                            }
                            m0Var2.o(str2);
                            break;
                        }
                        break;
                    case 94756344:
                        if (str.equals("close")) {
                            TextUtils.isEmpty(c0492o.o0);
                            ((m0) jsObject).o();
                            break;
                        }
                        break;
                    case 1614272768:
                        if (str.equals("useCustomClose")) {
                            m0 m0Var3 = (m0) jsObject;
                            if (!TextUtils.isEmpty(c0492o.o0)) {
                                str2 = c0492o.o0;
                            }
                            m0Var3.m(str2);
                            break;
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }
    }
}
