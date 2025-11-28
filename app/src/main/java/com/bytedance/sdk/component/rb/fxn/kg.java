package com.bytedance.sdk.component.rb.fxn;

import com.bytedance.sdk.component.rb.jq;
import com.bytedance.sdk.component.rb.mvp;
import com.bytedance.sdk.component.utils.xdg;
import java.security.NoSuchAlgorithmException;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class kg {
    public static mvp fxn() {
        return new mvp() { // from class: com.bytedance.sdk.component.rb.fxn.kg.1
            private WeakHashMap<String, String> fxn = new WeakHashMap<>();

            @Override // com.bytedance.sdk.component.rb.mvp
            public String fxn(jq jqVar) {
                return fxn(jqVar.fxn() + "#width=" + jqVar.kg() + "#height=" + jqVar.gff() + "#scaletype=" + jqVar.hm() + "#bitmapConfig=" + jqVar.rb());
            }

            @Override // com.bytedance.sdk.component.rb.mvp
            public String kg(jq jqVar) {
                return fxn(jqVar.fxn());
            }

            private String fxn(String str) throws NoSuchAlgorithmException {
                String str2 = this.fxn.get(str);
                if (str2 != null) {
                    return str2;
                }
                String strFxn = xdg.fxn(str);
                this.fxn.put(str, strFxn);
                return strFxn;
            }
        };
    }
}
