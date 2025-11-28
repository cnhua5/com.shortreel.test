package com.thinkup.interstitial.o;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUEventInterface;
import com.thinkup.core.api.TUNativeAdCustomRender;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.n0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on0;
import com.thinkup.core.o0.nm;
import com.thinkup.interstitial.api.TUInterstitialListener;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialEventListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {
    private static final String m = "o";
    private static final int n = 1;
    private static final int o0 = 2;
    private final TUInterstitialListener m0;
    private final Map<String, Object> mm;
    private final m mn;
    private final TUEventInterface mo;
    private CustomInterstitialAdapter n0;
    private com.thinkup.core.common.on.o no;
    TUNativeAdCustomRender o;
    private int o00;
    private final String om;
    private final TUShowConfig on;
    private final WeakReference<Activity> oo;
    private int ooo;
    private int nm = 0;
    private int nn = 1;
    private final List<Integer> o0o = Arrays.asList(8, 15, 22, 28);
    private final List<CustomInterstitialAdapter> o0m = new ArrayList();
    private final List<CustomInterstitialAdapter> o0n = new ArrayList();
    private final Map<CustomInterstitialAdapter, WeakReference<Activity>> oo0 = new HashMap();
    private int oom = 3;
    private int oon = -1;
    private final Handler om0 = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.interstitial.o.o.1
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                on0.m(mo.ooo, "handleMessage:0x002:" + o.this.nm);
                if (o.this.nm != 1) {
                    on0.m(mo.ooo, "handleMessage:0x002:carouselState!=1");
                    return;
                }
                Object obj = message.obj;
                if (!(obj instanceof Integer)) {
                    o.nn(o.this);
                    on0.m(mo.ooo, "handleMessage:0x002:msg.obj is not Integer");
                    return;
                }
                try {
                    int iIntValue = ((Integer) obj).intValue() / 1000;
                    com.thinkup.core.common.on.o oVarMo = o.this.mo();
                    if (oVarMo == null) {
                        o.nn(o.this);
                        on0.m(mo.ooo, "handleMessage:0x002:没有可以轮播的广告了终止轮播");
                        return;
                    }
                    o.this.no = oVarMo;
                    if (o.this.no.oo() != null) {
                        on0.m(mo.ooo, "handleMessage:nextPlayAdCacheInfo:" + o.this.no.oo().getNetworkName());
                    }
                    Context contextOn = o0n.m().on();
                    if (contextOn == null) {
                        contextOn = o.this.on();
                    }
                    if (contextOn != null) {
                        String string = "";
                        try {
                            string = contextOn.getString(o0o.o(contextOn, "interstitial_text_next_play", "string"));
                        } catch (Exception unused) {
                        }
                        o.o(contextOn, string, iIntValue);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    o.nn(o.this);
                    th.printStackTrace();
                    return;
                }
            }
            try {
                on0.m(mo.ooo, "handleMessage:0x001:" + o.this.nm);
                if (o.this.no == null || !o.this.no.mn() || o.this.nm != 1) {
                    if (o.this.no != null) {
                        on0.m(mo.ooo, "handleMessage:0x001:nextPlayAdCacheInfo:" + o.this.no.mn() + ":carouselState:" + o.this.nm);
                    } else {
                        on0.m(mo.ooo, "handleMessage:0x001:nextPlayAdCacheInfo is null and carouselState=" + o.this.nm);
                    }
                    o.nn(o.this);
                    return;
                }
                if (o.this.nn >= o.this.o00) {
                    o.nn(o.this);
                    on0.m(mo.ooo, "handleMessage:0x001:rotation_num is out");
                    return;
                }
                String strOo = o.oo(o.this);
                if (!TextUtils.isEmpty(strOo)) {
                    o.nn(o.this);
                    com.thinkup.core.common.oo0.oo.o("1", o.this.n0 != null ? o.this.n0.getTrackingInfo() : null, o0n.m().n0o(), strOo);
                    on0.m(mo.ooo, "handleMessage:0x001:close is exception:".concat(String.valueOf(strOo)));
                    return;
                }
                on0.m(mo.ooo, "handleMessage:0x001:close:success");
                if (o.this.mn == null) {
                    o.nn(o.this);
                    return;
                }
                TUBaseAdAdapter tUBaseAdAdapterOo = o.this.no.oo();
                if (tUBaseAdAdapterOo != null) {
                    on0.m(mo.ooo, "handleMessage:0x001:internalShow:" + tUBaseAdAdapterOo.getNetworkName());
                    tUBaseAdAdapterOo.setCarouselShowType(1);
                }
                if (o.this.oon > 0) {
                    o.m0(o.this);
                }
                o.mo(o.this);
                o.this.mn.o(o.this.on(), o.this.no, o.this.on, o.this.m0, o.this.mo, o.this.mm, o.this.o);
            } catch (Throwable th2) {
                o.nn(o.this);
                th2.printStackTrace();
            }
        }
    };
    private final n0 omo = new n0() { // from class: com.thinkup.interstitial.o.o.2
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.n.n0
        public final void o(boolean z) {
            on0.m(mo.ooo, "backToForeground:".concat(String.valueOf(z)));
            if (z) {
                return;
            }
            o.nn(o.this);
            if (o.this.n0 == null || o.this.n0.getTrackingInfo() == null) {
                return;
            }
            com.thinkup.core.common.oo0.oo.o(o.this.n0.getTrackingInfo(), String.valueOf(o.this.om()));
        }
    };
    private final Map<CustomInterstitialAdapter, CustomInterstitialEventListener> omm = new HashMap();

    /* renamed from: com.thinkup.interstitial.o.o$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                on0.m(mo.ooo, "handleMessage:0x002:" + o.this.nm);
                if (o.this.nm != 1) {
                    on0.m(mo.ooo, "handleMessage:0x002:carouselState!=1");
                    return;
                }
                Object obj = message.obj;
                if (!(obj instanceof Integer)) {
                    o.nn(o.this);
                    on0.m(mo.ooo, "handleMessage:0x002:msg.obj is not Integer");
                    return;
                }
                try {
                    int iIntValue = ((Integer) obj).intValue() / 1000;
                    com.thinkup.core.common.on.o oVarMo = o.this.mo();
                    if (oVarMo == null) {
                        o.nn(o.this);
                        on0.m(mo.ooo, "handleMessage:0x002:没有可以轮播的广告了终止轮播");
                        return;
                    }
                    o.this.no = oVarMo;
                    if (o.this.no.oo() != null) {
                        on0.m(mo.ooo, "handleMessage:nextPlayAdCacheInfo:" + o.this.no.oo().getNetworkName());
                    }
                    Context contextOn = o0n.m().on();
                    if (contextOn == null) {
                        contextOn = o.this.on();
                    }
                    if (contextOn != null) {
                        String string = "";
                        try {
                            string = contextOn.getString(o0o.o(contextOn, "interstitial_text_next_play", "string"));
                        } catch (Exception unused) {
                        }
                        o.o(contextOn, string, iIntValue);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    o.nn(o.this);
                    th.printStackTrace();
                    return;
                }
            }
            try {
                on0.m(mo.ooo, "handleMessage:0x001:" + o.this.nm);
                if (o.this.no == null || !o.this.no.mn() || o.this.nm != 1) {
                    if (o.this.no != null) {
                        on0.m(mo.ooo, "handleMessage:0x001:nextPlayAdCacheInfo:" + o.this.no.mn() + ":carouselState:" + o.this.nm);
                    } else {
                        on0.m(mo.ooo, "handleMessage:0x001:nextPlayAdCacheInfo is null and carouselState=" + o.this.nm);
                    }
                    o.nn(o.this);
                    return;
                }
                if (o.this.nn >= o.this.o00) {
                    o.nn(o.this);
                    on0.m(mo.ooo, "handleMessage:0x001:rotation_num is out");
                    return;
                }
                String strOo = o.oo(o.this);
                if (!TextUtils.isEmpty(strOo)) {
                    o.nn(o.this);
                    com.thinkup.core.common.oo0.oo.o("1", o.this.n0 != null ? o.this.n0.getTrackingInfo() : null, o0n.m().n0o(), strOo);
                    on0.m(mo.ooo, "handleMessage:0x001:close is exception:".concat(String.valueOf(strOo)));
                    return;
                }
                on0.m(mo.ooo, "handleMessage:0x001:close:success");
                if (o.this.mn == null) {
                    o.nn(o.this);
                    return;
                }
                TUBaseAdAdapter tUBaseAdAdapterOo = o.this.no.oo();
                if (tUBaseAdAdapterOo != null) {
                    on0.m(mo.ooo, "handleMessage:0x001:internalShow:" + tUBaseAdAdapterOo.getNetworkName());
                    tUBaseAdAdapterOo.setCarouselShowType(1);
                }
                if (o.this.oon > 0) {
                    o.m0(o.this);
                }
                o.mo(o.this);
                o.this.mn.o(o.this.on(), o.this.no, o.this.on, o.this.m0, o.this.mo, o.this.mm, o.this.o);
            } catch (Throwable th2) {
                o.nn(o.this);
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: com.thinkup.interstitial.o.o$2 */
    public class AnonymousClass2 implements n0 {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.n.n0
        public final void o(boolean z) {
            on0.m(mo.ooo, "backToForeground:".concat(String.valueOf(z)));
            if (z) {
                return;
            }
            o.nn(o.this);
            if (o.this.n0 == null || o.this.n0.getTrackingInfo() == null) {
                return;
            }
            com.thinkup.core.common.oo0.oo.o(o.this.n0.getTrackingInfo(), String.valueOf(o.this.om()));
        }
    }

    public o(Activity activity, TUShowConfig tUShowConfig, TUInterstitialListener tUInterstitialListener, TUEventInterface tUEventInterface, Map<String, Object> map, TUNativeAdCustomRender tUNativeAdCustomRender, String str, m mVar) {
        this.oo = new WeakReference<>(activity);
        this.on = tUShowConfig;
        this.m0 = tUInterstitialListener;
        this.mo = tUEventInterface;
        this.mm = map;
        this.o = tUNativeAdCustomRender;
        this.om = str;
        this.mn = mVar;
    }

    public static /* synthetic */ int m0(o oVar) {
        int i = oVar.oon;
        oVar.oon = i - 1;
        return i;
    }

    public static /* synthetic */ int mo(o oVar) {
        int i = oVar.nn;
        oVar.nn = i + 1;
        return i;
    }

    public static /* synthetic */ int nn(o oVar) {
        oVar.nm = 2;
        return 2;
    }

    public static /* synthetic */ String oo(o oVar) {
        return oVar.o(1);
    }

    private static void m(Context context, String str, int i) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Toast.makeText(context, str.replace("_SEC_", String.valueOf(i)), 1).show();
                return;
            }
            Toast.makeText(context, i + "秒后展示下一个广告", 1).show();
        } catch (Throwable unused) {
        }
    }

    private void m0() {
        boolean z;
        com.thinkup.core.common.on.n0 trackingInfo;
        o0mm unitGroupInfo;
        try {
            CustomInterstitialAdapter customInterstitialAdapter = this.n0;
            if (customInterstitialAdapter == null || (trackingInfo = customInterstitialAdapter.getTrackingInfo()) == null || (unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo()) == null) {
                z = false;
            } else {
                if (trackingInfo.nm0() == 3) {
                    int iO00o = unitGroupInfo.o00o();
                    if (this.o0o.contains(Integer.valueOf(trackingInfo.n0n())) && iO00o == 1) {
                    }
                    z = false;
                }
                z = true;
            }
            on0.m(mo.ooo, "startCarouse:canCarouse:".concat(String.valueOf(z)));
            if (z) {
                o0n.m().o(this.omo);
                on0.m(mo.ooo, "startCarouse:" + this.nm);
                com.thinkup.core.o0.n0 n0VarO = nm.o(o0n.m().on()).o(this.om);
                CustomInterstitialAdapter customInterstitialAdapter2 = this.n0;
                o0mm unitGroupInfo2 = customInterstitialAdapter2 != null ? customInterstitialAdapter2.getUnitGroupInfo() : null;
                if (n0VarO == null || unitGroupInfo2 == null) {
                    this.nm = 0;
                    return;
                }
                this.o00 = n0VarO.m00n();
                on0.m(mo.ooo, "startCarouse:" + this.o00 + ":" + this.nn);
                int i = this.o00;
                if (i < 2) {
                    this.nm = 0;
                    return;
                }
                if (this.nn >= i) {
                    this.nm = 2;
                    on0.m(mo.ooo, "startCarouse:轮播个数超限终止轮播");
                    return;
                }
                int iM0o0 = n0VarO.m0o0();
                int iO00m = unitGroupInfo2.o00m();
                if (iO00m == 0) {
                    iO00m = iM0o0;
                }
                int iM0oo = n0VarO.m0oo();
                this.ooo = iM0o0;
                if (this.n0.isMixSplash()) {
                    this.ooo = iO00m;
                }
                int i2 = this.ooo - iM0oo;
                on0.m(mo.ooo, "startCarouse:interval:" + this.ooo + ":" + i2);
                if (this.ooo <= 0 || i2 <= 0) {
                    on0.m(mo.ooo, "startCarouse:服务端下发间隔异常");
                    this.nm = 0;
                    return;
                }
                this.om0.removeCallbacksAndMessages(null);
                this.om0.sendEmptyMessageDelayed(1, this.ooo);
                Handler handler = this.om0;
                handler.sendMessageDelayed(Message.obtain(handler, 2, Integer.valueOf(iM0oo)), i2);
                this.nm = 1;
            }
        } catch (Throwable unused) {
            this.nm = 0;
        }
    }

    private List<com.thinkup.core.common.on.o> mm() {
        com.thinkup.core.common.om omVarO;
        List<com.thinkup.core.common.on.o> listM;
        try {
            m mVar = this.mn;
            if (mVar == null || (omVarO = mVar.o()) == null) {
                return null;
            }
            Context contextOn = o0n.m().on();
            if (contextOn == null) {
                contextOn = on();
            }
            if (contextOn == null || (listM = omVarO.m(contextOn)) == null || listM.isEmpty()) {
                return null;
            }
            on0.m(mo.ooo, "getAllAdCacheInfoList:" + listM.size());
            return listM;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public com.thinkup.core.common.on.o mo() {
        try {
            List<com.thinkup.core.common.on.o> listMm = mm();
            if (listMm != null) {
                on0.m(mo.ooo, "checkNextAdCacheInfo:" + listMm.size());
            }
            if (listMm == null || listMm.isEmpty()) {
                return null;
            }
            if (this.o00 - this.nn == 1) {
                on0.m(mo.ooo, "checkNextAdCacheInfo:播到最后一个了随便播");
                List<com.thinkup.core.common.on.o> listM = m(listMm);
                if (listM.isEmpty()) {
                    return null;
                }
                return listM.get(0);
            }
            List<com.thinkup.core.common.on.o> listO = o(listMm);
            if (listO.isEmpty()) {
                return null;
            }
            this.oon = listO.size();
            List<com.thinkup.core.common.on.o> listM2 = m(listO);
            if (listM2 == null || listM2.isEmpty()) {
                return null;
            }
            return listM2.get(0);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private boolean o0(CustomInterstitialAdapter customInterstitialAdapter) {
        com.thinkup.core.common.on.n0 trackingInfo;
        o0mm unitGroupInfo;
        if (customInterstitialAdapter != null && (trackingInfo = customInterstitialAdapter.getTrackingInfo()) != null && (unitGroupInfo = customInterstitialAdapter.getUnitGroupInfo()) != null) {
            if (trackingInfo.nm0() != 3) {
                return true;
            }
            int iO00o = unitGroupInfo.o00o();
            if (this.o0o.contains(Integer.valueOf(trackingInfo.n0n())) && iO00o == 1) {
                return true;
            }
        }
        return false;
    }

    public Activity on() {
        Activity activity = this.oo.get() != null ? this.oo.get() : null;
        return activity == null ? o0n.m().mm0() : activity;
    }

    private Activity oo(CustomInterstitialAdapter customInterstitialAdapter) {
        WeakReference<Activity> weakReferenceRemove = this.oo0.remove(customInterstitialAdapter);
        if (weakReferenceRemove != null) {
            return weakReferenceRemove.get();
        }
        return null;
    }

    public final void n(CustomInterstitialAdapter customInterstitialAdapter) {
        on0.m(mo.ooo, "notifyAdClose:hashCode:" + hashCode());
        if (customInterstitialAdapter == null || customInterstitialAdapter != this.n0) {
            on0.m(mo.ooo, "notifyAdClose:adapter != currentPlayAdapter");
            return;
        }
        if (this.o0m.contains(customInterstitialAdapter)) {
            this.oom = 1;
            on0.m(mo.ooo, "notifyAdClose:轮播广告触发的关闭:" + customInterstitialAdapter.getNetworkName() + ":" + this.nm);
            return;
        }
        if (this.o0n.contains(customInterstitialAdapter)) {
            this.nm = 2;
            this.oom = 2;
            on0.m(mo.ooo, "notifyAdClose:服务端点击关闭触发的close:" + customInterstitialAdapter.getNetworkName() + ":" + this.nm);
            return;
        }
        this.nm = 2;
        this.oom = 3;
        on0.m(mo.ooo, "notifyAdClose:用户点击关闭按钮触发的关闭:" + customInterstitialAdapter.getNetworkName() + ":" + this.nm);
    }

    public final int om() {
        return this.oon;
    }

    private List<com.thinkup.core.common.on.o> o(List<com.thinkup.core.common.on.o> list) {
        o0mm unitGroupInfo;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            try {
                com.thinkup.core.common.on.o oVar = list.get(i);
                TUBaseAdAdapter tUBaseAdAdapterOo = oVar.oo();
                com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
                if (n0VarMo != null && tUBaseAdAdapterOo != null && (unitGroupInfo = tUBaseAdAdapterOo.getUnitGroupInfo()) != null) {
                    int iO00o = unitGroupInfo.o00o();
                    if (n0VarMo.nm0() != 3) {
                        if (iO00o == 1) {
                            arrayList.add(oVar);
                        }
                    } else if (this.o0o.contains(Integer.valueOf(n0VarMo.n0n())) && iO00o == 1) {
                        arrayList.add(oVar);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        on0.m(mo.ooo, "getAdSupportCacheInfoList:" + arrayList.size());
        return arrayList;
    }

    public final int oo() {
        return this.oom;
    }

    private static List<com.thinkup.core.common.on.o> m(List<com.thinkup.core.common.on.o> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    Collections.sort(list);
                    return list;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return list;
    }

    public final void m(CustomInterstitialAdapter customInterstitialAdapter) {
        com.thinkup.core.common.on.n0 trackingInfo;
        if (customInterstitialAdapter == null || customInterstitialAdapter != this.n0) {
            on0.m(mo.ooo, "notifyAdClick:adapter != currentPlayAdapter");
            return;
        }
        on0.m(mo.ooo, "notifyAdClick:" + customInterstitialAdapter.getNetworkName());
        this.nm = 2;
        o0mm unitGroupInfo = this.n0.getUnitGroupInfo();
        if (unitGroupInfo == null || unitGroupInfo.o000() != 1 || (trackingInfo = this.n0.getTrackingInfo()) == null) {
            return;
        }
        if (trackingInfo.nm0() != 3 || this.o0o.contains(Integer.valueOf(trackingInfo.n0n()))) {
            String strO = o(2);
            if (TextUtils.isEmpty(strO)) {
                return;
            }
            com.thinkup.core.common.oo0.oo.o("2", trackingInfo, o0n.m().n0o(), strO);
        }
    }

    public final int o0() {
        return this.ooo;
    }

    public final int n() {
        return this.nn;
    }

    public final void o(CustomInterstitialAdapter customInterstitialAdapter) {
        on0.m(mo.ooo, "notifyAdPlay:hashCode:" + hashCode());
        if (customInterstitialAdapter != null) {
            on0.m(mo.ooo, "notifyAdPlay::" + customInterstitialAdapter.getNetworkName());
            CustomInterstitialAdapter customInterstitialAdapter2 = this.n0;
            if (customInterstitialAdapter2 == null) {
                this.n0 = customInterstitialAdapter;
                m0();
            } else {
                if (customInterstitialAdapter != customInterstitialAdapter2) {
                    this.n0 = customInterstitialAdapter;
                    if (this.nm == 1) {
                        m0();
                        return;
                    } else {
                        on0.m(mo.ooo, "notifyAdPlay:当前属于轮播禁止状态");
                        return;
                    }
                }
                on0.m(mo.ooo, "notifyAdPlay:adapter == currentPlayAdapter");
            }
        }
    }

    public final int m() {
        return this.nm;
    }

    public final void o(CustomInterstitialAdapter customInterstitialAdapter, CustomInterstitialEventListener customInterstitialEventListener) {
        if (customInterstitialAdapter != null) {
            this.omm.put(customInterstitialAdapter, customInterstitialEventListener);
        }
    }

    private String o(int i) {
        try {
            this.oom = i;
            if (this.n0 != null) {
                on0.m(mo.ooo, "closeAd:" + i + ":" + this.n0.getNetworkName());
                int i2 = this.oom;
                if (i2 == 1) {
                    this.o0m.add(this.n0);
                } else if (i2 == 2) {
                    this.nm = 2;
                    this.o0n.add(this.n0);
                } else {
                    this.nm = 2;
                }
                if (this.n0.isMixFormatAd()) {
                    WeakReference<Activity> weakReferenceRemove = this.oo0.remove(this.n0);
                    Activity activity = weakReferenceRemove != null ? weakReferenceRemove.get() : null;
                    if (activity != null) {
                        on0.m(mo.ooo, "removeMixActivity:" + this.nm + ":" + activity.getClass().getName());
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                        CustomInterstitialEventListener customInterstitialEventListener = this.omm.get(this.n0);
                        if (customInterstitialEventListener != null) {
                            customInterstitialEventListener.onInterstitialAdClose();
                            return "";
                        }
                        return "";
                    }
                    return "mixActivityMap get is null";
                }
                return this.n0.closeAd();
            }
            return "closeAd currentPlayAdapter is null";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    public final void o() {
        try {
            on0.m(mo.ooo, "destroy:hashCode:" + hashCode() + ":carouselState:" + this.nm);
            this.nm = 0;
            this.nn = 1;
            this.oom = 3;
            this.oon = -1;
            this.oo0.clear();
            this.o0m.clear();
            this.o0n.clear();
            this.omm.clear();
            this.om0.removeCallbacksAndMessages(null);
            o0n.m().m(this.omo);
        } catch (Throwable unused) {
        }
    }

    public final void o(CustomInterstitialAdapter customInterstitialAdapter, Activity activity) {
        if (customInterstitialAdapter == null || activity == null) {
            return;
        }
        on0.m(mo.ooo, "saveMixActivity:" + this.nm + ":" + activity.getClass().getName());
        this.oo0.put(customInterstitialAdapter, new WeakReference<>(activity));
    }

    public static /* synthetic */ void o(Context context, String str, int i) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Toast.makeText(context, str.replace("_SEC_", String.valueOf(i)), 1).show();
                return;
            }
            Toast.makeText(context, i + "秒后展示下一个广告", 1).show();
        } catch (Throwable unused) {
        }
    }
}
