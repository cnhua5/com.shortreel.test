package com.thinkup.basead.ui.improveclick.ambience;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.on.oom;

/* loaded from: classes7.dex */
public abstract class BaseAmbienceView extends RelativeLayout {
    protected m.o o;

    public BaseAmbienceView(Context context) {
        super(context);
        initView();
    }

    public abstract void initSetting(oom oomVar, m.o oVar);

    public abstract void initView();

    public abstract void onPause();

    public abstract void onResume();

    public abstract void release();

    public BaseAmbienceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    public BaseAmbienceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }
}
