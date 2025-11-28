package com.bytedance.adsdk.fxn.kg.kg.fxn;

import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class sg implements com.bytedance.adsdk.fxn.kg.kg.fxn {
    private final Object fxn;

    public sg(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.fxn = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.fxn = Boolean.FALSE;
        } else {
            if (!str.equalsIgnoreCase(AbstractJsonLexerKt.NULL)) {
                throw new IllegalArgumentException();
            }
            this.fxn = null;
        }
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public Object fxn(Map<String, JSONObject> map) {
        return this.fxn;
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public String kg() {
        Object obj = this.fxn;
        return obj != null ? obj.toString() : "NULL";
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.fxn + "]";
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public com.bytedance.adsdk.fxn.kg.hm.rb fxn() {
        return com.bytedance.adsdk.fxn.kg.hm.bh.CONSTANT;
    }
}
