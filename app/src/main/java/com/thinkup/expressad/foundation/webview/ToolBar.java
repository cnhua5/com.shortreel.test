package com.thinkup.expressad.foundation.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;

/* loaded from: classes7.dex */
public class ToolBar extends LinearLayout {
    public ToolBar(Context context) {
        super(context);
        o();
    }

    private View m() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        imageView.setLayoutParams(layoutParams);
        imageView.setClickable(true);
        return imageView;
    }

    private void o() {
        setOrientation(0);
        int iM = oom.m(getContext(), 10.0f);
        setPadding(0, iM, 0, iM);
        ImageView imageView = (ImageView) m();
        imageView.setTag("backward");
        imageView.setImageDrawable(getResources().getDrawable(mn.o(getContext(), "thinkup_expressad_backward", mn.n)));
        addView(imageView);
        ImageView imageView2 = (ImageView) m();
        imageView2.setTag("forward");
        imageView2.setImageDrawable(getResources().getDrawable(mn.o(getContext(), "thinkup_expressad_forward", mn.n)));
        addView(imageView2);
        ImageView imageView3 = (ImageView) m();
        imageView3.setTag("refresh");
        imageView3.setImageDrawable(getResources().getDrawable(mn.o(getContext(), "thinkup_expressad_refresh", mn.n)));
        addView(imageView3);
        ImageView imageView4 = (ImageView) m();
        imageView4.setTag("exits");
        imageView4.setImageDrawable(getResources().getDrawable(mn.o(getContext(), "thinkup_expressad_exits", mn.n)));
        addView(imageView4);
    }

    public View getItem(String str) {
        return findViewWithTag(str);
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setOnClickListener(onClickListener);
        }
    }

    public ToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o();
    }
}
