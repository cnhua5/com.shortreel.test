package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import android.webkit.URLUtil;
import java.io.File;
import java.net.URL;

/* loaded from: classes7.dex */
public class mom {
    private static final String o = "mom";

    private static String o(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : new URL(str).getPath();
        } catch (Throwable th) {
            th.getMessage();
            return "";
        }
    }

    public static boolean o(String str, String str2) {
        try {
            File canonicalFile = new File(str).getCanonicalFile();
            File canonicalFile2 = new File(str2).getCanonicalFile();
            if (canonicalFile.exists() && canonicalFile2.exists()) {
                return canonicalFile.getPath().startsWith(canonicalFile2.getPath());
            }
            return false;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }
}
