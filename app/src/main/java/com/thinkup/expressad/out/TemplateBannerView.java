package com.thinkup.expressad.out;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes7.dex */
public class TemplateBannerView extends RelativeLayout implements com.thinkup.basead.om.n.n {
    private m m;
    private boolean n;
    private com.thinkup.expressad.mbbanner.m.o o;
    private boolean o0;
    private String om;
    private String oo;

    /* renamed from: com.thinkup.expressad.out.TemplateBannerView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TemplateBannerView.this.o == null || com.thinkup.expressad.foundation.om.m.n) {
                return;
            }
            TemplateBannerView.this.o.n(true);
        }
    }

    public TemplateBannerView(Context context) {
        this(context, null);
    }

    public String getCreativeIdWithUnitId() {
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        return oVar != null ? oVar.m() : "";
    }

    public String getRequestId() {
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        return oVar != null ? oVar.o() : "";
    }

    public void init(n nVar, String str, String str2) {
        this.om = str2;
        com.thinkup.expressad.mbbanner.m.o oVar = new com.thinkup.expressad.mbbanner.m.o(this, nVar, str, str2);
        this.o = oVar;
        oVar.n(this.o0);
        this.o.m(this.n);
    }

    @Override // com.thinkup.basead.om.n.n
    public boolean isReady() {
        return true;
    }

    public void load(com.thinkup.expressad.foundation.o0.oo ooVar) {
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            oVar.m(this.n);
            this.o.o(ooVar);
        } else {
            m mVar = this.m;
            if (mVar != null) {
                mVar.o(com.thinkup.expressad.mbbanner.o.o.o);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o(false);
    }

    public void onPause() {
        if (this.o == null || !TextUtils.isEmpty(this.oo)) {
            return;
        }
        this.o.o0();
    }

    public void onResume() {
        if (this.o == null || !TextUtils.isEmpty(this.oo) || com.thinkup.expressad.foundation.om.m.n) {
            return;
        }
        this.o.oo();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            oVar.o(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        this.o0 = i == 0;
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            if (i == 0) {
                o();
            } else {
                oVar.n(false);
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.o0 = i == 0;
        if (this.o != null) {
            if (i == 0) {
                o();
            } else {
                if (com.thinkup.expressad.foundation.om.m.n) {
                    return;
                }
                this.o.n(false);
            }
        }
    }

    public void release() {
        if (this.m != null) {
            this.m = null;
        }
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            oVar.o((m) null);
            this.o.n();
        }
        removeAllViews();
    }

    public void setAllowShowCloseBtn(boolean z) {
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            oVar.o(z);
        }
    }

    public void setBannerAdListener(m mVar) {
        this.m = mVar;
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            oVar.o(mVar);
        }
    }

    public void updateBannerSize(n nVar) {
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            oVar.o(nVar);
        }
    }

    public TemplateBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void o(boolean z) {
        this.n = z;
        com.thinkup.expressad.mbbanner.m.o oVar = this.o;
        if (oVar != null) {
            oVar.m(z);
        }
    }

    public TemplateBannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = false;
        this.o0 = false;
        com.thinkup.expressad.foundation.m.m.n().m(context);
    }

    private void o() {
        postDelayed(new Runnable() { // from class: com.thinkup.expressad.out.TemplateBannerView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (TemplateBannerView.this.o == null || com.thinkup.expressad.foundation.om.m.n) {
                    return;
                }
                TemplateBannerView.this.o.n(true);
            }
        }, 200L);
    }
}
