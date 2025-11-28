package com.thinkup.basead.ui.component;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class LargeCTAButtonLayout extends CTAButtonLayout {
    public LargeCTAButtonLayout(Context context) {
        this(context, null);
    }

    @Override // com.thinkup.basead.ui.component.CTAButtonLayout
    public final int o(ooo oooVar, oom oomVar, boolean z) {
        return 2;
    }

    public LargeCTAButtonLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LargeCTAButtonLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
