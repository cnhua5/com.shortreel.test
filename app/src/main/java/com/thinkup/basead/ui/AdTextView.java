package com.thinkup.basead.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class AdTextView extends TextView {
    public AdTextView(Context context) {
        super(context);
        o(context);
    }

    private void o(Context context) {
        setBackgroundResource(o0o.o(context, "myoffer_bg_banner_ad_choice", mn.n));
        setTextColor(-1);
        setText(context.getResources().getString(o0o.o(context, "basead_ad_text", "string")));
        setTextSize(8.0f);
        setGravity(17);
        setPadding(o0o.o(context, 3.0f), 0, o0o.o(context, 3.0f), 0);
    }

    public AdTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o(context);
    }

    public AdTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o(context);
    }
}
