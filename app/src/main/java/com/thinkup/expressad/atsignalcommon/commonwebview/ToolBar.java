package com.thinkup.expressad.atsignalcommon.commonwebview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;
import java.util.List;

/* loaded from: classes7.dex */
public class ToolBar extends LinearLayout {
    public static final String BACKWARD = "backward";
    public static final String EXITS = "exits";
    public static final String FORWARD = "forward";
    public static final String OPEN_BY_BROWSER = "open_by_browser";
    public static final String REFRESH = "refresh";
    public String title;
    public TextView titleView;

    public static class m {
        public String m;
        public String n;
        public String o;
        public boolean o0;
        public View.OnClickListener oo;

        private m(String str, String str2, String str3, boolean z, View.OnClickListener onClickListener) {
            this.m = str;
            this.o = str2;
            this.n = str3;
            this.o0 = z;
            this.oo = onClickListener;
        }

        private m m(String str) {
            this.m = str;
            return this;
        }

        private m n(String str) {
            this.o = str;
            return this;
        }

        private m o(View.OnClickListener onClickListener) {
            this.oo = onClickListener;
            return this;
        }

        private m o(String str) {
            this.n = str;
            return this;
        }

        private m o() {
            this.o0 = false;
            return this;
        }

        public m(String str) {
            this.o0 = true;
            this.m = str;
        }
    }

    public static class o {
        public static int n = 40;
        public static int o0 = 10;
        public int m;
        public int o;

        private static void m() {
            n = 80;
        }

        private int n() {
            return this.o;
        }

        private void o(int i) {
            this.o = i;
        }

        private int o0() {
            return this.m;
        }

        private static int om() {
            return o0;
        }

        private static int oo() {
            return n;
        }

        private static void m(int i) {
            o0 = i;
        }

        private void o() {
            this.m = 40;
        }
    }

    public ToolBar(Context context) {
        super(context);
        o();
    }

    private void m(List<m> list) {
        setOrientation(0);
        try {
            int iM = oom.m(getContext(), 10.0f);
            setPadding(0, iM, 0, iM);
        } catch (Exception unused) {
        }
        try {
            for (m mVar : list) {
                ImageView imageView = (ImageView) m();
                imageView.setTag(mVar.m);
                imageView.setImageDrawable(getResources().getDrawable(o0o.o(getContext(), mVar.n, mn.n)));
                imageView.setOnClickListener(mVar.oo);
                if (!mVar.o0) {
                    imageView.setVisibility(8);
                }
                addView(imageView);
            }
        } catch (Exception unused2) {
        }
    }

    private View n() {
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        textView.setLayoutParams(layoutParams);
        textView.setClickable(true);
        return textView;
    }

    private void o(List<m> list) {
        setOrientation(0);
        try {
            int iM = oom.m(getContext(), 10.0f);
            setPadding(0, iM, oom.m(getContext(), 20.0f), iM);
        } catch (Exception unused) {
        }
        try {
            for (m mVar : list) {
                ImageView imageView = (ImageView) m();
                imageView.setTag(mVar.m);
                imageView.setImageDrawable(getResources().getDrawable(o0o.o(getContext(), mVar.n, mn.n)));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(o.n, -1);
                layoutParams.setMargins(32, 0, 32, 0);
                imageView.setLayoutParams(layoutParams);
                imageView.setOnClickListener(mVar.oo);
                if (!mVar.o0) {
                    imageView.setVisibility(8);
                }
                addView(imageView);
            }
        } catch (Exception unused2) {
        }
    }

    public View getItem(String str) {
        return findViewWithTag(str);
    }

    public void hideTitle() {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText("");
        }
    }

    public void setButtonIcon(String str, String str2) {
        ((ImageView) findViewWithTag(str)).setImageDrawable(getResources().getDrawable(o0o.o(getContext(), str2, mn.n)));
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setOnClickListener(onClickListener);
        }
    }

    public void setTitle(String str, int i) {
        this.title = str;
        if (this.titleView == null) {
            TextView textView = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            textView.setLayoutParams(layoutParams);
            textView.setClickable(true);
            this.titleView = textView;
            textView.setPadding(64, 0, 10, 0);
            this.titleView.setTextColor(i);
            addView(this.titleView, 0);
        }
        this.titleView.setText(str);
    }

    public void showTitle() {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(this.title);
        }
    }

    public ToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o();
    }

    public ToolBar(Context context, List<m> list) {
        super(context);
        m(list);
    }

    public ToolBar(Context context, AttributeSet attributeSet, List<m> list) {
        super(context, attributeSet);
        m(list);
    }

    public ToolBar(Context context, o oVar, List<m> list) {
        super(context);
        o(list);
    }

    public ToolBar(Context context, AttributeSet attributeSet, o oVar, List<m> list) {
        super(context, attributeSet);
        o(list);
    }

    private View m() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        imageView.setLayoutParams(layoutParams);
        imageView.setClickable(true);
        return imageView;
    }

    public void setTitle(String str) {
        setTitle(str, ViewCompat.MEASURED_STATE_MASK);
    }

    private void o() {
        setOrientation(0);
        try {
            int iM = oom.m(getContext(), 10.0f);
            setPadding(0, iM, 0, iM);
        } catch (Exception unused) {
        }
        try {
            ImageView imageView = (ImageView) m();
            imageView.setTag("backward");
            imageView.setImageDrawable(getResources().getDrawable(o0o.o(getContext(), "cm_backward", mn.n)));
            addView(imageView);
        } catch (Exception unused2) {
        }
        try {
            ImageView imageView2 = (ImageView) m();
            imageView2.setTag("forward");
            imageView2.setImageDrawable(getResources().getDrawable(o0o.o(getContext(), "cm_forward", mn.n)));
            addView(imageView2);
        } catch (Exception unused3) {
        }
        try {
            ImageView imageView3 = (ImageView) m();
            imageView3.setTag("refresh");
            imageView3.setImageDrawable(getResources().getDrawable(o0o.o(getContext(), "cm_refresh", mn.n)));
            addView(imageView3);
        } catch (Exception unused4) {
        }
        try {
            ImageView imageView4 = (ImageView) m();
            imageView4.setTag("open_by_browser");
            imageView4.setImageDrawable(getResources().getDrawable(o0o.o(getContext(), "cm_browser", mn.n)));
            addView(imageView4);
        } catch (Exception unused5) {
        }
        try {
            ImageView imageView5 = (ImageView) m();
            imageView5.setTag("exits");
            imageView5.setImageDrawable(getResources().getDrawable(o0o.o(getContext(), "cm_exits", mn.n)));
            addView(imageView5);
        } catch (Exception unused6) {
        }
    }
}
