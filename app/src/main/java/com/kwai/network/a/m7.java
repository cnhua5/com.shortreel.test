package com.kwai.network.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.library.base.constants.CleanablePaths;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/kwai/network/library/adnet/sign/SignDecryptRequestTool;", "", "()V", "ONE_DAY", "", "TAG", "", "defaultSecurityRequest", "Lcom/kwai/network/library/adnet/sign/ISecurityRequest;", "newSecurityRequest", "checkGapTimeEnable", "", "crashTime", "enableKSTESdk", "getCurrentTool", "getInstanceByVersion", "version", "logNativeCrash", "", "data", "Lkotlin/Pair;", "safeInit", "context", "Landroid/content/Context;", "adNet_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class m7 {

    @NotNull
    public static final m7 c = new m7();
    public static final h7 a = new g7();
    public static final h7 b = new i7();

    public static final class a extends Lambda implements Function1<Pair<? extends Long, ? extends String>, Unit> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(Pair<? extends Long, ? extends String> pair) {
            Pair<? extends Long, ? extends String> message = pair;
            Intrinsics.checkNotNullParameter(message, "message");
            nd.d("KSTESignDecryptRequestTool", "initAndReportCacheData:" + message);
            h7 h7Var = m7.a;
            nd.c(new RuntimeException("ad_net_requestCrashMonitor"));
            ((ja) ia.d).a("alliance_native_crash_monitor", message.getSecond());
            try {
                o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, "net_sp_key_sig_enable_time", System.currentTimeMillis());
            } catch (Exception e) {
                nd.b("NetSignStore", "setSigEnableTime error", e);
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final h7 a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 32) {
            if (str.equals(" ")) {
                return a;
            }
            return null;
        }
        if (iHashCode == 48563 && str.equals("1.0")) {
            return b;
        }
        return null;
    }

    public final boolean a(long j) {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        long jA = g0Var != null ? g0Var.a((j0) v5.SWITCH_KSTE_SDK_GAP_TIME, 7L) : 7L;
        long j2 = 86400000 * jA;
        nd.a("KSTESignDecryptRequestTool", "checkGapTimeEnable gapTime:" + j2 + " day:" + jA + " crashTime:" + j);
        return System.currentTimeMillis() - j > j2;
    }

    public final void a(@NotNull Context context) {
        SharedPreferences sharedPreferencesA;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            boolean zA = l7.a.a();
            long j = 0;
            try {
                if (ServiceManager.getContext() != null && (sharedPreferencesA = t8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG)) != null) {
                    j = sharedPreferencesA.getLong("net_sp_key_sig_enable_time", 0L);
                }
            } catch (Exception e) {
                nd.b("NetSignStore", "readSigEnableTime error", e);
            }
            boolean zA2 = a(j);
            nd.d("KSTESignDecryptRequestTool", "safeInit enableKSTESdk:" + zA + " enableTimeGap:" + zA2);
            if (zA && zA2) {
                x8.c.a("ad_net_request", a.a);
                wx.a.a(context);
                b.a(true, null);
            }
        } catch (Exception e2) {
            nd.b("KSTESignDecryptRequestTool", "safeInit error", e2);
            b.a(false, e2.getMessage());
        }
    }
}
