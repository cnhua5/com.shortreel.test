package com.chartboost.sdk.internal.Networking;

import com.chartboost.sdk.impl.b7;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0003\u0010\bJ\u0015\u0010\u0003\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/chartboost/sdk/internal/Networking/NetworkHelper;", "", "", "a", "()Z", "", "endpoint", VideoThumbInfo.KEY_URI, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "urlString", "(Ljava/lang/String;)Ljava/lang/String;", "b", "Ljava/net/URL;", "c", "(Ljava/lang/String;)Ljava/net/URL;", "debugEndpoint", "Ljava/lang/String;", "isForceSDKToAcceptAllSSLCertsEnabled", "Z", "<init>", "()V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class NetworkHelper {

    @NotNull
    public static final NetworkHelper a = new NetworkHelper();

    @Nullable
    private static String debugEndpoint;
    private static boolean isForceSDKToAcceptAllSSLCertsEnabled;

    @NotNull
    public final String a(@NotNull String endpoint, @Nullable String uri) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        String str = debugEndpoint;
        if (str != null && str.length() != 0) {
            b7.e("normalizedUrl: " + endpoint + " to: " + debugEndpoint, null);
            endpoint = debugEndpoint;
            Intrinsics.checkNotNull(endpoint);
        }
        if (uri == null || uri.length() == 0) {
            uri = "";
        } else if (!StringsKt.startsWith$default(uri, "/", false, 2, (Object) null)) {
            uri = '/' + uri;
        }
        return endpoint + uri;
    }

    @NotNull
    public final String b(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        URL urlC = c(urlString);
        String path = null;
        if (urlC != null) {
            try {
                path = urlC.getPath();
            } catch (Exception e) {
                b7.a("getPathFromUrl: " + urlString + " : " + e, null);
                path = "";
            }
        }
        return path == null ? "" : path;
    }

    @Nullable
    public final URL c(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        if (urlString.length() > 0) {
            try {
                return new URL(urlString);
            } catch (Exception e) {
                b7.a("stringToURL: " + urlString + " : " + e, null);
            }
        }
        return null;
    }

    @NotNull
    public final String a(@NotNull String urlString) {
        String str;
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        URL urlC = c(urlString);
        if (urlC == null) {
            return "";
        }
        try {
            str = urlC.getProtocol() + "://" + urlC.getHost();
        } catch (Exception e) {
            b7.a("getEndpointFromUrl: " + urlString + " : " + e, null);
            str = "";
        }
        return str == null ? "" : str;
    }

    @JvmStatic
    public static final boolean a() {
        return isForceSDKToAcceptAllSSLCertsEnabled;
    }
}
