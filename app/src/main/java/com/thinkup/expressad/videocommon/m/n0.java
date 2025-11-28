package com.thinkup.expressad.videocommon.m;

import android.net.Uri;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.o0n;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.videocommon.m.om;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: classes7.dex */
public final class n0 {
    public static final String m = "md5filename";
    public static final String n = "nc";
    public static final String o = "foldername";
    public static final int o0 = 259200000;
    private static String oo = "ResourceManager";
    private String om;

    public static class o {
        public static n0 o = new n0(0);

        private o() {
        }
    }

    public /* synthetic */ n0(byte b) {
        this();
    }

    private void n() {
        this.om = com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_700_RES);
    }

    public final void m() {
        try {
            if (TextUtils.isEmpty(this.om)) {
                return;
            }
            om.o.o.o(new com.thinkup.expressad.foundation.on.m0.o() { // from class: com.thinkup.expressad.videocommon.m.n0.1
                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void m() {
                }

                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void n() {
                }

                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void o() {
                    com.thinkup.expressad.foundation.m0.o00.n(n0.this.om);
                }
            });
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    private n0() {
        this.om = com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_700_RES);
    }

    public static n0 o() {
        return o.o;
    }

    public final String o(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return this.om + "/" + o0n.o(omm.m(str)) + ".zip";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public final String m(String str) {
        String strSubstring;
        try {
            String str2 = this.om + "/" + o0n.o(omm.m(str));
            List<String> queryParameters = Uri.parse(str).getQueryParameters("foldername");
            if (queryParameters == null || queryParameters.size() <= 0) {
                return null;
            }
            String str3 = queryParameters.get(0);
            if (TextUtils.isEmpty(str3)) {
                return null;
            }
            String str4 = str2 + "/" + str3 + "/" + str3 + ".html";
            if (!com.thinkup.expressad.foundation.m0.o00.o(str4)) {
                return null;
            }
            try {
                strSubstring = str.substring(str.indexOf("?") + 1);
            } catch (Exception unused) {
                strSubstring = "";
            }
            return AdPayload.FILE_SCHEME + str4 + (TextUtils.isEmpty(strSubstring) ? "" : "?".concat(String.valueOf(strSubstring)));
        } catch (Exception e) {
            if (!com.thinkup.expressad.m.o) {
                return null;
            }
            e.printStackTrace();
            return null;
        }
    }

    public final synchronized String o(String str, String str2) {
        String message;
        message = "unknow exception ";
        try {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    File file = new File(str2);
                    if (file.exists()) {
                        Uri uri = Uri.parse(str);
                        List<String> queryParameters = uri.getQueryParameters("nc");
                        if (queryParameters != null && queryParameters.size() != 0) {
                            message = o(str, str2, file);
                        } else {
                            List<String> queryParameters2 = uri.getQueryParameters("md5filename");
                            if (queryParameters2 != null && queryParameters2.size() > 0) {
                                String str3 = queryParameters2.get(0);
                                if (!TextUtils.isEmpty(str3) && str3.equals(com.thinkup.expressad.foundation.m0.nn.o(file))) {
                                    message = o(str, str2, file);
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(message)) {
                        com.thinkup.expressad.foundation.m0.o00.m(file);
                    }
                }
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.printStackTrace();
                }
                message = e.getMessage();
            }
        } catch (Throwable th) {
            throw th;
        }
        return message;
    }

    private String o(String str, String str2, File file) throws IOException {
        String strO = com.thinkup.expressad.foundation.m0.o00.o(str2, this.om + "/" + o0n.o(omm.m(str)));
        return TextUtils.isEmpty(strO) ? com.thinkup.expressad.foundation.m0.o00.m(file) : strO;
    }
}
