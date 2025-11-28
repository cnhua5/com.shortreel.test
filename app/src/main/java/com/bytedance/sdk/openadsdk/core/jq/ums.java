package com.bytedance.sdk.openadsdk.core.jq;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class ums extends com.bytedance.sdk.component.adexpress.kg.fxn<fxn> {
    private final com.bytedance.sdk.component.adexpress.kg.rlu bh;
    AtomicBoolean fxn = new AtomicBoolean(false);
    private final View gff;
    private com.bytedance.sdk.component.adexpress.kg.gff hm;
    private fxn kg;
    private com.bytedance.sdk.component.adexpress.kg.sg rb;

    public ums(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.kg.rlu rluVar) {
        this.gff = view;
        this.bh = rluVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg() {
        if (this.fxn.get()) {
            return;
        }
        com.bytedance.sdk.component.adexpress.kg.gff gffVar = this.hm;
        if (gffVar == null || !gffVar.fxn((dx) this.gff, 0)) {
            this.rb.fxn(107, "backup false");
            return;
        }
        this.bh.rb().sg();
        fxn fxnVar = (fxn) this.gff.findViewWithTag("tt_express_backup_fl_tag_26");
        this.kg = fxnVar;
        if (fxnVar == null) {
            this.rb.fxn(107, "backupview is null");
            return;
        }
        com.bytedance.sdk.component.adexpress.kg.zu zuVar = new com.bytedance.sdk.component.adexpress.kg.zu();
        fxn fxnVar2 = this.kg;
        float realWidth = fxnVar2 == null ? 0.0f : fxnVar2.getRealWidth();
        fxn fxnVar3 = this.kg;
        float realHeight = fxnVar3 != null ? fxnVar3.getRealHeight() : 0.0f;
        zuVar.fxn(true);
        zuVar.fxn(realWidth);
        zuVar.kg(realHeight);
        this.rb.fxn(this.kg, zuVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public void fxn(com.bytedance.sdk.component.adexpress.kg.sg sgVar) {
        this.rb = sgVar;
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.ums.1
            @Override // java.lang.Runnable
            public void run() {
                ums.this.kg();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public fxn rb() {
        return this.kg;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.fxn
    public void fxn(com.bytedance.sdk.component.adexpress.kg.gff gffVar) {
        this.hm = gffVar;
    }
}
