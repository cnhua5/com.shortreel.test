package com.thinkup.expressad.atsignalcommon.mraid;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.express.m.o;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m;
import com.thinkup.expressad.foundation.o0.o0;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class MraidSignalCommunication extends BaseMraidSignalCommunication {
    protected static final String o = "MraidSignalCommunication";

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ int f15103oOooOoOooO = 0;
    private IMraidSignalCommunication mo;

    public void close(Object obj, String str) {
        if (obj instanceof m) {
            o.o();
            o.o(((m) obj).o, "close");
        }
        try {
            IMraidSignalCommunication iMraidSignalCommunication = this.mo;
            if (iMraidSignalCommunication != null) {
                iMraidSignalCommunication.close();
            }
        } catch (Throwable unused) {
        }
    }

    public void expand(Object obj, String str) {
        if (obj instanceof m) {
            o.o();
            o.o(((m) obj).o, "expand");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.mo == null) {
                return;
            }
            this.mo.expand(strOptString, strOptString2.toLowerCase().equals("true"));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.thinkup.expressad.atsignalcommon.mraid.BaseMraidSignalCommunication, com.thinkup.expressad.atsignalcommon.windvane.mm
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof IMraidSignalCommunication) {
                this.mo = (IMraidSignalCommunication) context;
                return;
            }
            if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof IMraidSignalCommunication)) {
                this.mo = (IMraidSignalCommunication) windVaneWebView.getObject();
            }
            if (windVaneWebView.getMraidObject() == null || !(windVaneWebView.getMraidObject() instanceof IMraidSignalCommunication)) {
                return;
            }
            this.mo = (IMraidSignalCommunication) windVaneWebView.getMraidObject();
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.mraid.BaseMraidSignalCommunication
    public void open(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        if (obj instanceof m) {
            m mVar = (m) obj;
            windVaneWebView = mVar.o;
            o.o();
            o.o(mVar.o, "open");
        } else {
            windVaneWebView = null;
        }
        try {
            String strOptString = new JSONObject(str).optString("url");
            if (this.mo == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            if (windVaneWebView == null || System.currentTimeMillis() - windVaneWebView.lastTouchTime <= com.thinkup.expressad.m.n.o.n) {
                this.mo.open(strOptString);
                return;
            }
            o0 mraidCampaign = this.mo.getMraidCampaign();
            windVaneWebView.getUrl();
            com.thinkup.expressad.m.n.o.o(mraidCampaign);
        } catch (Throwable unused) {
        }
    }

    public void setOrientationProperties(Object obj, String str) {
        String str2;
        if (obj instanceof m) {
            o.o();
            o.o(((m) obj).o, MRAIDPresenter.SET_ORIENTATION_PROPERTIES);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("allowOrientationChange");
            String strOptString2 = jSONObject.optString("forceOrientation");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.mo == null) {
                return;
            }
            strOptString.toLowerCase().equals("true");
            String lowerCase = strOptString2.toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == 729267099) {
                str2 = "portrait";
            } else if (iHashCode != 1430647483) {
                return;
            } else {
                str2 = "landscape";
            }
            lowerCase.equals(str2);
        } catch (Throwable unused) {
        }
    }

    public void unload(Object obj, String str) {
        if (obj instanceof m) {
            o.o();
            o.o(((m) obj).o, "unload");
        }
        try {
            IMraidSignalCommunication iMraidSignalCommunication = this.mo;
            if (iMraidSignalCommunication != null) {
                iMraidSignalCommunication.unload();
            }
        } catch (Throwable unused) {
        }
    }

    public void useCustomClose(Object obj, String str) {
        if (obj instanceof m) {
            o.o();
            o.o(((m) obj).o, "useCustomClose");
        }
        try {
            String strOptString = new JSONObject(str).optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || this.mo == null) {
                return;
            }
            this.mo.useCustomClose(strOptString.toLowerCase().equals("true"));
        } catch (Throwable unused) {
        }
    }
}
