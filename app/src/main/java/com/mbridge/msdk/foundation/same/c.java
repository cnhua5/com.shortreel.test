package com.mbridge.msdk.foundation.same;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.thinkup.expressad.foundation.on.on.o.m;
import com.thinkup.expressad.foundation.on.on.o.n;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c {

    public static abstract class a {
        public abstract void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar);
    }

    public static long a(long j, long j2) {
        return j >= 0 ? j : j2;
    }

    public static String b(List<CampaignEx> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null && campaignEx.getCreativeId() != 0) {
                arrayList.add(campaignEx);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                CampaignEx campaignEx2 = (CampaignEx) arrayList.get(i);
                if (campaignEx2 != null) {
                    long creativeId = campaignEx2.getCreativeId();
                    if (i == arrayList.size() - 1) {
                        sb.append(creativeId);
                    } else {
                        sb.append(creativeId);
                        sb.append(",");
                    }
                }
            } catch (Exception e) {
                p0.b("SameCommon", "getCreativeID", e);
            }
        }
        return sb.toString();
    }

    public static boolean a(Context context, CampaignEx campaignEx) {
        if (context == null || campaignEx == null) {
            return false;
        }
        boolean zC = u0.c(context, campaignEx.getPackageName());
        boolean zC2 = u0.c(campaignEx);
        return campaignEx.getWtick() == 1 || (zC2 && zC) || !(zC2 || zC);
    }

    public static void a(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.c cVar, a aVar) {
        a(campaignEx, context, cVar, aVar, 1);
    }

    public static void a(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.c cVar, a aVar, int i) {
        int i2;
        if (campaignEx == null || aVar == null) {
            return;
        }
        if (cVar == null) {
            try {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                    return;
                }
                return;
            }
        }
        boolean zC = u0.c(campaignEx);
        int iD = u0.d(context, campaignEx.getPackageName());
        if (context != null) {
            try {
                i2 = f.b(context) ? 1 : 2;
            } catch (Exception e2) {
                p0.b("SameCommon", e2.getMessage());
            }
        } else {
            i2 = 0;
        }
        e eVar = new e();
        eVar.a("cid", campaignEx.getId());
        eVar.a("wtick", Integer.valueOf(campaignEx.getWtick()));
        eVar.a("retarget_offer", Integer.valueOf(campaignEx.getRetarget_offer()));
        eVar.a(m.omoo, Integer.valueOf(iD));
        eVar.a(m.omom, Integer.valueOf(i));
        eVar.a("ac", 0);
        eVar.a(m.omm0, Integer.valueOf(i2));
        if (zC) {
            if (iD != 1) {
                cVar.a(n.mmn, eVar);
                aVar.a(n.mmn, cVar);
            }
            cVar.a(n.mn0, eVar);
            aVar.a(n.mn0, cVar);
            return;
        }
        if (iD == 1) {
            cVar.a(n.mmn, eVar);
            aVar.a(n.mmn, cVar);
        }
        cVar.a(n.mno, eVar);
        aVar.a(n.mno, cVar);
    }

    public static boolean b(Context context, CampaignEx campaignEx) {
        if (context == null || campaignEx == null) {
            return false;
        }
        return u0.c(campaignEx) || campaignEx.getWtick() == 1 || !u0.c(context, campaignEx.getPackageName());
    }

    public static byte[] b(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length != 4) {
                return null;
            }
            byte[] bArr = new byte[4];
            for (int i = 0; i < 4; i++) {
                int i2 = Integer.parseInt(strArrSplit[i]);
                if (i2 >= 0 && i2 <= 255) {
                    bArr[i] = (byte) i2;
                }
                return null;
            }
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                String str3 = "";
                if (strArrSplit.length == 2) {
                    String str4 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str4)) {
                        String str5 = strArrSplit[1];
                        if (str5 != null) {
                            str3 = str5;
                        }
                        jSONObject.put(str4, str3);
                    }
                } else if (strArrSplit.length == 1) {
                    String str6 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str6)) {
                        jSONObject.put(str6, "");
                    }
                }
            }
            return jSONObject;
        } catch (Exception e) {
            p0.a("SameCommon", "coverReportMessage", e);
            return null;
        } catch (Throwable th) {
            p0.a("SameCommon", "coverReportMessage", th);
            return null;
        }
    }

    public static String a(List<CampaignEx> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                try {
                    CampaignEx campaignEx = list.get(i);
                    if (campaignEx != null) {
                        String id = campaignEx.getId();
                        if (i == list.size() - 1) {
                            sb.append(id);
                        } else {
                            sb.append(id);
                            sb.append(",");
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static String a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[1024];
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    sb.append(new String(bArr, 0, i));
                } else {
                    return sb.toString();
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
