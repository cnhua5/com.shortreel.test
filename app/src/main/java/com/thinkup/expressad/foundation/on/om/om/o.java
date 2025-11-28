package com.thinkup.expressad.foundation.on.om.om;

import android.util.Log;
import com.thinkup.expressad.foundation.on.om.m0;
import com.thinkup.expressad.foundation.on.om.mm;
import com.thinkup.expressad.foundation.on.om.no;
import java.net.URL;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class o implements m0 {
    private static final int m = 3000;
    private static final String o = "o";
    private com.thinkup.expressad.foundation.on.om.oo.o n;
    private com.thinkup.expressad.foundation.on.om.n o0;

    public o(com.thinkup.expressad.foundation.on.om.oo.o oVar, com.thinkup.expressad.foundation.on.om.n nVar) {
        this.n = oVar;
        this.o0 = nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa  */
    @Override // com.thinkup.expressad.foundation.on.om.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.expressad.foundation.on.om.om.n o(com.thinkup.expressad.foundation.on.om.mm<?> r23) throws java.io.IOException, com.thinkup.expressad.foundation.on.om.o.o {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.on.om.om.o.o(com.thinkup.expressad.foundation.on.om.mm):com.thinkup.expressad.foundation.on.om.om.n");
    }

    private static void o(long j, mm<?> mmVar, byte[] bArr, int i) {
        if (com.thinkup.expressad.m.o) {
            Object objValueOf = AbstractJsonLexerKt.NULL;
            try {
                if (j > 3000) {
                    String strO0 = mmVar.o0();
                    Integer numValueOf = Integer.valueOf(mmVar.o());
                    Long lValueOf = Long.valueOf(j);
                    if (bArr != null) {
                        objValueOf = Integer.valueOf(bArr.length);
                    }
                    String.format("Slow HTTP response for request=<%s> [method=%s] [lifetime=%d], [size=%s], [statusCode=%d], [retryCount=%s]", strO0, numValueOf, lValueOf, objValueOf, Integer.valueOf(i), Integer.valueOf(mmVar.n0().n()));
                    return;
                }
                String strO02 = mmVar.o0();
                Integer numValueOf2 = Integer.valueOf(mmVar.o());
                Long lValueOf2 = Long.valueOf(j);
                if (bArr != null) {
                    objValueOf = Integer.valueOf(bArr.length);
                }
                String.format("Normal HTTP response for request=<%s> [method=%s] [lifetime=%d], [size=%s], [statusCode=%d], [retryCount=%s]", strO02, numValueOf2, lValueOf2, objValueOf, Integer.valueOf(i), Integer.valueOf(mmVar.n0().n()));
            } catch (Exception unused) {
            }
        }
    }

    private static void o(String str, long j, mm<?> mmVar) {
        if (com.thinkup.expressad.m.o) {
            try {
                URL url = new URL(mmVar.o0());
                String str2 = o;
                String str3 = url.getHost() + url.getPath();
                Long lValueOf = Long.valueOf(j);
                if (str == null) {
                    str = AbstractJsonLexerKt.NULL;
                }
                Log.i(str2, String.format("HTTP exception for request=<%s> [lifetime=%d], [exception=%s], [retryCount=%s-%s]", str3, lValueOf, str, Integer.valueOf(mmVar.n0().n()), Integer.valueOf(mmVar.n0().o())));
            } catch (Exception unused) {
            }
        }
    }

    private void o(mm<?> mmVar, com.thinkup.expressad.foundation.on.om.o.o oVar, long j) throws com.thinkup.expressad.foundation.on.om.o.o {
        if (mmVar != null) {
            try {
                no noVarN0 = mmVar.n0();
                if (noVarN0 != null) {
                    long jM0 = noVarN0.m0();
                    if (noVarN0.o0() && j < jM0) {
                        this.o0.oo(mmVar);
                        return;
                    }
                    throw oVar;
                }
                throw oVar;
            } catch (Exception unused) {
                throw oVar;
            }
        }
        throw new com.thinkup.expressad.foundation.on.om.o.o(4, null);
    }
}
