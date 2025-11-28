package com.thinkup.expressad.videocommon.m;

import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.o0n;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.videocommon.m.om;
import java.io.File;

/* loaded from: classes7.dex */
public final class m0 {
    private static final String m = "HTMLResourceManager";
    public static final int o = 259200000;
    private String n;

    public static class o {
        public static m0 o = new m0(0);

        private o() {
        }
    }

    public /* synthetic */ m0(byte b) {
        this();
    }

    private void n() {
        this.n = com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_700_HTML);
    }

    public final void m() {
        try {
            if (TextUtils.isEmpty(this.n)) {
                return;
            }
            om.o.o.o(new com.thinkup.expressad.foundation.on.m0.o() { // from class: com.thinkup.expressad.videocommon.m.m0.1
                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void m() {
                }

                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void n() {
                }

                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void o() {
                    com.thinkup.expressad.foundation.m0.o00.n(m0.this.n);
                }
            });
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    private m0() {
        this.n = com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_700_HTML);
    }

    public static m0 o() {
        return o.o;
    }

    public final String n(String str) {
        try {
            File file = new File(this.n + "/" + o0n.o(omm.m(str)) + ".html");
            if (file.length() > 0) {
                return com.thinkup.expressad.foundation.m0.o00.o(file);
            }
            return null;
        } catch (Throwable th) {
            if (!com.thinkup.expressad.m.o) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public final String o(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.n + "/" + o0n.o(omm.m(str)) + ".html";
        }
        return "";
    }

    public final String m(String str) {
        try {
            String str2 = this.n + "/" + o0n.o(omm.m(str)) + ".html";
            if (new File(str2).exists()) {
                return "file:////".concat(String.valueOf(str2));
            }
            return null;
        } catch (Throwable th) {
            if (!com.thinkup.expressad.m.o) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public final boolean o(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.n);
            sb.append("/");
            sb.append(o0n.o(omm.m(str)));
            sb.append(".html");
            return new File(sb.toString()).exists();
        } catch (Exception e) {
            if (!com.thinkup.expressad.m.o) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }
}
