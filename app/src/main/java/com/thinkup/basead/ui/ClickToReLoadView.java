package com.thinkup.basead.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class ClickToReLoadView extends LinearLayout {
    private TextView m;
    private o n;
    private ImageView o;
    private int o0;

    /* renamed from: com.thinkup.basead.ui.ClickToReLoadView$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        long o;

        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.o > 1000) {
                this.o = jCurrentTimeMillis;
                if (ClickToReLoadView.this.n != null) {
                    ClickToReLoadView.this.n.o();
                }
            }
        }
    }

    public interface o {
        void o();
    }

    public ClickToReLoadView(Context context) {
        super(context);
        setOrientation(1);
        setGravity(17);
        this.o0 = o0o.o(context, 10.0f);
        ImageView imageView = new ImageView(context);
        this.o = imageView;
        imageView.setImageResource(o0o.o(context, "myoffer_webview_reload_icon", mn.n));
        int iO = o0o.o(context, 30.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iO, iO);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = this.o0;
        TextView textView = new TextView(context);
        this.m = textView;
        textView.setText(getResources().getText(o0o.o(context, "myoffer_webview_reload", "string")));
        this.m.setTextColor(getResources().getColor(o0o.o(context, "color_reload_button", "color")));
        this.m.setBackgroundResource(o0o.o(context, "myoffer_webview_bg_reload_button", mn.n));
        int iO2 = o0o.o(context, 9.0f);
        int iO3 = o0o.o(context, 5.0f);
        this.m.setPadding(iO2, iO3, iO2, iO3);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = this.o0;
        addView(this.o, layoutParams);
        addView(this.m, layoutParams2);
        this.m.setOnClickListener(new AnonymousClass1());
    }

    private void m() {
        try {
            this.o.setVisibility(8);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.m.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.topMargin = 0;
                this.m.setLayoutParams(layoutParams);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getHeight() < o0o.o(getContext(), 100.0f)) {
            try {
                this.o.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.m.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.topMargin = 0;
                    this.m.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void setListener(o oVar) {
        this.n = oVar;
    }

    private void o(Context context) {
        setOrientation(1);
        setGravity(17);
        this.o0 = o0o.o(context, 10.0f);
        ImageView imageView = new ImageView(context);
        this.o = imageView;
        imageView.setImageResource(o0o.o(context, "myoffer_webview_reload_icon", mn.n));
        int iO = o0o.o(context, 30.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iO, iO);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = this.o0;
        TextView textView = new TextView(context);
        this.m = textView;
        textView.setText(getResources().getText(o0o.o(context, "myoffer_webview_reload", "string")));
        this.m.setTextColor(getResources().getColor(o0o.o(context, "color_reload_button", "color")));
        this.m.setBackgroundResource(o0o.o(context, "myoffer_webview_bg_reload_button", mn.n));
        int iO2 = o0o.o(context, 9.0f);
        int iO3 = o0o.o(context, 5.0f);
        this.m.setPadding(iO2, iO3, iO2, iO3);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = this.o0;
        addView(this.o, layoutParams);
        addView(this.m, layoutParams2);
    }

    private void o() {
        this.m.setOnClickListener(new AnonymousClass1());
    }
}
