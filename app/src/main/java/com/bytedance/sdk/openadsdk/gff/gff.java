package com.bytedance.sdk.openadsdk.gff;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.gff.hm;
import com.bytedance.sdk.openadsdk.gff.mvp;
import java.util.List;

/* loaded from: classes4.dex */
public class gff implements ggo {
    public mvp fxn;
    private hm gff;
    private boolean hm;
    private final Context kg;
    private ggo.fxn rb;

    public gff(Context context, String str, List<FilterWord> list, String str2, jz jzVar) {
        this.kg = context;
        fxn(str, list, str2, jzVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm() {
        Context context = this.kg;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.fxn.isShowing()) {
            return;
        }
        this.fxn.show();
    }

    private void fxn(String str, List<FilterWord> list, String str2, jz jzVar) {
        this.gff = new hm(this.kg, str, list);
        mvp mvpVar = new mvp(this.kg, this.gff.getDislikeManager());
        this.fxn = mvpVar;
        mvpVar.fxn(str2, jzVar);
        this.fxn.fxn(new mvp.fxn() { // from class: com.bytedance.sdk.openadsdk.gff.gff.1
            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void fxn() {
            }

            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void gff() {
                gff.this.fxn();
            }

            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void kg() {
                gff.this.fxn();
            }

            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void fxn(int i, FilterWord filterWord, String str3) {
                gff.this.gff.onSuggestionSubmit(str3);
                gff.this.fxn();
            }
        });
        this.gff.fxn(new hm.fxn() { // from class: com.bytedance.sdk.openadsdk.gff.gff.2
            @Override // com.bytedance.sdk.openadsdk.gff.hm.fxn
            public void fxn() {
                gff.this.fxn(true);
                if (gff.this.gff != null && gff.this.gff.isShowing()) {
                    gff.this.gff.hide();
                }
                gff.this.hm();
            }

            @Override // com.bytedance.sdk.openadsdk.gff.hm.fxn
            public void kg() {
                try {
                    if (gff.this.rb != null) {
                        gff.this.rb.fxn();
                    }
                } catch (Throwable th) {
                    dx.fxn("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.gff.hm.fxn
            public void fxn(int i, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && gff.this.rb != null) {
                        gff.this.rb.fxn(i, filterWord.getName());
                    }
                    filterWord.getName();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public boolean gff() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ggo
    public void kg() {
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.destroy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ggo
    public void fxn() {
        Context context = this.kg;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.gff.isShowing()) {
            return;
        }
        this.gff.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ggo
    public void fxn(ggo.fxn fxnVar) {
        this.rb = fxnVar;
    }

    public void fxn(String str) {
        hm hmVar = this.gff;
        if (hmVar != null) {
            hmVar.fxn(str);
        }
    }

    public void fxn(boolean z) {
        this.hm = z;
    }
}
