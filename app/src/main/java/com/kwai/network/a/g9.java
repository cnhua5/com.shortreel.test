package com.kwai.network.a;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class g9 {
    public static final double a = Runtime.getRuntime().maxMemory();
    public static final Pattern b = Pattern.compile("/data/user");
    public static final Pattern c = Pattern.compile("/data");
    public static final Pattern d = Pattern.compile("/data/data/(.*)/data/.*");
    public static final Pattern e = Pattern.compile("/data/user/.*/(.*)/data/.*");
    public static int f = 20;
    public static String g = JsonStorageKeyNames.SESSION_ID_KEY;
}
