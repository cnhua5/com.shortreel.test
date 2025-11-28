package com.thinkup.basead.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.ui.om.oo;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public abstract class BaseBannerTUView extends BaseTUView {
    public final String TAG;
    protected CloseImageView m;
    View n;
    protected com.thinkup.basead.on.o o;
    protected com.thinkup.basead.ui.om.o o0;
    private oo oo;

    /* renamed from: com.thinkup.basead.ui.BaseBannerTUView$1 */
    public class AnonymousClass1 implements com.thinkup.basead.ui.o0.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.o0.o
        public final void o(int i, int i2) {
            BaseBannerTUView.this.o(i, i2);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseBannerTUView$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseBannerTUView.super.n0m();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseBannerTUView$3 */
    public class AnonymousClass3 implements View.OnTouchListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            com.thinkup.basead.on.o oVar;
            if (motionEvent.getAction() != 0 || (oVar = BaseBannerTUView.this.o) == null) {
                return true;
            }
            oVar.onAdClosed();
            return true;
        }
    }

    public BaseBannerTUView(Context context) {
        super(context);
        this.TAG = getClass().getSimpleName();
    }

    private boolean m0() {
        if (this.n == null) {
            this.n = findViewById(o0o.o(getContext(), "myoffer_guide2click_container", "id"));
        }
        View view = this.n;
        return view != null && view.getVisibility() == 0;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void f_() {
        com.thinkup.basead.on.o oVar = this.o;
        if (oVar != null) {
            oVar.onAdShow(new mm());
        }
    }

    public void m() {
        o(this.mo0.nn.no0() < 0 ? 100 : this.mo0.nn.no0(), new Runnable() { // from class: com.thinkup.basead.ui.BaseBannerTUView.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerTUView.super.n0m();
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void n() {
        this.m.setOnTouchListener(new View.OnTouchListener() { // from class: com.thinkup.basead.ui.BaseBannerTUView.3
            public AnonymousClass3() {
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                com.thinkup.basead.on.o oVar;
                if (motionEvent.getAction() != 0 || (oVar = BaseBannerTUView.this.o) == null) {
                    return true;
                }
                oVar.onAdClosed();
                return true;
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final int om() {
        return 4;
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        oo ooVar;
        return (m0() || (ooVar = this.oo) == null) ? super.onInterceptTouchEvent(motionEvent) : ooVar.o(motionEvent);
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        oo ooVar;
        return (m0() || (ooVar = this.oo) == null) ? super.onTouchEvent(motionEvent) : ooVar.o(this, motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            a_(110);
        } else {
            a_(111);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                a_(110);
            } else {
                a_(111);
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final RelativeLayout.LayoutParams oo() {
        int measuredHeight = getMeasuredHeight() - o0o.o(getContext(), 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, measuredHeight, 0, 0);
        return layoutParams;
    }

    private void o(oom oomVar, ooo oooVar) {
        if (oomVar != null) {
            if (oooVar == null || !oooVar.n()) {
                oon oonVar = oomVar.nn;
                if (oonVar != null && oonVar.o0oo()) {
                    oo ooVar = new oo();
                    this.oo = ooVar;
                    ooVar.o(true).o(new AnonymousClass1());
                } else {
                    oo ooVar2 = this.oo;
                    if (ooVar2 != null) {
                        ooVar2.o(false);
                    }
                }
            }
        }
    }

    public BaseBannerTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar);
        this.TAG = getClass().getSimpleName();
        this.o = oVar;
        if (oomVar != null) {
            if (oooVar == null || !oooVar.n()) {
                oon oonVar = oomVar.nn;
                if (oonVar != null && oonVar.o0oo()) {
                    oo ooVar = new oo();
                    this.oo = ooVar;
                    ooVar.o(true).o(new AnonymousClass1());
                } else {
                    oo ooVar2 = this.oo;
                    if (ooVar2 != null) {
                        ooVar2.o(false);
                    }
                }
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(mm mmVar) {
        com.thinkup.basead.on.o oVar = this.o;
        if (oVar != null) {
            oVar.onAdClick(mmVar);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(int i, int i2) {
        super.o(i, i2);
        o((m) this.m, true);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(boolean z) {
        com.thinkup.basead.on.o oVar = this.o;
        if (oVar != null) {
            oVar.onDeeplinkCallback(z);
        }
    }
}
