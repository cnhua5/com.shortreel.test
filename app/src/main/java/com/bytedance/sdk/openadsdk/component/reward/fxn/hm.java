package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.model.jz;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm {
    com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh fxn;
    private final String gff;
    private boolean hm;
    private final jz kg;
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn rb;

    public interface fxn {
        void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3);

        void fxn(String str, JSONObject jSONObject);
    }

    public hm(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.rb = fxnVar;
        this.kg = fxnVar.kg;
        this.gff = fxnVar.rb;
    }

    private void hm() {
        if (!com.bytedance.sdk.openadsdk.multipro.kg.gff() && this.kg.lu() == 4) {
            this.fxn = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this.rb.kee, this.gff);
        }
        if (this.fxn == null) {
            this.fxn = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this.rb.zk, this.gff);
        }
    }

    public void fxn() {
        if (this.hm) {
            return;
        }
        this.hm = true;
        hm();
    }

    public com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh gff() {
        return this.fxn;
    }

    public void kg() {
        com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh bhVar = this.fxn;
        if (bhVar != null) {
            bhVar.gff(this.kg);
        }
    }

    public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, int i, int i2, int i3, fxn fxnVar) {
        if (this.fxn != null) {
            int id = view.getId();
            if (id == com.bytedance.sdk.openadsdk.utils.xdg.rb) {
                fxnVar.fxn("click_play_star_level", null);
                return;
            }
            if (id == com.bytedance.sdk.openadsdk.utils.xdg.hm) {
                fxnVar.fxn("click_play_star_nums", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.xdg.gff) {
                fxnVar.fxn("click_play_source", null);
                return;
            } else {
                if (id == com.bytedance.sdk.openadsdk.utils.xdg.kg) {
                    fxnVar.fxn("click_play_logo", null);
                    return;
                }
                return;
            }
        }
        fxnVar.fxn(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }
}
