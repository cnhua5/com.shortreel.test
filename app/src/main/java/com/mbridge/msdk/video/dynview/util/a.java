package com.mbridge.msdk.video.dynview.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;
import com.thinkup.expressad.video.dynview.o.o;

/* loaded from: classes6.dex */
public class a {
    public static int a(CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return 1;
        }
        return campaignEx.getRewardTemplateMode().b();
    }

    public static int b(CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return 100;
        }
        int iF = campaignEx.getRewardTemplateMode().f();
        if (iF == 302 || iF == 802 || iF == 902) {
            return -3;
        }
        if (iF != 904) {
            return 100;
        }
        return !a(campaignEx.getRewardTemplateMode().e()) ? -1 : -3;
    }

    public static boolean a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static String a(long j, Context context) {
        String strP = l0.p(context);
        if (strP.startsWith(o.mno)) {
            if (!strP.contains(o.noo) && !strP.contains(o.nom)) {
                return j + " 秒后自动播放";
            }
            return j + " 秒後自動播放";
        }
        if (strP.startsWith(o.mnm)) {
            return j + " 秒後自動的に再生 ";
        }
        if (strP.startsWith("de")) {
            return o.m0n + j + " Sekunden";
        }
        if (strP.startsWith(o.n00)) {
            return j + o.mo0;
        }
        if (strP.startsWith(o.n0o)) {
            return o.moo + j + " secondes";
        }
        if (strP.startsWith(o.n0m)) {
            return " ثوان" + j + o.mom;
        }
        if (strP.startsWith(o.n0n)) {
            return o.mon + j + " секунд";
        }
        return o.m0m + j + " s";
    }

    public static String a(Context context, int i) {
        String str;
        if (i == 1) {
            str = o.mmn;
        } else {
            str = o.mn0;
        }
        String strP = l0.p(context);
        if (strP.startsWith(o.mno)) {
            if (!strP.contains(o.noo) && !strP.contains(o.nom)) {
                return "mbridge_reward_two_title_zh";
            }
            return "mbridge_reward_two_title_zh_trad";
        }
        if (strP.startsWith(o.mnm)) {
            return "mbridge_reward_two_title_japan" + str;
        }
        if (strP.startsWith("de")) {
            return "mbridge_reward_two_title_germany" + str;
        }
        if (strP.startsWith(o.n00)) {
            return "mbridge_reward_two_title_korea" + str;
        }
        if (strP.startsWith(o.n0o)) {
            return "mbridge_reward_two_title_france" + str;
        }
        if (strP.startsWith(o.n0m)) {
            return "mbridge_reward_two_title_arabia" + str;
        }
        if (strP.startsWith(o.n0n)) {
            return "mbridge_reward_two_title_russian" + str;
        }
        return "mbridge_reward_two_title_en" + str;
    }

    public static boolean a(String str) {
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

    public static String a(String str, String str2) {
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
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return "";
        }
    }
}
