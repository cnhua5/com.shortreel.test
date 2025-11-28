package com.bytedance.sdk.component.sg.kg;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.kg.fxn.bh;
import com.bytedance.sdk.component.kg.fxn.ckl;
import com.bytedance.sdk.component.kg.fxn.dgx;
import com.bytedance.sdk.component.kg.fxn.fxn;
import com.bytedance.sdk.component.kg.fxn.mvp;
import com.bytedance.sdk.component.kg.fxn.sg;
import com.bytedance.sdk.component.kg.fxn.zu;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class kg extends gff {
    public static final com.bytedance.sdk.component.kg.fxn.fxn fxn = new fxn.C0159fxn().fxn().kg();
    public static final com.bytedance.sdk.component.kg.fxn.fxn kg = new fxn.C0159fxn().kg();
    private boolean dgx;
    private com.bytedance.sdk.component.kg.fxn.fxn hie;
    private Map<String, String> mvp;

    public kg(dgx dgxVar) {
        super(dgxVar);
        this.hie = fxn;
        this.dgx = false;
        this.mvp = new HashMap();
    }

    public void fxn(boolean z) {
        this.dgx = z;
    }

    /* renamed from: com.bytedance.sdk.component.sg.kg.kg$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.component.kg.fxn.gff {
        final /* synthetic */ com.bytedance.sdk.component.sg.fxn.fxn fxn;

        public AnonymousClass1(com.bytedance.sdk.component.sg.fxn.fxn fxnVar) {
            fxnVar = fxnVar;
        }

        @Override // com.bytedance.sdk.component.kg.fxn.gff
        public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
            com.bytedance.sdk.component.sg.fxn.fxn fxnVar = fxnVar;
            if (fxnVar != null) {
                fxnVar.fxn(kg.this, iOException);
            }
        }

        @Override // com.bytedance.sdk.component.kg.fxn.gff
        public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, zu zuVar) throws IOException {
            String strKg;
            if (fxnVar != null) {
                HashMap map = new HashMap();
                if (zuVar != null) {
                    bh bhVarSg = zuVar.sg();
                    if (bhVarSg != null) {
                        for (int i = 0; i < bhVarSg.fxn(); i++) {
                            map.put(bhVarSg.fxn(i), bhVarSg.kg(i));
                        }
                    }
                    ckl cklVarBh = zuVar.bh();
                    if (cklVarBh == null) {
                        strKg = "";
                    } else {
                        strKg = cklVarBh.kg();
                    }
                    fxnVar.fxn(kg.this, new com.bytedance.sdk.component.sg.kg(zuVar.hm(), zuVar.gff(), zuVar.rb(), map, strKg, zuVar.kg(), zuVar.fxn()));
                }
            }
        }
    }

    public void fxn(com.bytedance.sdk.component.sg.fxn.fxn fxnVar) {
        try {
            mvp.fxn fxnVar2 = new mvp.fxn();
            if (this.dgx) {
                fxnVar2.kg(this.tw);
            } else {
                sg.fxn fxnVar3 = new sg.fxn();
                Uri uri = Uri.parse(this.tw);
                fxnVar3.fxn(uri.getScheme());
                fxnVar3.kg(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    fxnVar3.gff(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.mvp.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.mvp.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        fxnVar3.fxn(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                fxnVar2.fxn(fxnVar3.kg());
            }
            fxn(fxnVar2);
            fxnVar2.fxn(this.hie);
            fxnVar2.fxn((Object) gff());
            if (!TextUtils.isEmpty(this.rb)) {
                fxnVar2.fxn(this.rb);
            }
            int i = this.bh;
            if (i > 0) {
                fxnVar2.fxn(i);
            }
            this.gff.fxn(fxnVar2.fxn().kg()).fxn(new com.bytedance.sdk.component.kg.fxn.gff() { // from class: com.bytedance.sdk.component.sg.kg.kg.1
                final /* synthetic */ com.bytedance.sdk.component.sg.fxn.fxn fxn;

                public AnonymousClass1(com.bytedance.sdk.component.sg.fxn.fxn fxnVar4) {
                    fxnVar = fxnVar4;
                }

                @Override // com.bytedance.sdk.component.kg.fxn.gff
                public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, IOException iOException) {
                    com.bytedance.sdk.component.sg.fxn.fxn fxnVar4 = fxnVar;
                    if (fxnVar4 != null) {
                        fxnVar4.fxn(kg.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.kg.fxn.gff
                public void fxn(com.bytedance.sdk.component.kg.fxn.kg kgVar, zu zuVar) throws IOException {
                    String strKg;
                    if (fxnVar != null) {
                        HashMap map = new HashMap();
                        if (zuVar != null) {
                            bh bhVarSg = zuVar.sg();
                            if (bhVarSg != null) {
                                for (int i2 = 0; i2 < bhVarSg.fxn(); i2++) {
                                    map.put(bhVarSg.fxn(i2), bhVarSg.kg(i2));
                                }
                            }
                            ckl cklVarBh = zuVar.bh();
                            if (cklVarBh == null) {
                                strKg = "";
                            } else {
                                strKg = cklVarBh.kg();
                            }
                            fxnVar.fxn(kg.this, new com.bytedance.sdk.component.sg.kg(zuVar.hm(), zuVar.gff(), zuVar.rb(), map, strKg, zuVar.kg(), zuVar.fxn()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (fxnVar4 != null) {
                fxnVar4.fxn(this, new IOException(th.getMessage()));
            }
        }
    }

    public com.bytedance.sdk.component.sg.kg fxn() {
        try {
            mvp.fxn fxnVar = new mvp.fxn();
            if (this.dgx) {
                fxnVar.kg(this.tw);
            } else {
                sg.fxn fxnVar2 = new sg.fxn();
                Uri uri = Uri.parse(this.tw);
                fxnVar2.fxn(uri.getScheme());
                fxnVar2.kg(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    fxnVar2.gff(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.mvp.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.mvp.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        fxnVar2.fxn(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                fxnVar.fxn(fxnVar2.kg());
            }
            fxn(fxnVar);
            fxnVar.fxn(this.hie);
            fxnVar.fxn((Object) gff());
            zu zuVarKg = this.gff.fxn(fxnVar.fxn().kg()).kg();
            if (zuVarKg == null) {
                return null;
            }
            HashMap map = new HashMap();
            bh bhVarSg = zuVarKg.sg();
            if (bhVarSg != null) {
                for (int i = 0; i < bhVarSg.fxn(); i++) {
                    map.put(bhVarSg.fxn(i), bhVarSg.kg(i));
                }
            }
            ckl cklVarBh = zuVarKg.bh();
            return new com.bytedance.sdk.component.sg.kg(zuVarKg.hm(), zuVarKg.gff(), zuVarKg.rb(), map, cklVarBh != null ? cklVarBh.kg() : "", zuVarKg.kg(), zuVarKg.fxn());
        } catch (Throwable unused) {
            return null;
        }
    }
}
