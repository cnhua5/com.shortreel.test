package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.annotation.VisibleForTesting;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0005\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u000b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroid/content/Context;", "Landroid/net/ConnectivityManager;", "b", "(Landroid/content/Context;)Landroid/net/ConnectivityManager;", "Landroid/net/NetworkInfo;", "a", "(Landroid/content/Context;)Landroid/net/NetworkInfo;", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "(Landroid/content/Context;Landroid/net/Network;)Landroid/net/NetworkCapabilities;", "", "d", "(Landroid/content/Context;)Z", "e", "c", "", "f", "(Landroid/content/Context;)I", "Lcom/chartboost/sdk/impl/m7;", "g", "(Landroid/content/Context;)Lcom/chartboost/sdk/impl/m7;", "type", "subType", "(II)Lcom/chartboost/sdk/impl/m7;", "ChartboostMonetization-9.8.3_productionRelease"}, k = 2, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nConnectivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connectivity.kt\ncom/chartboost/sdk/internal/Networking/ConnectivityKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes4.dex */
public final class p3 {
    @SuppressLint({"MissingPermission"})
    @VisibleForTesting
    @Nullable
    public static final NetworkInfo a(@Nullable Context context) {
        ConnectivityManager connectivityManagerB;
        Object objM14000constructorimpl;
        if (context == null || (connectivityManagerB = b(context)) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(connectivityManagerB.getActiveNetworkInfo());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.a("Cannot retrieve active network info", thM14003exceptionOrNullimpl);
        }
        return (NetworkInfo) (Result.m14006isFailureimpl(objM14000constructorimpl) ? null : objM14000constructorimpl);
    }

    @VisibleForTesting
    @Nullable
    public static final ConnectivityManager b(@Nullable Context context) {
        Object objM14000constructorimpl;
        if (context == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            objM14000constructorimpl = Result.m14000constructorimpl((ConnectivityManager) systemService);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.a("Cannot retrieve connectivity manager", thM14003exceptionOrNullimpl);
        }
        return (ConnectivityManager) (Result.m14006isFailureimpl(objM14000constructorimpl) ? null : objM14000constructorimpl);
    }

    public static final boolean c(@Nullable Context context) {
        NetworkInfo networkInfoA = a(context);
        return networkInfoA != null && networkInfoA.isConnected() && networkInfoA.getType() == 0;
    }

    public static final boolean d(@Nullable Context context) {
        NetworkInfo networkInfoA = a(context);
        NetworkCapabilities networkCapabilitiesA = a(context, null, 1, null);
        return networkCapabilitiesA != null ? networkCapabilitiesA.hasCapability(16) : networkInfoA != null && networkInfoA.isConnected();
    }

    public static final boolean e(@Nullable Context context) {
        NetworkInfo networkInfoA = a(context);
        return networkInfoA != null && networkInfoA.isConnected() && networkInfoA.getType() == 1;
    }

    public static final int f(@Nullable Context context) {
        NetworkInfo networkInfoA = a(context);
        if (networkInfoA == null || !networkInfoA.isConnected()) {
            return 0;
        }
        return networkInfoA.getSubtype();
    }

    @NotNull
    public static final m7 g(@Nullable Context context) {
        NetworkInfo networkInfoA = a(context);
        if (networkInfoA != null) {
            m7 m7VarA = networkInfoA.isConnected() ? a(networkInfoA.getType(), networkInfoA.getSubtype()) : m7.UNKNOWN;
            if (m7VarA != null) {
                return m7VarA;
            }
        }
        return m7.UNKNOWN;
    }

    @SuppressLint({"MissingPermission"})
    @VisibleForTesting
    @Nullable
    public static final NetworkCapabilities a(@Nullable Context context, @Nullable Network network) {
        ConnectivityManager connectivityManagerB;
        Object objM14000constructorimpl;
        if (context == null || (connectivityManagerB = b(context)) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            if (network == null) {
                network = connectivityManagerB.getActiveNetwork();
            }
            objM14000constructorimpl = Result.m14000constructorimpl(connectivityManagerB.getNetworkCapabilities(network));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.a("Cannot retrieve network capabilities", thM14003exceptionOrNullimpl);
        }
        return (NetworkCapabilities) (Result.m14006isFailureimpl(objM14000constructorimpl) ? null : objM14000constructorimpl);
    }

    public static /* synthetic */ NetworkCapabilities a(Context context, Network network, int i, Object obj) {
        if ((i & 1) != 0) {
            network = null;
        }
        return a(context, network);
    }

    public static final m7 a(int i, int i2) {
        if (i != 0) {
            if (i != 1) {
                return m7.UNKNOWN;
            }
            return m7.WIFI;
        }
        if (i2 != 20) {
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return m7.CELLULAR_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return m7.CELLULAR_3G;
                case 13:
                    return m7.CELLULAR_4G;
                default:
                    return m7.CELLULAR_UNKNOWN;
            }
        }
        return m7.CELLULAR_5G;
    }
}
