package com.shortreel.drama.work.circleview;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class RewardDialogEvent {
    public int dialogShow;
    public String reward;

    public RewardDialogEvent(String str) {
        this.reward = str;
    }

    public RewardDialogEvent(int i) {
        this.dialogShow = i;
    }
}
