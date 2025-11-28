package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.ggo;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public abstract class fxn extends com.bytedance.sdk.openadsdk.core.bh.gff {
    protected String bh;
    protected boolean dgx;
    private com.bytedance.sdk.openadsdk.hm.sg fxn;
    protected com.bytedance.sdk.openadsdk.core.model.jz gff;
    protected boolean hie;
    protected com.bytedance.sdk.openadsdk.gff.gff hm;
    protected int jq;
    protected Context kg;
    protected String mvp;
    protected TTDislikeDialogAbstract rb;

    /* renamed from: sg, reason: collision with root package name */
    protected int f20122sg;
    protected int tw;

    public fxn(@NonNull Context context) {
        super(context);
        this.bh = "embeded_ad";
        this.hie = true;
        this.dgx = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void fxn() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.rb;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.gff.gff gffVar = this.hm;
        if (gffVar != null) {
            gffVar.fxn();
        } else {
            TTDelegateActivity.fxn(this.gff, (String) null);
        }
    }

    public abstract void fxn(View view, int i, com.bytedance.sdk.openadsdk.core.model.xdg xdgVar);

    public String getDescription() {
        return !TextUtils.isEmpty(this.gff.ta()) ? this.gff.ta() : !TextUtils.isEmpty(this.gff.ctw()) ? this.gff.ctw() : "";
    }

    public String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.gff;
        return jzVar == null ? "" : (jzVar.bz() == null || TextUtils.isEmpty(this.gff.bz().kg())) ? !TextUtils.isEmpty(this.gff.qx()) ? this.gff.qx() : "" : this.gff.bz().kg();
    }

    public float getRealHeight() {
        return wc.gff(this.kg, this.tw);
    }

    public float getRealWidth() {
        return wc.gff(this.kg, this.f20122sg);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        return (this.gff.bz() == null || TextUtils.isEmpty(this.gff.bz().kg())) ? !TextUtils.isEmpty(this.gff.qx()) ? this.gff.qx() : !TextUtils.isEmpty(this.gff.ta()) ? this.gff.ta() : "" : this.gff.bz().kg();
    }

    public com.bytedance.sdk.openadsdk.core.rlu.kg.bh getVideoView() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar;
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.gff;
        if (jzVar != null && this.kg != null) {
            if (com.bytedance.sdk.openadsdk.core.model.jz.rb(jzVar)) {
                try {
                    bhVar = new com.bytedance.sdk.openadsdk.core.rlu.kg.bh(this.kg, this.gff, this.bh, true, false, this.fxn);
                    bhVar.setVideoCacheUrl(this.mvp);
                    bhVar.setControllerStatusCallBack(new bh.kg() { // from class: com.bytedance.sdk.openadsdk.core.jq.fxn.2
                        @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.kg
                        public void fxn(boolean z, long j, long j2, long j3, boolean z2) {
                        }
                    });
                    bhVar.setIsAutoPlay(this.hie);
                    bhVar.fxn(this.dgx, "bannerGetVideoView");
                } catch (Throwable unused) {
                }
                if (!com.bytedance.sdk.openadsdk.core.model.jz.rb(this.gff) && bhVar != null && bhVar.fxn(0L, true, false)) {
                    return bhVar;
                }
            } else {
                bhVar = null;
                if (!com.bytedance.sdk.openadsdk.core.model.jz.rb(this.gff)) {
                }
            }
        }
        return null;
    }

    public void setDislikeInner(ggo ggoVar) {
        if (ggoVar instanceof com.bytedance.sdk.openadsdk.gff.gff) {
            this.hm = (com.bytedance.sdk.openadsdk.gff.gff) ggoVar;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar;
        if (tTDislikeDialogAbstract != null && (jzVar = this.gff) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(jzVar.yup(), this.gff.au());
        }
        this.rb = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public fxn(@NonNull Context context, String str) {
        super(context);
        this.bh = "embeded_ad";
        this.hie = true;
        this.dgx = true;
        this.mvp = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void fxn(View view, boolean z) {
        com.bytedance.sdk.openadsdk.core.gff.kg kgVar;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.kg;
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.gff;
            String str = this.bh;
            kgVar = new com.bytedance.sdk.openadsdk.core.gff.fxn(context, jzVar, str, qhf.fxn(str));
        } else {
            Context context2 = this.kg;
            com.bytedance.sdk.openadsdk.core.model.jz jzVar2 = this.gff;
            String str2 = this.bh;
            kgVar = new com.bytedance.sdk.openadsdk.core.gff.kg(context2, jzVar2, str2, qhf.fxn(str2));
        }
        view.setOnTouchListener(kgVar);
        view.setOnClickListener(kgVar);
        kgVar.fxn(new kg() { // from class: com.bytedance.sdk.openadsdk.core.jq.fxn.1
            @Override // com.bytedance.sdk.openadsdk.core.jq.kg
            public void fxn(View view2, int i, com.bytedance.sdk.openadsdk.core.model.xdg xdgVar) {
                fxn.this.fxn(view2, i, xdgVar);
            }
        });
    }

    public void fxn(int i) {
        this.dgx = com.bytedance.sdk.openadsdk.core.rmu.hm().kg(String.valueOf(this.jq));
        int iKg = com.bytedance.sdk.openadsdk.core.rmu.hm().kg(i);
        if (3 == iKg) {
            this.hie = false;
            return;
        }
        int iGff = com.bytedance.sdk.component.utils.je.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        if (1 != iKg || !qhf.hm(iGff)) {
            if (2 == iKg) {
                if (qhf.rb(iGff) || qhf.hm(iGff) || qhf.bh(iGff)) {
                    this.hie = true;
                    return;
                }
                return;
            }
            if (5 != iKg) {
                return;
            }
            if (!qhf.hm(iGff) && !qhf.bh(iGff)) {
                return;
            }
        }
        this.hie = true;
    }

    public void fxn(View view) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.gff;
        if (jzVar == null || jzVar.zc() == null || view == null) {
            return;
        }
        fxn(view, this.gff.ncz() == 1 && this.hie);
    }
}
