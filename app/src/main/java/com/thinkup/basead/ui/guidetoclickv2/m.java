package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View;
import com.thinkup.basead.ui.guidetoclickv2.o;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.oo0.oo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class m {
    RelativeLayout m;
    private int m0;
    private BaseG2CV2View mm;
    private long mn;
    private BaseG2CV2View.m mo;
    View n;
    private long n0;
    private String nm;
    private int nn;
    private long no;
    Context o;
    Runnable o0;
    private m.o o00;
    private int o0m;
    private long o0n;
    private boolean o0o = false;
    private oom om;
    private int on;
    private ooo oo;
    private long oo0;

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.m$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ int o;

        public AnonymousClass1(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (m.this.mm == null) {
                m mVar = m.this;
                mVar.mm = m.o(mVar, mVar.m0);
                if (m.this.mm != null) {
                    m.this.o0n = System.currentTimeMillis();
                    m.this.mm.init(m.this.no, i, m.this.nn, m.this.o00, m.this.mo);
                    m mVar2 = m.this;
                    RelativeLayout relativeLayout = mVar2.m;
                    if (relativeLayout != null) {
                        relativeLayout.addView(mVar2.mm);
                    }
                    m mVar3 = m.this;
                    int i = mVar3.m0;
                    if (i == 3 || i == 4 || i == 6 || i == 13) {
                        View view = mVar3.n;
                        if (view != null) {
                            if (i == 13) {
                                view.setBackgroundResource(o0o.o(mVar3.o, "myoffer_mask_half_shadow_bg", mn.n));
                            }
                            mVar3.n.setVisibility(0);
                        }
                    } else {
                        View view2 = mVar3.n;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                }
            }
            m.this.mm.resumeAnimPlay();
        }
    }

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.m$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ BaseG2CV2View o;

        public AnonymousClass2(BaseG2CV2View baseG2CV2View) {
            this.o = baseG2CV2View;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RelativeLayout relativeLayout = m.this.m;
            if (relativeLayout == null || relativeLayout.getMeasuredHeight() <= o0o.o(m.this.o, 90.0f)) {
                return;
            }
            ((FingerG2CV2View) this.o).setFingerViewMode(506);
        }
    }

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.m$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ FullOrientationG2CV2View o;

        public AnonymousClass3(FullOrientationG2CV2View fullOrientationG2CV2View) {
            fullOrientationG2CV2View = fullOrientationG2CV2View;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m mVar = m.this;
            if (mVar.m != null) {
                int iO = o0o.o(mVar.o, 120.0f);
                int iMin = Math.min(m.this.m.getMeasuredWidth(), m.this.m.getMeasuredHeight());
                if (iMin < iO) {
                    fullOrientationG2CV2View.updateSize(iMin);
                    m.this.n.setVisibility(0);
                }
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.m$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ View m;
        final /* synthetic */ int o;

        public AnonymousClass4(int i, View view) {
            this.o = i;
            this.m = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.o != 11) {
                RelativeLayout relativeLayout = m.this.m;
                if (relativeLayout != null && ((relativeLayout.getMeasuredHeight() < 100 || m.this.m.getMeasuredWidth() < 200) && m.this.mo != null)) {
                    m.this.mo.m();
                    return;
                }
            } else {
                RelativeLayout relativeLayout2 = m.this.m;
                if (relativeLayout2 != null && ((relativeLayout2.getMeasuredHeight() < o0o.o(m.this.m.getContext(), o.C0510o.o) || m.this.m.getMeasuredWidth() < o0o.o(m.this.m.getContext(), o.C0510o.m)) && m.this.mo != null)) {
                    m.this.mo.m();
                    return;
                }
            }
            this.m.setVisibility(0);
        }
    }

    public static class o {
        public int m;
        public long n;
        public int o;
        public long o0;
        private int om;
        private String oo;

        public o(int i, int i2, long j, long j2, String str, int i3) {
            this.o = i;
            this.m = i2;
            this.n = j;
            this.o0 = j2;
            this.oo = str;
            this.om = i3;
        }
    }

    public m(Context context, ooo oooVar, oom oomVar, int i, o oVar, RelativeLayout relativeLayout, View view, m.o oVar2, BaseG2CV2View.m mVar) {
        this.n0 = 0L;
        this.no = 5000L;
        this.nm = "";
        this.nn = 1;
        this.o = context;
        this.oo = oooVar;
        this.om = oomVar;
        this.m = relativeLayout;
        this.n = view;
        this.on = i;
        this.o00 = oVar2;
        this.mo = mVar;
        this.m0 = oVar.m;
        this.no = oVar.n;
        this.n0 = oVar.o0;
        this.nm = oVar.oo;
        this.nn = oVar.om;
        this.o0m = oVar.o;
        this.o0 = new Runnable() { // from class: com.thinkup.basead.ui.guidetoclickv2.m.1
            final /* synthetic */ int o;

            public AnonymousClass1(int i2) {
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (m.this.mm == null) {
                    m mVar2 = m.this;
                    mVar2.mm = m.o(mVar2, mVar2.m0);
                    if (m.this.mm != null) {
                        m.this.o0n = System.currentTimeMillis();
                        m.this.mm.init(m.this.no, i, m.this.nn, m.this.o00, m.this.mo);
                        m mVar22 = m.this;
                        RelativeLayout relativeLayout2 = mVar22.m;
                        if (relativeLayout2 != null) {
                            relativeLayout2.addView(mVar22.mm);
                        }
                        m mVar3 = m.this;
                        int i2 = mVar3.m0;
                        if (i2 == 3 || i2 == 4 || i2 == 6 || i2 == 13) {
                            View view2 = mVar3.n;
                            if (view2 != null) {
                                if (i2 == 13) {
                                    view2.setBackgroundResource(o0o.o(mVar3.o, "myoffer_mask_half_shadow_bg", mn.n));
                                }
                                mVar3.n.setVisibility(0);
                            }
                        } else {
                            View view22 = mVar3.n;
                            if (view22 != null) {
                                view22.setVisibility(8);
                            }
                        }
                    }
                }
                m.this.mm.resumeAnimPlay();
            }
        };
    }

    private void o0() {
        if (this.o0n > 0) {
            oom oomVar = this.om;
            ooo oooVar = this.oo;
            oo.o(oomVar, oooVar, com.thinkup.basead.m.oo.o(oooVar, oomVar), this.o0m, this.m0, this.o0n, this.oo0);
        }
    }

    public final void m() {
        if (this.o0o) {
            this.o0o = false;
            long j = this.n0;
            if (j > 0) {
                this.n0 = Math.max(j - (SystemClock.elapsedRealtime() - this.mn), 0L);
            }
            o0n.m().o0(this.o0);
            BaseG2CV2View baseG2CV2View = this.mm;
            if (baseG2CV2View != null) {
                baseG2CV2View.pauseAnimPlay();
            }
        }
    }

    public final void n() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.o0n;
        this.oo0 = jCurrentTimeMillis - j;
        if (j > 0) {
            oom oomVar = this.om;
            ooo oooVar = this.oo;
            oo.o(oomVar, oooVar, com.thinkup.basead.m.oo.o(oooVar, oomVar), this.o0m, this.m0, this.o0n, this.oo0);
        }
        o0n.m().o0(this.o0);
        BaseG2CV2View baseG2CV2View = this.mm;
        if (baseG2CV2View != null) {
            baseG2CV2View.release();
            mon.o((View) this.mm);
        }
        View view = this.n;
        if (view != null) {
            view.setBackgroundColor(Color.parseColor("#80000000"));
            this.n.setVisibility(8);
        }
    }

    public final void o() {
        if (this.o0o) {
            return;
        }
        this.o0o = true;
        this.mn = SystemClock.elapsedRealtime();
        o0n.m().o(this.o0, this.n0);
    }

    private void o(int i) {
        if (i != 3 && i != 4 && i != 6 && i != 13) {
            View view = this.n;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.n;
        if (view2 != null) {
            if (i == 13) {
                view2.setBackgroundResource(o0o.o(this.o, "myoffer_mask_half_shadow_bg", mn.n));
            }
            this.n.setVisibility(0);
        }
    }

    private BaseG2CV2View m(int i) {
        String strOmo;
        BaseG2CV2View baseG2CV2View;
        BaseG2CV2View baseG2CV2View2;
        int i2 = 502;
        switch (i) {
            case 1:
                GestureG2CV2View gestureG2CV2View = new GestureG2CV2View(this.o);
                gestureG2CV2View.setLayoutParams(n(i));
                gestureG2CV2View.setVerticalLandscape(this.n == null);
                baseG2CV2View2 = gestureG2CV2View;
                break;
            case 2:
                PicVerifyG2CV2View picVerifyG2CV2View = new PicVerifyG2CV2View(this.o);
                picVerifyG2CV2View.loadImage(this.oo.on0());
                picVerifyG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = picVerifyG2CV2View;
                break;
            case 3:
                QuestionDialogG2CV2View questionDialogG2CV2View = new QuestionDialogG2CV2View(this.o);
                questionDialogG2CV2View.setLayoutParams(n(i));
                if (!TextUtils.isEmpty(this.oo.om0())) {
                    strOmo = this.oo.om0();
                } else if (!TextUtils.isEmpty(this.oo.omo())) {
                    strOmo = this.oo.omo();
                } else {
                    strOmo = "";
                }
                questionDialogG2CV2View.setQuestionAnswer(strOmo, this.nm);
                baseG2CV2View2 = questionDialogG2CV2View;
                break;
            case 4:
                BaseG2CV2View hintTextG2CV2View = new HintTextG2CV2View(this.o);
                hintTextG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = hintTextG2CV2View;
                break;
            case 5:
                BaseG2CV2View jumpConfirmG2CV2View = new JumpConfirmG2CV2View(this.o);
                jumpConfirmG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = jumpConfirmG2CV2View;
                break;
            case 6:
                FingerG2CV2View fingerG2CV2View = new FingerG2CV2View(this.o);
                switch (this.on) {
                    case 1:
                    default:
                        i2 = 501;
                        break;
                    case 2:
                        if (this.n == null) {
                            i2 = 503;
                            break;
                        }
                        break;
                    case 3:
                        i2 = 507;
                        break;
                    case 4:
                        this.m.post(new AnonymousClass2(fingerG2CV2View));
                        i2 = 505;
                        break;
                    case 5:
                    case 6:
                        i2 = 504;
                        break;
                }
                fingerG2CV2View.setFingerViewMode(i2);
                fingerG2CV2View.setLayoutParams(n(i));
                baseG2CV2View = fingerG2CV2View;
                baseG2CV2View2 = baseG2CV2View;
                break;
            case 7:
                FullOrientationG2CV2View fullOrientationG2CV2View = new FullOrientationG2CV2View(this.o);
                switch (this.on) {
                    case 1:
                    default:
                        i2 = 501;
                        break;
                    case 2:
                        break;
                    case 3:
                        i2 = 507;
                        break;
                    case 4:
                        o(fullOrientationG2CV2View);
                        i2 = 505;
                        break;
                    case 5:
                    case 6:
                        o(fullOrientationG2CV2View);
                        i2 = 504;
                        break;
                }
                fullOrientationG2CV2View.setViewMode(i2);
                fullOrientationG2CV2View.setLayoutParams(n(i));
                baseG2CV2View = fullOrientationG2CV2View;
                baseG2CV2View2 = baseG2CV2View;
                break;
            case 8:
                BaseG2CV2View luckyBagG2CV2View = new LuckyBagG2CV2View(this.o);
                luckyBagG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = luckyBagG2CV2View;
                break;
            case 9:
                BaseG2CV2View chopOnceG2CV2View = new ChopOnceG2CV2View(this.o);
                chopOnceG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = chopOnceG2CV2View;
                break;
            case 10:
                BaseG2CV2View puzzleV2G2CV2View = new PuzzleV2G2CV2View(this.o);
                puzzleV2G2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = puzzleV2G2CV2View;
                break;
            case 11:
                BaseG2CV2View gestureNewG2CV2View = new GestureNewG2CV2View(this.o);
                gestureNewG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = gestureNewG2CV2View;
                break;
            case 12:
                BaseG2CV2View fingerNewG2CV2View = new FingerNewG2CV2View(this.o);
                fingerNewG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = fingerNewG2CV2View;
                break;
            case 13:
                FingerSlideUpG2CV2View fingerSlideUpG2CV2View = new FingerSlideUpG2CV2View(this.o);
                fingerSlideUpG2CV2View.setLayoutParams(n(i));
                baseG2CV2View2 = fingerSlideUpG2CV2View;
                if (this.on == 2) {
                    baseG2CV2View2 = fingerSlideUpG2CV2View;
                    if (!com.thinkup.basead.m.oo.o(this.oo)) {
                        fingerSlideUpG2CV2View.updateIsEmptyHalfInterLayout();
                        baseG2CV2View2 = fingerSlideUpG2CV2View;
                        break;
                    }
                }
                break;
            default:
                baseG2CV2View2 = null;
                break;
        }
        int i3 = this.on;
        if (i3 != 5 && i3 != 6) {
            return baseG2CV2View2;
        }
        baseG2CV2View2.setVisibility(4);
        this.m.post(new AnonymousClass4(i, baseG2CV2View2));
        return baseG2CV2View2;
    }

    private RelativeLayout.LayoutParams n(int i) {
        if (i != 13) {
            switch (i) {
                case 1:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 2:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 3:
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(13);
                    return layoutParams;
                case 4:
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                    if (this.on != 2 && this.nn == 1) {
                        layoutParams2.setMargins(0, 0, 0, o0o.o(this.m.getContext(), 290.0f));
                        layoutParams2.addRule(12);
                        return layoutParams2;
                    }
                    layoutParams2.addRule(13);
                    return layoutParams2;
                case 5:
                    if (this.on == 2) {
                        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, o0o.o(this.m.getContext(), 48.0f));
                        layoutParams3.setMargins(o0o.o(this.m.getContext(), 36.0f), 0, o0o.o(this.m.getContext(), 36.0f), 0);
                        layoutParams3.addRule(13);
                        return layoutParams3;
                    }
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(o0o.o(this.m.getContext(), 300.0f), o0o.o(this.m.getContext(), 48.0f));
                    if (this.nn == 2) {
                        layoutParams4.setMargins(0, 0, o0o.o(this.m.getContext(), 24.0f), o0o.o(this.m.getContext(), 96.0f));
                        layoutParams4.addRule(11);
                        layoutParams4.addRule(12);
                        return layoutParams4;
                    }
                    layoutParams4.setMargins(0, 0, 0, o0o.o(this.m.getContext(), 290.0f));
                    layoutParams4.addRule(14);
                    layoutParams4.addRule(12);
                    return layoutParams4;
                case 6:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 7:
                    return new RelativeLayout.LayoutParams(-1, -1);
                case 8:
                case 9:
                case 10:
                    return new RelativeLayout.LayoutParams(-1, -1);
                default:
                    return new RelativeLayout.LayoutParams(-2, -2);
            }
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        int i2 = this.on;
        if (i2 == 3) {
            layoutParams5.addRule(12);
            return layoutParams5;
        }
        if (i2 == 2) {
            layoutParams5.addRule(12);
            return layoutParams5;
        }
        if (i2 == 1) {
            layoutParams5.addRule(12);
        }
        return layoutParams5;
    }

    private void o(FullOrientationG2CV2View fullOrientationG2CV2View) {
        this.m.post(new Runnable() { // from class: com.thinkup.basead.ui.guidetoclickv2.m.3
            final /* synthetic */ FullOrientationG2CV2View o;

            public AnonymousClass3(FullOrientationG2CV2View fullOrientationG2CV2View2) {
                fullOrientationG2CV2View = fullOrientationG2CV2View2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m mVar = m.this;
                if (mVar.m != null) {
                    int iO = o0o.o(mVar.o, 120.0f);
                    int iMin = Math.min(m.this.m.getMeasuredWidth(), m.this.m.getMeasuredHeight());
                    if (iMin < iO) {
                        fullOrientationG2CV2View.updateSize(iMin);
                        m.this.n.setVisibility(0);
                    }
                }
            }
        });
    }

    private void o(int i, View view) {
        int i2 = this.on;
        if (i2 == 5 || i2 == 6) {
            view.setVisibility(4);
            this.m.post(new AnonymousClass4(i, view));
        }
    }

    public static /* synthetic */ BaseG2CV2View o(m mVar, int i) {
        String strOmo;
        BaseG2CV2View baseG2CV2View;
        BaseG2CV2View baseG2CV2View2;
        int i2 = 502;
        switch (i) {
            case 1:
                GestureG2CV2View gestureG2CV2View = new GestureG2CV2View(mVar.o);
                gestureG2CV2View.setLayoutParams(mVar.n(i));
                gestureG2CV2View.setVerticalLandscape(mVar.n == null);
                baseG2CV2View2 = gestureG2CV2View;
                break;
            case 2:
                PicVerifyG2CV2View picVerifyG2CV2View = new PicVerifyG2CV2View(mVar.o);
                picVerifyG2CV2View.loadImage(mVar.oo.on0());
                picVerifyG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = picVerifyG2CV2View;
                break;
            case 3:
                QuestionDialogG2CV2View questionDialogG2CV2View = new QuestionDialogG2CV2View(mVar.o);
                questionDialogG2CV2View.setLayoutParams(mVar.n(i));
                if (!TextUtils.isEmpty(mVar.oo.om0())) {
                    strOmo = mVar.oo.om0();
                } else if (!TextUtils.isEmpty(mVar.oo.omo())) {
                    strOmo = mVar.oo.omo();
                } else {
                    strOmo = "";
                }
                questionDialogG2CV2View.setQuestionAnswer(strOmo, mVar.nm);
                baseG2CV2View2 = questionDialogG2CV2View;
                break;
            case 4:
                BaseG2CV2View hintTextG2CV2View = new HintTextG2CV2View(mVar.o);
                hintTextG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = hintTextG2CV2View;
                break;
            case 5:
                BaseG2CV2View jumpConfirmG2CV2View = new JumpConfirmG2CV2View(mVar.o);
                jumpConfirmG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = jumpConfirmG2CV2View;
                break;
            case 6:
                FingerG2CV2View fingerG2CV2View = new FingerG2CV2View(mVar.o);
                switch (mVar.on) {
                    case 1:
                    default:
                        i2 = 501;
                        break;
                    case 2:
                        if (mVar.n == null) {
                            i2 = 503;
                            break;
                        }
                        break;
                    case 3:
                        i2 = 507;
                        break;
                    case 4:
                        mVar.m.post(mVar.new AnonymousClass2(fingerG2CV2View));
                        i2 = 505;
                        break;
                    case 5:
                    case 6:
                        i2 = 504;
                        break;
                }
                fingerG2CV2View.setFingerViewMode(i2);
                fingerG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View = fingerG2CV2View;
                baseG2CV2View2 = baseG2CV2View;
                break;
            case 7:
                FullOrientationG2CV2View fullOrientationG2CV2View = new FullOrientationG2CV2View(mVar.o);
                switch (mVar.on) {
                    case 1:
                    default:
                        i2 = 501;
                        break;
                    case 2:
                        break;
                    case 3:
                        i2 = 507;
                        break;
                    case 4:
                        mVar.o(fullOrientationG2CV2View);
                        i2 = 505;
                        break;
                    case 5:
                    case 6:
                        mVar.o(fullOrientationG2CV2View);
                        i2 = 504;
                        break;
                }
                fullOrientationG2CV2View.setViewMode(i2);
                fullOrientationG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View = fullOrientationG2CV2View;
                baseG2CV2View2 = baseG2CV2View;
                break;
            case 8:
                BaseG2CV2View luckyBagG2CV2View = new LuckyBagG2CV2View(mVar.o);
                luckyBagG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = luckyBagG2CV2View;
                break;
            case 9:
                BaseG2CV2View chopOnceG2CV2View = new ChopOnceG2CV2View(mVar.o);
                chopOnceG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = chopOnceG2CV2View;
                break;
            case 10:
                BaseG2CV2View puzzleV2G2CV2View = new PuzzleV2G2CV2View(mVar.o);
                puzzleV2G2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = puzzleV2G2CV2View;
                break;
            case 11:
                BaseG2CV2View gestureNewG2CV2View = new GestureNewG2CV2View(mVar.o);
                gestureNewG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = gestureNewG2CV2View;
                break;
            case 12:
                BaseG2CV2View fingerNewG2CV2View = new FingerNewG2CV2View(mVar.o);
                fingerNewG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = fingerNewG2CV2View;
                break;
            case 13:
                FingerSlideUpG2CV2View fingerSlideUpG2CV2View = new FingerSlideUpG2CV2View(mVar.o);
                fingerSlideUpG2CV2View.setLayoutParams(mVar.n(i));
                baseG2CV2View2 = fingerSlideUpG2CV2View;
                if (mVar.on == 2) {
                    baseG2CV2View2 = fingerSlideUpG2CV2View;
                    if (!com.thinkup.basead.m.oo.o(mVar.oo)) {
                        fingerSlideUpG2CV2View.updateIsEmptyHalfInterLayout();
                        baseG2CV2View2 = fingerSlideUpG2CV2View;
                        break;
                    }
                }
                break;
            default:
                baseG2CV2View2 = null;
                break;
        }
        int i3 = mVar.on;
        if (i3 != 5 && i3 != 6) {
            return baseG2CV2View2;
        }
        baseG2CV2View2.setVisibility(4);
        mVar.m.post(mVar.new AnonymousClass4(i, baseG2CV2View2));
        return baseG2CV2View2;
    }

    private static /* synthetic */ void m(m mVar, int i) {
        if (i != 3 && i != 4 && i != 6 && i != 13) {
            View view = mVar.n;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = mVar.n;
        if (view2 != null) {
            if (i == 13) {
                view2.setBackgroundResource(o0o.o(mVar.o, "myoffer_mask_half_shadow_bg", mn.n));
            }
            mVar.n.setVisibility(0);
        }
    }
}
