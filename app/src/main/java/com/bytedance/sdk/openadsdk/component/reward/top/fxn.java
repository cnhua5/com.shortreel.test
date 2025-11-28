package com.bytedance.sdk.openadsdk.component.reward.top;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public interface fxn<T extends View> {
    void clickSkip();

    void clickSound(String str);

    View getCloseButton();

    void setListener(kg kgVar);

    void setShowDislike(boolean z);

    void setShowEndCardNextAd(boolean z, jz jzVar);

    void setShowPlayableNextAd(boolean z, jz jzVar);

    void setShowSkip(boolean z);

    void setShowSound(boolean z);

    void setSkipEnable(boolean z);

    void setSkipInvisiable();

    void setSkipText(CharSequence charSequence);

    void setSoundMute(boolean z);

    void setTime(CharSequence charSequence, CharSequence charSequence2);

    void showCloseButton();

    void showCountDownText();

    void showSkipButton();
}
