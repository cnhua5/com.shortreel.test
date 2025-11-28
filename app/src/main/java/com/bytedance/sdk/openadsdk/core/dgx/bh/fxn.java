package com.bytedance.sdk.openadsdk.core.dgx.bh;

import com.bytedance.adsdk.ugeno.core.je;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn extends rlu {
    private JSONObject fxn;
    private float gff;
    private float hm;
    private je kg;
    private boolean rb;

    /* renamed from: com.bytedance.sdk.openadsdk.core.dgx.bh.fxn$fxn, reason: collision with other inner class name */
    public static class C0180fxn extends rlu.fxn {
        private JSONObject fxn;
        private float gff;
        private float hm;
        private je kg;
        private boolean rb;

        public C0180fxn bh(boolean z) {
            this.rb = z;
            return this;
        }

        public C0180fxn kg(float f) {
            this.hm = f;
            return this;
        }

        public C0180fxn fxn(JSONObject jSONObject) {
            this.fxn = jSONObject;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.rlu.fxn
        /* renamed from: kg, reason: merged with bridge method [inline-methods] */
        public fxn fxn() {
            return new fxn(this);
        }

        public C0180fxn fxn(je jeVar) {
            this.kg = jeVar;
            return this;
        }

        public C0180fxn fxn(float f) {
            this.gff = f;
            return this;
        }
    }

    public fxn(C0180fxn c0180fxn) {
        super(c0180fxn);
        this.fxn = c0180fxn.fxn;
        this.kg = c0180fxn.kg;
        this.gff = c0180fxn.gff;
        this.hm = c0180fxn.hm;
        this.rb = c0180fxn.rb;
    }

    public float ax() {
        return this.hm;
    }

    public JSONObject ci() {
        return this.fxn;
    }

    public float ggo() {
        return this.gff;
    }

    public boolean ils() {
        return this.rb;
    }

    public je rz() {
        return this.kg;
    }
}
