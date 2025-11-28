package com.kwai.network.a;

import androidx.annotation.Nullable;
import com.kwai.network.a.e0;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n6 extends p6 {
    public e0.c a(String str) {
        this.e = str;
        try {
            new JSONObject(this.e);
            return this;
        } catch (JSONException unused) {
            throw new RuntimeException("Only JSON content is accepted");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|77|3|(1:5)(15:7|(1:9)|71|11|12|13|14|(2:21|(1:23)(2:26|(2:73|28)(1:32)))|33|(3:39|75|40)|44|(3:50|78|51)|(3:58|(4:61|(1:85)(3:82|65|86)|83|59)|80)|68|69)|6|71|11|12|13|14|(4:17|19|21|(0)(0))|33|(5:35|37|39|75|40)|44|(5:46|48|50|78|51)|(4:56|58|(1:59)|80)|68|69) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f5, code lost:
    
        com.kwai.network.a.nd.b("NetworkService", "commonRequest params failed.", r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:11:0x0026, B:13:0x002c, B:17:0x0034, B:19:0x003a, B:21:0x0042, B:23:0x004d, B:26:0x0053, B:28:0x005d, B:32:0x006e, B:31:0x0064, B:35:0x0075, B:37:0x007b, B:39:0x0083, B:40:0x0087, B:43:0x008c, B:46:0x0099, B:48:0x009f, B:50:0x00a7, B:51:0x00ab, B:54:0x00b0, B:56:0x00bb, B:58:0x00c1, B:59:0x00c9, B:61:0x00cf, B:63:0x00e1, B:65:0x00e7), top: B:71:0x0026, inners: #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053 A[Catch: Exception -> 0x0050, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:11:0x0026, B:13:0x002c, B:17:0x0034, B:19:0x003a, B:21:0x0042, B:23:0x004d, B:26:0x0053, B:28:0x005d, B:32:0x006e, B:31:0x0064, B:35:0x0075, B:37:0x007b, B:39:0x0083, B:40:0x0087, B:43:0x008c, B:46:0x0099, B:48:0x009f, B:50:0x00a7, B:51:0x00ab, B:54:0x00b0, B:56:0x00bb, B:58:0x00c1, B:59:0x00c9, B:61:0x00cf, B:63:0x00e1, B:65:0x00e7), top: B:71:0x0026, inners: #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:11:0x0026, B:13:0x002c, B:17:0x0034, B:19:0x003a, B:21:0x0042, B:23:0x004d, B:26:0x0053, B:28:0x005d, B:32:0x006e, B:31:0x0064, B:35:0x0075, B:37:0x007b, B:39:0x0083, B:40:0x0087, B:43:0x008c, B:46:0x0099, B:48:0x009f, B:50:0x00a7, B:51:0x00ab, B:54:0x00b0, B:56:0x00bb, B:58:0x00c1, B:59:0x00c9, B:61:0x00cf, B:63:0x00e1, B:65:0x00e7), top: B:71:0x0026, inners: #1, #2, #4 }] */
    @Override // com.kwai.network.a.e0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.n6.c():java.lang.String");
    }

    @Override // com.kwai.network.a.p6, com.kwai.network.a.e0.c
    @Nullable
    public List<String> a() {
        return s6.a;
    }
}
