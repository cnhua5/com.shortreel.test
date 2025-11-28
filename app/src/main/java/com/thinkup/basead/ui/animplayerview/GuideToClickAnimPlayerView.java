package com.thinkup.basead.ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.ui.GuideToClickView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.List;

/* loaded from: classes7.dex */
public class GuideToClickAnimPlayerView extends BaseAnimPlayerView {
    private GuideToClickView m0;

    public GuideToClickAnimPlayerView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView, com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void init(ooo oooVar, oom oomVar, boolean z, List<Bitmap> list, oo ooVar) {
        Bitmap bitmap;
        super.init(oooVar, oomVar, z, list, ooVar);
        Context applicationContext = getContext().getApplicationContext();
        on();
        GuideToClickView guideToClickView = new GuideToClickView(applicationContext);
        this.m0 = guideToClickView;
        addView(guideToClickView, -1, -1);
        List<Bitmap> list2 = this.o0;
        if (list2 == null || list2.size() <= 0 || (bitmap = this.o0.get(0)) == null || bitmap.isRecycled()) {
            return;
        }
        this.m0.setFingerImageResource(bitmap);
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void m() {
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void n() {
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void o() {
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void o0() {
    }

    public GuideToClickAnimPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void o(Context context) {
        Bitmap bitmap;
        on();
        GuideToClickView guideToClickView = new GuideToClickView(context);
        this.m0 = guideToClickView;
        addView(guideToClickView, -1, -1);
        List<Bitmap> list = this.o0;
        if (list == null || list.size() <= 0 || (bitmap = this.o0.get(0)) == null || bitmap.isRecycled()) {
            return;
        }
        this.m0.setFingerImageResource(bitmap);
    }

    public GuideToClickAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
