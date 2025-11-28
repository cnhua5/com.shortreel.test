package com.shortreel.drama.work.bxm;

import android.app.Activity;
import com.shortreel.base.util.Popup.CommonCenterPopupView;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public class LoadAdDialog extends CommonCenterPopupView {
    public LoadAdDialog(Activity activity) {
        super(activity);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_reward_video_toast;
    }
}
