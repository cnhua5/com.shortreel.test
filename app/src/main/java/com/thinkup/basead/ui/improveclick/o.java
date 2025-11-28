package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.ambience.BaseAmbienceView;
import com.thinkup.basead.ui.improveclick.ambience.BubbleDropAnimView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.no;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o extends m {
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 1;
    private BaseAmbienceView n0;
    private boolean nm;
    private int nn;
    private com.thinkup.basead.ui.improveclick.ambience.o no;
    private int o00;
    private boolean o0m;
    private boolean o0o;

    private boolean m() {
        int iOnn0 = this.om.nn.onn0();
        if (iOnn0 != 2) {
            if (iOnn0 != 3 || this.m0 != 2) {
                return false;
            }
            com.thinkup.basead.ui.improveclick.ambience.o oVar = new com.thinkup.basead.ui.improveclick.ambience.o();
            this.no = oVar;
            oVar.o(this.on, this.nn);
            return true;
        }
        if (this.n0 == null) {
            BubbleDropAnimView bubbleDropAnimView = new BubbleDropAnimView(this.o0);
            this.n0 = bubbleDropAnimView;
            bubbleDropAnimView.initSetting(this.om, this.mn);
            if (this.om.nn.onn0() == 2) {
                if (this.m0 != 2) {
                    this.on.addView(this.n0, -1, -1);
                } else if (this.on.getParent() != null && (this.on.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) this.on.getParent()).addView(this.n0, -1, -1);
                }
            }
        }
        return true;
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(Context context, ooo oooVar, oom oomVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, m.o oVar) {
        super.o(context, oooVar, oomVar, viewGroup, relativeLayout, view, i, oVar);
        this.nm = false;
        this.nn = 1;
        if (this.m0 == 3) {
            this.nn = this.om.nn.omn();
        } else {
            this.nn = no.om(this.o0);
        }
        this.o00 = 1;
        this.o0o = false;
        this.o0m = false;
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(int i, Map<String, Object> map) {
        boolean z = true;
        switch (i) {
            case 110:
                BaseAmbienceView baseAmbienceView = this.n0;
                if (baseAmbienceView != null) {
                    baseAmbienceView.onResume();
                    break;
                }
                break;
            case 111:
                BaseAmbienceView baseAmbienceView2 = this.n0;
                if (baseAmbienceView2 != null) {
                    baseAmbienceView2.onPause();
                    break;
                }
                break;
            case 112:
            case 115:
                o();
                break;
            case 113:
                Object obj = map.get("click_type");
                Object obj2 = map.get(om.o.on);
                if (obj != null && (obj instanceof Integer) && obj2 != null && (obj2 instanceof Integer)) {
                    int iIntValue = ((Integer) obj).intValue();
                    int iIntValue2 = ((Integer) obj2).intValue();
                    if (iIntValue != 5 && iIntValue != 6 && iIntValue != 7) {
                        int iO = com.thinkup.basead.ui.om.n.o(iIntValue, iIntValue2);
                        if (iO != 0 && iO != 1) {
                            if (iO == 2) {
                                this.o0o = true;
                                break;
                            }
                        } else {
                            this.o0m = true;
                            break;
                        }
                    }
                }
                break;
            case 114:
                Object obj3 = map.get(om.o.oo);
                if (obj3 != null && (obj3 instanceof Integer)) {
                    this.o00 = ((Integer) obj3).intValue();
                }
                int iOnn0 = this.om.nn.onn0();
                if (iOnn0 != 2) {
                    if (iOnn0 == 3 && this.m0 == 2) {
                        com.thinkup.basead.ui.improveclick.ambience.o oVar = new com.thinkup.basead.ui.improveclick.ambience.o();
                        this.no = oVar;
                        oVar.o(this.on, this.nn);
                    } else {
                        z = false;
                    }
                } else if (this.n0 == null) {
                    BubbleDropAnimView bubbleDropAnimView = new BubbleDropAnimView(this.o0);
                    this.n0 = bubbleDropAnimView;
                    bubbleDropAnimView.initSetting(this.om, this.mn);
                    if (this.om.nn.onn0() == 2) {
                        if (this.m0 == 2) {
                            if (this.on.getParent() != null && (this.on.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) this.on.getParent()).addView(this.n0, -1, -1);
                            }
                        } else {
                            this.on.addView(this.n0, -1, -1);
                        }
                    }
                }
                this.nm = z;
                break;
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o() {
        if (this.nm) {
            oom oomVar = this.om;
            ooo oooVar = this.oo;
            com.thinkup.basead.m.oo.o(oomVar);
            com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, this.nn, this.o00, this.om.nn.onn0() == 2 ? 3 : 4, this.o0o, this.o0m);
        }
        BaseAmbienceView baseAmbienceView = this.n0;
        if (baseAmbienceView != null) {
            baseAmbienceView.release();
            mon.o((View) this.n0);
        }
    }
}
