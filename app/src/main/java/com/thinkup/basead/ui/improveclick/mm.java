package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.specialnote.BaseSpecialNoteView;
import com.thinkup.basead.ui.specialnote.ScreenSpecialNoteView;
import com.thinkup.basead.ui.specialnote.SimpleSpecialNoteView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import java.util.Map;

/* loaded from: classes7.dex */
public final class mm extends m {
    private long m;
    private boolean n = false;
    private boolean n0 = false;
    BaseSpecialNoteView o;

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(Context context, ooo oooVar, oom oomVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, m.o oVar) {
        oon oonVar;
        super.o(context, oooVar, oomVar, viewGroup, relativeLayout, view, i, oVar);
        int i2 = this.m0;
        if (i2 == 4 || i2 == 5 || i2 == 6) {
            this.o = new SimpleSpecialNoteView(this.o0);
        } else {
            this.o = new ScreenSpecialNoteView(this.o0);
        }
        oom oomVar2 = this.om;
        if (oomVar2 == null || !String.valueOf(oomVar2.mm).equals("4") || (oonVar = this.om.nn) == null) {
            return;
        }
        this.m = oonVar.om0();
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(int i, Map<String, Object> map) {
        if (i == 102) {
            this.n0 = true;
            return;
        }
        if (i == 103) {
            if (!m.o(map) && com.thinkup.basead.m.oo.o(this.oo, this.om)) {
                o(7);
                return;
            }
            return;
        }
        if (i != 119) {
            switch (i) {
                case 112:
                    break;
                case 113:
                    this.n = true;
                    break;
                case 114:
                    if (com.thinkup.basead.m.oo.o(this.oo, this.om)) {
                        if (this.m0 != 1) {
                            o(6);
                            return;
                        } else {
                            if (this.n0) {
                                return;
                            }
                            o(6);
                            return;
                        }
                    }
                    o(5);
                    return;
                default:
                    return;
            }
            o();
            return;
        }
        o();
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o() {
        BaseSpecialNoteView baseSpecialNoteView = this.o;
        if (baseSpecialNoteView != null) {
            baseSpecialNoteView.release();
        }
    }

    private void o(int i) {
        long jNno;
        long jNnm;
        mm mmVar;
        int i2;
        if (this.oo.n() || this.n || this.o == null) {
            return;
        }
        if (i != 5) {
            if (i != 6) {
                if (i != 7 || !this.om.nn.nn0()) {
                    return;
                }
                jNno = this.om.nn.nnn();
                jNnm = this.om.nn.o000();
            } else {
                if (!this.om.nn.nmn()) {
                    return;
                }
                jNno = this.om.nn.nno();
                jNnm = this.om.nn.nnm();
            }
        } else {
            if (!this.om.nn.nmm()) {
                return;
            }
            jNno = this.om.nn.nno();
            jNnm = this.om.nn.nnm();
        }
        long j = this.m;
        long j2 = 0;
        if (j <= 0 || j >= jNno + jNnm + 1000) {
            mmVar = this;
            i2 = i;
            j2 = jNno;
        } else if (jNnm + 1000 >= j) {
            jNnm = j - 1000;
            mmVar = this;
            i2 = i;
        } else {
            jNno = (j - jNnm) - 1000;
            mmVar = this;
            i2 = i;
            j2 = jNno;
        }
        mmVar.o(i2, j2, jNnm);
    }

    private void o(final int i, final long j, final long j2) {
        if (j >= 0 && j2 >= 0) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.improveclick.mm.1
                @Override // java.lang.Runnable
                public final void run() {
                    BaseSpecialNoteView baseSpecialNoteView = mm.this.o;
                    if (baseSpecialNoteView != null) {
                        if (baseSpecialNoteView.getParent() == null) {
                            mm mmVar = mm.this;
                            mmVar.o.initSetting(mmVar.on, i, new BaseSpecialNoteView.o() { // from class: com.thinkup.basead.ui.improveclick.mm.1.1
                                @Override // com.thinkup.basead.ui.specialnote.BaseSpecialNoteView.o
                                public final void o(int i2) {
                                    m.o oVar = mm.this.mn;
                                    if (oVar != null) {
                                        oVar.o(i2, 4);
                                    }
                                }
                            }, j, j2);
                            mm mmVar2 = mm.this;
                            mmVar2.on.addView(mmVar2.o);
                            return;
                        }
                        if (i == 7) {
                            mm mmVar3 = mm.this;
                            if (!com.thinkup.basead.m.oo.o(mmVar3.oo, mmVar3.om) || mm.this.o.hasBeenShow()) {
                                return;
                            }
                            mm.this.o.pause();
                            mm.this.o.reset(i, j, j2);
                            mm.this.o.resume();
                        }
                    }
                }
            });
        }
    }

    private void o(ViewGroup.LayoutParams layoutParams) {
        BaseSpecialNoteView baseSpecialNoteView = this.o;
        if (baseSpecialNoteView != null) {
            baseSpecialNoteView.setLayoutParams(layoutParams);
        }
    }

    public final void o(long j) {
        oom oomVar = this.om;
        if (oomVar == null || TextUtils.equals(String.valueOf(oomVar.mm), "4")) {
            return;
        }
        this.m = j;
    }
}
