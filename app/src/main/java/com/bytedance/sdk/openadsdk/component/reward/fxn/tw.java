package com.bytedance.sdk.openadsdk.component.reward.fxn;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class tw {
    public static int fxn = 0;
    public static int gff = 2;
    public static int kg = 1;
    private final boolean hm;

    @Nullable
    private jq rb;

    public tw(fxn fxnVar, jz jzVar) {
        this.hm = jzVar.hz();
        this.rb = ggo.bh(jzVar) ? new sg(fxnVar) : new jq(fxnVar);
    }

    public void bh() {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.fxn();
        }
    }

    public com.bytedance.sdk.openadsdk.dx.tw fxn() {
        return null;
    }

    public com.bytedance.sdk.openadsdk.mvp.rb gff() {
        return null;
    }

    public boolean hie() {
        jq jqVar = this.rb;
        if (jqVar != null) {
            return jqVar.ckl();
        }
        return false;
    }

    public void hm() {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.hm();
        }
    }

    public void jq() throws JSONException {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.gff();
        }
    }

    public boolean kg() {
        return false;
    }

    public void rb() {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.jq();
        }
    }

    public void sg() throws JSONException {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.rb();
        }
    }

    public void tw() {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.zu();
        }
    }

    public boolean fxn(int i) {
        jq jqVar = this.rb;
        if (jqVar != null) {
            return jqVar.hie();
        }
        return false;
    }

    public void gff(int i) {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.fxn(i);
        }
    }

    public void kg(int i) {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.fxn(i);
        }
    }

    public void hm(int i) {
        jq jqVar;
        if (i == gff || (jqVar = this.rb) == null) {
            return;
        }
        jqVar.bh();
    }

    public boolean rb(int i) {
        jq jqVar;
        if (i != kg || (jqVar = this.rb) == null) {
            return false;
        }
        return jqVar.rlu();
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.rb rbVar) {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.fxn(rbVar);
        }
    }

    public void kg(boolean z) {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.gff(z);
        }
    }

    public void fxn(boolean z) {
        jq jqVar = this.rb;
        if (jqVar != null) {
            jqVar.kg(z);
        }
    }
}
