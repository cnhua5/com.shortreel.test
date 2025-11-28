package com.thinkup.core.n.m;

import com.thinkup.core.n.m.oo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class om {
    private static final String m = "UserValueCalculator";
    public static final double o = -1.0d;
    private final oo on;
    private static final String[] n = {"MAX", "MIN", "AVG", "SUM", "COUNT"};
    private static final String[] o0 = {"=", ">", "<", "!=", ">=", "<="};
    private static final String[] oo = {"OR", "AND"};
    private static final String[] om = {"DESC", "ASC"};

    public om(oo ooVar) {
        this.on = ooVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x011c A[Catch: Exception -> 0x0128, TRY_LEAVE, TryCatch #4 {Exception -> 0x0128, blocks: (B:184:0x0110, B:186:0x011c), top: B:243:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0135 A[Catch: Exception -> 0x014c, TRY_LEAVE, TryCatch #3 {Exception -> 0x014c, blocks: (B:191:0x012c, B:193:0x0135), top: B:241:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0156 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:152:0x007c, B:197:0x0150, B:199:0x0156, B:201:0x015c, B:202:0x0166, B:204:0x0171, B:205:0x0191, B:207:0x0197, B:209:0x019d, B:210:0x01a0, B:211:0x01a3, B:213:0x01a9, B:215:0x01af, B:216:0x01b2, B:217:0x01b5, B:219:0x01d2, B:220:0x01e4, B:196:0x014d, B:178:0x0102), top: B:245:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0171 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:152:0x007c, B:197:0x0150, B:199:0x0156, B:201:0x015c, B:202:0x0166, B:204:0x0171, B:205:0x0191, B:207:0x0197, B:209:0x019d, B:210:0x01a0, B:211:0x01a3, B:213:0x01a9, B:215:0x01af, B:216:0x01b2, B:217:0x01b5, B:219:0x01d2, B:220:0x01e4, B:196:0x014d, B:178:0x0102), top: B:245:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0197 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:152:0x007c, B:197:0x0150, B:199:0x0156, B:201:0x015c, B:202:0x0166, B:204:0x0171, B:205:0x0191, B:207:0x0197, B:209:0x019d, B:210:0x01a0, B:211:0x01a3, B:213:0x01a9, B:215:0x01af, B:216:0x01b2, B:217:0x01b5, B:219:0x01d2, B:220:0x01e4, B:196:0x014d, B:178:0x0102), top: B:245:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01a9 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:152:0x007c, B:197:0x0150, B:199:0x0156, B:201:0x015c, B:202:0x0166, B:204:0x0171, B:205:0x0191, B:207:0x0197, B:209:0x019d, B:210:0x01a0, B:211:0x01a3, B:213:0x01a9, B:215:0x01af, B:216:0x01b2, B:217:0x01b5, B:219:0x01d2, B:220:0x01e4, B:196:0x014d, B:178:0x0102), top: B:245:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01d2 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:152:0x007c, B:197:0x0150, B:199:0x0156, B:201:0x015c, B:202:0x0166, B:204:0x0171, B:205:0x0191, B:207:0x0197, B:209:0x019d, B:210:0x01a0, B:211:0x01a3, B:213:0x01a9, B:215:0x01af, B:216:0x01b2, B:217:0x01b5, B:219:0x01d2, B:220:0x01e4, B:196:0x014d, B:178:0x0102), top: B:245:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x021e A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:222:0x020c, B:224:0x021e, B:226:0x0224, B:228:0x022d, B:231:0x0232), top: B:236:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double o(int r22, java.lang.String r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.n.m.om.o(int, java.lang.String):double");
    }

    private static JSONObject o() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("f", 2);
            jSONObject.put("q_f", "price");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("type");
            jSONObject.put("w_c_f", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0);
            jSONObject.put("w_c_o", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put("4");
            jSONObject.put("w_c_v", jSONArray3);
            jSONObject.put("o_f", oo.o.mo);
            jSONObject.put("o", 0);
            jSONObject.put("l", 3);
            return jSONObject;
        } catch (JSONException e) {
            e.getMessage();
            return jSONObject;
        }
    }
}
