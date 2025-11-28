package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class cn {
    public static void a(Context context, String str) {
        try {
            a(context, str, null, false, true);
        } catch (Throwable unused) {
        }
    }

    public static void a(final Context context, String str, final String str2, final boolean z, boolean z2) {
        JSONObject jSONObject;
        StringBuilder sb;
        String str3;
        try {
            String string = cs.a + cs.e;
            String strA = ct.a(context);
            if (!TextUtils.isEmpty(strA)) {
                if (!cs.a() || str2 == null) {
                    sb = new StringBuilder();
                    sb.append(string);
                    str3 = "?";
                } else {
                    sb = new StringBuilder();
                    sb.append(string);
                    sb.append("?logId=");
                    sb.append(str2);
                    str3 = "&";
                }
                sb.append(str3);
                sb.append(strA);
                string = sb.toString();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z2) {
                jSONObject = new JSONObject();
                String strC = new bl(context).c(str);
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject.put("data", strC);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            l lVarA = l.a(context);
            m mVar = new m(string, jSONObject);
            mVar.a(WeaponHI.cookieData);
            mVar.b(WeaponHI.encryENV);
            lVarA.b(mVar, new j() { // from class: com.kuaishou.weapon.p0.cn.1
                @Override // com.kuaishou.weapon.p0.j
                public void a(String str4) {
                    dd ddVarA;
                    long jCurrentTimeMillis;
                    String str5;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    try {
                        if (str2.equals(ci.c)) {
                            dd.a(context).a(System.currentTimeMillis());
                            return;
                        }
                        if (str2.equals(ci.d)) {
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bj;
                        } else if (str2.equals(ci.e)) {
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bi;
                        } else if (str2.equals(ci.h)) {
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bm;
                        } else {
                            if (!str2.equals(ci.a)) {
                                return;
                            }
                            ddVarA = dd.a(context);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            str5 = dd.bh;
                        }
                        ddVarA.a(str5, jCurrentTimeMillis);
                    } catch (Exception unused) {
                    }
                }

                @Override // com.kuaishou.weapon.p0.j
                public void b(String str4) {
                    if (z) {
                        TextUtils.isEmpty(str2);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
