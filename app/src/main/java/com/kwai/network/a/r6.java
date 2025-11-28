package com.kwai.network.a;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class r6 {

    @NotNull
    public static final String a;

    @NotNull
    public static final String b;

    @NotNull
    public static final String c;

    @NotNull
    public static final String d;

    @NotNull
    public static final String e;

    @NotNull
    public static final r6 f = new r6();

    static {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayList = s6.a;
        sb.append("https://api.mythad.com");
        sb.append("/rest/n/adintl/KwaiNetwork/sdk/getSdkAd");
        a = sb.toString();
        b = "https://api.mythad.com/rest/n/adintl/KwaiNetwork/sdk/config";
        c = "https://api.mythad.com/rest/n/adintl/track/eventLog";
        d = "https://api.mythad.com/rest/n/adintl/track/apmLog";
        e = "https://api.mythad.com/rest/n/adintl/track/errorLog";
    }
}
