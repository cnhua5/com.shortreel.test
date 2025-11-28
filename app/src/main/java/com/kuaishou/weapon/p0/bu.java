package com.kuaishou.weapon.p0;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bu {
    public static final byte[] d = new byte[0];
    public Context a;
    public boolean b;
    public int c;

    public bu(Context context, int i, boolean z) {
        this.a = context;
        this.b = z;
        this.c = i;
    }

    public String a(String str) {
        JSONObject jSONObjectA;
        try {
            synchronized (d) {
                try {
                    JSONObject jSONObjectA2 = new ck(str, ci.j).a(this.a);
                    if (jSONObjectA2 != null && (jSONObjectA = a()) != null) {
                        jSONObjectA2.put("module_section", jSONObjectA);
                        return jSONObjectA2.toString();
                    }
                    return null;
                } finally {
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 16, insn: 0x054a: RETURN (r16 I:org.json.JSONObject) A[SYNTHETIC], block:B:274:? */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04e7 A[Catch: all -> 0x054a, TRY_ENTER, TryCatch #6 {all -> 0x054a, blocks: (B:171:0x03b1, B:173:0x03bc, B:175:0x03c5, B:177:0x03ce, B:179:0x03d7, B:181:0x03e0, B:183:0x03e9, B:185:0x03f2, B:187:0x03fb, B:189:0x0404, B:191:0x040d, B:193:0x0416, B:195:0x041f, B:197:0x0428, B:199:0x0431, B:201:0x043a, B:203:0x0443, B:205:0x044c, B:207:0x0455, B:209:0x045e, B:211:0x0467, B:215:0x04af, B:217:0x04ba, B:219:0x04c5, B:221:0x04ce, B:224:0x04e7, B:226:0x04f4, B:228:0x04fa, B:230:0x0503, B:232:0x0509, B:234:0x0512, B:236:0x0518, B:238:0x0521, B:239:0x0525, B:241:0x0529, B:210:0x0463, B:206:0x0451, B:202:0x043f, B:198:0x042d, B:194:0x041b, B:190:0x0409, B:186:0x03f7, B:182:0x03e5, B:178:0x03d3, B:174:0x03c1, B:212:0x046b), top: B:273:0x03ab }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0529 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject a() {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.bu.a():org.json.JSONObject");
    }
}
