package com.thinkup.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.thinkup.basead.m.n.o0;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.mraid.MraidWebView;
import com.thinkup.basead.mraid.mo;
import com.thinkup.basead.ui.ClickToReLoadView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class MraidContainerView extends FrameLayout {
    public static final int ENDCARD_INIT = 1;
    public static final int LOAD_RETRY_CLICK = 3;
    public static final int PRE_LOAD = 5;
    public static final int VISIABLE_CLICK = 4;
    public static final int WINDOW_ATTACH_CHECK = 2;
    private static final String nn = "MraidContainerView";
    protected oon m;
    protected o m0;
    boolean mm;
    boolean mn;
    boolean mo;
    protected oom n;
    long n0;
    boolean nm;
    final long no;
    protected ooo o;
    protected oo o0;
    private boolean o00;
    private boolean o0m;
    private boolean o0n;
    private boolean o0o;
    protected ClickToReLoadView om;
    protected MraidWebView on;
    protected n oo;
    private om.m oo0;

    /* renamed from: com.thinkup.basead.ui.MraidContainerView$4, reason: invalid class name */
    public class AnonymousClass4 implements ClickToReLoadView.o {
        public AnonymousClass4() {
        }

        @Override // com.thinkup.basead.ui.ClickToReLoadView.o
        public final void o() {
            MraidContainerView.this.loadMraidWebView(3);
        }
    }

    public interface o {
        void m();

        void n();

        void o();

        void o(String str);
    }

    public MraidContainerView(@NonNull Context context) {
        super(context);
        this.no = 5000L;
    }

    public static /* synthetic */ boolean m(MraidContainerView mraidContainerView) {
        mraidContainerView.o0m = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        n nVar = this.oo;
        if (nVar != null) {
            nVar.n();
        }
    }

    private void mo() {
        if (!this.mm && this.o00 && this.mo) {
            this.mm = true;
            oo ooVar = this.o0;
            if (ooVar == null || !ooVar.o()) {
                return;
            }
            this.o0.o(201, this.on);
        }
    }

    private void om() {
        ClickToReLoadView clickToReLoadView = this.om;
        if (clickToReLoadView != null) {
            removeView(clickToReLoadView);
        }
    }

    private void on() {
        n nVar = this.oo;
        if (nVar != null) {
            nVar.m();
        }
    }

    private void oo() {
        if (this.om == null) {
            ClickToReLoadView clickToReLoadView = new ClickToReLoadView(getContext());
            this.om = clickToReLoadView;
            clickToReLoadView.setListener(new AnonymousClass4());
        }
        addView(this.om, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.n0 = System.currentTimeMillis();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void fireAudioVolumeChange(boolean z) {
        try {
            if (!this.o0n || this.on == null) {
                return;
            }
            if (z) {
                com.thinkup.core.express.m.o.o();
                com.thinkup.core.express.m.o.o(this.on, AudioStats.AUDIO_AMPLITUDE_NONE);
            } else {
                com.thinkup.core.express.m.o.o();
                com.thinkup.core.express.m.o.o(this.on, 1.0d);
            }
        } catch (Exception unused) {
        }
    }

    public void fireMraidIsViewable(boolean z) {
        MraidWebView mraidWebView;
        try {
            if (!this.o0n || (mraidWebView = this.on) == null) {
                return;
            }
            if (z) {
                com.thinkup.basead.mraid.n.o(mraidWebView, true);
            } else {
                com.thinkup.basead.mraid.n.o(mraidWebView, false);
            }
        } catch (Throwable unused) {
        }
    }

    public void init() {
        if (o0.o(this.n, this.o)) {
            m();
            return;
        }
        n nVar = new n(this);
        this.oo = nVar;
        nVar.o();
    }

    public void loadMraidWebView(final int i) {
        om();
        if (this.o0m || this.o0n) {
            return;
        }
        if (!this.mn || this.o00) {
            this.o0m = true;
            n nVar = this.oo;
            if (nVar != null) {
                nVar.m();
            }
            final String strO = mo.o(this.n, this.o);
            if (TextUtils.isEmpty(strO)) {
                this.o0m = false;
                m0();
            } else {
                final String strM = o0.m(this.n, this.o);
                o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.MraidContainerView.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            MraidContainerView.this.on = new MraidWebView(o0n.m().on());
                            MraidContainerView mraidContainerView = MraidContainerView.this;
                            if (mraidContainerView.mn) {
                                mraidContainerView.n();
                            }
                            String str = strM;
                            String str2 = strO;
                            MraidWebView mraidWebView = MraidContainerView.this.on;
                            mo.o oVar = new mo.o() { // from class: com.thinkup.basead.ui.MraidContainerView.3.1
                                @Override // com.thinkup.basead.mraid.mo.o
                                public final void o() {
                                    String unused = MraidContainerView.nn;
                                    MraidContainerView.m(MraidContainerView.this);
                                    MraidContainerView.this.m();
                                    MraidContainerView.this.m0();
                                }

                                @Override // com.thinkup.basead.mraid.mo.o
                                public final void o(com.thinkup.basead.o0.om omVar) {
                                    MraidContainerView.m(MraidContainerView.this);
                                    String unused = MraidContainerView.nn;
                                    omVar.n();
                                    MraidContainerView.oo(MraidContainerView.this);
                                    MraidContainerView.this.m0();
                                }
                            };
                            MraidContainerView mraidContainerView2 = MraidContainerView.this;
                            mo.o(str, str2, mraidWebView, oVar, mraidContainerView2.o, mraidContainerView2.n, i, mraidContainerView2.mn);
                        } catch (Throwable th) {
                            MraidContainerView.m(MraidContainerView.this);
                            String unused = MraidContainerView.nn;
                            th.getMessage();
                            MraidContainerView.this.m0();
                            o oVar2 = MraidContainerView.this.m0;
                            if (oVar2 != null) {
                                th.getMessage();
                                oVar2.n();
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o00 = true;
        mo();
        o(2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o00 = false;
    }

    public void release() {
        MraidWebView mraidWebView;
        try {
            if (this.o0n && (mraidWebView = this.on) != null) {
                mon.o((View) mraidWebView);
                this.on.release();
                com.thinkup.core.common.res.o0.o(o0n.m().on()).o(this.n, this.o);
            }
            mon.o((View) this);
        } catch (Throwable unused) {
        }
    }

    public void setNeedRegisterVolumeChangeReceiver(boolean z) {
        this.o0o = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.o00) {
            o(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        MraidWebView mraidWebViewM = o0.m(o0.m(this.n, this.o));
        this.on = mraidWebViewM;
        if (mraidWebViewM != null) {
            om();
            this.o0n = true;
            if (this.o0o) {
                this.on.setNeedRegisterVolumeChangeReceiver(true);
            }
            this.on.prepare(getContext(), new com.thinkup.basead.mraid.oo() { // from class: com.thinkup.basead.ui.MraidContainerView.1
                @Override // com.thinkup.core.express.m.m
                public final void close() {
                }

                @Override // com.thinkup.basead.mraid.oo
                public final void o() {
                    o oVar = MraidContainerView.this.m0;
                    if (oVar != null) {
                        oVar.m();
                    }
                }

                @Override // com.thinkup.core.express.m.m
                public final void open(String str) {
                    MraidContainerView mraidContainerView = MraidContainerView.this;
                    if (mraidContainerView.m0 == null || !mraidContainerView.o(str)) {
                        return;
                    }
                    MraidContainerView.this.m0.o(str);
                    MraidContainerView.this.n0 = 0L;
                }
            });
            n();
            o0();
            this.mo = true;
            mo();
            o oVar = this.m0;
            if (oVar != null) {
                oVar.o();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.on.getParent() == null) {
            this.on.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            addView(this.on);
        }
    }

    private void o0() {
        if (this.o.mo() <= 0 || this.o.mm() <= 0) {
            return;
        }
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.thinkup.basead.ui.MraidContainerView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                try {
                    MraidContainerView mraidContainerView = MraidContainerView.this;
                    if (!mraidContainerView.nm) {
                        mraidContainerView.nm = true;
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mraidContainerView.on.getLayoutParams();
                        layoutParams.width = o0o.o(o0n.m().on(), MraidContainerView.this.o.mo());
                        layoutParams.height = o0o.o(o0n.m().on(), MraidContainerView.this.o.mm());
                        int width = (MraidContainerView.this.getWidth() - MraidContainerView.this.getPaddingLeft()) - MraidContainerView.this.getPaddingRight();
                        int height = (MraidContainerView.this.getHeight() - MraidContainerView.this.getPaddingBottom()) - MraidContainerView.this.getPaddingTop();
                        float fMo = MraidContainerView.this.o.mo() / (MraidContainerView.this.o.mm() * 1.0f);
                        layoutParams.width = Math.min(width, layoutParams.width);
                        int iMin = Math.min(height, layoutParams.height);
                        layoutParams.height = iMin;
                        int i = layoutParams.width;
                        float f = i / (iMin * 1.0f);
                        if (f > fMo) {
                            layoutParams.width = (int) (iMin * fMo);
                        } else if (f < fMo) {
                            layoutParams.height = (int) (i / fMo);
                        }
                        layoutParams.gravity = 17;
                        MraidContainerView.this.on.setLayoutParams(layoutParams);
                    }
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public MraidContainerView(@NonNull Context context, ooo oooVar, oom oomVar, oo ooVar, o oVar) {
        super(context);
        this.no = 5000L;
        this.o = oooVar;
        this.m = oomVar.nn;
        this.n = oomVar;
        this.o0 = ooVar;
        this.m0 = oVar;
        setBackgroundDrawable(new com.thinkup.basead.ui.m.o());
        this.mn = false;
        oon oonVar = this.m;
        if (oonVar != null) {
            this.mn = oonVar.m0mn() == 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean o(java.lang.String r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2a
            long r2 = r8.n0     // Catch: java.lang.Throwable -> L2a
            long r0 = r0 - r2
            r2 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L3d
            com.thinkup.core.common.on.ooo r0 = r8.o     // Catch: java.lang.Throwable -> L2a
            com.thinkup.core.common.on.oon r0 = r0.o0m()     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.onom()     // Catch: java.lang.Throwable -> L2a
            r3 = r0 ^ 1
            if (r0 != 0) goto L3a
            com.thinkup.core.common.ooo.o.om$m r4 = r8.oo0     // Catch: java.lang.Throwable -> L2a
            if (r4 != 0) goto L2d
            com.thinkup.core.common.ooo.o.om$m r4 = new com.thinkup.core.common.ooo.o.om$m     // Catch: java.lang.Throwable -> L2a
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L2a
            r8.oo0 = r4     // Catch: java.lang.Throwable -> L2a
            goto L2d
        L2a:
            r0 = move-exception
            r9 = r0
            goto L6f
        L2d:
            com.thinkup.core.common.ooo.o.om$m r2 = r8.oo0     // Catch: java.lang.Throwable -> L2a
            r4 = 20
            boolean r2 = com.thinkup.core.common.ooo.mon.o(r8, r2, r4)     // Catch: java.lang.Throwable -> L2a
            if (r2 != 0) goto L3a
            r0 = 2
            r7 = r0
            goto L3f
        L3a:
            r7 = r0
            r1 = r3
            goto L3f
        L3d:
            r7 = r1
            r1 = r2
        L3f:
            if (r1 != 0) goto L6d
            java.lang.String r0 = ""
            java.lang.String r2 = ""
            java.lang.String r3 = ""
            com.thinkup.core.common.on.ooo r4 = r8.o     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L65
            boolean r5 = r4 instanceof com.thinkup.core.common.on.o00     // Catch: java.lang.Throwable -> L2a
            if (r5 == 0) goto L65
            com.thinkup.core.common.on.o00 r4 = (com.thinkup.core.common.on.o00) r4     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = r4.oo0m()     // Catch: java.lang.Throwable -> L2a
            com.thinkup.core.common.on.ooo r2 = r8.o     // Catch: java.lang.Throwable -> L2a
            com.thinkup.core.common.on.o00 r2 = (com.thinkup.core.common.on.o00) r2     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r2.oon()     // Catch: java.lang.Throwable -> L2a
            com.thinkup.core.common.on.ooo r3 = r8.o     // Catch: java.lang.Throwable -> L2a
            com.thinkup.core.common.on.o00 r3 = (com.thinkup.core.common.on.o00) r3     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = r3.oom()     // Catch: java.lang.Throwable -> L2a
        L65:
            r5 = r0
            r4 = r2
            com.thinkup.core.common.on.oom r2 = r8.n     // Catch: java.lang.Throwable -> L2a
            r6 = r9
            com.thinkup.core.common.oo0.oo.o(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2a
        L6d:
            monitor-exit(r8)
            return r1
        L6f:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L2a
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.MraidContainerView.o(java.lang.String):boolean");
    }

    public static /* synthetic */ void oo(MraidContainerView mraidContainerView) {
        if (mraidContainerView.om == null) {
            ClickToReLoadView clickToReLoadView = new ClickToReLoadView(mraidContainerView.getContext());
            mraidContainerView.om = clickToReLoadView;
            clickToReLoadView.setListener(mraidContainerView.new AnonymousClass4());
        }
        mraidContainerView.addView(mraidContainerView.om, new FrameLayout.LayoutParams(-1, -1));
    }

    private void o(int i) {
        if (o0.o(this.n, this.o)) {
            return;
        }
        loadMraidWebView(i);
    }
}
