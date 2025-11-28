package com.kwai.network.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010 \u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010#\u001a\u00020\u00072\b\b\u0001\u0010!\u001a\u00020\u0007J\u0012\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010!\u001a\u00020\u0007H\u0002J\u0012\u0010$\u001a\u00020\u00072\b\b\u0001\u0010!\u001a\u00020\u0007H\u0002J\u0012\u0010%\u001a\u00020\u00072\b\b\u0001\u0010!\u001a\u00020\u0007H\u0002J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010'2\b\b\u0003\u0010!\u001a\u00020\u0007J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\tJ\u0006\u0010+\u001a\u00020\u0014J\u0012\u0010,\u001a\u00020\u00142\b\b\u0001\u0010!\u001a\u00020\u0007H\u0002J\u0012\u0010-\u001a\u00020\u00142\b\b\u0001\u0010.\u001a\u00020\u0007H\u0002J\u001a\u0010/\u001a\u00020)2\b\b\u0001\u0010!\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u001bH\u0002J\u0012\u00101\u001a\u00020\u00142\b\b\u0001\u0010!\u001a\u00020\u0007H\u0002J\u0010\u00102\u001a\u00020)2\b\b\u0001\u0010!\u001a\u00020\u0007J$\u00103\u001a\u00020)2\b\b\u0001\u0010!\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010\u00072\b\u00105\u001a\u0004\u0018\u00010\u0007J\u001a\u00106\u001a\u00020)2\b\b\u0001\u0010!\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0002J\u0016\u00107\u001a\u00020)2\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010'R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R'\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R'\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00170\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u0018\u0010\rR'\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001c\u0010\rR\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/kwai/network/library/adnet/idc/NetIdcEntranceManager;", "", "()V", "BACK_2_MAIN_HOST_INTERVAL", "", "DEFAULT_TIMEOUT_PING", "TAG", "", "applicationContext", "Landroid/content/Context;", "currentUsingHostIndex", "Ljava/util/concurrent/ConcurrentHashMap;", "getCurrentUsingHostIndex", "()Ljava/util/concurrent/ConcurrentHashMap;", "currentUsingHostIndex$delegate", "Lkotlin/Lazy;", "currentUsingHostMap", "getCurrentUsingHostMap", "currentUsingHostMap$delegate", "enableNetIdc", "", "Ljava/lang/Boolean;", "hostConfigMap", "Lcom/kwai/network/framework/adCommon/model/config/AllianceColdConfig$CdnConfigItem;", "getHostConfigMap", "hostConfigMap$delegate", "hostSwitchInfoMap", "Lcom/kwai/network/library/adnet/idc/model/HostChangeModel;", "getHostSwitchInfoMap", "hostSwitchInfoMap$delegate", "initializeCompleted", "isInitializing", "currentUsingHost", "hostType", "originalUrl", "getCurrentUsingHost", "getMainHost", "getNextBackUpHost", "getThirdCdnList", "", "initNetIdcConfig", "", "context", "initSuccess", "isReleaseAPIHost", "pingHost", TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, "saveBack2MainHostInfo", "model", "tryBack2MainHost", "tryReset2MainHostByChangeModel", "trySwitchHost", "originalHost", "errMsg", "updateHost", "updateLocalHostList", "hostList", "adNet_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class x6 {
    public static volatile boolean a;
    public static boolean b;
    public static Context g;
    public static Boolean h;

    @NotNull
    public static final x6 i = new x6();
    public static final Lazy c = LazyKt.lazy(d.a);
    public static final Lazy d = LazyKt.lazy(b.a);
    public static final Lazy e = LazyKt.lazy(a.a);
    public static final Lazy f = LazyKt.lazy(c.a);

    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, Integer>> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ConcurrentHashMap<String, Integer> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static final class b extends Lambda implements Function0<ConcurrentHashMap<String, String>> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ConcurrentHashMap<String, String> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static final class c extends Lambda implements Function0<ConcurrentHashMap<String, AllianceColdConfig.CdnConfigItem>> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ConcurrentHashMap<String, AllianceColdConfig.CdnConfigItem> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static final class d extends Lambda implements Function0<ConcurrentHashMap<String, e7>> {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ConcurrentHashMap<String, e7> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public final int a(String str) {
        int iIndexOf;
        AllianceColdConfig.CdnConfigItem cdnConfigItem = d().get(str);
        List<String> list = cdnConfigItem != null ? cdnConfigItem.b : null;
        String str2 = c().get(str);
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNullExpressionValue(str2, "currentUsingHostMap[hostType] ?: \"\"");
        if (list == null || list.isEmpty() || str2.length() == 0 || (iIndexOf = list.indexOf(str2)) <= 0) {
            return 0;
        }
        return iIndexOf;
    }

    public final String b(String str) {
        AllianceColdConfig.CdnConfigItem cdnConfigItem = d().get(str);
        List<String> list = cdnConfigItem != null ? cdnConfigItem.b : null;
        if (list == null || list.isEmpty()) {
            return "";
        }
        String str2 = list.get(0);
        Intrinsics.checkNotNullExpressionValue(str2, "hostConfigList[0]");
        return str2;
    }

    public final ConcurrentHashMap<String, String> c() {
        return (ConcurrentHashMap) d.getValue();
    }

    public final ConcurrentHashMap<String, AllianceColdConfig.CdnConfigItem> d() {
        return (ConcurrentHashMap) f.getValue();
    }

    public final ConcurrentHashMap<String, e7> e() {
        return (ConcurrentHashMap) c.getValue();
    }

    public final boolean f() {
        return (!a || g == null || d().isEmpty() || c().isEmpty()) ? false : true;
    }

    @Nullable
    public final String a(@NotNull String hostType, @NotNull String originalUrl) {
        Intrinsics.checkNotNullParameter(hostType, "hostType");
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        try {
            String str = c().get(hostType);
            nd.a("NetIdcManager", "currentUsingHost Type = " + hostType + ",originalUrl = " + originalUrl + ", currentHost = " + str);
            if (str != null && str.length() != 0) {
                return str;
            }
            Uri uri = Uri.parse(originalUrl);
            Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(originalUrl)");
            return uri.getHost();
        } catch (Exception e2) {
            nd.b("NetIdcManager", "currentUsingHost error", e2);
            return null;
        }
    }

    public final ConcurrentHashMap<String, Integer> b() {
        return (ConcurrentHashMap) e.getValue();
    }

    public final boolean c(String str) throws JSONException, IOException {
        boolean zIsReachable;
        String strB = b(str);
        String str2 = c().get(str);
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNullExpressionValue(str2, "currentUsingHostMap[hostType] ?: \"\"");
        boolean zEquals = TextUtils.equals(str2, strB);
        if (strB.length() <= 0 || zEquals) {
            zIsReachable = false;
        } else {
            try {
                zIsReachable = InetAddress.getByName(strB).isReachable(3000);
            } catch (Exception e2) {
                nd.b("NetIdcManager", "pingHost error", e2);
                zIsReachable = false;
            }
            if (zIsReachable) {
                b(str, strB);
                t6.d.a(str2, strB, true, null);
            }
        }
        nd.a("NetIdcManager", "tryBack2MainHost hostType = " + str + " usingHost = " + str2 + " mainHost = " + strB + " pingSuccess = " + zIsReachable);
        return zIsReachable || zEquals;
    }

    public final boolean a() {
        if (h == null) {
            try {
                g0 g0Var = (g0) ServiceManager.get(g0.class);
                h = Boolean.valueOf(g0Var != null ? g0Var.a((j0) v5.SWITCH_ENABLE_FEATURE_NET_IDC, true) : true);
            } catch (Exception e2) {
                nd.b("NetIdcManager", "enableNetIdc error", e2);
                h = Boolean.TRUE;
            }
        }
        Boolean bool = h;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final void b(String str, String str2) {
        c().put(str, str2);
        b().put(str, Integer.valueOf(a(str)));
        nd.a("NetIdcManager", "updateHost hostType = " + str + ",index = " + b().get(str) + ", host = " + str2);
        List<String> list = a7.a;
        ConcurrentHashMap<String, String> currentUsingHostMap = c();
        Intrinsics.checkNotNullParameter(currentUsingHostMap, "currentUsingHostMap");
        StringBuilder sb = new StringBuilder();
        sb.append("saveCurrentUsingHost = ");
        sb.append(currentUsingHostMap);
        nd.a("NetIdcStore", sb.toString());
        f.a(new y6(currentUsingHostMap));
    }
}
