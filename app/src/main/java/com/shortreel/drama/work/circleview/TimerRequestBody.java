package com.shortreel.drama.work.circleview;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class TimerRequestBody {
    public int pos;
    public ReadTimerState state;
    public String type;

    public TimerRequestBody(String str, ReadTimerState readTimerState, int i) {
        this.type = str;
        this.state = readTimerState;
        this.pos = i;
    }
}
