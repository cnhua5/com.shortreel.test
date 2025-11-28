package com.thinkup.basead.om.m.o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.thinkup.basead.ui.BaseMediaTUView;
import com.thinkup.basead.ui.MediaTUView;
import com.thinkup.basead.ui.MraidMediaView;
import com.thinkup.basead.ui.OwnNativeTUView;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public final class oo extends n {
    List<View> onm;
    BaseMediaTUView ono;

    public static class o implements BaseMediaTUView.o {
        private final BaseMediaTUView.o o;

        public o(BaseMediaTUView.o oVar) {
            this.o = oVar;
        }

        @Override // com.thinkup.basead.ui.BaseMediaTUView.o
        public final void onClickCloseView() {
            BaseMediaTUView.o oVar = this.o;
            if (oVar != null) {
                oVar.onClickCloseView();
            }
        }
    }

    public oo(Context context, nn0 nn0Var, oom oomVar, boolean z) {
        super(context, nn0Var, oomVar, z);
    }

    private int mm0() {
        int iOmnn = this.n.nn.omnn();
        if (iOmnn > 0) {
            return iOmnn;
        }
        JSONArray jSONArray = this.n0;
        if (jSONArray == null) {
            return 6;
        }
        try {
            int iOptInt = this.n0.optInt(new Random().nextInt(jSONArray.length()));
            if (iOptInt <= 0) {
                return 6;
            }
            this.n0.toString();
            return iOptInt;
        } catch (Throwable unused) {
            return 6;
        }
    }

    @Override // com.thinkup.basead.om.o
    public final ViewGroup m() {
        return null;
    }

    @Override // com.thinkup.basead.om.m.o.n, com.thinkup.basead.om.m.o.o
    public final View m0m() {
        return this.m.nm() ? this.ono : super.m0m();
    }

    @Override // com.thinkup.basead.om.m.o.n
    public final void mo0() {
        super.mo0();
        if (this.on && this.m.nm()) {
            BaseMediaTUView baseMediaTUView = this.ono;
            if (baseMediaTUView instanceof MraidMediaView) {
                ((MraidMediaView) baseMediaTUView).fireAudioVolumeChange(this.on);
            }
        }
    }

    @Override // com.thinkup.basead.om.m.o.n
    public final void mom() {
        BaseMediaTUView baseMediaTUView = this.ono;
        if (baseMediaTUView != null) {
            baseMediaTUView.changeCloseViewSizeAfterClick();
        }
    }

    @Override // com.thinkup.basead.om.m.o.n
    public final View mon() {
        OwnNativeTUView ownNativeTUView = this.o00;
        BaseMediaTUView baseMediaTUView = this.ono;
        if (baseMediaTUView == null || baseMediaTUView.getMonitorClickView() == null) {
            return ownNativeTUView;
        }
        View monitorClickView = this.ono.getMonitorClickView();
        this.o0o = new WeakReference<>(monitorClickView);
        return monitorClickView;
    }

    @Override // com.thinkup.basead.om.m.o.n
    public final List<View> moo() {
        return this.onm;
    }

    @Override // com.thinkup.basead.om.o
    public final View o(Context context, boolean z, BaseMediaTUView.o oVar) {
        if (!o00()) {
            return null;
        }
        if (this.o00 == null) {
            this.o00 = m0n();
        }
        o oVar2 = new o(oVar);
        nn0 nn0Var = this.m;
        if (nn0Var == null || !nn0Var.nm()) {
            this.ono = new MediaTUView(context, this.m, this.n, z, oVar2);
        } else {
            MraidMediaView mraidMediaView = new MraidMediaView(context, this.m, this.n, z, oVar2, this.omm);
            this.ono = mraidMediaView;
            mraidMediaView.setMraidWebViewListener(new MraidMediaView.o() { // from class: com.thinkup.basead.om.m.o.oo.1
                @Override // com.thinkup.basead.ui.MraidMediaView.o
                public final void o(String str) {
                    nn0 nn0Var2 = oo.this.m;
                    if (nn0Var2 != null) {
                        nn0Var2.oon(str);
                    }
                    oo ooVar = oo.this;
                    ooVar.o(ooVar.ono, 1, 13);
                }

                @Override // com.thinkup.basead.ui.MraidMediaView.o
                public final void o() {
                    oo ooVar = oo.this;
                    OwnNativeTUView ownNativeTUView = ooVar.o00;
                    if (ownNativeTUView != null) {
                        ooVar.o(ownNativeTUView);
                    }
                }
            });
        }
        int iMm0 = mm0();
        this.n.nn.o00m(iMm0);
        this.ono.init(this.mm, this.mn, iMm0);
        ViewParent viewParent = this.ono;
        if (viewParent instanceof com.thinkup.basead.ui.o) {
            o((com.thinkup.basead.ui.o) viewParent);
        }
        this.o00.addView(this.ono, new FrameLayout.LayoutParams(this.ono.getMediaViewWidth(), this.ono.getMediaViewHeight()));
        this.onm = this.ono.getContainerClickViews();
        o(this.o00, this.ono.getClickViews(), null, null, null);
        return this.o00;
    }

    @Override // com.thinkup.basead.om.m.o.n, com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o0m() {
        super.o0m();
        BaseMediaTUView baseMediaTUView = this.ono;
        if (baseMediaTUView != null) {
            baseMediaTUView.destroy();
        }
    }
}
