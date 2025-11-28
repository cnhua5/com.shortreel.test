package com.bytedance.sdk.openadsdk.core.gff;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.openadsdk.core.jq.tw;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.xdg;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class fxn extends kg {
    private boolean fxn;
    private boolean gff;
    private boolean ij;
    private WeakReference<InterfaceC0189fxn> ils;
    private boolean kg;
    private int yws;

    /* renamed from: com.bytedance.sdk.openadsdk.core.gff.fxn$fxn */
    public interface InterfaceC0189fxn {
        long getVideoProgress();
    }

    public fxn(@NonNull Context context, @NonNull jz jzVar, @NonNull String str, int i) {
        super(context, jzVar, str, i);
        this.fxn = true;
        this.kg = false;
        this.gff = false;
        this.ij = false;
    }

    private boolean jq() {
        jz jzVar = ((kg) this).bh;
        if (jzVar == null || tw()) {
            return false;
        }
        if (jzVar.pfi() != 5 && jzVar.pfi() != 15) {
            return false;
        }
        if (this.yws == 0) {
            this.yws = jzVar.md();
        }
        kg();
        fxn();
        gff();
        if (this.yws == 5 && sg() && fxn() && !kg() && !gff()) {
            return false;
        }
        int i = this.yws;
        return i == 1 || i == 2 || i == 5;
    }

    private boolean sg() {
        jz jzVar = ((kg) this).bh;
        return jz.rb(jzVar) && jzVar.ncz() == 1;
    }

    private boolean tw() {
        return this instanceof tw;
    }

    public void fxn(boolean z) {
        this.fxn = z;
    }

    public boolean gff() {
        return false;
    }

    public void hm(boolean z) {
        this.ij = z;
    }

    public boolean kg() {
        return false;
    }

    private boolean gff(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.rlu.kg.bh) || view.getId() == xdg.zc || view.getId() == xdg.wc || view.getId() == xdg.zk || view.getId() == xdg.ei || view.getId() == xdg.kee || view.getId() == 520093726 || view.getId() == xdg.jg) {
            return true;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                if (gff(viewGroup.getChildAt(i))) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:290:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0384  */
    /* JADX WARN: Type inference failed for: r0v21, types: [android.content.Context] */
    @Override // com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(android.view.View r27, float r28, float r29, float r30, float r31, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.gff.gff.fxn> r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.gff.fxn.fxn(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    public void kg(boolean z) {
        this.kg = z;
    }

    private String kg(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void gff(boolean z) {
        this.gff = z;
    }

    public boolean fxn() {
        jz jzVar = ((kg) this).bh;
        if (jzVar == null) {
            return true;
        }
        int iKg = rmu.hm().kg(jzVar.xs());
        int iGff = je.gff(rmu.fxn());
        if (iKg == 1) {
            return qhf.hm(iGff);
        }
        if (iKg == 2) {
            return qhf.rb(iGff) || qhf.hm(iGff) || qhf.bh(iGff);
        }
        if (iKg != 3) {
            return iKg != 5 || qhf.hm(iGff) || qhf.bh(iGff);
        }
        return false;
    }

    public void fxn(InterfaceC0189fxn interfaceC0189fxn) {
        this.ils = new WeakReference<>(interfaceC0189fxn);
    }
}
