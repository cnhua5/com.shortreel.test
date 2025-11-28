package com.bytedance.adsdk.fxn.kg;

import com.bytedance.adsdk.fxn.kg.gff.fxn.bh;
import com.bytedance.adsdk.fxn.kg.gff.fxn.gff;
import com.bytedance.adsdk.fxn.kg.gff.fxn.hie;
import com.bytedance.adsdk.fxn.kg.gff.fxn.hm;
import com.bytedance.adsdk.fxn.kg.gff.fxn.jq;
import com.bytedance.adsdk.fxn.kg.gff.fxn.kg;
import com.bytedance.adsdk.fxn.kg.gff.fxn.rb;
import com.bytedance.adsdk.fxn.kg.gff.fxn.sg;
import com.bytedance.adsdk.fxn.kg.gff.fxn.tw;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn {
    private static final com.bytedance.adsdk.fxn.kg.gff.fxn fxn;
    private com.bytedance.adsdk.fxn.kg.kg.fxn gff;
    private Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> hm = new LinkedList();
    private final com.bytedance.adsdk.fxn.kg.gff.fxn kg;
    private String rb;

    static {
        int i = 8;
        bh[] bhVarArr = {new hie(), new hm(), new jq(), new kg(), new rb(), new com.bytedance.adsdk.fxn.kg.gff.fxn.fxn(), new sg(), new gff(), new tw()};
        final com.bytedance.adsdk.fxn.kg.gff.fxn fxnVar = new com.bytedance.adsdk.fxn.kg.gff.fxn() { // from class: com.bytedance.adsdk.fxn.kg.fxn.1
            @Override // com.bytedance.adsdk.fxn.kg.gff.fxn
            public int fxn(String str, int i2, Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> deque) {
                return i2;
            }
        };
        while (i >= 0) {
            final bh bhVar = bhVarArr[i];
            i--;
            fxnVar = new com.bytedance.adsdk.fxn.kg.gff.fxn() { // from class: com.bytedance.adsdk.fxn.kg.fxn.2
                @Override // com.bytedance.adsdk.fxn.kg.gff.fxn
                public int fxn(String str, int i2, Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> deque) {
                    return bhVar.fxn(str, i2, deque, fxnVar);
                }
            };
        }
        fxn = fxnVar;
    }

    private fxn(String str, com.bytedance.adsdk.fxn.kg.gff.fxn fxnVar) {
        this.kg = fxnVar;
        this.rb = str;
        try {
            fxn();
        } catch (Exception e) {
            throw new com.bytedance.adsdk.fxn.fxn.kg(str, e);
        }
    }

    public static fxn fxn(String str) {
        return new fxn(str, fxn);
    }

    private void fxn() {
        int length = this.rb.length();
        int i = 0;
        while (i < length) {
            int iFxn = this.kg.fxn(this.rb, i, this.hm);
            if (iFxn == i) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.rb.substring(0, i));
            }
            i = iFxn;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.fxn.kg.kg.fxn fxnVarPollFirst = this.hm.pollFirst();
            if (fxnVarPollFirst == null) {
                this.gff = com.bytedance.adsdk.fxn.kg.rb.kg.fxn(arrayList, this.rb, i);
                this.hm = null;
                return;
            }
            arrayList.add(0, fxnVarPollFirst);
        }
    }

    public <T> T fxn(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) fxn(map);
    }

    public <T> T fxn(Map<String, JSONObject> map) {
        return (T) this.gff.fxn(map);
    }
}
