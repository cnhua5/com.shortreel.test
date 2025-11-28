package sg.bigo.ads.ad.interstitial;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.R;
import sg.bigo.ads.common.utils.b;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.AutoNextLineLinearLayout;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* loaded from: classes8.dex */
public final class q {

    @NonNull
    final d A;

    @NonNull
    final e B;
    c C;

    @Nullable
    private final f F;

    @Nullable
    private Runnable G;

    @Nullable
    private Runnable H;

    @Nullable
    private View I;
    private int M;
    private long N;
    private boolean O;

    @Nullable
    private Runnable P;
    final Context a;

    @NonNull
    final sg.bigo.ads.ad.b.c b;

    @Nullable
    final sg.bigo.ads.api.core.c c;

    @Nullable
    final sg.bigo.ads.api.a.m d;

    @Nullable
    Runnable e;

    @Nullable
    FrameLayout f;

    @Nullable
    FrameLayout g;

    @Nullable
    AlertDialog h;
    boolean o;
    boolean p;
    int q;
    long s;
    List<Integer> t;
    long u;

    @Nullable
    Runnable v;

    @Nullable
    Runnable w;

    @Nullable
    Runnable x;

    @NonNull
    final a z;
    boolean i = true;
    private boolean J = false;
    boolean j = false;
    private boolean K = false;
    boolean k = false;
    boolean l = false;
    boolean m = false;
    boolean n = false;
    int r = 0;
    private long L = -1;

    @NonNull
    private final List<Runnable> Q = new ArrayList();

    @NonNull
    public final b y = new b();
    boolean D = false;
    int E = 0;

    @SuppressLint({"ClickableViewAccessibility"})
    public static class a {
        int a;
        boolean b;
        boolean c;
        boolean d;
        boolean e;
        int f;
        boolean g;
        int h;
        boolean i;
        int j;
        float k;
        float l;

        @Nullable
        View m;

        @Nullable
        View n;

        @Nullable
        View o;

        @Nullable
        q p;

        @NonNull
        final Map<View, sg.bigo.ads.core.adview.h> q;

        @NonNull
        final sg.bigo.ads.core.adview.h r;

        private a() {
            this.a = 0;
            this.q = new HashMap();
            this.r = new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.q.a.1
                @Override // sg.bigo.ads.core.adview.h
                public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Disable click by style config.");
                }
            };
        }

        public static /* synthetic */ View a(a aVar, View view, float f, float f2) {
            ArrayList arrayList = new ArrayList();
            aVar.a(view, f, f2, 0, new int[2], arrayList);
            if (arrayList.size() > 0) {
                return arrayList.get(arrayList.size() - 1);
            }
            return null;
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        public final sg.bigo.ads.core.adview.h a(final sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.core.adview.h hVar) {
            return hVar == cVar ? new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.q.a.3
                @Override // sg.bigo.ads.core.adview.h
                public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
                    a.this.p.m = true;
                    cVar.a(i, i2, i3, i4, i5, i6);
                }
            } : hVar;
        }

        private void a(View view, float f, float f2, int i, @NonNull int[] iArr, @NonNull List<View> list) {
            if (i > 10) {
                return;
            }
            int i2 = i + 1;
            if (view == null) {
                return;
            }
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            if (f > i3 && f < i3 + view.getWidth() && f2 > i4 && f2 < i4 + view.getHeight() && (view.getTag() instanceof Integer) && this.q.containsKey(view)) {
                list.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    a(viewGroup.getChildAt(i5), f, f2, i2, iArr, list);
                }
            }
        }

        private void a(final sg.bigo.ads.ad.b.c cVar, @NonNull final View view, final int i) {
            final int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.q.a.2
                boolean a;
                int b;
                int c;
                final /* synthetic */ int h = 11;

                private View a(float f) {
                    a aVar = a.this;
                    if (f < aVar.h) {
                        return aVar.n;
                    }
                    if (aVar.f <= 0 || f <= aVar.j - r1) {
                        return null;
                    }
                    return aVar.o;
                }

                /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x0155  */
                /* JADX WARN: Removed duplicated region for block: B:85:0x01c7  */
                @Override // android.view.View.OnTouchListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final boolean onTouch(android.view.View r17, android.view.MotionEvent r18) {
                    /*
                        Method dump skipped, instructions count: 473
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.q.a.AnonymousClass2.onTouch(android.view.View, android.view.MotionEvent):boolean");
                }
            });
        }

        public final void a(sg.bigo.ads.ad.b.c cVar, @NonNull View view, @NonNull View view2, int i, @Nullable sg.bigo.ads.core.adview.h hVar) {
            if (view.getTag() != null) {
                sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Error that touch view exists another tag.");
            }
            view.setTag(R.id.content, "TouchView");
            view2.setTag(Integer.valueOf(i));
            if (hVar != null) {
                this.q.put(view2, hVar);
            }
            a(cVar, view, view2, hVar, this.a);
        }

        private void a(sg.bigo.ads.ad.b.c cVar, @NonNull View view, @NonNull View view2, sg.bigo.ads.core.adview.h hVar, int i) {
            if (hVar == null) {
                view2.setOnTouchListener(null);
            } else {
                a(cVar, view, i);
            }
        }
    }

    public class b {
        boolean a = false;

        public b() {
        }

        private void b(Runnable runnable) {
            q.b(q.this);
            sg.bigo.ads.common.n.d.a(2, runnable);
        }

        public final boolean a() {
            q qVar = q.this;
            if (qVar.i && !this.a) {
                this.a = true;
                Runnable runnable = qVar.w;
                if (runnable != null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to close button pressed in main page.");
                    b(runnable);
                    return true;
                }
            }
            return false;
        }

        public final boolean a(@Nullable Runnable runnable) {
            Runnable runnable2;
            q qVar = q.this;
            if (qVar.i && !this.a) {
                this.a = true;
                Runnable runnable3 = qVar.w;
                if (runnable3 == null && (runnable2 = qVar.v) != null) {
                    sg.bigo.ads.common.n.d.a(runnable2);
                    q qVar2 = q.this;
                    runnable3 = qVar2.v;
                    qVar2.w = runnable3;
                }
                if (runnable3 != null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to video completion.");
                    q.this.x = runnable;
                    b(runnable3);
                    return true;
                }
            }
            return false;
        }
    }

    public interface c {
        boolean a(Runnable runnable);
    }

    public static class d {
        int a;
        int b;
        int c;

        private d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    public static class e {
        long a;
        boolean b;
        private boolean c;
        private final Map<Integer, Long> d;

        private e() {
            this.d = new HashMap();
        }

        public static int a(int i, boolean z) {
            if (i == 1) {
                return z ? 2 : 1;
            }
            if (i == 2) {
                return 4;
            }
            if (i == 3) {
                return 3;
            }
            if (i == 4) {
                return 5;
            }
            return i == 5 ? 6 : 0;
        }

        public final void b(sg.bigo.ads.api.core.c cVar, int i, String str, int i2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iA = a(str, i2);
            Long l = this.d.get(Integer.valueOf(iA));
            if (l == null) {
                return;
            }
            sg.bigo.ads.core.d.b.a(cVar, a(i, false), 5, String.valueOf(iA), SystemClock.elapsedRealtime() - l.longValue(), false, 0, (String) null);
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        private static int a(@NonNull String str, int i) {
            return (str + i).hashCode();
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i, String str, int i2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iA = a(str, i2);
            if (this.d.get(Integer.valueOf(iA)) == null) {
                this.d.put(Integer.valueOf(iA), Long.valueOf(SystemClock.elapsedRealtime()));
                sg.bigo.ads.core.d.b.a(cVar, a(i, false), 1, String.valueOf(iA), 0L, false, 0, (String) null);
            }
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i, String str, int i2, int i3, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iA = a(str, i2);
            Long l = this.d.get(Integer.valueOf(iA));
            if (l == null) {
                return;
            }
            sg.bigo.ads.core.d.b.a(cVar, a(i, false), 6, String.valueOf(iA), SystemClock.elapsedRealtime() - l.longValue(), true, i3, str2);
        }

        public final void a(sg.bigo.ads.api.core.c cVar, boolean z, int i, String str) {
            if (this.c || this.a <= 0) {
                return;
            }
            this.c = true;
            sg.bigo.ads.core.d.b.a(cVar, a(1, z), 4, (String) null, SystemClock.elapsedRealtime() - this.a, true, i, str);
        }
    }

    public q(Context context, @NonNull sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.core.c cVar2, sg.bigo.ads.api.a.m mVar, boolean z, f fVar, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        byte b2 = 0;
        this.o = false;
        this.z = new a(b2);
        this.A = new d(b2);
        this.B = new e(b2);
        this.a = context;
        this.b = cVar;
        this.c = cVar2;
        this.F = fVar;
        this.d = mVar;
        this.o = z;
        this.e = runnable;
        this.G = runnable2;
        this.H = runnable3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0482  */
    /* JADX WARN: Type inference failed for: r1v61, types: [sg.bigo.ads.core.adview.h] */
    /* JADX WARN: Type inference failed for: r2v10, types: [sg.bigo.ads.core.adview.h] */
    /* JADX WARN: Type inference failed for: r2v13, types: [sg.bigo.ads.core.adview.h] */
    /* JADX WARN: Type inference failed for: r2v16, types: [sg.bigo.ads.core.adview.h] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View a(android.content.Context r42, sg.bigo.ads.ad.b.c r43, sg.bigo.ads.api.core.c r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 1227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.q.a(android.content.Context, sg.bigo.ads.ad.b.c, sg.bigo.ads.api.core.c, boolean):android.view.View");
    }

    @NonNull
    private FrameLayout b(@NonNull Context context, @NonNull View view, boolean z) {
        int i = this.A.b;
        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
        if (i == 1) {
            roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 12));
        } else {
            roundedFrameLayout.a(sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 0), sg.bigo.ads.common.utils.e.a(context, 0));
        }
        roundedFrameLayout.addView(view, new FrameLayout.LayoutParams(-1, z ? -1 : -2));
        return roundedFrameLayout;
    }

    private void i() {
        Runnable runnable;
        if (this.y.a) {
            if ((this.K || this.l) && this.n && (runnable = this.H) != null) {
                runnable.run();
                this.H = null;
            }
        }
    }

    private boolean j() {
        return (!this.i || this.K || this.k) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r7 = this;
            r0 = 0
            r1 = 3
            java.lang.String r2 = "InterstitialMidPageRenderer"
            java.lang.String r3 = "Mid page resume."
            sg.bigo.ads.common.t.a.a(r0, r1, r2, r3)
            sg.bigo.ads.api.a.m r3 = r7.d
            if (r3 == 0) goto L26
            java.lang.String r4 = "endpage.is_endpage"
            r5 = 1
            int r3 = r3.a(r4, r5)
            if (r3 != 0) goto L26
            sg.bigo.ads.api.a.m r3 = r7.d
            java.lang.String r4 = "layer.is_show_layer"
            boolean r3 = r3.c(r4)
            if (r3 != 0) goto L26
            r3 = -1
            int r4 = r7.E
            if (r3 != r4) goto L26
            goto L27
        L26:
            r5 = r0
        L27:
            boolean r3 = r7.m
            if (r3 == 0) goto L3c
            if (r5 != 0) goto L3c
            java.lang.String r3 = "Dismiss page after click."
            sg.bigo.ads.common.t.a.a(r0, r1, r2, r3)
            sg.bigo.ads.ad.interstitial.q$16 r0 = new sg.bigo.ads.ad.interstitial.q$16
            r0.<init>()
            r1 = 2
            sg.bigo.ads.common.n.d.a(r1, r0)
            return
        L3c:
            boolean r3 = r7.O
            if (r3 == 0) goto L6b
            long r3 = r7.u
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L6b
            java.lang.Runnable r3 = r7.v
            if (r3 == 0) goto L6b
            r7.O = r0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Resume show task for "
            r3.<init>(r4)
            long r4 = r7.u
            r3.append(r4)
            java.lang.String r4 = " ms."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            sg.bigo.ads.common.t.a.a(r0, r1, r2, r3)
            long r0 = r7.u
            r7.a(r0)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.q.c():void");
    }

    public final void d() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page pause.");
        Runnable runnable = this.v;
        if (this.O || this.u <= 0 || runnable == null) {
            return;
        }
        this.O = true;
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Pause show task.");
        sg.bigo.ads.common.n.d.a(runnable);
        this.u -= SystemClock.elapsedRealtime() - this.N;
    }

    public final void e() {
        int i = this.A.b;
        final FrameLayout frameLayout = this.l ? this.g : this.f;
        if (frameLayout == null) {
            f();
            return;
        }
        b.c cVar = new b.c() { // from class: sg.bigo.ads.ad.interstitial.q.17
            @Override // sg.bigo.ads.common.utils.b.c, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                frameLayout.clearAnimation();
                frameLayout.setVisibility(8);
                q.this.f();
            }
        };
        if (i == 1) {
            sg.bigo.ads.ad.interstitial.c.c(frameLayout, cVar);
        } else {
            sg.bigo.ads.ad.interstitial.c.b(frameLayout, cVar);
        }
    }

    public final void f() {
        if (this.h != null) {
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Dismiss mid page.");
            this.h.dismiss();
            this.h = null;
            g();
            i();
        }
        h();
    }

    public final void g() {
        Runnable runnable;
        if (!this.n || (runnable = this.G) == null) {
            return;
        }
        runnable.run();
        this.e = null;
    }

    public final void h() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page clean unused resource.");
        Iterator<Runnable> it = this.Q.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.Q.clear();
        Runnable runnable = this.v;
        if (runnable != null) {
            sg.bigo.ads.common.n.d.a(runnable);
        }
        Runnable runnable2 = this.P;
        if (runnable2 != null) {
            sg.bigo.ads.common.n.d.a(runnable2);
        }
        this.v = null;
        this.w = null;
        this.k = true;
        this.f = null;
    }

    @NonNull
    private FrameLayout a(@NonNull Context context, @NonNull View view, boolean z) {
        int i;
        FrameLayout frameLayout = new FrameLayout(context);
        int i2 = this.A.b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, z ? -1 : -2);
        if (i2 == 1) {
            int iA = sg.bigo.ads.common.utils.e.a(context, 10);
            layoutParams.topMargin = iA;
            layoutParams.bottomMargin = iA;
            layoutParams.leftMargin = iA;
            layoutParams.rightMargin = iA;
            i = 17;
        } else {
            layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context, 40);
            i = 80;
        }
        layoutParams.gravity = i;
        frameLayout.addView(view, layoutParams);
        return frameLayout;
    }

    public final void b() {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Disable mid page.");
        this.i = false;
    }

    @NonNull
    private static LinearLayout a(Context context, View view, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#F0F3F4", -7829368));
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.bigo_ad_btn_close);
        imageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_ic_close_gray_light));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 24), sg.bigo.ads.common.utils.e.a(context, 24), 21);
        layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 20);
        frameLayout.addView(imageView, layoutParams);
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, 48)));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, i));
        return linearLayout;
    }

    public static /* synthetic */ void b(q qVar) {
        qVar.v = null;
        qVar.w = null;
    }

    public final void a() {
        if (this.P != null || this.L <= 0) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.12
            @Override // java.lang.Runnable
            public final void run() {
                q qVar = q.this;
                qVar.j = true;
                qVar.h();
            }
        };
        this.P = runnable;
        sg.bigo.ads.common.n.d.a(2, runnable, this.L);
    }

    public final void a(int i, boolean z) {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view rendered.");
        this.J = true;
        this.q = i;
        this.p = z;
        if (this.l) {
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Loading page is showing, turn to show mid page.");
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.14
                @Override // java.lang.Runnable
                public final void run() {
                    q.a(q.this);
                }
            });
        }
    }

    public final void a(long j) {
        Runnable runnable = this.v;
        this.N = SystemClock.elapsedRealtime();
        sg.bigo.ads.common.n.d.a(runnable);
        sg.bigo.ads.common.n.d.a(2, runnable, j);
    }

    private void a(@NonNull Context context, View view, sg.bigo.ads.ad.b.c cVar, @NonNull AutoNextLineLinearLayout autoNextLineLinearLayout, @NonNull String[] strArr) {
        View view2;
        sg.bigo.ads.ad.b.c cVar2;
        int i = 0;
        while (i < strArr.length) {
            try {
                String str = strArr[i];
                if (TextUtils.isEmpty(str)) {
                    view2 = view;
                    cVar2 = cVar;
                } else {
                    TextView textView = new TextView(context);
                    textView.setText(str);
                    textView.setTextColor(sg.bigo.ads.common.utils.q.b("#5F6367", -7829368));
                    textView.setTextSize(13.0f);
                    textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 5), sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 5));
                    textView.setGravity(17);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setStroke(sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.q.b("#DBDDE0", -7829368));
                    gradientDrawable.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 14));
                    textView.setBackground(gradientDrawable);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, sg.bigo.ads.common.utils.e.a(context, 28));
                    layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context, 12);
                    layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 12);
                    view2 = view;
                    cVar2 = cVar;
                    a(view2, textView, 27, cVar2, cVar);
                    autoNextLineLinearLayout.addView(textView, layoutParams);
                }
                i++;
                view = view2;
                cVar = cVar2;
            } catch (Exception unused) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [sg.bigo.ads.ad.interstitial.q] */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v3, types: [sg.bigo.ads.core.adview.h] */
    /* JADX WARN: Type inference failed for: r2v5, types: [sg.bigo.ads.core.adview.h] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    private void a(@NonNull Context context, ViewGroup viewGroup, sg.bigo.ads.ad.b.c cVar, @NonNull final sg.bigo.ads.api.core.c cVar2, @NonNull String[] strArr) {
        ?? linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        final ArrayList arrayList = new ArrayList();
        final int i = 0;
        while (i < strArr.length) {
            final String str = strArr[i];
            if (!TextUtils.isEmpty(str) && URLUtil.isNetworkUrl(str)) {
                final int iA = sg.bigo.ads.common.utils.e.a(context, 200);
                final RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
                roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 4));
                roundedFrameLayout.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context, 1));
                roundedFrameLayout.setStrokeColor(sg.bigo.ads.common.utils.q.b("#08000000", -7829368));
                final AdImageView adImageView = new AdImageView(context);
                adImageView.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#FFE1E1E6", -7829368));
                adImageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_icon_default_only_icon));
                this.B.a(cVar2, 2, str, i);
                sg.bigo.ads.common.p.g gVar = new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.interstitial.q.8
                    @Override // sg.bigo.ads.common.p.g
                    public final void a(int i2, @NonNull String str2, String str3) {
                        q.this.B.a(cVar2, 2, str, i, i2, str2);
                    }

                    @Override // sg.bigo.ads.common.p.g
                    public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                        ViewGroup.LayoutParams layoutParams;
                        adImageView.setBackground(null);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        if (width > 0 && height > 0 && (layoutParams = roundedFrameLayout.getLayoutParams()) != null) {
                            layoutParams.width = (width * iA) / height;
                        }
                        adImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        q.this.B.b(cVar2, 2, str, i);
                    }
                };
                adImageView.a(gVar);
                arrayList.add(gVar);
                a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        adImageView.a();
                    }
                });
                adImageView.a(str, cVar2.al());
                roundedFrameLayout.addView(adImageView, new FrameLayout.LayoutParams(-1, -1));
                a aVar = this.z;
                a(viewGroup, roundedFrameLayout, 5, cVar, aVar.c ? cVar : aVar.r);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 100), iA);
                layoutParams.leftMargin = i == 0 ? sg.bigo.ads.common.utils.e.a(context, 20) : sg.bigo.ads.common.utils.e.a(context, 12);
                if (i + 1 == strArr.length) {
                    layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 20);
                }
                linearLayout.addView(roundedFrameLayout, layoutParams);
            }
            a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.10
                @Override // java.lang.Runnable
                public final void run() {
                    arrayList.clear();
                }
            });
            i++;
        }
        a aVar2 = this.z;
        a(viewGroup, viewGroup, 18, cVar, aVar2.d ? cVar : aVar2.r);
        viewGroup.addView(linearLayout);
    }

    @UiThread
    public final void a(@NonNull final Context context, @NonNull final sg.bigo.ads.ad.b.c cVar, final sg.bigo.ads.api.core.c cVar2, @NonNull final FrameLayout frameLayout) {
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.22
            @Override // java.lang.Runnable
            public final void run() {
                q qVar = q.this;
                qVar.D = false;
                boolean zA = qVar.a(frameLayout);
                if (cVar2 instanceof sg.bigo.ads.core.a.a) {
                    q qVar2 = q.this;
                    if (qVar2.s == 0) {
                        qVar2.s = SystemClock.elapsedRealtime();
                        ((sg.bigo.ads.core.a.a) cVar2).b(q.this.s);
                    }
                }
                sg.bigo.ads.api.core.c cVar3 = cVar2;
                q qVar3 = q.this;
                sg.bigo.ads.core.d.b.a(cVar3, "1", e.a(qVar3.q, qVar3.p), q.this.r);
                Context context2 = context;
                if (context2 instanceof Activity) {
                    Activity activity = (Activity) context2;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        return;
                    }
                }
                AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setCancelable(!zA).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sg.bigo.ads.ad.interstitial.q.22.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        q qVar4 = q.this;
                        qVar4.k = true;
                        qVar4.l = false;
                    }
                }).create();
                alertDialogCreate.requestWindowFeature(1);
                alertDialogCreate.show();
                Window window = alertDialogCreate.getWindow();
                window.getDecorView().setPadding(0, 0, 0, 0);
                window.setGravity(17);
                window.setContentView(frameLayout);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
                q.this.h = alertDialogCreate;
                frameLayout.setVisibility(4);
                frameLayout.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.22.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                        int i = q.this.A.b;
                        frameLayout.setVisibility(0);
                        if (i == 1) {
                            sg.bigo.ads.ad.interstitial.c.d(frameLayout);
                        } else {
                            sg.bigo.ads.ad.interstitial.c.a(frameLayout, 400L, new b.c());
                        }
                    }
                });
                q qVar4 = q.this;
                Runnable runnable2 = qVar4.e;
                if (runnable2 != null) {
                    runnable2.run();
                    qVar4.e = null;
                    qVar4.n = true;
                }
            }
        };
        c cVar3 = this.C;
        if (cVar3 != null) {
            this.D = cVar3.a(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@NonNull View view, @NonNull View view2, int i, @NonNull sg.bigo.ads.ad.b.c cVar, @Nullable sg.bigo.ads.core.adview.h hVar) {
        a aVar = this.z;
        aVar.a(cVar, view, view2, i, aVar.a(cVar, hVar));
    }

    private void a(@NonNull Runnable runnable) {
        this.Q.add(runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2 A[PHI: r4 r7 r14
  0x00d2: PHI (r4v12 android.view.View) = (r4v4 android.view.View), (r4v4 android.view.View), (r4v4 android.view.View), (r4v16 android.view.View) binds: [B:47:0x00e6, B:50:0x00ed, B:52:0x00f0, B:41:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r7v3 sg.bigo.ads.api.core.c) = 
  (r7v1 sg.bigo.ads.api.core.c)
  (r7v1 sg.bigo.ads.api.core.c)
  (r7v1 sg.bigo.ads.api.core.c)
  (r7v6 sg.bigo.ads.api.core.c)
 binds: [B:47:0x00e6, B:50:0x00ed, B:52:0x00f0, B:41:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r14v2 sg.bigo.ads.ad.interstitial.q) = 
  (r14v4 sg.bigo.ads.ad.interstitial.q)
  (r14v5 sg.bigo.ads.ad.interstitial.q)
  (r14v6 sg.bigo.ads.ad.interstitial.q)
  (r14v7 sg.bigo.ads.ad.interstitial.q)
 binds: [B:47:0x00e6, B:50:0x00ed, B:52:0x00f0, B:41:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0205 A[LOOP:0: B:3:0x0006->B:78:0x0205, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(sg.bigo.ads.ad.interstitial.q r16, final android.content.Context r17, final sg.bigo.ads.ad.b.c r18, sg.bigo.ads.api.core.c r19) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.q.a(sg.bigo.ads.ad.interstitial.q, android.content.Context, sg.bigo.ads.ad.b.c, sg.bigo.ads.api.core.c):void");
    }

    public static /* synthetic */ void a(q qVar, final Context context, final sg.bigo.ads.ad.b.c cVar, final sg.bigo.ads.api.core.c cVar2, int i) {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view render failed, try next render way.");
        qVar.r = i;
        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.15
            @Override // java.lang.Runnable
            public final void run() {
                q.a(q.this, context, cVar, cVar2);
            }
        });
    }

    @UiThread
    private void a(sg.bigo.ads.api.core.c cVar) {
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "All render way failed.");
        this.j = true;
        sg.bigo.ads.core.d.b.a(cVar, "0", e.a(this.q, this.p), this.r);
        e();
    }

    public final boolean a(Context context, sg.bigo.ads.ad.b.c cVar, sg.bigo.ads.api.core.c cVar2, sg.bigo.ads.api.a.m mVar) {
        String str;
        if (context == null) {
            str = "Invalid context.";
        } else if (cVar == null) {
            str = "Invalid native ad.";
        } else if (cVar2 == null) {
            str = "Invalid adData.";
        } else if (mVar == null) {
            str = "Invalid style config.";
        } else {
            if (!this.K) {
                return true;
            }
            str = "Mid page has been shown.";
        }
        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", str);
        return false;
    }

    @UiThread
    public final boolean a(@NonNull FrameLayout frameLayout) {
        int iA;
        final View viewFindViewById = frameLayout.findViewById(R.id.bigo_ad_btn_cta);
        if (viewFindViewById != null && this.z.e) {
            sg.bigo.ads.ad.interstitial.c.e(viewFindViewById);
            a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.2
                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewById.clearAnimation();
                }
            });
        }
        final View viewFindViewById2 = frameLayout.findViewById(R.id.bigo_ad_btn_close);
        if (viewFindViewById2 == null) {
            return false;
        }
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.q.19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.this.e();
            }
        });
        sg.bigo.ads.api.a.m mVar = this.d;
        if (mVar != null) {
            iA = mVar.a("mid_page.force_staying_time");
            if (iA < 0 || iA > 5) {
                iA = 3;
            }
        } else {
            iA = 0;
        }
        if (iA == 0) {
            viewFindViewById2.setVisibility(0);
            return true;
        }
        viewFindViewById2.setVisibility(4);
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.20
            @Override // java.lang.Runnable
            public final void run() {
                viewFindViewById2.setVisibility(0);
            }
        }, iA * 1000);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [sg.bigo.ads.core.adview.h] */
    /* JADX WARN: Type inference failed for: r1v4, types: [sg.bigo.ads.core.adview.h] */
    public static /* synthetic */ boolean a(q qVar) {
        String str;
        final Context context = qVar.a;
        final sg.bigo.ads.ad.b.c cVar = qVar.b;
        final sg.bigo.ads.api.core.c cVar2 = qVar.c;
        if (qVar.a(context, cVar, cVar2, qVar.d)) {
            final int i = qVar.q;
            final boolean z = qVar.p;
            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Try show mid page.");
            View view = qVar.I;
            boolean z2 = qVar.J;
            boolean z3 = qVar.j;
            if (z2 && view != null) {
                StringBuilder sb = new StringBuilder("Show mid page content, render way: ");
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN" : "LOADING" : "FALLBACK" : "IMAGE" : "NATIVE" : "WEB_VIEW");
                sb.append(mo.on0);
                sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", sb.toString());
                if (qVar.j()) {
                    boolean z4 = qVar.q == 3;
                    final FrameLayout frameLayoutA = qVar.a(context, qVar.b(context, view, z4), z4);
                    qVar.K = true;
                    if (cVar2 instanceof sg.bigo.ads.core.a.a) {
                        ((sg.bigo.ads.core.a.a) cVar2).g(e.a(i, z));
                    }
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.18
                        @Override // java.lang.Runnable
                        public final void run() {
                            q qVar2 = q.this;
                            Context context2 = context;
                            sg.bigo.ads.ad.b.c cVar3 = cVar;
                            sg.bigo.ads.api.core.c cVar4 = cVar2;
                            FrameLayout frameLayout = frameLayoutA;
                            if (!qVar2.l) {
                                qVar2.a(context2, cVar3, cVar4, frameLayout);
                                qVar2.f = frameLayout;
                                return;
                            }
                            FrameLayout frameLayout2 = qVar2.g;
                            if (frameLayout2 != null) {
                                frameLayout2.removeAllViews();
                                qVar2.a(frameLayout);
                                frameLayout2.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                            }
                            qVar2.f = frameLayout2;
                            qVar2.l = false;
                            if ((cVar4 instanceof sg.bigo.ads.core.a.a) && qVar2.s == 0) {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                qVar2.s = jElapsedRealtime;
                                ((sg.bigo.ads.core.a.a) cVar4).b(jElapsedRealtime);
                            }
                            sg.bigo.ads.core.d.b.a(cVar4, "1", e.a(qVar2.q, qVar2.p), qVar2.r);
                        }
                    });
                }
                return true;
            }
            if (z3) {
                str = "Failed to show mid page due to unavailable.";
            } else {
                if (!z2 && view != null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page loading.");
                    if (qVar.j()) {
                        final FrameLayout frameLayout = new FrameLayout(context);
                        View viewA = sg.bigo.ads.common.utils.a.a(context, qVar.o ? R.layout.bigo_ad_layout_interstitial_mid_page_loading_view_landscape : R.layout.bigo_ad_layout_interstitial_mid_page_loading_view, null, false);
                        if (viewA != null) {
                            qVar.l = true;
                            FrameLayout frameLayoutA2 = qVar.a(context, (View) qVar.b(context, a(context, viewA, -1), true), true);
                            frameLayout.addView(frameLayoutA2, new FrameLayout.LayoutParams(-1, -1));
                            a aVar = qVar.z;
                            qVar.a(viewA, viewA, 18, cVar, aVar.b ? cVar : aVar.r);
                            a aVar2 = qVar.z;
                            qVar.a(frameLayoutA2, frameLayoutA2, 18, cVar, aVar2.b ? cVar : aVar2.r);
                            qVar.g = frameLayout;
                            if (cVar2 instanceof sg.bigo.ads.core.a.a) {
                                ((sg.bigo.ads.core.a.a) cVar2).g(6);
                            }
                            qVar.q = 5;
                            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.q.21
                                @Override // java.lang.Runnable
                                public final void run() {
                                    q.this.a(context, cVar, cVar2, frameLayout);
                                }
                            });
                        }
                    }
                    return true;
                }
                str = "Failed to show mid page due to unknown reason.";
            }
            sg.bigo.ads.common.t.a.a(0, "InterstitialMidPageRenderer", str);
        }
        return false;
    }
}
