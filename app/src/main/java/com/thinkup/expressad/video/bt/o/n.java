package com.thinkup.expressad.video.bt.o;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.nm;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.mo;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.video.bt.module.BTBaseView;
import com.thinkup.expressad.video.bt.module.TUBTContainer;
import com.thinkup.expressad.video.bt.module.TUBTLayout;
import com.thinkup.expressad.video.bt.module.TUBTNativeEC;
import com.thinkup.expressad.video.bt.module.TUBTVideoView;
import com.thinkup.expressad.video.bt.module.TUBTWebView;
import com.thinkup.expressad.video.bt.module.TUTempContainer;
import com.thinkup.expressad.video.bt.o.o;
import com.thinkup.expressad.video.signal.o.mm;
import com.thinkup.expressad.videocommon.m.no;
import com.thinkup.expressad.videocommon.m.on;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n {
    private static final String m = "OperateViews";
    private static int nm = 0;
    private static int nn = 0;
    public static final int o = -999;
    private static int o00;
    private static int o0m;
    private static int o0o;
    private static ConcurrentHashMap<String, LinkedHashMap<String, View>> n = new ConcurrentHashMap<>();
    private static LinkedHashMap<String, String> o0 = new LinkedHashMap<>();
    private static LinkedHashMap<String, o0> oo = new LinkedHashMap<>();
    private static LinkedHashMap<String, com.thinkup.expressad.videocommon.oo.o0> om = new LinkedHashMap<>();
    private static LinkedHashMap<String, String> on = new LinkedHashMap<>();
    private static LinkedHashMap<String, Integer> m0 = new LinkedHashMap<>();
    private static LinkedHashMap<String, Activity> mo = new LinkedHashMap<>();
    private static volatile int mm = 10000;
    private static int mn = 0;
    private static int n0 = 1;
    private static String no = "";

    /* renamed from: com.thinkup.expressad.video.bt.o.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ Rect n;
        final /* synthetic */ Object o;
        final /* synthetic */ int o0;
        final /* synthetic */ int oo;

        public AnonymousClass1(Object obj, String str, Rect rect, int i, int i2) {
            obj = obj;
            str = str;
            rect = rect;
            i = i;
            i = i2;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            String rid;
            WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
            if (windVaneWebView != null) {
                rid = windVaneWebView.getRid();
            } else {
                rid = "";
                windVaneWebView = null;
            }
            LinkedHashMap<String, View> linkedHashMapM = n.this.m(str, rid);
            String strM = n.m();
            n.o0.put(strM, rid);
            TUBTLayout tUBTLayout = new TUBTLayout(o0n.m().on());
            linkedHashMapM.put(strM, tUBTLayout);
            tUBTLayout.setInstanceId(strM);
            tUBTLayout.setUnitId(str);
            tUBTLayout.setWebView(windVaneWebView);
            tUBTLayout.setRect(rect);
            int i = i;
            if (i > 0 || i > 0) {
                tUBTLayout.setLayout(i, i);
            }
            n.o(obj, strM);
        }
    }

    /* renamed from: com.thinkup.expressad.video.bt.o.n$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ int m0;
        final /* synthetic */ String n;
        final /* synthetic */ Object o;
        final /* synthetic */ String o0;
        final /* synthetic */ Rect om;
        final /* synthetic */ int on;
        final /* synthetic */ String oo;

        public AnonymousClass2(Object obj, String str, String str2, String str3, String str4, Rect rect, int i, int i2) {
            obj = obj;
            str = str;
            str = str2;
            str = str3;
            str = str4;
            rect = rect;
            i = i;
            i = i2;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            String rid;
            WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
            if (windVaneWebView != null) {
                rid = windVaneWebView.getRid();
            } else {
                rid = "";
                windVaneWebView = null;
            }
            LinkedHashMap<String, View> linkedHashMapM = n.this.m(str, rid);
            String strM = n.m();
            n.o0.put(strM, rid);
            TUBTWebView tUBTWebView = new TUBTWebView(o0n.m().on());
            linkedHashMapM.put(strM, tUBTWebView);
            tUBTWebView.setInstanceId(strM);
            tUBTWebView.setUnitId(str);
            tUBTWebView.setFileURL(str);
            tUBTWebView.setFilePath(str);
            tUBTWebView.setHtml(str);
            tUBTWebView.setRect(rect);
            tUBTWebView.setWebViewRid(rid);
            tUBTWebView.setCreateWebView(windVaneWebView);
            int i = i;
            if (i > 0 || i > 0) {
                tUBTWebView.setLayout(i, i);
            }
            tUBTWebView.preload();
            n.o(obj, strM);
        }
    }

    public static class o {
        private static n o = new n((byte) 0);

        private o() {
        }
    }

    public /* synthetic */ n(byte b) {
        this();
    }

    public static String m() {
        int i = mm + 1;
        mm = i;
        return String.valueOf(i);
    }

    private static String m0(String str) {
        return o0.containsKey(str) ? o0.get(str) : "";
    }

    public static void m0n(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.optString("unitId");
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
        }
    }

    public static void mmm(Object obj, JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        boolean z;
        File file;
        JSONObject jSONObject2 = new JSONObject();
        int i3 = 1;
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray == null || jSONArray.length() <= 0) {
                try {
                    jSONObject2.put("code", 1);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "resource is null");
                    m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    return;
                } catch (JSONException e) {
                    e.getMessage();
                    return;
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            int i4 = 0;
            while (i4 < length) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
                String strOptString = jSONObject3.optString("ref", "");
                int i5 = jSONObject3.getInt("type");
                JSONObject jSONObject4 = new JSONObject();
                if (i5 != i3 || TextUtils.isEmpty(strOptString)) {
                    i = length;
                    i2 = i4;
                    z = false;
                    if (i5 == 2 && !TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type", 2);
                        jSONObject5.put("path", on.o().m(strOptString) == null ? "" : on.o().m(strOptString));
                        jSONObject4.put(strOptString, jSONObject5);
                        jSONArray2.put(jSONObject4);
                    } else if (i5 == 3 && !TextUtils.isEmpty(strOptString)) {
                        try {
                            file = new File(strOptString);
                        } catch (Throwable th) {
                            if (com.thinkup.expressad.m.o) {
                                th.printStackTrace();
                            }
                        }
                        String strConcat = (file.exists() && file.isFile() && file.canRead()) ? "file:////".concat(String.valueOf(strOptString)) : "";
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("type", 3);
                        jSONObject6.put("path", strConcat);
                        jSONObject4.put(strOptString, jSONObject6);
                        jSONArray2.put(jSONObject4);
                    } else if (i5 == 4 && !TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("type", 4);
                        jSONObject7.put("path", ooo.o(strOptString) == null ? "" : ooo.o(strOptString));
                        jSONObject4.put(strOptString, jSONObject7);
                        jSONArray2.put(jSONObject4);
                    }
                } else {
                    JSONObject jSONObject8 = new JSONObject();
                    no.o();
                    nm nmVarM = no.m(strOptString);
                    if (nmVarM != null) {
                        jSONObject8.put("type", i3);
                        i = length;
                        i2 = i4;
                        jSONObject8.put("videoDataLength", nmVarM.o0());
                        String strM = nmVarM.m();
                        if (TextUtils.isEmpty(strM)) {
                            jSONObject8.put("path", "");
                            jSONObject8.put("path4Web", "");
                        } else {
                            jSONObject8.put("path", strM);
                            jSONObject8.put("path4Web", strM);
                        }
                        if (nmVarM.n() == 100) {
                            jSONObject8.put("downloaded", 1);
                            z = false;
                        } else {
                            z = false;
                            jSONObject8.put("downloaded", 0);
                        }
                        jSONObject4.put(strOptString, jSONObject8);
                        jSONArray2.put(jSONObject4);
                    } else {
                        i = length;
                        i2 = i4;
                        z = false;
                    }
                }
                i4 = i2 + 1;
                length = i;
                i3 = 1;
            }
            jSONObject2.put("resource", jSONArray2);
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            return;
        } catch (Throwable th2) {
            jSONObject2.put("code", 1);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, th2.getLocalizedMessage());
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        }
        try {
            jSONObject2.put("code", 1);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, th2.getLocalizedMessage());
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (JSONException e2) {
            e2.getMessage();
        }
    }

    private static Activity mo(String str) {
        if (mo.containsKey(str)) {
            return mo.get(str);
        }
        return null;
    }

    public static void mo0(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.optString("unitId");
            jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
            } else {
                n(obj, "android mediaPlayer not support setScaleType");
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
        }
    }

    public static n o() {
        return o.o;
    }

    public static void o0(String str) {
        mo.remove(str);
    }

    public static void om(String str) {
        if (on.containsKey(str)) {
            on.remove(str);
        }
        if (om.containsKey(str)) {
            om.remove(str);
        }
        if (oo.containsKey(str)) {
            oo.remove(str);
        }
        if (o0.containsKey(str)) {
            o0.remove(str);
        }
    }

    public static void on(String str) {
        if (m0.containsKey(str)) {
            m0.remove(str);
        }
    }

    public static void onn(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.optString("unitId");
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
        }
    }

    public static int oo(String str) {
        if (m0.containsKey(str)) {
            return m0.get(str).intValue();
        }
        return 2;
    }

    public final void m00(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTVideoView)) {
                n(obj, "instanceId is not player");
            } else if (((TUBTVideoView) view).playMute()) {
                o(obj, strOptString2);
            } else {
                n(obj, "set mute failed");
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void m0m(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTVideoView)) {
                n(obj, "instanceId is not player");
                return;
            }
            int mute = ((TUBTVideoView) view).getMute();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", mn);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", strOptString2);
            jSONObject3.put("mute", mute);
            jSONObject2.put("data", jSONObject3);
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void m0o(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exit");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTVideoView)) {
                n(obj, "instanceId is not player");
            } else if (!((TUBTVideoView) view).playUnMute()) {
                o(obj, "set unmute failed");
            } else {
                o(obj, strOptString2);
                o(obj, "onUnmute", strOptString2);
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void mm(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String strOptString3 = jSONObjectOptJSONObject.optString("id");
                LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
                if (!linkedHashMapM.containsKey(strOptString2) || !linkedHashMapM.containsKey(strOptString3)) {
                    n(obj, "instanceId is not exist");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) linkedHashMapM.get(strOptString3);
                View view = linkedHashMapM.get(strOptString2);
                mon.o(view);
                if (viewGroup != null && view != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                    if (view instanceof TUTempContainer) {
                        Iterator<View> it = linkedHashMapM.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            View next = it.next();
                            if (next instanceof TUBTContainer) {
                                mon.o(view);
                                ((TUBTContainer) next).appendSubView((TUBTContainer) next, (TUTempContainer) view, jSONObjectOptJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (jSONObjectOptJSONObject2 != null) {
                            Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                            iOptInt = jSONObjectOptJSONObject2.optInt("width");
                            iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                            rect = rect2;
                        } else if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            iOptInt = ((BTBaseView) view).getViewWidth();
                            iOptInt2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            iOptInt = 0;
                            rect = null;
                            iOptInt2 = 0;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        ViewGroup.LayoutParams layoutParamsO = o(layoutParams, rect, iOptInt, iOptInt2);
                        mon.o(view);
                        viewGroup.addView(view, layoutParamsO);
                    }
                    o(obj, strOptString2);
                    o(obj, "onAppendViewTo", strOptString2);
                    return;
                }
                n(obj, "view is not exist");
                return;
            }
            n(obj, "unitId or data is empty");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void mm0(Object obj, JSONObject jSONObject) throws JSONException {
        com.thinkup.expressad.videocommon.n.n nVar;
        String strOptString;
        try {
            WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
            String rid = windVaneWebView != null ? windVaneWebView.getRid() : "";
            String strOptString2 = jSONObject.optString("unitId");
            String strOptString3 = jSONObject.optString("id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            String strOptString4 = jSONObjectOptJSONObject.optString("userId");
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("expired");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward");
            String strOptString5 = jSONObjectOptJSONObject.optString("extra");
            if (jSONObjectOptJSONObject2 != null) {
                nVar = new com.thinkup.expressad.videocommon.n.n(jSONObjectOptJSONObject2.optString("name"), jSONObjectOptJSONObject2.optInt("amount"));
                strOptString = jSONObjectOptJSONObject2.optString("id");
            } else {
                nVar = null;
                strOptString = "";
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString2, rid);
            if (linkedHashMapM.size() <= 0 || !on.containsKey(strOptString3)) {
                n(obj, "unitId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString3);
            if (!(view instanceof TUTempContainer)) {
                n(obj, "instanceId not exist");
                return;
            }
            TUTempContainer tUTempContainer = (TUTempContainer) view;
            tUTempContainer.setReward(nVar);
            tUTempContainer.setUserId(strOptString4);
            tUTempContainer.setRewardId(strOptString);
            tUTempContainer.setCampaignExpired(zOptBoolean);
            if (!TextUtils.isEmpty(strOptString5)) {
                tUTempContainer.setDeveloperExtraData(strOptString5);
            }
            o(obj, strOptString3);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void mmn(Object obj, JSONObject jSONObject) throws JSONException {
        Objects.toString(jSONObject);
        try {
            String strOptString = jSONObject.optString("unitId");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String rid = "";
                o0 o0VarM = o0.m(jSONObjectOptJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                if (o0VarM != null && !TextUtils.isEmpty(strOptString)) {
                    o0VarM.n0(strOptString);
                    rid = o0VarM.noo();
                }
                com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.o0.o(jSONObjectOptJSONObject.optJSONObject("unitSetting"));
                if (o0VarO != null) {
                    o0VarO.o(strOptString);
                }
                TUBTNativeEC tUBTNativeEC = new TUBTNativeEC(o0n.m().on());
                tUBTNativeEC.setCampaign(o0VarM);
                mm mmVar = new mm(null, o0VarM);
                mmVar.o(strOptString);
                tUBTNativeEC.setJSCommon(mmVar);
                tUBTNativeEC.setUnitId(strOptString);
                tUBTNativeEC.setRewardUnitSetting(o0VarO);
                WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
                if (windVaneWebView != null) {
                    rid = windVaneWebView.getRid();
                    tUBTNativeEC.setCreateWebView(windVaneWebView);
                }
                LinkedHashMap<String, View> linkedHashMapM = m(strOptString, rid);
                String strM = m();
                o0.put(strM, rid);
                tUBTNativeEC.setInstanceId(strM);
                linkedHashMapM.put(strM, tUBTNativeEC);
                tUBTNativeEC.preLoadData();
                if (o0VarM == null) {
                    n(obj, "campaign is null");
                    return;
                } else {
                    o(obj, strM);
                    return;
                }
            }
            n(obj, "unitId or data is empty");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void mmo(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
            String rid = windVaneWebView != null ? windVaneWebView.getRid() : "";
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            String strOptString3 = jSONObjectOptJSONObject.optString("eventName");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("eventData");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, rid);
            if (linkedHashMapM.size() <= 0) {
                n(obj, "unitId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof WindVaneWebView) {
                        m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) childAt, strOptString3, Base64.encodeToString(jSONObjectOptJSONObject2.toString().getBytes(), 2));
                        o(obj, strOptString2);
                        return;
                    }
                }
            }
            n(obj, "instanceId not exist");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void mn(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("id");
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString3) || !linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId is not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) linkedHashMapM.get(strOptString2);
            View view = linkedHashMapM.get(strOptString3);
            if (viewGroup != null && view != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                if (view instanceof TUTempContainer) {
                    String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(nm), Integer.valueOf(nn), Integer.valueOf(o00), Integer.valueOf(o0o), Integer.valueOf(o0m));
                    ((TUTempContainer) view).setNotchPadding(nm, nn, o00, o0o, o0m);
                    Iterator<View> it = linkedHashMapM.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        View next = it.next();
                        if (next instanceof TUBTContainer) {
                            mon.o(view);
                            ((TUBTContainer) next).appendSubView((TUBTContainer) next, (TUTempContainer) view, jSONObjectOptJSONObject2);
                            break;
                        }
                    }
                } else {
                    if (jSONObjectOptJSONObject2 != null) {
                        Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                        iOptInt = jSONObjectOptJSONObject2.optInt("width");
                        iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                        rect = rect2;
                    } else if (view instanceof BTBaseView) {
                        rect = ((BTBaseView) view).getRect();
                        iOptInt = ((BTBaseView) view).getViewWidth();
                        iOptInt2 = ((BTBaseView) view).getViewHeight();
                    } else {
                        iOptInt = 0;
                        rect = null;
                        iOptInt2 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (viewGroup instanceof FrameLayout) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof RelativeLayout) {
                        layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof LinearLayout) {
                        layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    }
                    viewGroup.addView(view, o(layoutParams, rect, iOptInt, iOptInt2));
                }
                o(obj, strOptString2);
                o(obj, "onAppendView", strOptString2);
                return;
            }
            n(obj, "view is not exist");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void mom(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (linkedHashMapM.size() <= 0) {
                n(obj, "unitId or instanceId not exist");
                return;
            }
            TUBTContainer tUBTContainer = null;
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUBTContainer) {
                    tUBTContainer = (TUBTContainer) view;
                } else if (view instanceof TUBTWebView) {
                    ((TUBTWebView) view).onDestory();
                } else if (view instanceof TUBTVideoView) {
                    ((TUBTVideoView) view).getInstanceId();
                    com.thinkup.expressad.video.bt.o.o unused = o.C0591o.o;
                    ((TUBTVideoView) view).onDestory();
                } else if (view instanceof TUTempContainer) {
                    ((TUTempContainer) view).onDestroy();
                }
            }
            if (tUBTContainer == null) {
                n(obj, "not found TUBTContainer");
                return;
            }
            tUBTContainer.onAdClose();
            n.remove(linkedHashMapM);
            linkedHashMapM.clear();
            n.remove(strOptString + "_" + strM0);
            o(obj, strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void mon(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
            String rid = windVaneWebView != null ? windVaneWebView.getRid() : "";
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("eventName");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, rid);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                n(obj, "unitId not exist");
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUBTWebView) {
                    ((TUBTWebView) view).broadcast(strOptString2, jSONObjectOptJSONObject);
                }
                if (view instanceof TUBTLayout) {
                    ((TUBTLayout) view).broadcast(strOptString2, jSONObjectOptJSONObject);
                }
            }
            o(obj, "");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void moo(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUTempContainer)) {
                n(obj, "view not exist");
            } else {
                ((TUTempContainer) view).preload();
                o(obj, strOptString2);
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void n0(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String strOptString3 = jSONObjectOptJSONObject.optString("id");
                LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
                if (!linkedHashMapM.containsKey(strOptString2) || !linkedHashMapM.containsKey(strOptString3)) {
                    n(obj, "instanceId is not exist");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) linkedHashMapM.get(strOptString3);
                View view = linkedHashMapM.get(strOptString2);
                if (viewGroup != null && view != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                    if (view instanceof TUTempContainer) {
                        Iterator<View> it = linkedHashMapM.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            View next = it.next();
                            if (next instanceof TUBTContainer) {
                                mon.o(view);
                                ((TUBTContainer) next).appendSubView((TUBTContainer) next, (TUTempContainer) view, jSONObjectOptJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (jSONObjectOptJSONObject2 != null) {
                            Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                            iOptInt = jSONObjectOptJSONObject2.optInt("width");
                            iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                            rect = rect2;
                        } else if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            iOptInt = ((BTBaseView) view).getViewWidth();
                            iOptInt2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            iOptInt = 0;
                            rect = null;
                            iOptInt2 = 0;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        viewGroup.addView(view, o(layoutParams, rect, iOptInt, iOptInt2));
                    }
                    o(obj, strOptString2);
                    o(obj, "onAppendViewTo", strOptString2);
                    return;
                }
                n(obj, "view is not exist");
                return;
            }
            n(obj, "unitId or data is empty");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void nm(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (view == null) {
                n(obj, "view not exist");
                return;
            }
            view.setVisibility(8);
            o(obj, strOptString2);
            o(obj, "onHideView", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void nn(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (view == null) {
                n(obj, "view not exist");
                return;
            }
            view.setVisibility(0);
            o(obj, strOptString2);
            o(obj, "onShowView", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void no(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId is not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (view == null || view.getParent() == null) {
                n(obj, "view is null");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup == null) {
                n(obj, "parent is null");
                return;
            }
            viewGroup.bringChildToFront(view);
            o(obj, strOptString2);
            o(obj, "onBringViewToFront", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void o00(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("color");
            if (TextUtils.isEmpty(strOptString3)) {
                n(obj, "color is not exist");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (view == null) {
                n(obj, "view not exist");
                return;
            }
            o(obj, strOptString2);
            view.setBackgroundColor(Color.parseColor(strOptString3));
            o(obj, "onViewBgColorChanged", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void o0m(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            double dOptDouble = jSONObjectOptJSONObject.optDouble("vertical", 1.0d);
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("horizon", 1.0d);
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (view == null) {
                n(obj, "view not exist");
                return;
            }
            view.setScaleX((float) dOptDouble2);
            view.setScaleY((float) dOptDouble);
            o(obj, strOptString2);
            o(obj, "onViewScaleChanged", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void o0n(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("targetComponentId");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2) || !linkedHashMapM.containsKey(strOptString3)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            View view2 = linkedHashMapM.get(strOptString3);
            if (view2 == null || view2.getParent() == null) {
                n(obj, "view not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                iOptInt = ((BTBaseView) view).getViewWidth();
                iOptInt2 = ((BTBaseView) view).getViewHeight();
            } else {
                iOptInt = 0;
                rect = null;
                iOptInt2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            ViewGroup.LayoutParams layoutParamsO = o(layoutParams, rect, iOptInt, iOptInt2);
            mon.o(view);
            viewGroup.addView(view, iIndexOfChild + 1, layoutParamsO);
            o(obj, strOptString2);
            o(obj, "onInsertViewAbove", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void o0o(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            double dOptDouble = jSONObjectOptJSONObject.optDouble("alpha", 1.0d);
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (view == null) {
                n(obj, "view not exist");
                return;
            }
            view.setAlpha((float) dOptDouble);
            o(obj, strOptString2);
            o(obj, "onViewAlphaChanged", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void om0(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTWebView)) {
                n(obj, "view not exist");
            } else if (((TUBTWebView) view).webviewReload()) {
                o(obj, strOptString2);
            } else {
                n(obj, "reload failed");
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void omm(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTWebView)) {
                n(obj, "view not exist");
            } else if (((TUBTWebView) view).webviewGoForward()) {
                o(obj, strOptString2);
            } else {
                n(obj, "webviewGoForward failed");
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void omn(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exit");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTVideoView)) {
                n(obj, "instanceId is not player");
            } else {
                ((TUBTVideoView) view).play();
                o(obj, strOptString2);
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void omo(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTWebView)) {
                n(obj, "view not exist");
            } else if (((TUBTWebView) view).webviewGoBack()) {
                o(obj, strOptString2);
            } else {
                n(obj, "webviewGoBack failed");
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void on0(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exit");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTVideoView)) {
                n(obj, "instanceId is not player");
            } else {
                ((TUBTVideoView) view).pause();
                o(obj, strOptString2);
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void onm(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exit");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTVideoView)) {
                n(obj, "instanceId is not player");
            } else {
                ((TUBTVideoView) view).stop();
                o(obj, strOptString2);
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void ono(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2)) {
                n(obj, "instanceId not exit");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            if (!(view instanceof TUBTVideoView)) {
                n(obj, "instanceId is not player");
            } else {
                ((TUBTVideoView) view).resume();
                o(obj, strOptString2);
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void oo0(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("targetComponentId");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2) || !linkedHashMapM.containsKey(strOptString3)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            View view2 = linkedHashMapM.get(strOptString3);
            if (view2 == null || view2.getParent() == null) {
                n(obj, "view not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                iOptInt = ((BTBaseView) view).getViewWidth();
                iOptInt2 = ((BTBaseView) view).getViewHeight();
            } else {
                rect = null;
                iOptInt = 0;
                iOptInt2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            ViewGroup.LayoutParams layoutParamsO = o(layoutParams, rect, iOptInt, iOptInt2);
            mon.o(view);
            int i = iIndexOfChild - 1;
            viewGroup.addView(view, i >= 0 ? i : 0, layoutParamsO);
            o(obj, strOptString2);
            o(obj, "onInsertViewBelow", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void oom(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("targetComponentId");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2) || !linkedHashMapM.containsKey(strOptString3)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            View view2 = linkedHashMapM.get(strOptString3);
            if (view2 == null || view2.getParent() == null) {
                n(obj, "view not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                iOptInt = ((BTBaseView) view).getViewWidth();
                iOptInt2 = ((BTBaseView) view).getViewHeight();
            } else {
                iOptInt = 0;
                rect = null;
                iOptInt2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            viewGroup.addView(view, iIndexOfChild, o(layoutParams, rect, iOptInt, iOptInt2));
            o(obj, strOptString2);
            o(obj, "onInsertViewBelow", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void oon(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int i;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject2 == null) {
                n(obj, "content is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject2.optString("fileURL");
            String strOptString4 = jSONObjectOptJSONObject2.optString("filePath");
            String strOptString5 = jSONObjectOptJSONObject2.optString("html");
            if (TextUtils.isEmpty(strOptString3) && TextUtils.isEmpty(strOptString4) && TextUtils.isEmpty(strOptString5)) {
                n(obj, "url is empty");
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("campaigns");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    o0 o0VarM = o0.m(jSONArrayOptJSONArray.getJSONObject(i2));
                    if (o0VarM != null) {
                        o0VarM.n0(strOptString);
                        arrayList.add(o0VarM);
                    }
                }
            }
            String strOptString6 = jSONObjectOptJSONObject2.optString("unitId");
            com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.o0.o(jSONObjectOptJSONObject2.optJSONObject("unitSetting"));
            if (o0VarO != null) {
                o0VarO.o(strOptString6);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rect");
            Rect rect = new Rect(-999, -999, -999, -999);
            if (jSONObjectOptJSONObject3 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject3.optInt("left", -999), jSONObjectOptJSONObject3.optInt("top", -999), jSONObjectOptJSONObject3.optInt("right", -999), jSONObjectOptJSONObject3.optInt("bottom", -999));
                int iOptInt2 = jSONObjectOptJSONObject3.optInt("width");
                iOptInt = jSONObjectOptJSONObject3.optInt("height");
                i = iOptInt2;
                rect = rect2;
            } else {
                iOptInt = 0;
                i = 0;
            }
            int iOptInt3 = jSONObjectOptJSONObject2.optInt("refreshCache", 0);
            try {
                LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
                if (!linkedHashMapM.containsKey(strOptString2)) {
                    n(obj, "instanceId not exist");
                    return;
                }
                View view = linkedHashMapM.get(strOptString2);
                if (!(view instanceof TUBTWebView)) {
                    n(obj, "view not exist");
                    return;
                }
                TUBTWebView tUBTWebView = (TUBTWebView) view;
                tUBTWebView.setHtml(strOptString5);
                tUBTWebView.setFilePath(strOptString4);
                tUBTWebView.setFileURL(strOptString3);
                tUBTWebView.setRect(rect);
                tUBTWebView.setLayout(i, iOptInt);
                tUBTWebView.setCampaigns(arrayList);
                tUBTWebView.setRewardUnitSetting(o0VarO);
                tUBTWebView.webviewLoad(iOptInt3);
                o(obj, strOptString2);
            } catch (Throwable th) {
                th = th;
                n(obj, th.getMessage());
                th.getMessage();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void ooo(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("targetComponentId");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (!linkedHashMapM.containsKey(strOptString2) || !linkedHashMapM.containsKey(strOptString3)) {
                n(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM.get(strOptString2);
            View view2 = linkedHashMapM.get(strOptString3);
            if (view2 == null || view2.getParent() == null) {
                n(obj, "view not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                iOptInt = ((BTBaseView) view).getViewWidth();
                iOptInt2 = ((BTBaseView) view).getViewHeight();
            } else {
                iOptInt = 0;
                rect = null;
                iOptInt2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            viewGroup.addView(view, iIndexOfChild + 1, o(layoutParams, rect, iOptInt, iOptInt2));
            o(obj, strOptString2);
            o(obj, "onInsertViewAbove", strOptString2);
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    private n() {
    }

    public static String n(String str) {
        return on.containsKey(str) ? on.get(str) : "";
    }

    public static o0 o(String str) {
        if (oo.containsKey(str)) {
            return oo.get(str);
        }
        return null;
    }

    public final void o0(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                int iOptInt = jSONObjectOptJSONObject.optInt("mute");
                String rid = "";
                o0 o0VarM = o0.m(jSONObjectOptJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                if (o0VarM != null && !TextUtils.isEmpty(strOptString)) {
                    o0VarM.n0(strOptString);
                    rid = o0VarM.noo();
                }
                com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.o0.o(jSONObjectOptJSONObject.optJSONObject("unitSetting"));
                if (o0VarO != null) {
                    o0VarO.o(strOptString);
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("userId");
                if (TextUtils.isEmpty(rid) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                    rid = windVaneWebView.getRid();
                }
                LinkedHashMap<String, View> linkedHashMapM = m(strOptString, rid);
                String strM = m();
                o0.put(strM, rid);
                TUTempContainer tUTempContainer = new TUTempContainer(o0n.m().on());
                tUTempContainer.setInstanceId(strM);
                tUTempContainer.setUnitId(strOptString);
                tUTempContainer.setCampaign(o0VarM);
                tUTempContainer.setRewardUnitSetting(o0VarO);
                tUTempContainer.setBigOffer(true);
                if (!TextUtils.isEmpty(strOptString2)) {
                    tUTempContainer.setUserId(strOptString2);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward");
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString3 = jSONObjectOptJSONObject2.optString("id");
                    com.thinkup.expressad.videocommon.n.n nVar = new com.thinkup.expressad.videocommon.n.n(jSONObjectOptJSONObject2.optString("name"), jSONObjectOptJSONObject2.optInt("amount"));
                    if (!TextUtils.isEmpty(strOptString3)) {
                        tUTempContainer.setRewardId(strOptString3);
                    }
                    if (!TextUtils.isEmpty(nVar.o())) {
                        tUTempContainer.setReward(nVar);
                    }
                }
                String strOptString4 = jSONObjectOptJSONObject.optString("extra");
                if (!TextUtils.isEmpty(strOptString4)) {
                    tUTempContainer.setDeveloperExtraData(strOptString4);
                }
                tUTempContainer.setMute(iOptInt);
                linkedHashMapM.put(strM, tUTempContainer);
                on.put(strM, strOptString);
                oo.put(strM, o0VarM);
                om.put(strM, o0VarO);
                o(obj, strM);
                return;
            }
            n(obj, "unitId or data is empty");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public static com.thinkup.expressad.videocommon.oo.o0 m(String str) {
        if (om.containsKey(str)) {
            return om.get(str);
        }
        return null;
    }

    public final void mo(Object obj, JSONObject jSONObject) throws JSONException {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("id");
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (linkedHashMapM.containsKey(strOptString3) && linkedHashMapM.containsKey(strOptString2)) {
                ViewGroup viewGroup = (ViewGroup) linkedHashMapM.get(strOptString2);
                View view = linkedHashMapM.get(strOptString3);
                mon.o(view);
                if (viewGroup != null && view != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                    if (view instanceof TUTempContainer) {
                        String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(nm), Integer.valueOf(nn), Integer.valueOf(o00), Integer.valueOf(o0o), Integer.valueOf(o0m));
                        ((TUTempContainer) view).setNotchPadding(nm, nn, o00, o0o, o0m);
                        Iterator<View> it = linkedHashMapM.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            View next = it.next();
                            if (next instanceof TUBTContainer) {
                                mon.o(view);
                                ((TUBTContainer) next).appendSubView((TUBTContainer) next, (TUTempContainer) view, jSONObjectOptJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (jSONObjectOptJSONObject2 == null) {
                            if (view instanceof BTBaseView) {
                                rect = ((BTBaseView) view).getRect();
                                iOptInt = ((BTBaseView) view).getViewWidth();
                                iOptInt2 = ((BTBaseView) view).getViewHeight();
                            } else {
                                iOptInt = 0;
                                rect = null;
                                iOptInt2 = 0;
                            }
                        } else {
                            Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                            iOptInt = jSONObjectOptJSONObject2.optInt("width");
                            iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                            rect = rect2;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        ViewGroup.LayoutParams layoutParamsO = o(layoutParams, rect, iOptInt, iOptInt2);
                        mon.o(view);
                        viewGroup.addView(view, layoutParamsO);
                    }
                    o(obj, strOptString2);
                    o(obj, "onAppendView", strOptString2);
                    return;
                }
                n(obj, "view is not exist");
                return;
            }
            n(obj, "instanceId is not exist");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void on(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                n(obj, "data is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            if (jSONObjectOptJSONObject2 == null) {
                n(obj, "rect not exist");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            Rect rect = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
            int iOptInt = jSONObjectOptJSONObject2.optInt("width");
            int iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
            if (linkedHashMapM.containsKey(strOptString2)) {
                View view = linkedHashMapM.get(strOptString2);
                if (view != null) {
                    if (view.getParent() != null) {
                        view.setLayoutParams(o(view.getLayoutParams(), rect, iOptInt, iOptInt2));
                        view.requestLayout();
                    } else {
                        if (view instanceof TUBTWebView) {
                            ((TUBTWebView) view).setRect(rect);
                            ((TUBTWebView) view).setLayout(iOptInt, iOptInt2);
                        }
                        if (view instanceof TUBTVideoView) {
                            ((TUBTVideoView) view).setRect(rect);
                            ((TUBTVideoView) view).setLayout(iOptInt, iOptInt2);
                        }
                    }
                    o(obj, strOptString2);
                    o(obj, "onViewRectChanged", strOptString2);
                    return;
                }
                n(obj, "view is null");
                return;
            }
            n(obj, "instanceId not exist");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public final void oo(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") != null && !TextUtils.isEmpty(strOptString)) {
                String strM0 = m0(strOptString2);
                if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                    strM0 = windVaneWebView.getRid();
                }
                LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
                if (linkedHashMapM != null && linkedHashMapM.containsKey(strOptString2)) {
                    View view = linkedHashMapM.get(strOptString2);
                    linkedHashMapM.remove(strOptString2);
                    if (view != null && view.getParent() != null) {
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup2 = (ViewGroup) view;
                            if (viewGroup2.getChildCount() > 0) {
                                int childCount = viewGroup2.getChildCount();
                                for (int i = 0; i < childCount; i++) {
                                    View childAt = viewGroup2.getChildAt(i);
                                    if (childAt instanceof TUBTWebView) {
                                        linkedHashMapM.remove(((TUBTWebView) childAt).getInstanceId());
                                        ((TUBTWebView) childAt).onDestory();
                                    } else if (childAt instanceof TUBTVideoView) {
                                        linkedHashMapM.remove(((TUBTVideoView) childAt).getInstanceId());
                                        ((TUBTVideoView) childAt).onDestory();
                                    } else if (childAt instanceof TUTempContainer) {
                                        linkedHashMapM.remove(((TUTempContainer) childAt).getInstanceId());
                                        ((TUTempContainer) childAt).onDestroy();
                                    }
                                }
                            }
                        }
                    }
                    if (view instanceof TUTempContainer) {
                        ((TUTempContainer) view).onDestroy();
                    }
                    if (view instanceof TUBTWebView) {
                        ((TUBTWebView) view).onDestory();
                    }
                    if (view instanceof TUBTVideoView) {
                        ((TUBTVideoView) view).onDestory();
                    }
                    o(obj, strOptString2);
                    o(obj, "onComponentDestroy", strOptString2);
                    return;
                }
                n(obj, "unitId or instanceId not exist");
                return;
            }
            n(obj, "unidId or data is empty");
        } catch (Throwable th) {
            n(obj, th.getMessage());
        }
    }

    public static void o(String str, String str2) {
        o0.put(str, str2);
    }

    public final void m0(Object obj, JSONObject jSONObject) throws JSONException {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString("unitId");
            String strOptString2 = jSONObject.optString("id");
            String strM0 = m0(strOptString2);
            if (TextUtils.isEmpty(strM0) && (windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o) != null) {
                strM0 = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM = m(strOptString, strM0);
            if (linkedHashMapM.containsKey(strOptString2)) {
                View view = linkedHashMapM.get(strOptString2);
                if (view != null && view.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(view);
                        o(obj, strOptString2);
                        o(obj, "onRemoveFromView", strOptString2);
                        return;
                    }
                    n(obj, "parent is null");
                    return;
                }
                n(obj, "view is null");
                return;
            }
            n(obj, "params not enough");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    private static void n(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", n0);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void o(String str, Activity activity) {
        mo.put(str, activity);
    }

    public final synchronized LinkedHashMap<String, View> m(String str, String str2) {
        if (n.containsKey(str + "_" + str2)) {
            return n.get(str + "_" + str2);
        }
        LinkedHashMap<String, View> linkedHashMap = new LinkedHashMap<>();
        n.put(str + "_" + str2, linkedHashMap);
        return linkedHashMap;
    }

    public static void o(String str, int i) {
        m0.put(str, Integer.valueOf(i));
    }

    public static void o(WebView webView, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", n0);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            m0.o().o(webView, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void om(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.optString("unitId");
            String strOptString = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                n(obj, "data is empty");
            } else {
                o(obj, strOptString);
            }
        } catch (Throwable th) {
            n(obj, th.getMessage());
        }
    }

    public final void m(Object obj, JSONObject jSONObject) throws JSONException {
        Object obj2;
        Throwable th;
        String strOptString;
        int i;
        int iOptInt;
        try {
            strOptString = jSONObject.optString("unitId");
        } catch (Throwable th2) {
            th = th2;
            obj2 = obj;
        }
        try {
            if (TextUtils.isEmpty(strOptString)) {
                n(obj, "unitId is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("delay", 0);
            String strOptString2 = jSONObjectOptJSONObject.optString("fileURL");
            String strOptString3 = jSONObjectOptJSONObject.optString("filePath");
            String strOptString4 = jSONObjectOptJSONObject.optString("html");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            Rect rect = new Rect(-999, -999, -999, -999);
            if (jSONObjectOptJSONObject2 != null) {
                rect = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                int iOptInt3 = jSONObjectOptJSONObject2.optInt("width");
                iOptInt = jSONObjectOptJSONObject2.optInt("height");
                i = iOptInt3;
            } else {
                i = 0;
                iOptInt = 0;
            }
            obj2 = obj;
            try {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.bt.o.n.2
                    final /* synthetic */ String m;
                    final /* synthetic */ int m0;
                    final /* synthetic */ String n;
                    final /* synthetic */ Object o;
                    final /* synthetic */ String o0;
                    final /* synthetic */ Rect om;
                    final /* synthetic */ int on;
                    final /* synthetic */ String oo;

                    public AnonymousClass2(Object obj22, String strOptString5, String strOptString22, String strOptString32, String strOptString42, Rect rect2, int i2, int iOptInt4) {
                        obj = obj22;
                        str = strOptString5;
                        str = strOptString22;
                        str = strOptString32;
                        str = strOptString42;
                        rect = rect2;
                        i = i2;
                        i = iOptInt4;
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String rid;
                        WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
                        if (windVaneWebView != null) {
                            rid = windVaneWebView.getRid();
                        } else {
                            rid = "";
                            windVaneWebView = null;
                        }
                        LinkedHashMap<String, View> linkedHashMapM = n.this.m(str, rid);
                        String strM = n.m();
                        n.o0.put(strM, rid);
                        TUBTWebView tUBTWebView = new TUBTWebView(o0n.m().on());
                        linkedHashMapM.put(strM, tUBTWebView);
                        tUBTWebView.setInstanceId(strM);
                        tUBTWebView.setUnitId(str);
                        tUBTWebView.setFileURL(str);
                        tUBTWebView.setFilePath(str);
                        tUBTWebView.setHtml(str);
                        tUBTWebView.setRect(rect);
                        tUBTWebView.setWebViewRid(rid);
                        tUBTWebView.setCreateWebView(windVaneWebView);
                        int i2 = i;
                        if (i2 > 0 || i > 0) {
                            tUBTWebView.setLayout(i2, i);
                        }
                        tUBTWebView.preload();
                        n.o(obj, strM);
                    }
                }, iOptInt2);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                n(obj22, th.getMessage());
                th.getMessage();
            }
        } catch (Throwable th4) {
            th = th4;
            obj22 = obj;
            n(obj22, th.getMessage());
            th.getMessage();
        }
    }

    public final void n(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            String strOptString = jSONObject.optString("unitId");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String rid = "";
                o0 o0VarM = o0.m(jSONObjectOptJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                if (o0VarM != null && !TextUtils.isEmpty(strOptString)) {
                    o0VarM.n0(strOptString);
                    rid = o0VarM.noo();
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("show_time", 0);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("show_mute", 0);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("show_close", 0);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("orientation", 1);
                int iOptInt5 = jSONObjectOptJSONObject.optInt("show_pgb", 0);
                TUBTVideoView tUBTVideoView = new TUBTVideoView(o0n.m().on());
                tUBTVideoView.setCampaign(o0VarM);
                tUBTVideoView.setUnitId(strOptString);
                tUBTVideoView.setShowMute(iOptInt2);
                tUBTVideoView.setShowTime(iOptInt);
                tUBTVideoView.setShowClose(iOptInt3);
                tUBTVideoView.setOrientation(iOptInt4);
                tUBTVideoView.setProgressBarState(iOptInt5);
                WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
                if (windVaneWebView != null) {
                    rid = windVaneWebView.getRid();
                    tUBTVideoView.setCreateWebView(windVaneWebView);
                }
                LinkedHashMap<String, View> linkedHashMapM = m(strOptString, rid);
                String strM = m();
                o0.put(strM, rid);
                tUBTVideoView.setInstanceId(strM);
                linkedHashMapM.put(strM, tUBTVideoView);
                tUBTVideoView.preLoadData();
                if (o0VarM == null) {
                    n(obj, "campaign is null");
                } else {
                    o(obj, strM);
                }
                com.thinkup.expressad.video.bt.o.o unused = o.C0591o.o;
                return;
            }
            n(obj, "unitId or data is empty");
        } catch (Throwable th) {
            n(obj, th.getMessage());
            th.getMessage();
        }
    }

    public static void o(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", mn);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            n(obj, e.getMessage());
            e.getMessage();
        }
    }

    private static void o(Object obj, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", mn);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            m0.o().o(obj, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            n(obj, e.getMessage());
            e.getMessage();
        }
    }

    public static void m(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int iOptInt = jSONObject.optInt("type");
                String strOptString = jSONObject.optString("url");
                int iOptInt2 = jSONObject.optInt("report");
                boolean z = true;
                if (iOptInt2 == 0) {
                    Context contextOn = o0n.m().on();
                    if (iOptInt == 0) {
                        z = false;
                    }
                    com.thinkup.expressad.m.o.o(contextOn, (o0) null, "", strOptString, z);
                } else {
                    com.thinkup.expressad.m.o.o(o0n.m().on(), null, "", strOptString, false, iOptInt != 0, iOptInt2);
                }
            }
            o(obj, "");
        } catch (Throwable unused) {
        }
    }

    public static void o(WebView webView, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", mn);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            m0.o();
            com.thinkup.core.express.o0.o.o(webView, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            o(webView, e.getMessage());
            e.getMessage();
        }
    }

    public final void o(Object obj, JSONObject jSONObject) throws JSONException {
        Object obj2;
        Throwable th;
        String strOptString;
        int i;
        int iOptInt;
        try {
            strOptString = jSONObject.optString("unitId");
        } catch (Throwable th2) {
            th = th2;
            obj2 = obj;
        }
        try {
            if (TextUtils.isEmpty(strOptString)) {
                n(obj, "unitId is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("delay", 0);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            Rect rect = new Rect(-999, -999, -999, -999);
            if (jSONObjectOptJSONObject2 != null) {
                rect = new Rect(jSONObjectOptJSONObject2.optInt("left", -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt("right", -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                int iOptInt3 = jSONObjectOptJSONObject2.optInt("width");
                iOptInt = jSONObjectOptJSONObject2.optInt("height");
                i = iOptInt3;
            } else {
                i = 0;
                iOptInt = 0;
            }
            obj2 = obj;
            try {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.bt.o.n.1
                    final /* synthetic */ String m;
                    final /* synthetic */ Rect n;
                    final /* synthetic */ Object o;
                    final /* synthetic */ int o0;
                    final /* synthetic */ int oo;

                    public AnonymousClass1(Object obj22, String strOptString2, Rect rect2, int i2, int iOptInt4) {
                        obj = obj22;
                        str = strOptString2;
                        rect = rect2;
                        i = i2;
                        i = iOptInt4;
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String rid;
                        WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
                        if (windVaneWebView != null) {
                            rid = windVaneWebView.getRid();
                        } else {
                            rid = "";
                            windVaneWebView = null;
                        }
                        LinkedHashMap<String, View> linkedHashMapM = n.this.m(str, rid);
                        String strM = n.m();
                        n.o0.put(strM, rid);
                        TUBTLayout tUBTLayout = new TUBTLayout(o0n.m().on());
                        linkedHashMapM.put(strM, tUBTLayout);
                        tUBTLayout.setInstanceId(strM);
                        tUBTLayout.setUnitId(str);
                        tUBTLayout.setWebView(windVaneWebView);
                        tUBTLayout.setRect(rect);
                        int i2 = i;
                        if (i2 > 0 || i > 0) {
                            tUBTLayout.setLayout(i2, i);
                        }
                        n.o(obj, strM);
                    }
                }, iOptInt2);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                n(obj22, th.getMessage());
                th.getMessage();
            }
        } catch (Throwable th4) {
            th = th4;
            obj22 = obj;
            n(obj22, th.getMessage());
            th.getMessage();
        }
    }

    public final void n(String str, String str2) {
        LinkedHashMap<String, View> linkedHashMapM = m(str, str2);
        if (linkedHashMapM != null && !linkedHashMapM.isEmpty()) {
            Iterator<Map.Entry<String, View>> it = linkedHashMapM.entrySet().iterator();
            while (it.hasNext()) {
                View value = it.next().getValue();
                if (value != null && value.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) value.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(value);
                    }
                    if (value instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) value;
                        if (viewGroup2.getChildCount() > 0) {
                            int childCount = viewGroup2.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View childAt = viewGroup2.getChildAt(i);
                                if (childAt instanceof TUBTWebView) {
                                    TUBTWebView tUBTWebView = (TUBTWebView) childAt;
                                    linkedHashMapM.remove(tUBTWebView.getInstanceId());
                                    tUBTWebView.onDestory();
                                } else if (childAt instanceof TUBTVideoView) {
                                    TUBTVideoView tUBTVideoView = (TUBTVideoView) childAt;
                                    linkedHashMapM.remove(tUBTVideoView.getInstanceId());
                                    tUBTVideoView.onDestory();
                                } else if (childAt instanceof TUTempContainer) {
                                    TUTempContainer tUTempContainer = (TUTempContainer) childAt;
                                    linkedHashMapM.remove(tUTempContainer.getInstanceId());
                                    tUTempContainer.onDestroy();
                                }
                            }
                        }
                    }
                }
                if (value instanceof TUTempContainer) {
                    ((TUTempContainer) value).onDestroy();
                }
                if (value instanceof TUBTWebView) {
                    ((TUBTWebView) value).onDestory();
                }
                if (value instanceof TUBTVideoView) {
                    ((TUBTVideoView) value).onDestory();
                }
            }
        }
        if (linkedHashMapM != null) {
            linkedHashMapM.clear();
        }
    }

    private void o0(String str, String str2) {
        try {
            LinkedHashMap<String, View> linkedHashMapM = m(str, str2);
            if (linkedHashMapM != null && !linkedHashMapM.isEmpty()) {
                for (View view : linkedHashMapM.values()) {
                    if (view instanceof TUBTContainer) {
                        ((TUBTContainer) view).addNativeCloseButtonWhenWebViewCrash();
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.widget.LinearLayout$LayoutParams] */
    private static ViewGroup.LayoutParams o(ViewGroup.LayoutParams layoutParams, Rect rect, int i, int i2) {
        if (rect == null) {
            rect = new Rect(-999, -999, -999, -999);
        }
        Context contextOn = o0n.m().on();
        if (contextOn != null) {
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                int i3 = rect.left;
                if (i3 != -999) {
                    layoutParams2.leftMargin = oom.m(contextOn, i3);
                }
                int i4 = rect.top;
                if (i4 != -999) {
                    layoutParams2.topMargin = oom.m(contextOn, i4);
                }
                int i5 = rect.right;
                if (i5 != -999) {
                    layoutParams2.rightMargin = oom.m(contextOn, i5);
                }
                int i6 = rect.bottom;
                if (i6 != -999) {
                    layoutParams2.bottomMargin = oom.m(contextOn, i6);
                }
                if (i > 0) {
                    layoutParams2.width = oom.m(contextOn, i);
                }
                if (i2 > 0) {
                    layoutParams2.height = oom.m(contextOn, i2);
                }
                return layoutParams2;
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                int i7 = rect.left;
                if (i7 != -999) {
                    layoutParams3.leftMargin = oom.m(contextOn, i7);
                }
                int i8 = rect.top;
                if (i8 != -999) {
                    layoutParams3.topMargin = oom.m(contextOn, i8);
                }
                int i9 = rect.right;
                if (i9 != -999) {
                    layoutParams3.rightMargin = oom.m(contextOn, i9);
                }
                int i10 = rect.bottom;
                if (i10 != -999) {
                    layoutParams3.bottomMargin = oom.m(contextOn, i10);
                }
                if (i > 0) {
                    layoutParams3.width = oom.m(contextOn, i);
                }
                if (i2 > 0) {
                    layoutParams3.height = oom.m(contextOn, i2);
                }
                return layoutParams3;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
                int i11 = rect.left;
                if (i11 != -999) {
                    ((LinearLayout.LayoutParams) layoutParams).leftMargin = oom.m(contextOn, i11);
                }
                int i12 = rect.top;
                if (i12 != -999) {
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = oom.m(contextOn, i12);
                }
                int i13 = rect.right;
                if (i13 != -999) {
                    ((LinearLayout.LayoutParams) layoutParams).rightMargin = oom.m(contextOn, i13);
                }
                int i14 = rect.bottom;
                if (i14 != -999) {
                    ((LinearLayout.LayoutParams) layoutParams).bottomMargin = oom.m(contextOn, i14);
                }
                if (i > 0) {
                    ((LinearLayout.LayoutParams) layoutParams).width = oom.m(contextOn, i);
                }
                if (i2 > 0) {
                    ((LinearLayout.LayoutParams) layoutParams).height = oom.m(contextOn, i2);
                }
            }
        }
        return layoutParams;
    }

    public static void o(Object obj) throws JSONException {
        try {
            o(obj, "");
        } catch (Throwable th) {
            n(obj, th.getMessage());
        }
    }

    private static void o(String str, o0 o0Var) {
        if (om.mn == null || TextUtils.isEmpty(o0Var.on00())) {
            return;
        }
        om.o(str, o0Var, "reward");
    }

    public static void o(int i, int i2, int i3, int i4, int i5) {
        String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        no = mo.o(i, i2, i3, i4, i5);
        nm = i;
        nn = i2;
        o00 = i3;
        o0o = i4;
        o0m = i5;
    }

    private static void o(String str, String str2, String str3) {
        try {
            LinkedHashMap<String, View> linkedHashMapM = o.o.m(str, str2);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (!(view instanceof TUTempContainer) && !(view instanceof TUBTWebView) && (view instanceof TUBTLayout)) {
                    ((TUBTLayout) view).notifyEvent(str3);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
