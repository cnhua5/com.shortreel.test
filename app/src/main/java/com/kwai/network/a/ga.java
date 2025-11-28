package com.kwai.network.a;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes6.dex */
public class ga {
    public static SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String a(long j) {
        return j <= 0 ? "unknown" : a.format(new Date(j));
    }
}
