package com.bytedance.sdk.component.adexpress.dynamic.animation.fxn;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class fxn extends hm {
    public fxn(View view, com.bytedance.sdk.component.adexpress.dynamic.hm.fxn fxnVar) {
        super(view, fxnVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.fxn.hm
    public List<ObjectAnimator> fxn() {
        float fJe = this.kg.je() / 100.0f;
        float fUd = this.kg.ud() / 100.0f;
        if ("reverse".equals(this.kg.xdg()) && this.kg.zu() <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            fUd = fJe;
            fJe = fUd;
        }
        this.gff.setAlpha(fJe);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.gff, "alpha", fJe, fUd).setDuration((int) (this.kg.hie() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(fxn(duration));
        return arrayList;
    }
}
