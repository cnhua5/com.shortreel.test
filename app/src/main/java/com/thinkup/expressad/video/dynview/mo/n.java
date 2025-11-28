package com.thinkup.expressad.video.dynview.mo;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.thinkup.core.common.ooo.no;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.o0.o0;
import java.util.List;

/* loaded from: classes7.dex */
public final class n {
    private static int m(o0 o0Var) {
        if (o0Var == null || o0Var.mm0() == null) {
            return 1;
        }
        return o0Var.mm0().n();
    }

    private static boolean o(List<o0> list) {
        o0 o0Var;
        if (list == null || list.size() <= 0 || (o0Var = list.get(0)) == null) {
            return false;
        }
        return o0Var.mm();
    }

    private static void o(o0 o0Var, Activity activity) {
        if (o0Var == null || o0Var.mm0() == null) {
            return;
        }
        int iN = o0Var.mm0().n();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (iN == 1) {
            activity.setRequestedOrientation(7);
            return;
        }
        if (iN != 2) {
            if (o((Context) activity)) {
                activity.setRequestedOrientation(6);
                return;
            } else {
                activity.setRequestedOrientation(7);
                return;
            }
        }
        activity.setRequestedOrientation(6);
    }

    private static void o(Activity activity) {
        if (o((Context) activity)) {
            activity.setRequestedOrientation(6);
        } else {
            activity.setRequestedOrientation(7);
        }
    }

    public static boolean o(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private static String o(long j, Context context) {
        String strOo = no.oo(context);
        if (!strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.mno) && !strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.mnm)) {
            if (strOo.startsWith("de")) {
                return com.thinkup.expressad.video.dynview.o.o.m0n + j + " Sekunden";
            }
            if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n00)) {
                return j + com.thinkup.expressad.video.dynview.o.o.mo0;
            }
            if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n0o)) {
                return com.thinkup.expressad.video.dynview.o.o.moo + j + " secondes";
            }
            if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n0m)) {
                return " ثوان" + j + com.thinkup.expressad.video.dynview.o.o.mom;
            }
            if (strOo.startsWith(com.thinkup.expressad.video.dynview.o.o.n0n)) {
                return com.thinkup.expressad.video.dynview.o.o.mon + j + " секунд";
            }
            return com.thinkup.expressad.video.dynview.o.o.m0m + j + " s";
        }
        return j + " " + context.getString(mn.o(context, "thinkup_cm_video_auto_play_after", "string"));
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("alecfc");
                if (!TextUtils.isEmpty(queryParameter)) {
                    if (queryParameter.equals("1")) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String o(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter(str2);
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter;
                }
            }
            return "";
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
            return "";
        }
    }

    public static int o(o0 o0Var) {
        if (o0Var == null || o0Var.mm0() == null) {
            return 100;
        }
        int iM = o0Var.mm0().m();
        if (iM != 302 && iM != 802 && iM != 902) {
            if (iM != 904) {
                return 100;
            }
            if (!o(o0Var.mm0().oo())) {
                return -1;
            }
        }
        return -3;
    }
}
