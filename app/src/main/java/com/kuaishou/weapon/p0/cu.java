package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class cu implements Runnable {
    public Context a;

    public cu(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x03e8 A[Catch: Exception -> 0x044d, TryCatch #1 {Exception -> 0x044d, blocks: (B:49:0x03d9, B:51:0x03e8, B:53:0x0414, B:54:0x044a), top: B:79:0x03d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x045e A[Catch: Exception -> 0x048f, TRY_LEAVE, TryCatch #0 {Exception -> 0x048f, blocks: (B:55:0x044d, B:57:0x045e), top: B:77:0x044d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x04a0 A[Catch: Exception -> 0x04e3, TRY_LEAVE, TryCatch #15 {Exception -> 0x04e3, blocks: (B:58:0x048f, B:60:0x04a0), top: B:107:0x048f }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.kuaishou.weapon.p0.y b(java.lang.String r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.cu.b(java.lang.String):com.kuaishou.weapon.p0.y");
    }

    public void a(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) == 1) {
                String strA = new bl(this.a).a(jSONObject.getString("antispamPluginRsp"));
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                y yVarB = b(strA);
                if (yVarB != null) {
                    dd.a(this.a).a(str, yVarB);
                } else {
                    dd.a(this.a).b(System.currentTimeMillis());
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            String str = cs.a + cs.d;
            String strA = ct.a(this.a);
            if (!TextUtils.isEmpty(strA)) {
                str = str + "?" + strA;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectB = ct.b(this.a);
            if (jSONObjectB != null) {
                jSONObject.put("data", new bl(this.a).c(jSONObjectB.toString()));
            }
            l lVarA = l.a(this.a);
            m mVar = new m(str, jSONObject);
            mVar.a(WeaponHI.cookieData);
            mVar.b(WeaponHI.encryENV);
            lVarA.b(mVar, new j() { // from class: com.kuaishou.weapon.p0.cu.1
                @Override // com.kuaishou.weapon.p0.j
                public void a(String str2) {
                    try {
                        cu.this.a(str2);
                    } catch (Exception unused) {
                    }
                }

                @Override // com.kuaishou.weapon.p0.j
                public void b(String str2) {
                }
            });
        } catch (Exception unused) {
        }
    }
}
