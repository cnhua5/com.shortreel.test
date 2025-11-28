package com.thinkup.basead.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.on.mo;
import com.thinkup.basead.oo;
import com.thinkup.basead.ui.BaseEndCardView;
import com.thinkup.basead.ui.MraidEndCardView;
import com.thinkup.basead.ui.PanelView;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.ui.improveclick.n;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.basead.ui.web.WebProgressBarView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.o0.o0;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* loaded from: classes7.dex */
public abstract class BaseScreenTUView extends BaseTUView {
    public static final int FORMAT_INTERSTITIAL = 3;
    public static final int FORMAT_REWARD_VIDEO = 1;
    public static final String TAG = "BaseScreenTUView";
    protected int m;
    protected boolean m0;
    protected int m00;
    protected int m0m;
    protected int m0o;
    protected int mm;
    protected long mn;
    protected int mo;
    protected int n;
    protected long n0;
    protected boolean nm;
    private long nmm;
    private long nmn;
    private long nmo;
    protected boolean nn;
    private long nn0;
    private long nnm;
    private boolean nnn;
    private long nno;
    protected boolean no;
    protected int o;
    protected int o0;
    protected float o00;
    private boolean o000;
    private boolean o00m;
    private oo o00n;
    private boolean o00o;
    protected PanelView o0m;
    protected BaseEndCardView o0n;
    protected RelativeLayout o0o;
    private CountDownView o0o0;
    private WebProgressBarView o0om;
    private ValueAnimator o0oo;
    protected int om;
    protected View om0;
    protected com.thinkup.basead.ui.component.m omm;
    protected mo omn;
    com.thinkup.basead.ui.om.o omo;
    protected int on;
    protected boolean on0;
    Runnable onm;
    protected int onn;
    protected boolean ono;
    protected int oo;
    protected n oo0;
    protected ViewGroup oom;
    protected MuteImageView oon;
    protected CloseImageView ooo;

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$1 */
    public class AnonymousClass1 implements o.InterfaceC0509o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
        public final com.thinkup.basead.o0.o m() {
            return BaseScreenTUView.this.no0();
        }

        @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
        public final mm o() {
            return BaseScreenTUView.this.mo();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$10 */
    public class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseScreenTUView.super.n0m();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$11 */
    public class AnonymousClass11 implements BasePlayerView.o {
        public AnonymousClass11() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void n() {
            BaseScreenTUView baseScreenTUView;
            com.thinkup.basead.ui.om.n nVar;
            mo moVar = BaseScreenTUView.this.omn;
            if (moVar != null) {
                moVar.m();
            }
            if (BaseScreenTUView.this.om() != 100) {
                BaseScreenTUView.this.mnn();
            }
            if (BaseScreenTUView.this.mo0.nn.mn0() != 1) {
                if (BaseScreenTUView.this.mmo() != null && (nVar = (baseScreenTUView = BaseScreenTUView.this).n0n) != null) {
                    nVar.o(baseScreenTUView.mmo());
                }
                BaseScreenTUView.this.m(2);
                return;
            }
            BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
            baseScreenTUView2.mnm = true;
            if (baseScreenTUView2.no) {
                baseScreenTUView2.mno();
            } else {
                baseScreenTUView2.n0();
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(int i) {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o0() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void om() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void oo() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m(int i) {
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            com.thinkup.basead.ui.component.o oVar = baseScreenTUView.n00;
            if (oVar != null) {
                BaseScreenTUView.o(baseScreenTUView, oVar.mo());
            }
            oon oonVar = BaseScreenTUView.this.mo0.nn;
            if ((oonVar == null || oonVar.onn() != 1) && !BaseScreenTUView.this.mmm()) {
                return;
            }
            BaseScreenTUView.this.o(i, 3);
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o() {
            if (BaseScreenTUView.this.n0o != null) {
                HashMap map = new HashMap();
                map.put("video_length", Long.valueOf(BaseScreenTUView.this.n00.m0()));
                BaseScreenTUView.this.n0o.o(map);
            }
            BaseScreenTUView.this.m00();
            BaseScreenTUView.this.n0m();
            BaseScreenTUView.m(BaseScreenTUView.this);
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m(long j) {
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            baseScreenTUView.mn = j;
            mo moVar = baseScreenTUView.omn;
            if (moVar != null) {
                moVar.on();
            }
            BaseScreenTUView.this.n(j);
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(long j) {
            if (BaseScreenTUView.this.mmo) {
                return;
            }
            BaseScreenTUView.this.o(j);
            BaseScreenTUView.this.m(j);
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            if (!baseScreenTUView.ono) {
                baseScreenTUView.o0(0);
                BaseScreenTUView.this.n(0);
                BaseScreenTUView.this.ono = true;
            }
            BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
            int i = baseScreenTUView2.on;
            if (i >= 0 && j >= i) {
                baseScreenTUView2.mo0();
            }
            if (BaseScreenTUView.this.om() != 100) {
                BaseScreenTUView baseScreenTUView3 = BaseScreenTUView.this;
                if (j >= baseScreenTUView3.n0) {
                    baseScreenTUView3.mnn();
                }
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(om omVar) {
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            baseScreenTUView.mnm = true;
            mo moVar = baseScreenTUView.omn;
            if (moVar != null) {
                moVar.m0();
            }
            BaseScreenTUView.this.o(omVar);
            if (BaseScreenTUView.this.om() != 100 && BaseScreenTUView.this.mo0.nn.o00() == 1) {
                BaseScreenTUView.this.mnn();
            }
            BaseScreenTUView.this.mon();
            BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
            if (!baseScreenTUView2.no) {
                baseScreenTUView2.n0();
            } else {
                baseScreenTUView2.mno();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$12 */
    public class AnonymousClass12 implements o {
        public AnonymousClass12() {
        }

        @Override // com.thinkup.basead.ui.BaseScreenTUView.o
        public final void o(List<Bitmap> list) {
            com.thinkup.basead.ui.component.o oVar;
            if (BaseScreenTUView.this.mm == 5 && (list == null || list.size() == 0)) {
                BaseScreenTUView.this.mm = 1;
            }
            if (BaseScreenTUView.this.mm == 2 && !on.o().m(m.o0.mo)) {
                BaseScreenTUView.this.mm = 1;
            }
            BaseScreenTUView.this.o(list);
            if (!BaseScreenTUView.this.nnn || (oVar = BaseScreenTUView.this.n00) == null || oVar.mm()) {
                return;
            }
            BaseScreenTUView.this.o0m();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$13 */
    public class AnonymousClass13 implements Runnable {
        public AnonymousClass13() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseScreenTUView.this.mo0();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$15 */
    public class AnonymousClass15 implements BaseEndCardView.o {
        public AnonymousClass15() {
        }

        @Override // com.thinkup.basead.ui.BaseEndCardView.o
        public final void o() {
        }

        @Override // com.thinkup.basead.ui.BaseEndCardView.o
        public final void o(int i) {
            String str = BaseScreenTUView.TAG;
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            baseScreenTUView.o(1, baseScreenTUView.mnm ? 7 : 3);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$16 */
    public class AnonymousClass16 implements oo.o {
        public AnonymousClass16() {
        }

        @Override // com.thinkup.basead.oo.o
        public final void m() {
            BaseScreenTUView.this.a_(122);
            BaseScreenTUView.this.o0o();
        }

        @Override // com.thinkup.basead.oo.o
        public final void o() {
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseScreenTUView.o0(BaseScreenTUView.this);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$3 */
    public class AnonymousClass3 implements PanelView.o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.basead.ui.PanelView.o
        public final void o(int i, int i2) {
            BaseScreenTUView.this.o(i, i2);
        }

        @Override // com.thinkup.basead.ui.PanelView.o
        public final boolean o() {
            if (!BaseScreenTUView.this.omm()) {
                return false;
            }
            BaseScreenTUView.this.o(4, 5);
            return true;
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            com.thinkup.basead.ui.component.o oVar = baseScreenTUView.n00;
            if (oVar == null || baseScreenTUView.oon == null) {
                return;
            }
            if (oVar.om()) {
                BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
                baseScreenTUView2.nn = false;
                baseScreenTUView2.oon.setMute(false);
                BaseScreenTUView.this.n00.n(false);
                return;
            }
            BaseScreenTUView baseScreenTUView3 = BaseScreenTUView.this;
            baseScreenTUView3.nn = true;
            baseScreenTUView3.oon.setMute(true);
            BaseScreenTUView.this.n00.n(true);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseScreenTUView.this.ono();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$6 */
    public class AnonymousClass6 implements View.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseScreenTUView.this.nm();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ o o;

        /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$7$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ List o;

            public AnonymousClass1(List list) {
                list = list;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o oVar = AnonymousClass7.this.o;
                if (oVar != null) {
                    oVar.o(list);
                }
            }
        }

        /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$7$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ List o;

            public AnonymousClass2(List list) {
                list = list;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o oVar = AnonymousClass7.this.o;
                if (oVar != null) {
                    oVar.o(list);
                }
            }
        }

        public AnonymousClass7(o oVar) {
            this.o = oVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws NoSuchAlgorithmException {
            com.thinkup.core.o0.m mVarM = o0.o(BaseScreenTUView.this.getContext()).m(o0n.m().o00());
            List<String> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            int i = BaseScreenTUView.this.mm;
            int iMin = 0;
            if (i == 2) {
                arrayList = mVarM.nn();
            } else if (i == 3) {
                arrayList = mVarM.o0o();
            } else if (i == 5) {
                arrayList = mVarM.o00();
                boolean z = arrayList.size() >= 4;
                if (z) {
                    for (int i2 = 0; i2 < 4; i2++) {
                        String str = arrayList.get(i2);
                        if (TextUtils.isEmpty(str) || !com.thinkup.basead.m.n.o0.m(str, 3)) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    arrayList.clear();
                }
            }
            if (arrayList.size() == 0) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.BaseScreenTUView.7.1
                    final /* synthetic */ List o;

                    public AnonymousClass1(List arrayList22) {
                        list = arrayList22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        o oVar = AnonymousClass7.this.o;
                        if (oVar != null) {
                            oVar.o(list);
                        }
                    }
                });
                return;
            }
            if (arrayList.size() > 0) {
                try {
                    iMin = Math.min(BaseScreenTUView.this.getResources().getDisplayMetrics().widthPixels, BaseScreenTUView.this.getResources().getDisplayMetrics().heightPixels) / 2;
                } catch (Throwable unused) {
                }
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    Bitmap bitmapM = com.thinkup.core.common.res.m.o(BaseScreenTUView.this.getContext()).m(new com.thinkup.core.common.res.oo(3, it.next()), iMin, iMin);
                    if (bitmapM != null) {
                        arrayList22.add(bitmapM);
                    }
                }
                if (arrayList22.size() != arrayList.size()) {
                    arrayList22.clear();
                }
            }
            o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.BaseScreenTUView.7.2
                final /* synthetic */ List o;

                public AnonymousClass2(List arrayList22) {
                    list = arrayList22;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o oVar = AnonymousClass7.this.o;
                    if (oVar != null) {
                        oVar.o(list);
                    }
                }
            });
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$8 */
    public class AnonymousClass8 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass8() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            View view = BaseScreenTUView.this.om0;
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$9 */
    public class AnonymousClass9 implements n.o {
        public AnonymousClass9() {
        }

        @Override // com.thinkup.basead.ui.improveclick.n.o
        public final void m() {
            BaseScreenTUView.this.ono();
        }

        @Override // com.thinkup.basead.ui.improveclick.n.o
        public final View n() {
            View view = BaseScreenTUView.this.mnn;
            if (view == null || !(view instanceof CTAButtonLayout)) {
                return null;
            }
            return ((CTAButtonLayout) view).getSubCloseView();
        }

        @Override // com.thinkup.basead.ui.improveclick.n.o
        public final View o() {
            return BaseScreenTUView.this.mmo();
        }

        @Override // com.thinkup.basead.ui.improveclick.n.o
        public final void o0() {
            Context context = BaseScreenTUView.this.getContext();
            if (!(context instanceof Activity) || context.getResources().getConfiguration().orientation == 1) {
                return;
            }
            ((Activity) context).setRequestedOrientation(1);
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            int i = baseScreenTUView.n;
            int i2 = baseScreenTUView.o0;
            if (i > i2) {
                int i3 = i + i2;
                baseScreenTUView.n = i3;
                int i4 = i3 - i2;
                baseScreenTUView.o0 = i4;
                baseScreenTUView.n = i3 - i4;
            }
        }

        @Override // com.thinkup.basead.ui.improveclick.n.o
        public final void o(boolean z) {
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            baseScreenTUView.on0 = z;
            if (z) {
                baseScreenTUView.a_(119);
            }
        }
    }

    public interface o {
        void o(List<Bitmap> list);
    }

    public BaseScreenTUView(Context context) {
        super(context);
        this.mm = 100;
        this.nnn = false;
        this.onm = new Runnable() { // from class: com.thinkup.basead.ui.BaseScreenTUView.10
            public AnonymousClass10() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseScreenTUView.super.n0m();
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void nmm() {
        /*
            r7 = this;
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.m00()
            if (r0 <= 0) goto L16
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.m00()
            int r0 = r0 * 1000
        L14:
            long r0 = (long) r0
            goto L1f
        L16:
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.m00()
            goto L14
        L1f:
            r7.nmo = r0
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.m0o()
            if (r0 <= 0) goto L37
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.m0o()
            int r0 = r0 * 1000
        L35:
            long r0 = (long) r0
            goto L40
        L37:
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.m0o()
            goto L35
        L40:
            r7.nmm = r0
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L52
            long r4 = r7.nmo
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L52
            long r4 = r4 + r0
            r7.nmn = r4
            goto L54
        L52:
            r7.nmn = r0
        L54:
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            long r0 = r0.oo0o()
            r7.nn0 = r0
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            long r0 = r0.oo0m()
            r7.nno = r0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L71
            long r2 = r7.nn0
            long r2 = r2 + r0
            r7.nnm = r2
        L71:
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.mo0()
            int r0 = r0 * 1000
            r7.on = r0
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.m0n()
            r1 = 1
            if (r0 != 0) goto L8a
            r0 = r1
            goto L8b
        L8a:
            r0 = 0
        L8b:
            r7.nn = r0
            int r0 = r7.o
            if (r1 != r0) goto Lcb
            com.thinkup.core.common.on.ooo r0 = r7.moo
            boolean r0 = r0.mom()
            if (r0 == 0) goto L9e
            r0 = 100
            r7.mm = r0
            goto Lc1
        L9e:
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.o00m()
            if (r0 != r1) goto Lad
            r0 = 101(0x65, float:1.42E-43)
            r7.mm = r0
            goto Lc1
        Lad:
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.o00n()
            if (r0 <= 0) goto Lc1
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.o00n()
            r7.mm = r0
        Lc1:
            com.thinkup.core.common.on.oom r0 = r7.mo0
            com.thinkup.core.common.on.oon r0 = r0.nn
            long r0 = r0.nn()
            r7.n0 = r0
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.BaseScreenTUView.nmm():void");
    }

    private void nmn() {
        if (nom() && !com.thinkup.basead.m.n.o0.o(this.mo0, this.moo) && this.o0n == null) {
            this.o0n = m(true);
        }
    }

    private void nn0() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.n = i;
        int i2 = displayMetrics.heightPixels;
        this.o0 = i2;
        this.onn = i;
        this.m00 = i2;
    }

    private void nnm() {
        if (this.o0n == null) {
            this.o0n = m(false);
        }
        moo();
        mom();
    }

    private void nnn() {
        this.mo = no();
        EndCardView endCardView = new EndCardView(getContext(), this.moo, this.mo0);
        endCardView.setSize(this.n, this.o0);
        endCardView.init(false, false, new AnonymousClass15());
        this.o0n = endCardView;
        moo();
        endCardView.load();
        if (o(this.mo)) {
            m0o();
            PanelView panelViewMn0 = mn0();
            if (panelViewMn0 != null && panelViewMn0.getVisibility() == 0) {
                if (panelViewMn0.getCTAButton() == null || panelViewMn0.getCTAButton().getVisibility() != 0) {
                    this.mno = panelViewMn0;
                } else {
                    this.mno = panelViewMn0.getCTAButton();
                }
            }
        }
        mom();
    }

    private void nno() {
        if (this.mm == 100) {
            o((List<Bitmap>) null);
        } else {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass7(new AnonymousClass12()), 2);
        }
    }

    private void o0(long j) {
        if (this.m0 && this.nmo == -1) {
            long j2 = this.nmm;
            if (j2 != 0) {
                this.nmo = j;
                if (j2 > 0) {
                    this.nmn = j + j2;
                }
                m0o();
            }
        }
    }

    private void o000() {
        if (this.oo0 == null) {
            this.oo0 = new n(this.o0o);
        }
        this.oo0.m();
    }

    private void o00m() {
        mo moVar = this.omn;
        if (moVar != null) {
            moVar.o();
        }
    }

    private void o00n() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.oo();
        }
    }

    private void o00o() {
        n nVar = this.oo0;
        if (nVar != null) {
            nVar.n();
        }
    }

    private void o0o0() {
        o0(4);
    }

    private void o0om() {
        View view = this.om0;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.om0.setVisibility(8);
    }

    private void o0oo() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar == null || !oVar.o()) {
            return;
        }
        if (!mm0() || this.mnm) {
            mno();
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        this.omn = null;
        BaseEndCardView baseEndCardView = this.o0n;
        if (baseEndCardView != null) {
            baseEndCardView.o();
        }
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.o00();
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void e_() {
        super.e_();
        mn mnVar = this.n0o;
        if (mnVar != null) {
            mnVar.o(new n.o() { // from class: com.thinkup.basead.ui.BaseScreenTUView.9
                public AnonymousClass9() {
                }

                @Override // com.thinkup.basead.ui.improveclick.n.o
                public final void m() {
                    BaseScreenTUView.this.ono();
                }

                @Override // com.thinkup.basead.ui.improveclick.n.o
                public final View n() {
                    View view = BaseScreenTUView.this.mnn;
                    if (view == null || !(view instanceof CTAButtonLayout)) {
                        return null;
                    }
                    return ((CTAButtonLayout) view).getSubCloseView();
                }

                @Override // com.thinkup.basead.ui.improveclick.n.o
                public final View o() {
                    return BaseScreenTUView.this.mmo();
                }

                @Override // com.thinkup.basead.ui.improveclick.n.o
                public final void o0() {
                    Context context = BaseScreenTUView.this.getContext();
                    if (!(context instanceof Activity) || context.getResources().getConfiguration().orientation == 1) {
                        return;
                    }
                    ((Activity) context).setRequestedOrientation(1);
                    BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                    int i = baseScreenTUView.n;
                    int i2 = baseScreenTUView.o0;
                    if (i > i2) {
                        int i3 = i + i2;
                        baseScreenTUView.n = i3;
                        int i4 = i3 - i2;
                        baseScreenTUView.o0 = i4;
                        baseScreenTUView.n = i3 - i4;
                    }
                }

                @Override // com.thinkup.basead.ui.improveclick.n.o
                public final void o(boolean z) {
                    BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                    baseScreenTUView.on0 = z;
                    if (z) {
                        baseScreenTUView.a_(119);
                    }
                }
            });
        }
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.o(this.n0o);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void f_() {
        int i;
        if (this.omn != null) {
            int i2 = this.mm;
            if (i2 != 1) {
                i = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        i = 5;
                        if (i2 != 4) {
                            i = i2 != 5 ? i2 != 101 ? 1 : 7 : 6;
                        }
                    } else {
                        i = 4;
                    }
                }
            } else {
                i = this.mo0.nn.o00n() == 1 ? 2 : 8;
            }
            com.thinkup.basead.on.mm mmVar = new com.thinkup.basead.on.mm();
            mmVar.n = i;
            if ((this instanceof LetterFullScreenTUView) || (this instanceof LetterHalfScreenTUView)) {
                mmVar.o0 = 1;
            } else {
                mmVar.o0 = 2;
            }
            if (this instanceof FullScreenTUView) {
                mmVar.om = false;
            } else {
                mmVar.om = true;
            }
            mmVar.on = this.mo0.nn.on0m();
            this.omn.o(mmVar);
        }
    }

    public float getCloseButtonScaleFactor() {
        return this.o00;
    }

    public long getHideBannerTime() {
        return this.nmn;
    }

    public int getPlayerViewType() {
        return this.mm;
    }

    public long getShowBannerTime() {
        return this.nmo;
    }

    public void handleFullScreenClick() {
    }

    public boolean hasReward() {
        return this.nm;
    }

    public void init() {
        m();
        if (this.no) {
            n0();
            return;
        }
        int i = this.o;
        if (1 == i) {
            if (this.mm == 100) {
                o((List<Bitmap>) null);
            } else {
                com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass7(new AnonymousClass12()), 2);
            }
            nmn();
            return;
        }
        if (3 == i) {
            if (com.thinkup.basead.m.oo.o(this.moo, this.mo0)) {
                mn();
                nmn();
            } else {
                n0();
                if (nom()) {
                    return;
                }
                super.n0m();
            }
        }
    }

    public boolean isShowEndCard() {
        return this.no;
    }

    public boolean isVideoMute() {
        return this.nn;
    }

    public void m() {
        this.o0o = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_rl_root", "id"));
        this.ooo = (CloseImageView) findViewById(o0o.o(getContext(), "myoffer_btn_close_id", "id"));
        this.o0m = (PanelView) findViewById(o0o.o(getContext(), "myoffer_banner_view_id", "id"));
        this.o0o0 = (CountDownView) findViewById(o0o.o(getContext(), "myoffer_count_down_view_id", "id"));
        this.oon = (MuteImageView) findViewById(o0o.o(getContext(), "myoffer_btn_mute_id", "id"));
        this.oom = (ViewGroup) findViewById(o0o.o(getContext(), "myoffer_feedback_ll_id", "id"));
        com.thinkup.basead.ui.component.o oVar = new com.thinkup.basead.ui.component.o(this, this.mo0, this.moo, this.m);
        this.n00 = oVar;
        oVar.o(om());
        mn mnVar = this.n0o;
        if (mnVar != null) {
            this.n00.o(mnVar);
            HashMap map = new HashMap();
            map.put(om.o.oo, Integer.valueOf(this.onn > this.m00 ? 2 : 1));
            this.n0o.o(map);
        }
        this.n00.o(new o.InterfaceC0509o() { // from class: com.thinkup.basead.ui.BaseScreenTUView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
            public final com.thinkup.basead.o0.o m() {
                return BaseScreenTUView.this.no0();
            }

            @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
            public final mm o() {
                return BaseScreenTUView.this.mo();
            }
        });
        WebProgressBarView webProgressBarView = (WebProgressBarView) findViewById(o0o.o(getContext(), "myoffer_player_view_progress_bar_id", "id"));
        this.o0om = webProgressBarView;
        this.omm = new com.thinkup.basead.ui.component.m(this.mo0.nn, this.o0o0, webProgressBarView);
        m0();
        o0(4);
        omn();
        on0();
        onn();
        om0();
        omo();
        this.m0 = o(this.mo);
    }

    public void m0() {
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.moo, this.mo0);
        this.omo = oVar;
        oVar.m(this);
    }

    public void m00() {
        o0(0);
        n(0);
    }

    public void m0m() {
        if (mn0() == null || mn0().getVisibility() == 8) {
            return;
        }
        mn0().setVisibility(8);
    }

    public final void m0n() {
        if (mmn() == null || mmn().getVisibility() == 0) {
            return;
        }
        mmn().setVisibility(0);
    }

    public void m0o() {
        PanelView panelViewMn0 = mn0();
        if (panelViewMn0 != null) {
            if (panelViewMn0.getVisibility() != 0) {
                a_(104);
                panelViewMn0.setVisibility(0);
            }
            if (panelViewMn0.getCTAButton() == null || panelViewMn0.getCTAButton().getVisibility() != 0) {
                return;
            }
            View view = this.mnn;
            if (view == null || !view.equals(panelViewMn0.getCTAButton())) {
                if (this.mnn != null && (panelViewMn0.getCTAButton() instanceof CTAButtonLayout)) {
                    View view2 = this.mnn;
                    if (view2 instanceof CTAButtonLayout) {
                        String majorCTAText = ((CTAButtonLayout) view2).getMajorCTAText();
                        if (!TextUtils.isEmpty(majorCTAText)) {
                            ((CTAButtonLayout) panelViewMn0.getCTAButton()).setMajorCTAText(majorCTAText);
                        }
                    }
                }
                this.mnn = panelViewMn0.getCTAButton();
            }
        }
    }

    public void mm() {
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final boolean mm0() {
        return com.thinkup.basead.m.oo.o(this.moo, this.mo0);
    }

    public final boolean mmm() {
        com.thinkup.basead.ui.component.o oVar;
        return this.o == 1 && this.mm == 101 && (oVar = this.n00) != null && oVar.on();
    }

    public ViewGroup mmn() {
        return this.oom;
    }

    public CloseImageView mmo() {
        return this.ooo;
    }

    public void mn() {
        o(new ArrayList());
    }

    public PanelView mn0() {
        return this.o0m;
    }

    public void mnm() {
        View view = this.om0;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        ValueAnimator valueAnimator = this.o0oo;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.2f, 1.0f);
        this.o0oo = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.o0oo.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.BaseScreenTUView.8
            public AnonymousClass8() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                View view2 = BaseScreenTUView.this.om0;
                if (view2 != null) {
                    view2.setAlpha(fFloatValue);
                }
            }
        });
        this.o0oo.start();
        this.om0.setAlpha(0.2f);
        this.om0.setVisibility(0);
    }

    public void mnn() {
        mo moVar;
        if (1 == this.o) {
            mo0();
            if (this.nm) {
                return;
            }
            this.nm = true;
            if (this.mmo || (moVar = this.omn) == null) {
                return;
            }
            moVar.n();
        }
    }

    public void mno() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.m();
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final mm mo() {
        mm mmVar = new mm(this.mo0, this.mmn);
        mmVar.on = getWidth();
        mmVar.m0 = getHeight();
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            mmVar.mm = oVar.o0(true);
        }
        try {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            mmVar.nm = iArr[0];
            mmVar.nn = iArr[1];
        } catch (Throwable unused) {
        }
        mmVar.o00 = 100;
        com.thinkup.basead.ui.component.o oVar2 = this.n00;
        if (oVar2 != null) {
            mmVar.mm = oVar2.o0(true);
        }
        mmVar.o0o = this.no0;
        return mmVar;
    }

    public void mo0() {
        oon oonVar;
        m0n();
        this.o00o = true;
        View view = this.mnn;
        if (view != null && (view instanceof CTAButtonLayout) && ((CTAButtonLayout) view).needInterceptCloseViewShow()) {
            ((CTAButtonLayout) this.mnn).activateSubCloseButton();
            boolean z = this.no;
            if (!z) {
                return;
            }
            if (z && mn0() != null && mn0().getVisibility() == 0) {
                return;
            }
        }
        if (mmo() == null || mmo().getVisibility() == 0) {
            return;
        }
        mmo().setVisibility(0);
        oom oomVar = this.mo0;
        com.thinkup.basead.ui.om.m.o(mmo(), this.o00, this.mmm ? 1.0d : (oomVar == null || (oonVar = oomVar.nn) == null) ? 1.0d : oonVar.m000());
    }

    public void mom() {
        oon oonVar;
        a_(103);
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null && oVar.o() && (!mm0() || this.mnm)) {
            mno();
        }
        o0(8);
        if (mmo() != null) {
            oom oomVar = this.mo0;
            com.thinkup.basead.ui.om.m.o(mmo(), this.o00, this.mmm ? 1.0d : (oomVar == null || (oonVar = oomVar.nn) == null) ? 1.0d : oonVar.m000());
        }
        n(8);
        o0om();
    }

    public final void mon() {
        com.thinkup.basead.ui.component.m mVar = this.omm;
        if (mVar != null) {
            mVar.o();
        }
    }

    public abstract void moo();

    public void n0() {
        a_(102);
        this.no = true;
        if (nom()) {
            if (this.o0n == null) {
                this.o0n = m(false);
            }
            moo();
        } else {
            this.mo = no();
            EndCardView endCardView = new EndCardView(getContext(), this.moo, this.mo0);
            endCardView.setSize(this.n, this.o0);
            endCardView.init(false, false, new AnonymousClass15());
            this.o0n = endCardView;
            moo();
            endCardView.load();
            if (o(this.mo)) {
                m0o();
                PanelView panelViewMn0 = mn0();
                if (panelViewMn0 != null && panelViewMn0.getVisibility() == 0) {
                    if (panelViewMn0.getCTAButton() == null || panelViewMn0.getCTAButton().getVisibility() != 0) {
                        this.mno = panelViewMn0;
                    } else {
                        this.mno = panelViewMn0.getCTAButton();
                    }
                }
            }
        }
        mom();
        BaseEndCardView baseEndCardView = this.o0n;
        if (baseEndCardView != null) {
            baseEndCardView.postDelayed(new Runnable() { // from class: com.thinkup.basead.ui.BaseScreenTUView.13
                public AnonymousClass13() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    BaseScreenTUView.this.mo0();
                }
            }, o(this.mo0.nn));
        }
        com.thinkup.basead.m.m.o(6, this.moo, mo());
    }

    public final void n00() {
        super.n0m();
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void n0o() {
        super.n0o();
        o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, com.thinkup.basead.o0.on.nmn));
        if (mm0()) {
            if (this.n0o != null) {
                HashMap map = new HashMap();
                map.put(om.o.mo, com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, com.thinkup.basead.o0.on.nmn).n());
                this.n0o.o(map);
            }
            a_(108);
            this.mnm = true;
            if (!this.no) {
                n0();
            }
            o00n();
            mno();
        }
    }

    public final void nm() {
        oo0();
        if (this.o00n == null) {
            this.o00n = new oo();
        }
        this.o00n.o(getContext(), this.moo, this.mo0, new oo.o() { // from class: com.thinkup.basead.ui.BaseScreenTUView.16
            public AnonymousClass16() {
            }

            @Override // com.thinkup.basead.oo.o
            public final void m() {
                BaseScreenTUView.this.a_(122);
                BaseScreenTUView.this.o0o();
            }

            @Override // com.thinkup.basead.oo.o
            public final void o() {
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void nn() {
        this.o000 = true;
        if (this.oo0 == null) {
            this.oo0 = new n(this.o0o);
        }
        this.oo0.m();
    }

    public abstract int no();

    public abstract boolean o(int i);

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o00() {
        oom oomVar;
        oon oonVar;
        this.o000 = false;
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.BaseScreenTUView.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseScreenTUView.o0(BaseScreenTUView.this);
            }
        });
        if (this.o00m && this.o == 3 && (oomVar = this.mo0) != null && (oonVar = oomVar.nn) != null && oonVar.oo0n()) {
            com.thinkup.basead.ui.component.o oVar = this.n00;
            if (oVar != null) {
                oVar.n();
            }
            m(6);
        }
    }

    public final void o0m() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.o0();
        }
    }

    public final void o0n() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.o(true);
        }
    }

    public final void o0o() {
        this.nnn = true;
        try {
            oo ooVar = this.o00n;
            if (ooVar == null || !ooVar.o()) {
                a_(110);
                o0m();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void om0() {
        PanelView panelView = this.o0m;
        if (panelView != null) {
            panelView.setVisibility(4);
            this.o0m.init(this.moo, this.mo0, this.m, noo(), new PanelView.o() { // from class: com.thinkup.basead.ui.BaseScreenTUView.3
                public AnonymousClass3() {
                }

                @Override // com.thinkup.basead.ui.PanelView.o
                public final void o(int i, int i2) {
                    BaseScreenTUView.this.o(i, i2);
                }

                @Override // com.thinkup.basead.ui.PanelView.o
                public final boolean o() {
                    if (!BaseScreenTUView.this.omm()) {
                        return false;
                    }
                    BaseScreenTUView.this.o(4, 5);
                    return true;
                }
            });
        }
    }

    public final boolean omm() {
        if (!com.thinkup.basead.ui.om.m.o(this.noo, this.mo0)) {
            return false;
        }
        oo ooVar = this.o00n;
        return (ooVar == null || !ooVar.o()) && this.nnn && !this.on0;
    }

    public void omn() {
        MuteImageView muteImageView = this.oon;
        if (muteImageView == null) {
            return;
        }
        if (this.nn) {
            muteImageView.setMute(true);
        } else {
            muteImageView.setMute(false);
        }
        n(4);
        this.oon.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseScreenTUView.4
            public AnonymousClass4() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                com.thinkup.basead.ui.component.o oVar = baseScreenTUView.n00;
                if (oVar == null || baseScreenTUView.oon == null) {
                    return;
                }
                if (oVar.om()) {
                    BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
                    baseScreenTUView2.nn = false;
                    baseScreenTUView2.oon.setMute(false);
                    BaseScreenTUView.this.n00.n(false);
                    return;
                }
                BaseScreenTUView baseScreenTUView3 = BaseScreenTUView.this;
                baseScreenTUView3.nn = true;
                baseScreenTUView3.oon.setMute(true);
                BaseScreenTUView.this.n00.n(true);
            }
        });
    }

    public void omo() {
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void on() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.n = i;
        int i2 = displayMetrics.heightPixels;
        this.o0 = i2;
        this.onn = i;
        this.m00 = i2;
        oon();
    }

    public void on0() {
        if (mmo() != null) {
            this.o00 = o((m) mmo(), false);
            mmo().setVisibility(8);
            mmo().setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseScreenTUView.5
                public AnonymousClass5() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseScreenTUView.this.ono();
                }
            });
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        com.thinkup.basead.ui.component.o oVar;
        if (!mmm() || (oVar = this.n00) == null) {
            return;
        }
        oVar.o(i, i2, intent);
    }

    public final void onm() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.n();
        }
    }

    public void onn() {
        if (mmn() != null) {
            mmn().setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseScreenTUView.6
                public AnonymousClass6() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseScreenTUView.this.nm();
                }
            });
        }
    }

    public abstract void ono();

    public final void oo0() {
        a_(111);
        this.nnn = false;
        o00n();
    }

    public void oom() {
        destroy();
        o0n.m().o0(this.onm);
        ValueAnimator valueAnimator = this.o0oo;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void oon() {
        String strOn0 = this.moo.on0();
        if (TextUtils.isEmpty(strOn0)) {
            return;
        }
        if (this.moo.nom() > 0 || this.moo.non() > 0) {
            this.m0o = this.moo.nom();
            int iNon = this.moo.non();
            this.m0m = iNon;
            this.onn = this.m0o;
            this.m00 = iNon;
            return;
        }
        com.thinkup.basead.m.om.o();
        int[] iArrO = m0.o(com.thinkup.basead.m.om.o(1, strOn0));
        if (iArrO != null) {
            int i = iArrO[0];
            this.m0o = i;
            int i2 = iArrO[1];
            this.m0m = i2;
            this.onn = i;
            this.m00 = i2;
        }
    }

    public final void ooo() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.m(false);
        }
    }

    public void setCloseButtonScaleFactor(float f) {
        this.o00 = f;
        if (mmo() != null) {
            mmo().setClickAreaScaleFactor(this.o00);
        }
    }

    public void setHasReward(boolean z) {
        this.nm = z;
    }

    public void setHideBannerTime(long j) {
        this.nmn = j;
    }

    public void setIsShowEndCard(boolean z) {
        this.no = z;
    }

    public void setListener(mo moVar) {
        this.omn = moVar;
    }

    public void setShowBannerTime(long j) {
        this.nmo = j;
    }

    public void setVideoMute(boolean z) {
        this.nn = z;
    }

    public final void n(int i) {
        MuteImageView muteImageView = this.oon;
        if (muteImageView == null || muteImageView.getVisibility() == i) {
            return;
        }
        this.oon.setVisibility(i);
    }

    public void o(List<Bitmap> list) {
        mm();
        o(0L);
        if (this.on == 0) {
            mo0();
        }
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar == null) {
            return;
        }
        oVar.o(new BasePlayerView.o() { // from class: com.thinkup.basead.ui.BaseScreenTUView.11
            public AnonymousClass11() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void m() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void n() {
                BaseScreenTUView baseScreenTUView;
                com.thinkup.basead.ui.om.n nVar;
                mo moVar = BaseScreenTUView.this.omn;
                if (moVar != null) {
                    moVar.m();
                }
                if (BaseScreenTUView.this.om() != 100) {
                    BaseScreenTUView.this.mnn();
                }
                if (BaseScreenTUView.this.mo0.nn.mn0() != 1) {
                    if (BaseScreenTUView.this.mmo() != null && (nVar = (baseScreenTUView = BaseScreenTUView.this).n0n) != null) {
                        nVar.o(baseScreenTUView.mmo());
                    }
                    BaseScreenTUView.this.m(2);
                    return;
                }
                BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
                baseScreenTUView2.mnm = true;
                if (baseScreenTUView2.no) {
                    baseScreenTUView2.mno();
                } else {
                    baseScreenTUView2.n0();
                }
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o(int i) {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o0() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void om() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void oo() {
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void m(int i) {
                BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                com.thinkup.basead.ui.component.o oVar2 = baseScreenTUView.n00;
                if (oVar2 != null) {
                    BaseScreenTUView.o(baseScreenTUView, oVar2.mo());
                }
                oon oonVar = BaseScreenTUView.this.mo0.nn;
                if ((oonVar == null || oonVar.onn() != 1) && !BaseScreenTUView.this.mmm()) {
                    return;
                }
                BaseScreenTUView.this.o(i, 3);
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o() {
                if (BaseScreenTUView.this.n0o != null) {
                    HashMap map = new HashMap();
                    map.put("video_length", Long.valueOf(BaseScreenTUView.this.n00.m0()));
                    BaseScreenTUView.this.n0o.o(map);
                }
                BaseScreenTUView.this.m00();
                BaseScreenTUView.this.n0m();
                BaseScreenTUView.m(BaseScreenTUView.this);
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void m(long j) {
                BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                baseScreenTUView.mn = j;
                mo moVar = baseScreenTUView.omn;
                if (moVar != null) {
                    moVar.on();
                }
                BaseScreenTUView.this.n(j);
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o(long j) {
                if (BaseScreenTUView.this.mmo) {
                    return;
                }
                BaseScreenTUView.this.o(j);
                BaseScreenTUView.this.m(j);
                BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                if (!baseScreenTUView.ono) {
                    baseScreenTUView.o0(0);
                    BaseScreenTUView.this.n(0);
                    BaseScreenTUView.this.ono = true;
                }
                BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
                int i = baseScreenTUView2.on;
                if (i >= 0 && j >= i) {
                    baseScreenTUView2.mo0();
                }
                if (BaseScreenTUView.this.om() != 100) {
                    BaseScreenTUView baseScreenTUView3 = BaseScreenTUView.this;
                    if (j >= baseScreenTUView3.n0) {
                        baseScreenTUView3.mnn();
                    }
                }
            }

            @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
            public final void o(com.thinkup.basead.o0.om omVar) {
                BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                baseScreenTUView.mnm = true;
                mo moVar = baseScreenTUView.omn;
                if (moVar != null) {
                    moVar.m0();
                }
                BaseScreenTUView.this.o(omVar);
                if (BaseScreenTUView.this.om() != 100 && BaseScreenTUView.this.mo0.nn.o00() == 1) {
                    BaseScreenTUView.this.mnn();
                }
                BaseScreenTUView.this.mon();
                BaseScreenTUView baseScreenTUView2 = BaseScreenTUView.this;
                if (!baseScreenTUView2.no) {
                    baseScreenTUView2.n0();
                } else {
                    baseScreenTUView2.mno();
                }
            }
        });
        this.omn.om();
        if (nm0()) {
            this.n00.o(this.nn, list, this.nm0);
        }
        if (this.mm == 1) {
            n0();
        } else {
            this.n00.n(0);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public RelativeLayout.LayoutParams oo() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (this.m == 2) {
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            layoutParams.setMargins(0, 0, 0, o0o.o(getContext(), 154.0f));
            return layoutParams;
        }
        int measuredHeight = (getMeasuredHeight() * 2) / 3;
        layoutParams.addRule(11);
        layoutParams.setMargins(0, measuredHeight, 0, 0);
        return layoutParams;
    }

    /* renamed from: com.thinkup.basead.ui.BaseScreenTUView$14 */
    public class AnonymousClass14 implements MraidEndCardView.o {
        public AnonymousClass14() {
        }

        @Override // com.thinkup.basead.ui.MraidEndCardView.o
        public final void m() {
        }

        @Override // com.thinkup.basead.ui.MraidEndCardView.o
        public final void n() {
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            if (3 == baseScreenTUView.o) {
                if (baseScreenTUView.moo.mo0() == 1 && BaseScreenTUView.this.moo.mom()) {
                    return;
                }
                BaseScreenTUView.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, com.thinkup.basead.o0.on.n00));
                BaseScreenTUView.this.m(5);
            }
        }

        @Override // com.thinkup.basead.ui.MraidEndCardView.o
        public final void o(String str) {
            String str2 = BaseScreenTUView.TAG;
            BaseScreenTUView.this.moo.oon(str);
            BaseScreenTUView.this.o(1, 13);
        }

        @Override // com.thinkup.basead.ui.MraidEndCardView.o
        public final void o() {
            BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
            if (3 != baseScreenTUView.o || com.thinkup.basead.m.oo.o(baseScreenTUView.moo, baseScreenTUView.mo0)) {
                return;
            }
            BaseScreenTUView.this.n00();
        }
    }

    public void n(long j) {
        com.thinkup.basead.ui.component.m mVar = this.omm;
        if (mVar != null) {
            mVar.o(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BaseScreenTUView(android.content.Context r4, com.thinkup.core.common.on.oom r5, com.thinkup.core.common.on.ooo r6, java.lang.String r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.BaseScreenTUView.<init>(android.content.Context, com.thinkup.core.common.on.oom, com.thinkup.core.common.on.ooo, java.lang.String, int, int):void");
    }

    public void o0(int i) {
        com.thinkup.basead.ui.component.m mVar = this.omm;
        if (mVar != null) {
            mVar.o(i);
        }
    }

    public static /* synthetic */ void o0(BaseScreenTUView baseScreenTUView) {
        n nVar = baseScreenTUView.oo0;
        if (nVar != null) {
            nVar.n();
        }
    }

    private int o(oon oonVar) {
        int iMom;
        if (this.o00o || oonVar == null || (iMom = (int) (oonVar.mom() / 100.0f)) == 0) {
            return 0;
        }
        Random random = new Random();
        if (random.nextInt(100) > iMom) {
            return 0;
        }
        int iMon = oonVar.mon();
        int iMm0 = oonVar.mm0();
        if (iMm0 <= 0) {
            return 0;
        }
        if (iMon == iMm0) {
            return iMon;
        }
        try {
            return random.nextInt(iMm0 - iMon) + iMon;
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(int i, int i2) {
        this.o00 = o((m) mmo(), true);
        if (this.o000 || this.moo == null) {
            return;
        }
        if (i == -100) {
            ono();
        } else {
            super.o(i, i2);
        }
    }

    private BaseEndCardView m(boolean z) {
        MraidEndCardView mraidEndCardView = new MraidEndCardView(getContext(), this.moo, this.mo0, this.nm0);
        mraidEndCardView.setEndCardListener(new MraidEndCardView.o() { // from class: com.thinkup.basead.ui.BaseScreenTUView.14
            public AnonymousClass14() {
            }

            @Override // com.thinkup.basead.ui.MraidEndCardView.o
            public final void m() {
            }

            @Override // com.thinkup.basead.ui.MraidEndCardView.o
            public final void n() {
                BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                if (3 == baseScreenTUView.o) {
                    if (baseScreenTUView.moo.mo0() == 1 && BaseScreenTUView.this.moo.mom()) {
                        return;
                    }
                    BaseScreenTUView.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mn, com.thinkup.basead.o0.on.n00));
                    BaseScreenTUView.this.m(5);
                }
            }

            @Override // com.thinkup.basead.ui.MraidEndCardView.o
            public final void o(String str) {
                String str2 = BaseScreenTUView.TAG;
                BaseScreenTUView.this.moo.oon(str);
                BaseScreenTUView.this.o(1, 13);
            }

            @Override // com.thinkup.basead.ui.MraidEndCardView.o
            public final void o() {
                BaseScreenTUView baseScreenTUView = BaseScreenTUView.this;
                if (3 != baseScreenTUView.o || com.thinkup.basead.m.oo.o(baseScreenTUView.moo, baseScreenTUView.mo0)) {
                    return;
                }
                BaseScreenTUView.this.n00();
            }
        });
        o(this.o0o);
        mraidEndCardView.init(z);
        return mraidEndCardView;
    }

    public final void o(com.thinkup.basead.o0.om omVar) {
        mo moVar = this.omn;
        if (moVar != null) {
            moVar.o(omVar);
        }
    }

    public void m(int i) {
        mm mmVarMo = mo();
        mmVarMo.mo = no0();
        com.thinkup.basead.m.m.o(7, this.moo, mmVarMo);
        if (this.omn != null) {
            com.thinkup.core.common.oo0.oo.o(this.moo, this.mo0, this.non, this.nom);
            this.omn.o(i);
            this.omn.o0();
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(com.thinkup.basead.on.mm mmVar) {
        this.o00m = true;
        mo moVar = this.omn;
        if (moVar != null) {
            moVar.m(mmVar);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(boolean z) {
        mo moVar = this.omn;
        if (moVar != null) {
            moVar.o(z);
        }
    }

    public void o(long j) {
        long j2 = this.nmn;
        if (j2 >= 0 && j > j2) {
            m0m();
        } else if (this.m0) {
            long j3 = this.nmo;
            if (j3 >= 0 && j >= j3) {
                m0o();
            }
        }
        if (j > this.nnm) {
            o0om();
        } else if (j >= this.nn0) {
            mnm();
        }
    }

    public void m(long j) {
        com.thinkup.basead.ui.component.m mVar = this.omm;
        if (mVar != null) {
            mVar.m(j);
        }
    }

    public static /* synthetic */ void m(BaseScreenTUView baseScreenTUView) {
        mo moVar = baseScreenTUView.omn;
        if (moVar != null) {
            moVar.o();
        }
    }

    private void o(o oVar) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass7(oVar), 2);
    }

    public static /* synthetic */ void o(BaseScreenTUView baseScreenTUView, long j) {
        if (baseScreenTUView.m0 && baseScreenTUView.nmo == -1) {
            long j2 = baseScreenTUView.nmm;
            if (j2 != 0) {
                baseScreenTUView.nmo = j;
                if (j2 > 0) {
                    baseScreenTUView.nmn = j + j2;
                }
                baseScreenTUView.m0o();
            }
        }
    }
}
