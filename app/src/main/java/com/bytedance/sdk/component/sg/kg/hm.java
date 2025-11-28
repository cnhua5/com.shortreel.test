package com.bytedance.sdk.component.sg.kg;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.kg.fxn.bh;
import com.bytedance.sdk.component.kg.fxn.ckl;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.jq;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.rlu;
import com.bytedance.sdk.component.kg.fxn.zu;
import com.thinkup.expressad.foundation.on.o;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class hm extends gff {
    rlu fxn;

    public hm(dgx dgxVar) {
        super(dgxVar);
        this.fxn = null;
    }

    private byte[] rb(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(str.getBytes(o.moo0));
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (byteArrayOutputStream == null) {
                        throw th;
                    }
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException unused5) {
                        throw th;
                    }
                }
            } catch (IOException unused6) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused7) {
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused8) {
        }
        return byteArray;
    }

    public void hm(String str) {
        if (TextUtils.isEmpty(str)) {
            str = JsonUtils.EMPTY_JSON;
        }
        this.fxn = rlu.fxn(jq.fxn("application/json; charset=utf-8"), str);
    }

    public void fxn(JSONObject jSONObject) {
        String string;
        if (jSONObject != null) {
            string = jSONObject.toString();
        } else {
            string = JsonUtils.EMPTY_JSON;
        }
        this.fxn = rlu.fxn(jq.fxn("application/json; charset=utf-8"), string);
    }

    public void fxn(String str, byte[] bArr) {
        this.fxn = rlu.fxn(jq.fxn(str), bArr);
    }

    public void fxn(final com.bytedance.sdk.component.sg.fxn.fxn fxnVar) {
        try {
            mvp.fxn fxnVar2 = new mvp.fxn();
            if (TextUtils.isEmpty(this.tw)) {
                fxnVar.fxn(this, new IOException("Url is Empty"));
                return;
            }
            if (!TextUtils.isEmpty(this.rb)) {
                fxnVar2.fxn(this.rb);
            }
            int i = this.bh;
            if (i > 0) {
                fxnVar2.fxn(i);
            }
            fxnVar2.kg(this.tw);
            if (this.fxn == null) {
                if (fxnVar != null) {
                    fxnVar.fxn(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                fxn(fxnVar2);
                fxnVar2.fxn((Object) gff());
                this.gff.fxn(fxnVar2.fxn(this.fxn).kg()).fxn(new com.bytedance.sdk.component.kg.fxn.gff() { // from class: com.bytedance.sdk.component.sg.kg.hm.1
                    @Override // com.bytedance.sdk.component.kg.fxn.gff
                    public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
                        com.bytedance.sdk.component.sg.fxn.fxn fxnVar3 = fxnVar;
                        if (fxnVar3 != null) {
                            fxnVar3.fxn(hm.this, iOException);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
                    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.sdk.component.kg.fxn.bh] */
                    /* JADX WARN: Type inference failed for: r13v6, types: [com.bytedance.sdk.component.sg.fxn.fxn] */
                    /* JADX WARN: Type inference failed for: r2v0 */
                    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.sdk.component.sg.kg] */
                    /* JADX WARN: Type inference failed for: r2v11 */
                    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
                    /* JADX WARN: Type inference failed for: r2v14 */
                    /* JADX WARN: Type inference failed for: r2v15 */
                    /* JADX WARN: Type inference failed for: r2v16 */
                    /* JADX WARN: Type inference failed for: r2v17 */
                    /* JADX WARN: Type inference failed for: r2v18 */
                    /* JADX WARN: Type inference failed for: r2v5 */
                    /* JADX WARN: Type inference failed for: r2v9, types: [com.bytedance.sdk.component.sg.kg] */
                    @Override // com.bytedance.sdk.component.kg.fxn.gff
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void fxn(com.bytedance.sdk.component.kg.fxn.kg r13, com.bytedance.sdk.component.kg.fxn.zu r14) throws java.io.IOException {
                        /*
                            Method dump skipped, instructions count: 307
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.sg.kg.hm.AnonymousClass1.fxn(com.bytedance.sdk.component.kg.fxn.kg, com.bytedance.sdk.component.kg.fxn.zu):void");
                    }
                });
            }
        } catch (Throwable th) {
            fxnVar.fxn(this, new IOException(th.getMessage()));
        }
    }

    public com.bytedance.sdk.component.sg.kg fxn() {
        com.bytedance.sdk.component.sg.kg kgVar;
        try {
            mvp.fxn fxnVar = new mvp.fxn();
            if (TextUtils.isEmpty(this.tw)) {
                return new com.bytedance.sdk.component.sg.kg(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            fxnVar.kg(this.tw);
            if (this.fxn == null) {
                return new com.bytedance.sdk.component.sg.kg(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            fxn(fxnVar);
            fxnVar.fxn((Object) gff());
            zu zuVarKg = this.gff.fxn(fxnVar.fxn(this.fxn).kg()).kg();
            if (zuVarKg == null) {
                return null;
            }
            HashMap map = new HashMap();
            bh bhVarSg = zuVarKg.sg();
            if (bhVarSg != null) {
                for (int i = 0; i < bhVarSg.fxn(); i++) {
                    String strFxn = bhVarSg.fxn(i);
                    String strKg = bhVarSg.kg(i);
                    map.put(strFxn, strKg);
                    if (strFxn != null && strFxn.equalsIgnoreCase("content-type")) {
                        map.put("content-type", strKg == null ? "" : strKg.toLowerCase());
                    }
                }
            }
            ckl cklVarBh = zuVarKg.bh();
            if (com.bytedance.sdk.component.sg.gff.fxn.fxn(map)) {
                byte[] bArrHm = cklVarBh.hm();
                kgVar = new com.bytedance.sdk.component.sg.kg(zuVarKg.hm(), zuVarKg.gff(), zuVarKg.rb(), map, null, zuVarKg.kg(), zuVarKg.fxn());
                kgVar.fxn(bArrHm);
            } else if (this.jq) {
                byte[] bArrHm2 = cklVarBh.hm();
                kgVar = new com.bytedance.sdk.component.sg.kg(zuVarKg.hm(), zuVarKg.gff(), zuVarKg.rb(), map, new String(bArrHm2, fxn(fxn(cklVarBh))), zuVarKg.kg(), zuVarKg.fxn());
                kgVar.fxn(bArrHm2);
            } else if (cklVarBh != null) {
                kgVar = new com.bytedance.sdk.component.sg.kg(zuVarKg.hm(), zuVarKg.gff(), zuVarKg.rb(), map, cklVarBh.kg(), zuVarKg.kg(), zuVarKg.fxn());
            } else {
                throw new IOException(zuVarKg.rb());
            }
            fxn(kgVar, zuVarKg);
            return kgVar;
        } catch (Throwable th) {
            return new com.bytedance.sdk.component.sg.kg(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    public void fxn(String str, boolean z) {
        if (z) {
            fxn("application/json; charset=utf-8", rb(str));
            kg("Content-Encoding", "gzip");
        } else {
            hm(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset fxn(jq jqVar) {
        try {
            return jqVar != null ? jqVar.fxn(com.bytedance.sdk.component.kg.fxn.kg.jq.fxn) : com.bytedance.sdk.component.kg.fxn.kg.jq.fxn;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.kg.fxn.kg.jq.fxn;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public jq fxn(ckl cklVar) {
        try {
            return cklVar.rb();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.component.sg.kg kgVar, zu zuVar) {
        if (kgVar == null || zuVar == null) {
            return;
        }
        kgVar.fxn(zuVar.tw());
    }
}
