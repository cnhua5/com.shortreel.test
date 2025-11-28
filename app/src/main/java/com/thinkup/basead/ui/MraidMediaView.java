package com.thinkup.basead.ui;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.ui.BaseMediaTUView;
import com.thinkup.basead.ui.MraidContainerView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class MraidMediaView extends BaseMediaTUView {
    boolean mm;
    boolean mn;
    boolean n0;
    private MraidContainerView nm;
    private o nn;
    oo no;

    public interface o {
        void o();

        void o(String str);
    }

    public MraidMediaView(Context context) {
        this(context, null, null, false, null, null);
    }

    private void m() {
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.o, this.n, this.no, new AnonymousClass1());
        this.nm = mraidContainerView;
        mraidContainerView.init();
        FrameLayout frameLayout = this.om;
        if (frameLayout == null || this.nm == null) {
            return;
        }
        frameLayout.removeAllViews();
        this.om.addView(this.nm, new ViewGroup.LayoutParams(-1, -1));
        View viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_include_4_element_with_feedback", "layout"), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.om.addView(viewInflate, layoutParams);
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.o, this.n);
        this.mo = oVar;
        oVar.m(this);
    }

    @Override // com.thinkup.basead.ui.BaseMediaTUView
    public void destroy() {
        super.destroy();
        MraidContainerView mraidContainerView = this.nm;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    public void fireAudioVolumeChange(boolean z) {
        MraidContainerView mraidContainerView = this.nm;
        if (mraidContainerView != null) {
            mraidContainerView.fireAudioVolumeChange(z);
        }
    }

    @Override // com.thinkup.basead.ui.BaseMediaTUView
    public void init(int i, int i2, int i3) {
        super.init(i, i2, i3);
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.o, this.n, this.no, new AnonymousClass1());
        this.nm = mraidContainerView;
        mraidContainerView.init();
        FrameLayout frameLayout = this.om;
        if (frameLayout == null || this.nm == null) {
            return;
        }
        frameLayout.removeAllViews();
        this.om.addView(this.nm, new ViewGroup.LayoutParams(-1, -1));
        View viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_include_4_element_with_feedback", "layout"), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.om.addView(viewInflate, layoutParams);
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.o, this.n);
        this.mo = oVar;
        oVar.m(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mn = true;
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mn = false;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        MraidContainerView mraidContainerView = this.nm;
        if (mraidContainerView != null) {
            mraidContainerView.fireMraidIsViewable(z);
        }
    }

    public void setMraidWebViewListener(o oVar) {
        this.nn = oVar;
    }

    /* renamed from: com.thinkup.basead.ui.MraidMediaView$1, reason: invalid class name */
    public class AnonymousClass1 implements MraidContainerView.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void m() {
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void n() {
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void o(String str) {
            if (MraidMediaView.this.nn != null) {
                MraidMediaView.this.nn.o(str);
            }
        }

        @Override // com.thinkup.basead.ui.MraidContainerView.o
        public final void o() {
            MraidMediaView mraidMediaView = MraidMediaView.this;
            mraidMediaView.mm = true;
            mraidMediaView.o();
            if (MraidMediaView.this.nn != null) {
                MraidMediaView.this.nn.o();
            }
        }
    }

    public MraidMediaView(Context context, ooo oooVar, oom oomVar, boolean z, BaseMediaTUView.o oVar, oo ooVar) {
        super(context, oooVar, oomVar, z, oVar);
        this.no = ooVar;
    }

    public final synchronized void o() {
        if (this.mm && this.mn && !this.n0) {
            this.n0 = true;
            com.thinkup.core.common.oo0.oo.o(this.n, this.o);
        }
    }

    private static void o(String str) {
        Log.d("MraidMediaView", str);
    }
}
