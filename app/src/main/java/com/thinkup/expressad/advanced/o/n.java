package com.thinkup.expressad.advanced.o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.webkit.WebView;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.nm;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n extends BroadcastReceiver {
    private static final String o = "n";
    private WebView m;
    private int n;

    public n(WebView webView) {
        this.m = webView;
    }

    public final void o() {
        this.m = null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                o(this.m, 0);
                return;
            }
            if (!com.thinkup.expressad.foundation.on.o.mono) {
                o(this.m, 0);
                return;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                o(this.m, 0);
                return;
            }
            if (activeNetworkInfo.getState() != NetworkInfo.State.CONNECTING && activeNetworkInfo.getState() != NetworkInfo.State.DISCONNECTING) {
                if (activeNetworkInfo.getType() == 1) {
                    o(this.m, 9);
                    return;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null) {
                    o(this.m, 0);
                    return;
                }
                int networkType = telephonyManager.getNetworkType();
                this.n = networkType;
                int iO = nm.o(networkType);
                this.n = iO;
                o(this.m, iO);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static void o(WebView webView, int i) {
        if (webView != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(NativeAdvancedJsUtils.no, i);
                m0.o();
                com.thinkup.core.express.o0.o.o(webView, NativeAdvancedJsUtils.n0, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
