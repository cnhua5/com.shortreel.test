package com.bytedance.bdtracker;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.airbnb.lottie.O0ooO0oo;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.alink.util.LinkUtils;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.bdtracker.p;
import com.bytedance.vcloud.strategy.IAppService;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.AbstractC6257o0o00o0o00;
import p186o00o0o00o0.AbstractC6266o0ooo0oo;
import p186o00o0o00o0.C6210OOo0OOo0;
import p186o00o0o00o0.C6298oo0O0oo0O0;
import p186o00o0o00o0.C6322oooooooo;
import p186o00o0o00o0.O0OOoO0OOo;
import p186o00o0o00o0.OO00OOO00O;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001]B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JI\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b/\u0010+J\u0017\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020\tH\u0003¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\n 4*\u0004\u0018\u00010303H\u0002¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0010¢\u0006\u0004\b7\u0010'J\u0017\u0010:\u001a\u00020\u00102\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\t¢\u0006\u0004\b=\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010AR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010I\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010S¨\u0006^"}, d2 = {"Lcom/bytedance/applog/alink/ALinkManager;", "Landroid/os/Handler$Callback;", "Lcom/bytedance/applog/IDataObserver;", "Lcom/bytedance/applog/engine/Engine;", IAppService.SOURCE_ENGINE, "<init>", "(Lcom/bytedance/applog/engine/Engine;)V", "Landroid/os/Message;", "msg", "", "handleMessage", "(Landroid/os/Message;)Z", "", KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, "iid", "ssid", "", "onIdLoaded", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "changed", "oldDid", "newDid", "oldIid", "newIid", "oldSsid", "newSsid", "onRemoteIdGet", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", com.thinkup.expressad.foundation.on.on.o.m.nno, "onRemoteConfigGet", "(ZLorg/json/JSONObject;)V", "abConfig", "onRemoteAbConfigGet", "vids", "extVids", "onAbVidsChange", "(Ljava/lang/String;Ljava/lang/String;)V", "destroy", "()V", "Lcom/bytedance/applog/alink/model/ALinkQueryParam;", "queryParam", "doDeepLinked", "(Lcom/bytedance/applog/alink/model/ALinkQueryParam;)V", "exitsAppCache", "doDeferDeepLink", "(Lcom/bytedance/applog/alink/model/ALinkQueryParam;Z)V", "fillALinkQueryParams", "Lcom/bytedance/applog/alink/model/AttributionRequest;", "fillAttributionRequest", "(Z)Lcom/bytedance/applog/alink/model/AttributionRequest;", "Lcom/bytedance/applog/log/IAppLogLogger;", "kotlin.jvm.PlatformType", "logger", "()Lcom/bytedance/applog/log/IAppLogLogger;", "mergeTracerData", "Landroid/net/Uri;", VideoThumbInfo.KEY_URI, "onDeepLinked", "(Landroid/net/Uri;)V", "clipboardEnable", "setClipboardEnabled", "(Z)V", "", "TRACE_DATA_ATTRS", "Ljava/util/List;", "UTM_ATTRS", "Lcom/bytedance/applog/alink/network/ApiService;", "apiService", "Lcom/bytedance/applog/alink/network/ApiService;", "Lcom/bytedance/applog/alink/ALinkCache;", "cache", "Lcom/bytedance/applog/alink/ALinkCache;", "deepLinkUrl", "Ljava/lang/String;", "getDeepLinkUrl", "()Ljava/lang/String;", "setDeepLinkUrl", "(Ljava/lang/String;)V", "mClipboardEnable", "Z", "", "mDeepLinkRetryCount", "I", "mEngine", "Lcom/bytedance/applog/engine/Engine;", "Landroid/os/Handler;", "mHandler$delegate", "Lkotlin/Lazy;", "getMHandler", "()Landroid/os/Handler;", "mHandler", "maxDeepLinkRetryCount", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class j implements Handler.Callback, IDataObserver {

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final /* synthetic */ KProperty[] f8204O0oO0O0oO0 = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(j.class), "mHandler", "getMHandler()Landroid/os/Handler;"))};

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C2763oOooooOooo f8206O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public h f8207O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f8208O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public C6298oo0O0oo0O0 f8209O0Oo0O0Oo0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public String f8211O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f8214oOOoooOOoo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Lazy f8205O000oO000o = LazyKt.lazy(new oOooOoOooO());

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f8210O0OooO0Ooo = 10;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final List f8212O0o0OO0o0O = CollectionsKt.listOf((Object[]) new String[]{"utm_campaign", "utm_source", "utm_term", "utm_medium", "utm_content"});

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final List f8213O0o0oO0o0o = CollectionsKt.listOf((Object[]) new String[]{"tr_shareuser", "tr_admaster", "tr_param1", "tr_param2", "tr_param3", "tr_param4", "reengagement_window", "reengagement_time", "is_retargeting"});

    /* renamed from: com.bytedance.bdtracker.j$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends Lambda implements Function0 {
        public oOooOoOooO() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            HandlerThread handlerThread = new HandlerThread("bd_tracker_alink");
            handlerThread.start();
            return new Handler(handlerThread.getLooper(), j.this);
        }
    }

    public j(C2763oOooooOooo c2763oOooooOooo) {
        this.f8206O00ooO00oo = c2763oOooooOooo;
        String spName = O0OOoO0OOo.m16358oOooOoOooO(c2763oOooooOooo.f8292O0O0oO0O0o, "ALINK_CACHE_SP");
        C6322oooooooo c6322oooooooo = c2763oOooooOooo.f8293O0OOoO0OOo;
        Intrinsics.checkExpressionValueIsNotNull(c6322oooooooo, "engine.config");
        InitConfig initConfig = c6322oooooooo.f16918oOoOoOoO;
        Intrinsics.checkExpressionValueIsNotNull(initConfig, "engine.config.initConfig");
        Context contextM6957O0o00O0o00 = c2763oOooooOooo.m6957O0o00O0o00();
        Intrinsics.checkExpressionValueIsNotNull(contextM6957O0o00O0o00, "engine.context");
        Intrinsics.checkExpressionValueIsNotNull(spName, "spName");
        this.f8207O0O0oO0O0o = new h(initConfig, contextM6957O0o00O0o00, spName);
        C6210OOo0OOo0 c6210OOo0OOo0 = c2763oOooooOooo.f8292O0O0oO0O0o;
        Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo0, "engine.appLog");
        this.f8209O0Oo0O0Oo0 = new C6298oo0O0oo0O0(c6210OOo0OOo0);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        Integer numValueOf = msg != null ? Integer.valueOf(msg.what) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            OO00OOO00O oo00ooo00o = this.f8206O00ooO00oo.f8297O0o0OO0o0O;
            if (oo00ooo00o == null || oo00ooo00o.m16433OoO0oOoO0o() != 0) {
                Object obj = msg.obj;
                if (obj == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.applog.alink.model.ALinkQueryParam");
                }
                O0ooO0oo.m6003oOooOoOooO(obj);
                throw null;
            }
            int i = this.f8208O0OOoO0OOo;
            if (i < this.f8210O0OooO0Ooo) {
                this.f8208O0OOoO0OOo = i + 1;
                m6930oOooooOooo().debug(3, "Retry do deep link delay for the {} times...", Integer.valueOf(this.f8208O0OOoO0OOo));
                Handler handlerM6929oOooOoOooO = m6929oOooOoOooO();
                handlerM6929oOooOoOooO.sendMessageDelayed(handlerM6929oOooOoOooO.obtainMessage(msg.what, msg.obj), 500L);
            } else {
                m6930oOooooOooo().warn(3, "Retried max times to do deep link until AppLog ready", new Object[0]);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 0) {
            JSONObject paramFromClipboard = this.f8214oOOoooOOoo ? LinkUtils.INSTANCE.getParamFromClipboard(this.f8206O00ooO00oo.m6957O0o00O0o00()) : new JSONObject();
            m6930oOooooOooo().debug(3, "Start to do defer deeplink with data:{}...", paramFromClipboard);
            p.oOooOoOooO oooooooooo = p.f8329oOooOoOooO;
            if (paramFromClipboard == null) {
                paramFromClipboard = new JSONObject();
            }
            O0ooO0oo.m6003oOooOoOooO(oooooooooo.m6977oOooOoOooO(paramFromClipboard, AbstractC6266o0ooo0oo.class));
        }
        return true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m6928oOoOoOoO() {
        new JSONObject();
        new JSONObject();
        O0ooO0oo.m6003oOooOoOooO(this.f8207O0O0oO0O0o.m6927oOooooOooo("deep_link", AbstractC6257o0o00o0o00.class));
        String strM6925oOoOoOoO = this.f8207O0O0oO0O0o.m6925oOoOoOoO("tr_web_ssid");
        if (strM6925oOoOoOoO == null || strM6925oOoOoOoO.length() == 0) {
            return;
        }
        this.f8206O00ooO00oo.f8292O0O0oO0O0o.setHeaderInfo("$tr_web_ssid", strM6925oOoOoOoO);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Handler m6929oOooOoOooO() {
        Lazy lazy = this.f8205O000oO000o;
        KProperty kProperty = f8204O0oO0O0oO0[0];
        return (Handler) lazy.getValue();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final IAppLogLogger m6930oOooooOooo() {
        C6210OOo0OOo0 c6210OOo0OOo0 = this.f8206O00ooO00oo.f8292O0O0oO0O0o;
        Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo0, "mEngine.appLog");
        return c6210OOo0OOo0.f16562OoO0OOoO0O;
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onAbVidsChange(String vids, String extVids) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onIdLoaded(String did, String iid, String ssid) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteAbConfigGet(boolean changed, JSONObject abConfig) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteConfigGet(boolean changed, JSONObject config) {
    }

    @Override // com.bytedance.applog.IDataObserver
    public void onRemoteIdGet(boolean changed, String oldDid, String newDid, String oldIid, String newIid, String oldSsid, String newSsid) throws JSONException {
        m6928oOoOoOoO();
        String strM6925oOoOoOoO = this.f8207O0O0oO0O0o.m6925oOoOoOoO("app_cache");
        boolean z = strM6925oOoOoOoO == null || strM6925oOoOoOoO.length() == 0;
        boolean z2 = !z;
        if (z) {
            this.f8207O0O0oO0O0o.m6924oOOoooOOoo("app_cache", "app_cache", -1L);
        }
        if (z) {
            Handler handlerM6929oOooOoOooO = m6929oOooOoOooO();
            handlerM6929oOooOoOooO.sendMessage(handlerM6929oOooOoOooO.obtainMessage(0, Boolean.valueOf(z2)));
        }
        this.f8206O00ooO00oo.f8292O0O0oO0O0o.removeDataObserver(this);
    }
}
