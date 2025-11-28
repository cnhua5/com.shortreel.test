package com.thinkup.basead.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class FeedbackTextView extends AutoResizeTextView {
    public FeedbackTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackgroundResource(o0o.o(context, "myoffer_bg_feedback_textview", mn.n));
    }

    private void o(Context context) {
        setBackgroundResource(o0o.o(context, "myoffer_bg_feedback_textview", mn.n));
    }
}
