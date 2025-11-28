package com.thinkup.basead.ui.thirdparty;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import com.thinkup.core.common.ooo.o.om;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes7.dex */
public final class o {
    private long m;
    private InterfaceC0521o n;
    private Timer o;
    private View o0;
    private om.m om = new om.m(1);
    private String on;
    private TextView oo;

    /* renamed from: com.thinkup.basead.ui.thirdparty.o$o, reason: collision with other inner class name */
    public interface InterfaceC0521o {
        void o(int i);
    }

    public o(Context context, View view, long j, InterfaceC0521o interfaceC0521o) {
        this.on = "";
        this.o0 = view;
        TextView textView = new TextView(context);
        textView.setHeight(o(context, 24.0f));
        textView.setGravity(17);
        textView.setPadding(o(context, 14.0f), 0, o(context, 11.0f), 0);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(1, 12.0f);
        int color = Color.parseColor("#99000000");
        float fO = o(context, 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fO);
        textView.setBackground(gradientDrawable);
        this.oo = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.thirdparty.o.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                o.o(o.this, 2);
            }
        });
        this.n = interfaceC0521o;
        this.m = j;
        this.on = Locale.getDefault().getLanguage().equals(com.thinkup.expressad.video.dynview.o.o.mno) ? "跳过" : "Skip";
    }

    public static /* synthetic */ long m(o oVar, long j) {
        long j2 = oVar.m - j;
        oVar.m = j2;
        return j2;
    }

    private static boolean o0() {
        return Locale.getDefault().getLanguage().equals(com.thinkup.expressad.video.dynview.o.o.mno);
    }

    private void n() {
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o = null;
        }
    }

    private static TextView o(Context context) {
        TextView textView = new TextView(context);
        textView.setHeight(o(context, 24.0f));
        textView.setGravity(17);
        textView.setPadding(o(context, 14.0f), 0, o(context, 11.0f), 0);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(1, 12.0f);
        int color = Color.parseColor("#99000000");
        float fO = o(context, 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fO);
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public final void m() {
        if (this.o == null) {
            Timer timer = new Timer();
            this.o = timer;
            timer.schedule(new TimerTask() { // from class: com.thinkup.basead.ui.thirdparty.o.2
                final /* synthetic */ long o = 1000;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    o.this.o0.post(new Runnable() { // from class: com.thinkup.basead.ui.thirdparty.o.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (o.this.o0.getParent() != null && (o.this.o0.getParent() instanceof View) && o.this.om.o((View) o.this.o0.getParent(), o.this.o0, 80, 0)) {
                                if (o.this.m <= 0) {
                                    o.o(o.this, 3);
                                } else {
                                    o oVar = o.this;
                                    o.o(oVar, oVar.m);
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                o.m(o.this, anonymousClass2.o);
                            }
                        }
                    });
                }
            }, 1000L, 1000L);
            this.o0.post(new Runnable() { // from class: com.thinkup.basead.ui.thirdparty.o.3
                final /* synthetic */ long o = 1000;

                @Override // java.lang.Runnable
                public final void run() {
                    o oVar = o.this;
                    o.o(oVar, oVar.m);
                    o.m(o.this, this.o);
                }
            });
        }
    }

    public final TextView o() {
        return this.oo;
    }

    private void o(long j) {
        int i = (int) (j / 1000);
        TextView textView = this.oo;
        if (textView != null) {
            textView.setText(i + "s | " + this.on);
        }
    }

    private void o(int i) {
        InterfaceC0521o interfaceC0521o = this.n;
        if (interfaceC0521o != null) {
            interfaceC0521o.o(i);
        }
        TextView textView = this.oo;
        if (textView != null) {
            textView.setVisibility(8);
        }
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o = null;
        }
    }

    private static int o(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static /* synthetic */ void o(o oVar, int i) {
        InterfaceC0521o interfaceC0521o = oVar.n;
        if (interfaceC0521o != null) {
            interfaceC0521o.o(i);
        }
        TextView textView = oVar.oo;
        if (textView != null) {
            textView.setVisibility(8);
        }
        Timer timer = oVar.o;
        if (timer != null) {
            timer.cancel();
            oVar.o = null;
        }
    }

    public static /* synthetic */ void o(o oVar, long j) {
        int i = (int) (j / 1000);
        TextView textView = oVar.oo;
        if (textView != null) {
            textView.setText(i + "s | " + oVar.on);
        }
    }
}
