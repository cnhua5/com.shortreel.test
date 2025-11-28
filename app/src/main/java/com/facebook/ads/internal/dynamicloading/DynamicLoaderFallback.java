package com.facebook.ads.internal.dynamicloading;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.ads.internal.api.InterstitialAdApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.RewardedVideoAdApi;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

@Keep
/* loaded from: classes4.dex */
class DynamicLoaderFallback {
    private static final WeakHashMap<Object, AdListener> sApiProxyToAdListenersMap = new WeakHashMap<>();

    /* renamed from: com.facebook.ads.internal.dynamicloading.DynamicLoaderFallback$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InvocationHandler {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ Map f8499O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ List f8500O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final /* synthetic */ List f8501O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final /* synthetic */ Method f8502O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final /* synthetic */ Method f8503O0Oo0O0Oo0;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ List f8504oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ List f8505oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ List f8506oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ Map f8507oOooooOooo;

        public oOooOoOooO(List list, Map map, List list2, List list3, Map map2, List list4, List list5, Method method, Method method2) {
            this.f8506oOooOoOooO = list;
            this.f8507oOooooOooo = map;
            this.f8505oOoOoOoO = list2;
            this.f8504oOOoooOOoo = list3;
            this.f8499O000oO000o = map2;
            this.f8500O00ooO00oo = list4;
            this.f8501O0O0oO0O0o = list5;
            this.f8502O0OOoO0OOo = method;
            this.f8503O0Oo0O0Oo0 = method2;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getReturnType().isPrimitive()) {
                if (!method.getReturnType().equals(Void.TYPE)) {
                    return Array.get(Array.newInstance(method.getReturnType(), 1), 0);
                }
                Iterator it = this.f8506oOooOoOooO.iterator();
                while (it.hasNext() && (!DynamicLoaderFallback.equalsMethods(method, (Method) it.next()) || !DynamicLoaderFallback.reportError(obj, this.f8507oOooooOooo))) {
                }
                Iterator it2 = this.f8505oOoOoOoO.iterator();
                while (it2.hasNext()) {
                    if (DynamicLoaderFallback.equalsMethods(method, (Method) it2.next()) && DynamicLoaderFallback.reportError(obj, this.f8507oOooooOooo)) {
                        return null;
                    }
                }
                return null;
            }
            if (method.getReturnType().equals(String.class)) {
                return "";
            }
            Object objNewProxyInstance = method.getReturnType().equals(obj.getClass().getInterfaces()[0]) ? obj : Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{method.getReturnType()}, this);
            Iterator it3 = this.f8504oOOoooOOoo.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (DynamicLoaderFallback.equalsMethods(method, (Method) it3.next())) {
                    DynamicLoaderFallback.sApiProxyToAdListenersMap.put(this.f8499O000oO000o.get(obj), (AdListener) objArr[0]);
                    break;
                }
            }
            Iterator it4 = this.f8500O00ooO00oo.iterator();
            while (it4.hasNext()) {
                if (DynamicLoaderFallback.equalsMethods(method, (Method) it4.next())) {
                    this.f8499O000oO000o.put(objNewProxyInstance, obj);
                }
            }
            Iterator it5 = this.f8501O0O0oO0O0o.iterator();
            while (it5.hasNext()) {
                if (DynamicLoaderFallback.equalsMethods(method, (Method) it5.next())) {
                    for (Object obj2 : objArr) {
                        if (obj2 instanceof Ad) {
                            this.f8507oOooooOooo.put(objNewProxyInstance, (Ad) obj2);
                        }
                    }
                }
            }
            if (DynamicLoaderFallback.equalsMethods(method, this.f8502O0OOoO0OOo)) {
                this.f8507oOooooOooo.put(objArr[1], (Ad) objArr[0]);
            }
            if (DynamicLoaderFallback.equalsMethods(method, this.f8503O0Oo0O0Oo0)) {
                this.f8507oOooooOooo.put(objArr[1], (Ad) objArr[0]);
            }
            return objNewProxyInstance;
        }
    }

    /* renamed from: com.facebook.ads.internal.dynamicloading.DynamicLoaderFallback$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC2802oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ Ad f8508O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ AdListener f8509oOOoooOOoo;

        public RunnableC2802oOooooOooo(AdListener adListener, Ad ad) {
            this.f8509oOOoooOOoo = adListener;
            this.f8508O000oO000o = ad;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8509oOOoooOOoo.onError(this.f8508O000oO000o, new AdError(-1, "Can't load Audience Network Dex. Please, check that audience_network.dex is inside of assets folder."));
        }
    }

    private static boolean equalsMethodParams(Method method, Method method2) {
        return Arrays.equals(method.getParameterTypes(), method2.getParameterTypes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalsMethods(Method method, Method method2) {
        return method != null && method2 != null && method.getDeclaringClass().equals(method2.getDeclaringClass()) && method.getName().equals(method2.getName()) && equalsMethodParams(method, method2);
    }

    @SuppressLint({"Parameter Not Nullable", "CatchGeneralException"})
    public static DynamicLoader makeFallbackLoader() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        oOoOoOoO oooooooo = new oOoOoOoO(null);
        DynamicLoader dynamicLoader = (DynamicLoader) oooooooo.m7166oOoOoOoO(DynamicLoader.class);
        dynamicLoader.createInterstitialAd(null, null, null);
        arrayList5.add(oooooooo.m7167oOooooOooo());
        dynamicLoader.createRewardedVideoAd(null, null, null);
        arrayList5.add(oooooooo.m7167oOooooOooo());
        dynamicLoader.createAdViewApi((Context) null, (String) null, (AdSize) null, (AdViewParentApi) null, (AdView) null);
        arrayList5.add(oooooooo.m7167oOooooOooo());
        try {
            dynamicLoader.createAdViewApi((Context) null, (String) null, (String) null, (AdViewParentApi) null, (AdView) null);
        } catch (Exception unused) {
        }
        arrayList5.add(oooooooo.m7167oOooooOooo());
        dynamicLoader.createNativeAdApi(null, null);
        Method methodM7167oOooooOooo = oooooooo.m7167oOooooOooo();
        dynamicLoader.createNativeBannerAdApi(null, null);
        Method methodM7167oOooooOooo2 = oooooooo.m7167oOooooOooo();
        NativeAdBaseApi nativeAdBaseApi = (NativeAdBaseApi) oooooooo.m7166oOoOoOoO(NativeAdBaseApi.class);
        nativeAdBaseApi.loadAd();
        arrayList.add(oooooooo.m7167oOooooOooo());
        nativeAdBaseApi.loadAd(null);
        arrayList2.add(oooooooo.m7167oOooooOooo());
        nativeAdBaseApi.buildLoadAdConfig(null);
        arrayList4.add(oooooooo.m7167oOooooOooo());
        InterstitialAdApi interstitialAdApi = (InterstitialAdApi) oooooooo.m7166oOoOoOoO(InterstitialAdApi.class);
        interstitialAdApi.loadAd();
        arrayList.add(oooooooo.m7167oOooooOooo());
        interstitialAdApi.loadAd(null);
        arrayList2.add(oooooooo.m7167oOooooOooo());
        interstitialAdApi.buildLoadAdConfig();
        arrayList4.add(oooooooo.m7167oOooooOooo());
        RewardedVideoAdApi rewardedVideoAdApi = (RewardedVideoAdApi) oooooooo.m7166oOoOoOoO(RewardedVideoAdApi.class);
        rewardedVideoAdApi.loadAd();
        arrayList.add(oooooooo.m7167oOooooOooo());
        rewardedVideoAdApi.loadAd(null);
        arrayList2.add(oooooooo.m7167oOooooOooo());
        rewardedVideoAdApi.buildLoadAdConfig();
        arrayList4.add(oooooooo.m7167oOooooOooo());
        AdViewApi adViewApi = (AdViewApi) oooooooo.m7166oOoOoOoO(AdViewApi.class);
        adViewApi.loadAd();
        arrayList.add(oooooooo.m7167oOooooOooo());
        adViewApi.loadAd(null);
        arrayList2.add(oooooooo.m7167oOooooOooo());
        adViewApi.buildLoadAdConfig();
        arrayList4.add(oooooooo.m7167oOooooOooo());
        ((AdView.AdViewLoadConfigBuilder) oooooooo.m7166oOoOoOoO(AdView.AdViewLoadConfigBuilder.class)).withAdListener(null);
        arrayList3.add(oooooooo.m7167oOooooOooo());
        ((NativeAdBase.NativeAdLoadConfigBuilder) oooooooo.m7166oOoOoOoO(NativeAdBase.NativeAdLoadConfigBuilder.class)).withAdListener(null);
        arrayList3.add(oooooooo.m7167oOooooOooo());
        ((InterstitialAd.InterstitialAdLoadConfigBuilder) oooooooo.m7166oOoOoOoO(InterstitialAd.InterstitialAdLoadConfigBuilder.class)).withAdListener(null);
        arrayList3.add(oooooooo.m7167oOooooOooo());
        ((RewardedVideoAd.RewardedVideoAdLoadConfigBuilder) oooooooo.m7166oOoOoOoO(RewardedVideoAd.RewardedVideoAdLoadConfigBuilder.class)).withAdListener(null);
        arrayList3.add(oooooooo.m7167oOooooOooo());
        return (DynamicLoader) Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{DynamicLoader.class}, new oOooOoOooO(arrayList, map, arrayList2, arrayList3, map2, arrayList4, arrayList5, methodM7167oOooooOooo, methodM7167oOooooOooo2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean reportError(@Nullable Object obj, Map<Object, Ad> map) {
        if (obj == null) {
            return false;
        }
        AdListener adListener = sApiProxyToAdListenersMap.get(obj);
        Ad ad = map.get(obj);
        if (adListener == null) {
            return false;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC2802oOooooOooo(adListener, ad), 500L);
        return true;
    }

    /* renamed from: com.facebook.ads.internal.dynamicloading.DynamicLoaderFallback$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Method f8496oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InvocationHandler f8497oOooooOooo;

        /* renamed from: com.facebook.ads.internal.dynamicloading.DynamicLoaderFallback$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements InvocationHandler {
            public oOooOoOooO() {
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                if ("toString".equals(method.getName())) {
                    return null;
                }
                oOoOoOoO.this.f8496oOooOoOooO = method;
                return null;
            }
        }

        public oOoOoOoO() {
            this.f8497oOooooOooo = new oOooOoOooO();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public Object m7166oOoOoOoO(Class cls) {
            return cls.cast(Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{cls}, this.f8497oOooooOooo));
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Method m7167oOooooOooo() {
            return this.f8496oOooOoOooO;
        }

        public /* synthetic */ oOoOoOoO(oOooOoOooO oooooooooo) {
            this();
        }
    }
}
