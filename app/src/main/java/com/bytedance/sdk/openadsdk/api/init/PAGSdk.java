package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.content.pm.O000oO000o;
import androidx.core.content.pm.O00ooO00oo;
import com.bytedance.sdk.component.fxn;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.component.jq.rb;
import com.bytedance.sdk.component.tw.hie;
import com.bytedance.sdk.component.tw.jq;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.component.utils.kg;
import com.bytedance.sdk.component.utils.tw;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.bx.kg.sg;
import com.bytedance.sdk.openadsdk.core.ci;
import com.bytedance.sdk.openadsdk.core.ckl;
import com.bytedance.sdk.openadsdk.core.jq.mvp;
import com.bytedance.sdk.openadsdk.core.rlu;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.jz.fxn;
import com.bytedance.sdk.openadsdk.multipro.aidl.kg;
import com.bytedance.sdk.openadsdk.rmu.gff;
import com.bytedance.sdk.openadsdk.rmu.hm;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dx;
import com.bytedance.sdk.openadsdk.utils.je;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.xdg;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static long fxn;

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$1 */
    public static class AnonymousClass1 implements fxn.InterfaceC0157fxn {
        @Override // com.bytedance.sdk.component.fxn.InterfaceC0157fxn
        public ExecutorService getExecutorService() {
            return yws.rb();
        }

        @Override // com.bytedance.sdk.component.fxn.InterfaceC0157fxn
        public HandlerThread getSafeHandlerThread(String str, int i) {
            return tw.fxn(str, i);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$10 */
    public static class AnonymousClass10 implements hm {
        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("init");
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$11 */
    public static class AnonymousClass11 implements hm {
        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("init");
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$12 */
    public static class AnonymousClass12 implements Runnable {
        final /* synthetic */ Context fxn;
        final /* synthetic */ PAGInitCallback gff;
        final /* synthetic */ PAGConfig kg;

        public AnonymousClass12(Context context, PAGConfig pAGConfig, PAGInitCallback pAGInitCallback) {
            context = context;
            pAGConfig = pAGConfig;
            pAGInitCallback = pAGInitCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            PAGSdk.kg(context, pAGConfig, pAGInitCallback);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$13 */
    public static class AnonymousClass13 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ Context fxn;
        final /* synthetic */ PAGBiddingRequest gff;
        final /* synthetic */ BiddingTokenCallback kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(String str, Context context, BiddingTokenCallback biddingTokenCallback, PAGBiddingRequest pAGBiddingRequest) {
            super(str);
            context = context;
            biddingTokenCallback = biddingTokenCallback;
            pAGBiddingRequest = pAGBiddingRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            rmu.kg(context);
            biddingTokenCallback.onBiddingTokenCollected(PAGSdk.kg(pAGBiddingRequest));
            com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$14 */
    public static class AnonymousClass14 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ BiddingTokenCallback fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass14(String str, BiddingTokenCallback biddingTokenCallback) {
            super(str);
            biddingTokenCallback = biddingTokenCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
            com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$15 */
    public static class AnonymousClass15 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ BiddingTokenCallback fxn;
        final /* synthetic */ String kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass15(String str, BiddingTokenCallback biddingTokenCallback, String str2) {
            super(str);
            biddingTokenCallback = biddingTokenCallback;
            str = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
            com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$2 */
    public static class AnonymousClass2 extends com.bytedance.sdk.component.tw.tw {
        public AnonymousClass2(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
            PAGInitHelper.initAPM();
            PAGInitHelper.initMemoryData();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$3 */
    public static class AnonymousClass3 implements bh.gff {
        @Override // com.bytedance.sdk.component.jq.bh.gff
        public WebView createWebView(Context context, AttributeSet attributeSet, int i) {
            if (!(context instanceof MutableContextWrapper)) {
                context = context.getApplicationContext();
            }
            try {
                return i == 0 ? new rb(context, attributeSet) : new rb(context, attributeSet, i);
            } catch (Exception unused) {
                return i == 0 ? new rb(context, attributeSet) : new rb(context, attributeSet, i);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$4 */
    public static class AnonymousClass4 implements rlu {
        @Override // com.bytedance.sdk.openadsdk.core.rlu
        public void fail(int i, String str) {
            PAGSdk.kg(i, str);
        }

        public void success() {
            PAGSdk.hm();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$5 */
    public static class AnonymousClass5 implements ISDKTypeFactory {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
        public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$6 */
    public static class AnonymousClass6 implements kg {
        final /* synthetic */ Context fxn;
        final /* synthetic */ InitConfig kg;

        /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$6$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                PAGSdk.kg(context, initConfig);
            }
        }

        public AnonymousClass6(Context context, InitConfig initConfig) {
            context = context;
            initConfig = initConfig;
        }

        @Override // com.bytedance.sdk.openadsdk.multipro.aidl.kg
        public void onServiceConnected() {
            zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                    PAGSdk.kg(context, initConfig);
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$7 */
    public static class AnonymousClass7 implements hie {

        /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$7$1 */
        public class AnonymousClass1 extends jq {
            public AnonymousClass1(int i, String str) {
                super(i, str);
            }

            @Override // com.bytedance.sdk.component.tw.jq, java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                if (jq.sCrashHappened) {
                    return null;
                }
                int iHb = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().hb();
                if (iHb < -524288 || iHb >= 0) {
                    return super.newThread(runnable);
                }
                Thread thread = new Thread(this.fxn, runnable, this.kg, iHb);
                if (thread.isDaemon()) {
                    thread.setDaemon(false);
                }
                int i = this.gff;
                if (i > 10 || i <= 0) {
                    this.gff = 5;
                }
                thread.setPriority(this.gff);
                return thread;
            }
        }

        @Override // com.bytedance.sdk.component.tw.hie
        public jq createThreadFactory(int i, String str) {
            return new jq(i, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                public AnonymousClass1(int i2, String str2) {
                    super(i2, str2);
                }

                @Override // com.bytedance.sdk.component.tw.jq, java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    if (jq.sCrashHappened) {
                        return null;
                    }
                    int iHb = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().hb();
                    if (iHb < -524288 || iHb >= 0) {
                        return super.newThread(runnable);
                    }
                    Thread thread = new Thread(this.fxn, runnable, this.kg, iHb);
                    if (thread.isDaemon()) {
                        thread.setDaemon(false);
                    }
                    int i2 = this.gff;
                    if (i2 > 10 || i2 <= 0) {
                        this.gff = 5;
                    }
                    thread.setPriority(this.gff);
                    return thread;
                }
            };
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$8 */
    public static class AnonymousClass8 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ InitConfig fxn;
        final /* synthetic */ Context kg;

        /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$8$1 */
        public class AnonymousClass1 implements fxn.InterfaceC0221fxn {
            public AnonymousClass1() {
            }

            public void onGdprChanged(int i) {
                PAGConfig.setGDPRConsent(i);
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$8$2 */
        public class AnonymousClass2 implements kg.fxn {
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.component.utils.kg.fxn
            public ExecutorService getAsyncStartActivityThreadPool() {
                return yws.jq();
            }

            @Override // com.bytedance.sdk.component.utils.kg.fxn
            public boolean isEnableAsyncStartActivity() {
                return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_activity_async", 0) == 1;
            }

            @Override // com.bytedance.sdk.component.utils.kg.fxn
            public boolean isStartActivityBySubThread() {
                return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_act_asy", 0) == 1;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(String str, InitConfig initConfig, Context context) {
            super(str);
            initConfig = initConfig;
            context = context;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException, ClassNotFoundException {
            zu.fxn(initConfig.getData());
            com.bytedance.sdk.openadsdk.ums.fxn.fxn(context, initConfig.getAppId());
            com.bytedance.sdk.openadsdk.ums.fxn.fxn();
            gff.fxn();
            gff.kg();
            new xdg();
            com.bytedance.sdk.component.adexpress.fxn.kg.bh.fxn(dx.fxn() * 10);
            com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(context, initConfig.isSupportMultiProcess());
            ckl.fxn().kg();
            com.bytedance.sdk.openadsdk.core.hie.gff.fxn();
            com.bytedance.sdk.openadsdk.jz.fxn.fxn(new fxn.InterfaceC0221fxn() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.1
                public AnonymousClass1() {
                }

                public void onGdprChanged(int i) {
                    PAGConfig.setGDPRConsent(i);
                }
            });
            com.bytedance.sdk.openadsdk.core.settings.rlu.hm = com.bytedance.sdk.openadsdk.core.settings.rlu.gff(context);
            sg.kg();
            com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn(rmu.hm().fqt());
            com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn(CacheDirFactory.getICacheDir(0));
            com.bytedance.sdk.openadsdk.core.settings.bh bhVarHm = rmu.hm();
            if (!bhVarHm.ps()) {
                synchronized (bhVarHm) {
                    try {
                        if (!bhVarHm.ps()) {
                            bhVarHm.kg();
                            bhVarHm.uhw();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            DeviceUtils.dgx();
            PAGInitHelper.maybeAsyncInitTask(context);
            PAGSdk.getBiddingToken();
            com.bytedance.sdk.component.tw.bh.fxn(true);
            com.bytedance.sdk.component.tw.bh.fxn(new com.bytedance.sdk.openadsdk.ckl.kg.fxn());
            DeviceUtils.fxn(context);
            DeviceUtils.dgx(context);
            DeviceUtils.mvp(context);
            com.bytedance.sdk.openadsdk.ckl.fxn.fxn();
            com.bytedance.sdk.openadsdk.core.settings.hm.fxn();
            com.bytedance.sdk.openadsdk.ckl.gff.hm();
            qhf.jq(context);
            com.bytedance.sdk.openadsdk.hm.gff.fxn();
            PAGSdk.gff();
            com.bytedance.sdk.openadsdk.core.hie.gff.kg();
            com.bytedance.sdk.openadsdk.core.rb.fxn.fxn().kg();
            com.bytedance.sdk.component.tw.gff.gff.fxn(zu.kg());
            com.bytedance.sdk.component.utils.kg.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.2
                public AnonymousClass2() {
                }

                @Override // com.bytedance.sdk.component.utils.kg.fxn
                public ExecutorService getAsyncStartActivityThreadPool() {
                    return yws.jq();
                }

                @Override // com.bytedance.sdk.component.utils.kg.fxn
                public boolean isEnableAsyncStartActivity() {
                    return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_activity_async", 0) == 1;
                }

                @Override // com.bytedance.sdk.component.utils.kg.fxn
                public boolean isStartActivityBySubThread() {
                    return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_act_asy", 0) == 1;
                }
            });
            qhf.gff();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$9 */
    public static class AnonymousClass9 implements com.bytedance.sdk.openadsdk.ckl.kg {
        final /* synthetic */ long fxn;
        final /* synthetic */ InitConfig gff;
        final /* synthetic */ Context hm;
        final /* synthetic */ long kg;
        final /* synthetic */ boolean rb;

        public AnonymousClass9(long j, long j2, InitConfig initConfig, Context context, boolean z) {
            j = j;
            j = j2;
            initConfig = initConfig;
            context = context;
            z = z;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            try {
                boolean zGff = com.bytedance.sdk.openadsdk.core.jq.kg().gff();
                jSONObject.put("duration", j);
                jSONObject.put("sdk_init_time", j);
                jSONObject.put("is_async", true);
                jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                jSONObject.put("is_debug", PAGSdk.kg(initConfig));
                jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                jSONObject.put("is_activate_init", zGff);
                jSONObject.put("minSdkVersion", qhf.sg(context));
                jSONObject.put("targetSdkVersion", qhf.bh(context));
                jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                jSONObject.put("is_success", z);
                com.bytedance.sdk.openadsdk.core.jq.kg().kg(false);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.fxn("TTAD.PAGSdk", "run: ", e);
            }
            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("pangle_sdk_init").kg(jSONObject.toString());
        }
    }

    public interface PAGInitCallback {
        void fail(int i, String str);

        void success();
    }

    static {
        try {
            com.bytedance.sdk.component.fxn.fxn(new fxn.InterfaceC0157fxn() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
                @Override // com.bytedance.sdk.component.fxn.InterfaceC0157fxn
                public ExecutorService getExecutorService() {
                    return yws.rb();
                }

                @Override // com.bytedance.sdk.component.fxn.InterfaceC0157fxn
                public HandlerThread getSafeHandlerThread(String str, int i) {
                    return tw.fxn(str, i);
                }
            });
            yws.fxn((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                public AnonymousClass2(String str) {
                    super(str);
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            zu.fxn(System.currentTimeMillis());
            zu.kg();
            bh.setWebViewProvider(new bh.gff() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // com.bytedance.sdk.component.jq.bh.gff
                public WebView createWebView(Context context, AttributeSet attributeSet, int i) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        return i == 0 ? new rb(context, attributeSet) : new rb(context, attributeSet, i);
                    } catch (Exception unused) {
                        return i == 0 ? new rb(context, attributeSet) : new rb(context, attributeSet, i);
                    }
                }
            });
        } catch (Throwable th) {
            Log.i("TTAD.PAGSdk", th.getMessage());
        }
        fxn = 0L;
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && zu.hm() == 0) {
            PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
        }
    }

    private static void bh(Context context, InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        yws.fxn((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
            final /* synthetic */ InitConfig fxn;
            final /* synthetic */ Context kg;

            /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$8$1 */
            public class AnonymousClass1 implements fxn.InterfaceC0221fxn {
                public AnonymousClass1() {
                }

                public void onGdprChanged(int i) {
                    PAGConfig.setGDPRConsent(i);
                }
            }

            /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$8$2 */
            public class AnonymousClass2 implements kg.fxn {
                public AnonymousClass2() {
                }

                @Override // com.bytedance.sdk.component.utils.kg.fxn
                public ExecutorService getAsyncStartActivityThreadPool() {
                    return yws.jq();
                }

                @Override // com.bytedance.sdk.component.utils.kg.fxn
                public boolean isEnableAsyncStartActivity() {
                    return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_activity_async", 0) == 1;
                }

                @Override // com.bytedance.sdk.component.utils.kg.fxn
                public boolean isStartActivityBySubThread() {
                    return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_act_asy", 0) == 1;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(String str, InitConfig initConfig2, Context context2) {
                super(str);
                initConfig = initConfig2;
                context = context2;
            }

            @Override // java.lang.Runnable
            public void run() throws IOException, ClassNotFoundException {
                zu.fxn(initConfig.getData());
                com.bytedance.sdk.openadsdk.ums.fxn.fxn(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.ums.fxn.fxn();
                gff.fxn();
                gff.kg();
                new xdg();
                com.bytedance.sdk.component.adexpress.fxn.kg.bh.fxn(dx.fxn() * 10);
                com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(context, initConfig.isSupportMultiProcess());
                ckl.fxn().kg();
                com.bytedance.sdk.openadsdk.core.hie.gff.fxn();
                com.bytedance.sdk.openadsdk.jz.fxn.fxn(new fxn.InterfaceC0221fxn() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.1
                    public AnonymousClass1() {
                    }

                    public void onGdprChanged(int i) {
                        PAGConfig.setGDPRConsent(i);
                    }
                });
                com.bytedance.sdk.openadsdk.core.settings.rlu.hm = com.bytedance.sdk.openadsdk.core.settings.rlu.gff(context);
                sg.kg();
                com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn(rmu.hm().fqt());
                com.bykv.vk.openvk.fxn.fxn.kg.fxn.fxn(CacheDirFactory.getICacheDir(0));
                com.bytedance.sdk.openadsdk.core.settings.bh bhVarHm = rmu.hm();
                if (!bhVarHm.ps()) {
                    synchronized (bhVarHm) {
                        try {
                            if (!bhVarHm.ps()) {
                                bhVarHm.kg();
                                bhVarHm.uhw();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                DeviceUtils.dgx();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.tw.bh.fxn(true);
                com.bytedance.sdk.component.tw.bh.fxn(new com.bytedance.sdk.openadsdk.ckl.kg.fxn());
                DeviceUtils.fxn(context);
                DeviceUtils.dgx(context);
                DeviceUtils.mvp(context);
                com.bytedance.sdk.openadsdk.ckl.fxn.fxn();
                com.bytedance.sdk.openadsdk.core.settings.hm.fxn();
                com.bytedance.sdk.openadsdk.ckl.gff.hm();
                qhf.jq(context);
                com.bytedance.sdk.openadsdk.hm.gff.fxn();
                PAGSdk.gff();
                com.bytedance.sdk.openadsdk.core.hie.gff.kg();
                com.bytedance.sdk.openadsdk.core.rb.fxn.fxn().kg();
                com.bytedance.sdk.component.tw.gff.gff.fxn(zu.kg());
                com.bytedance.sdk.component.utils.kg.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.2
                    public AnonymousClass2() {
                    }

                    @Override // com.bytedance.sdk.component.utils.kg.fxn
                    public ExecutorService getAsyncStartActivityThreadPool() {
                        return yws.jq();
                    }

                    @Override // com.bytedance.sdk.component.utils.kg.fxn
                    public boolean isEnableAsyncStartActivity() {
                        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_activity_async", 0) == 1;
                    }

                    @Override // com.bytedance.sdk.component.utils.kg.fxn
                    public boolean isStartActivityBySubThread() {
                        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("start_act_asy", 0) == 1;
                    }
                });
                qhf.gff();
            }
        });
    }

    public static void closeMultiWebViewFileLock() {
        com.bytedance.sdk.openadsdk.multipro.gff.fxn();
    }

    public static void getBiddingToken(Context context, PAGBiddingRequest pAGBiddingRequest, BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            yws.rb(new com.bytedance.sdk.component.tw.tw("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.13
                final /* synthetic */ Context fxn;
                final /* synthetic */ PAGBiddingRequest gff;
                final /* synthetic */ BiddingTokenCallback kg;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass13(String str, Context context2, BiddingTokenCallback biddingTokenCallback2, PAGBiddingRequest pAGBiddingRequest2) {
                    super(str);
                    context = context2;
                    biddingTokenCallback = biddingTokenCallback2;
                    pAGBiddingRequest = pAGBiddingRequest2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    rmu.kg(context);
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.kg(pAGBiddingRequest));
                    com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
                }
            });
        }
    }

    public static String getSDKVersion() {
        return ci.fxn() != null ? ci.fxn().gff() : "";
    }

    private static void gff(Context context, InitConfig initConfig) {
        zu.fxn = true;
        ci.fxn().fxn(initConfig.getAppId()).kg(initConfig.getGdpr()).rb(initConfig.getPA()).hm(initConfig.getAppIconId()).fxn(initConfig.getTitleBarTheme()).gff(initConfig.getAdxId());
        com.bytedance.sdk.openadsdk.core.jq.jz();
        if (initConfig instanceof PAGConfig) {
            ci.fxn().gff(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (kg(initConfig)) {
                ci.fxn().fxn();
                je.fxn();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.jq.fxn();
    }

    private static void hm(Context context, InitConfig initConfig) {
        if (TextUtils.isEmpty(initConfig.getPackageName())) {
            jz.fxn((String) null);
            com.bytedance.adsdk.ugeno.sg.hm.fxn((String) null);
        } else {
            jz.fxn(initConfig.getPackageName());
            com.bytedance.adsdk.ugeno.sg.hm.fxn(initConfig.getPackageName());
        }
        rmu.kg(context);
        if (initConfig.isSupportMultiProcess()) {
            com.bytedance.sdk.openadsdk.multipro.kg.fxn();
        } else {
            com.bytedance.sdk.openadsdk.multipro.kg.kg();
        }
        mvp.fxn();
        com.bytedance.sdk.openadsdk.core.dgx.kg.fxn(context);
    }

    public static void init(Context context, PAGConfig pAGConfig, PAGInitCallback pAGInitCallback) {
        zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.12
            final /* synthetic */ Context fxn;
            final /* synthetic */ PAGInitCallback gff;
            final /* synthetic */ PAGConfig kg;

            public AnonymousClass12(Context context2, PAGConfig pAGConfig2, PAGInitCallback pAGInitCallback2) {
                context = context2;
                pAGConfig = pAGConfig2;
                pAGInitCallback = pAGInitCallback2;
            }

            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.kg(context, pAGConfig, pAGInitCallback);
            }
        });
        zu.tw();
    }

    public static boolean isInitSuccess() {
        return zu.hm() == 1;
    }

    public static boolean onlyVerityPlayable(String str, int i, String str2, String str3, String str4) {
        if (ci.fxn() != null) {
            return ci.fxn().fxn(str, i, str2, str3, str4);
        }
        return false;
    }

    private static void rb(Context context, InitConfig initConfig) {
        if (com.bytedance.sdk.openadsdk.core.settings.jq.fxn()) {
            com.bytedance.sdk.component.tw.bh.gff(-1);
            com.bytedance.sdk.component.tw.rb.fxn(new hie() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7

                /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$7$1 */
                public class AnonymousClass1 extends jq {
                    public AnonymousClass1(int i2, String str2) {
                        super(i2, str2);
                    }

                    @Override // com.bytedance.sdk.component.tw.jq, java.util.concurrent.ThreadFactory
                    public Thread newThread(Runnable runnable) {
                        if (jq.sCrashHappened) {
                            return null;
                        }
                        int iHb = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().hb();
                        if (iHb < -524288 || iHb >= 0) {
                            return super.newThread(runnable);
                        }
                        Thread thread = new Thread(this.fxn, runnable, this.kg, iHb);
                        if (thread.isDaemon()) {
                            thread.setDaemon(false);
                        }
                        int i2 = this.gff;
                        if (i2 > 10 || i2 <= 0) {
                            this.gff = 5;
                        }
                        thread.setPriority(this.gff);
                        return thread;
                    }
                }

                @Override // com.bytedance.sdk.component.tw.hie
                public jq createThreadFactory(int i2, String str2) {
                    return new jq(i2, str2) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                        public AnonymousClass1(int i22, String str22) {
                            super(i22, str22);
                        }

                        @Override // com.bytedance.sdk.component.tw.jq, java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            if (jq.sCrashHappened) {
                                return null;
                            }
                            int iHb = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().hb();
                            if (iHb < -524288 || iHb >= 0) {
                                return super.newThread(runnable);
                            }
                            Thread thread = new Thread(this.fxn, runnable, this.kg, iHb);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            int i22 = this.gff;
                            if (i22 > 10 || i22 <= 0) {
                                this.gff = 5;
                            }
                            thread.setPriority(this.gff);
                            return thread;
                        }
                    };
                }
            });
            com.bytedance.sdk.openadsdk.multipro.gff.fxn(context);
            com.bytedance.sdk.openadsdk.sg.kg.gff();
            zu.kg.set(true);
            try {
                com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().fxn(new com.bytedance.sdk.openadsdk.jq.fxn());
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.gff("TTAD.PAGSdk", e.getMessage());
            }
            gff(initConfig);
            gff(context, initConfig);
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn(context, null);
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn(2);
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn(initConfig.isSupportMultiProcess());
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn(com.bytedance.sdk.openadsdk.je.kg.kg().gff().bh());
        }
    }

    public static void setAabPackageName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        jz.fxn(str);
        com.bytedance.adsdk.ugeno.sg.hm.fxn(str);
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && rmu.hm().xdg() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z) {
        com.bytedance.sdk.openadsdk.common.rb.fxn(z);
    }

    public static void kg(Context context, InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        fxn = SystemClock.elapsedRealtime();
        rmu.kg(context);
        if (pAGInitCallback != null) {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (zu.hm() == 3) {
                        return;
                    }
                }
            }
        }
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            kg(-1, "DisableSDK is called, interrupt initialization");
            return;
        }
        if (isInitSuccess()) {
            hm();
            gff(initConfig);
            return;
        }
        if (initConfig == null) {
            kg(4000, "PAGConfig is null, please check.");
            return;
        }
        zu.fxn(3);
        int pa = initConfig.getPA();
        if (pa < -1 || pa > 1) {
            kg(10004, com.bytedance.sdk.openadsdk.core.tw.fxn(10004));
            return;
        }
        if (context == null) {
            kg(4000, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        hm(context, initConfig);
        ApmHelper.initApm(context, initConfig);
        try {
            com.bytedance.sdk.openadsdk.core.jq.fxn(new rlu() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                @Override // com.bytedance.sdk.openadsdk.core.rlu
                public void fail(int i, String str) {
                    PAGSdk.kg(i, str);
                }

                public void success() {
                    PAGSdk.hm();
                }
            });
            try {
                jz.fxn(rmu.fxn(), "tt_ad_logo_txt");
                if (jz.hm(context, "tt_ad_logo") == 0) {
                    fxn(initConfig, pAGInitCallback);
                    return;
                }
                if (isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        hm();
                    }
                } else {
                    SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                        public AnonymousClass5() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                        public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                            return fxnVar;
                        }
                    });
                    if (!initConfig.isSupportMultiProcess()) {
                        kg(context, initConfig);
                    } else {
                        com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn().fxn(new com.bytedance.sdk.openadsdk.multipro.aidl.kg() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                            final /* synthetic */ Context fxn;
                            final /* synthetic */ InitConfig kg;

                            /* renamed from: com.bytedance.sdk.openadsdk.api.init.PAGSdk$6$1 */
                            public class AnonymousClass1 implements Runnable {
                                public AnonymousClass1() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                    PAGSdk.kg(context, initConfig);
                                }
                            }

                            public AnonymousClass6(Context context2, InitConfig initConfig2) {
                                context = context2;
                                initConfig = initConfig2;
                            }

                            @Override // com.bytedance.sdk.openadsdk.multipro.aidl.kg
                            public void onServiceConnected() {
                                zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                                    public AnonymousClass1() {
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                        PAGSdk.kg(context, initConfig);
                                    }
                                });
                            }
                        });
                        com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn().gff();
                    }
                }
            } catch (Throwable unused) {
                fxn(initConfig2, pAGInitCallback);
            }
        } catch (Throwable unused2) {
            kg(4000, "Internal Error, setting exception. ");
        }
    }

    public static void getBiddingToken(BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            yws.rb(new com.bytedance.sdk.component.tw.tw("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.14
                final /* synthetic */ BiddingTokenCallback fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass14(String str, BiddingTokenCallback biddingTokenCallback2) {
                    super(str);
                    biddingTokenCallback = biddingTokenCallback2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                    com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
                }
            });
        }
    }

    private static void fxn(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        zu.fxn(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                kg(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                kg(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    public static void getBiddingToken(String str, BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            yws.rb(new com.bytedance.sdk.component.tw.tw("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.15
                final /* synthetic */ BiddingTokenCallback fxn;
                final /* synthetic */ String kg;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass15(String str2, BiddingTokenCallback biddingTokenCallback2, String str3) {
                    super(str2);
                    biddingTokenCallback = biddingTokenCallback2;
                    str = str3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                    com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().fxn(false);
                }
            });
        }
    }

    public static String getBiddingToken(Context context) {
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            return null;
        }
        rmu.kg(context);
        return getBiddingToken();
    }

    private static void fxn(Context context, boolean z, InitConfig initConfig, long j, long j2) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn();
        com.bytedance.sdk.openadsdk.ckl.gff.fxn("pangle_sdk_init", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            final /* synthetic */ long fxn;
            final /* synthetic */ InitConfig gff;
            final /* synthetic */ Context hm;
            final /* synthetic */ long kg;
            final /* synthetic */ boolean rb;

            public AnonymousClass9(long j3, long j22, InitConfig initConfig2, Context context2, boolean z2) {
                j = j3;
                j = j22;
                initConfig = initConfig2;
                context = context2;
                z = z2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zGff = com.bytedance.sdk.openadsdk.core.jq.kg().gff();
                    jSONObject.put("duration", j);
                    jSONObject.put("sdk_init_time", j);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.kg(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zGff);
                    jSONObject.put("minSdkVersion", qhf.sg(context));
                    jSONObject.put("targetSdkVersion", qhf.bh(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z);
                    com.bytedance.sdk.openadsdk.core.jq.kg().kg(false);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.dx.fxn("TTAD.PAGSdk", "run: ", e);
                }
                return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("pangle_sdk_init").kg(jSONObject.toString());
            }
        });
    }

    public static void hm() {
        zu.fxn(1);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.success();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            gff.kg(new hm() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("init");
                    return fxnVar;
                }
            });
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.dx.gff(th2.getMessage(), new Object[0]);
        }
    }

    public static String getBiddingToken(Context context, String str) {
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            return null;
        }
        rmu.kg(context);
        return getBiddingToken(str);
    }

    public static String getBiddingToken(String str) {
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            return null;
        }
        if (rmu.fxn() == null || ci.fxn() == null) {
            return "";
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setSlotId(str);
        return ci.fxn().fxn(pAGBiddingRequest);
    }

    public static void gff() {
        ShortcutManager shortcutManagerM4838oOooOoOooO;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context contextFxn = rmu.fxn();
                if (contextFxn == null || (shortcutManagerM4838oOooOoOooO = O00ooO00oo.m4838oOooOoOooO(contextFxn.getSystemService(O000oO000o.m4837oOooOoOooO()))) == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.jq.kg().fxn(shortcutManagerM4838oOooOoOooO.isRequestPinShortcutSupported());
            } catch (Throwable unused) {
            }
        }
    }

    private static void gff(InitConfig initConfig) {
        if (initConfig == null) {
            return;
        }
        if (!TextUtils.isEmpty(initConfig.getData())) {
            com.bytedance.sdk.openadsdk.core.jq.kg().gff(initConfig.getData());
        }
        com.bytedance.sdk.openadsdk.core.jq.kg().gff(kg(initConfig));
    }

    public static String getBiddingToken() {
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            return null;
        }
        return (rmu.fxn() == null || ci.fxn() == null) ? "" : ci.fxn().fxn((PAGBiddingRequest) null);
    }

    public static void kg(Context context, InitConfig initConfig) {
        long j;
        try {
        } catch (Throwable th) {
            th.getMessage();
            com.bytedance.sdk.component.utils.dx.gff("TTAD.PAGSdk", th.getMessage());
            long jElapsedRealtime = SystemClock.elapsedRealtime() - fxn;
            kg(4000, th.getMessage());
            j = jElapsedRealtime;
        }
        if (isInitSuccess()) {
            hm();
            return;
        }
        rb(context, initConfig);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - fxn;
        hm();
        bh(context, initConfig);
        j = jElapsedRealtime2;
        fxn(context, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - fxn, j);
    }

    public static boolean kg(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    public static void kg(int i, String str) {
        zu.fxn(2);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.fail(i, str);
                        }
                    }
                    gff.gff(new hm() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            fxnVar.kg("init");
                            return fxnVar;
                        }
                    });
                } finally {
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff(th.getMessage(), new Object[0]);
        }
    }

    public static String kg(PAGBiddingRequest pAGBiddingRequest) {
        if (com.bytedance.sdk.openadsdk.common.rb.fxn()) {
            return null;
        }
        return (rmu.fxn() == null || ci.fxn() == null) ? "" : ci.fxn().fxn(pAGBiddingRequest);
    }
}
