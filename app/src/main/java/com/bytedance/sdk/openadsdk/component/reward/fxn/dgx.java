package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class dgx {
    protected int fxn;
    private final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn kg;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById;
            try {
                View decorView = dgx.this.kg.zk.getWindow().getDecorView();
                if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                    return;
                }
                viewFindViewById.setVisibility(8);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx$2 */
    public class AnonymousClass2 implements View.OnSystemUiVisibilityChangeListener {

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx$2$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                wc.fxn(dgx.this.kg.zk);
            }
        }

        public AnonymousClass2() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            if (i == 0) {
                try {
                    if (dgx.this.kg.zk.isFinishing()) {
                        return;
                    }
                    dgx.this.kg.zk.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.2.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            wc.fxn(dgx.this.kg.zk);
                        }
                    }, 2500L);
                } catch (Exception e) {
                    dx.gff("TTAD.RFSM", e.getMessage());
                }
            }
        }
    }

    public static abstract class fxn implements View.OnLayoutChangeListener {
        private int fxn;
        private int kg;

        private fxn() {
        }

        public abstract void fxn(int i, int i2);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.fxn && i10 == this.kg) {
                return;
            }
            this.fxn = i9;
            this.kg = i10;
            fxn(i9, i10);
        }

        public /* synthetic */ fxn(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public dgx(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.fxn = 0;
        this.kg = fxnVar;
        kg();
        try {
            this.fxn = wc.gff(fxnVar.zk, wc.fxn());
            if (!fxnVar.zk.getWindow().hasFeature(1)) {
                fxnVar.zk.requestWindowFeature(1);
            }
            fxnVar.zk.getWindow().addFlags(16777344);
            if (fxnVar.fqt != 2 && wc.gff(fxnVar.zk)) {
                return;
            }
            fxnVar.zk.getWindow().addFlags(1024);
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void gff() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar.fqt != 2) {
            fxn(fxnVar.zk, 1);
        } else if (fxnVar.hb) {
            fxn(fxnVar.zk, 8);
        } else {
            fxn(fxnVar.zk, 0);
        }
    }

    private float hm() {
        return wc.gff(this.kg.zk, wc.rlu(this.kg.zk));
    }

    private void kg() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        fxnVar.fe = fxnVar.kg.tj();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.kg;
        fxnVar2.fqt = fxn(fxnVar2.zk, fxnVar2.kg);
    }

    private float rb() {
        return wc.gff(this.kg.zk, wc.mvp(this.kg.zk));
    }

    public void fxn(mve mveVar) {
        if (mveVar == null) {
            return;
        }
        mveVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = dgx.this.kg.zk.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    public static int fxn(Activity activity, jz jzVar) {
        if (26 == Build.VERSION.SDK_INT) {
            return activity.getResources().getConfiguration().orientation == 1 ? 1 : 2;
        }
        return jzVar.hyg();
    }

    private float[] kg(int i) {
        float fRb = rb();
        float fHm = hm();
        int i2 = this.kg.fqt;
        if ((i2 == 1) != (fRb > fHm)) {
            float f = fRb + fHm;
            fHm = f - fHm;
            fRb = f - fHm;
        }
        if (i2 == 1) {
            fRb -= i;
        } else {
            fHm -= i;
        }
        return new float[]{fHm, fRb};
    }

    public static class kg {
        private fxn fxn;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx$kg$1 */
        public class AnonymousClass1 extends fxn {
            final /* synthetic */ float bh;
            boolean fxn;
            final /* synthetic */ Activity gff;
            final /* synthetic */ boolean hm;
            final /* synthetic */ int kg;
            final /* synthetic */ boolean rb;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(int i, Activity activity, boolean z, boolean z2, float f) {
                super();
                i = i;
                activity = activity;
                z = z;
                z = z2;
                f = f;
            }

            /* JADX WARN: Removed duplicated region for block: B:70:0x00a7 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:44:0x0000, B:46:0x0005, B:48:0x0013, B:50:0x0046, B:52:0x005e, B:54:0x0067, B:56:0x0075, B:57:0x0079, B:68:0x00a1, B:70:0x00a7, B:71:0x00ac, B:73:0x00b4, B:58:0x007c, B:60:0x0080, B:62:0x008e, B:64:0x0092, B:65:0x0098, B:67:0x009c, B:75:0x00ba, B:77:0x00be, B:49:0x002d), top: B:80:0x0000 }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x00b4 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:44:0x0000, B:46:0x0005, B:48:0x0013, B:50:0x0046, B:52:0x005e, B:54:0x0067, B:56:0x0075, B:57:0x0079, B:68:0x00a1, B:70:0x00a7, B:71:0x00ac, B:73:0x00b4, B:58:0x007c, B:60:0x0080, B:62:0x008e, B:64:0x0092, B:65:0x0098, B:67:0x009c, B:75:0x00ba, B:77:0x00be, B:49:0x002d), top: B:80:0x0000 }] */
            /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.fxn
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void fxn(int r7, int r8) {
                /*
                    r6 = this;
                    int r7 = r2     // Catch: java.lang.Throwable -> Lc4
                    r8 = 2
                    if (r7 != r8) goto L2d
                    android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                    android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Throwable -> Lc4
                    android.content.res.Configuration r7 = r7.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                    int r7 = r7.orientation     // Catch: java.lang.Throwable -> Lc4
                    if (r7 != r8) goto L2d
                    android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                    android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                    android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                    int r7 = r7.getWidth()     // Catch: java.lang.Throwable -> Lc4
                    android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                    int r0 = com.bytedance.sdk.openadsdk.utils.wc.rlu(r0)     // Catch: java.lang.Throwable -> Lc4
                    int r0 = r0 - r7
                    int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                    goto L46
                L2d:
                    android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                    android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                    android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                    int r7 = r7.getHeight()     // Catch: java.lang.Throwable -> Lc4
                    android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                    int r0 = com.bytedance.sdk.openadsdk.utils.wc.mvp(r0)     // Catch: java.lang.Throwable -> Lc4
                    int r0 = r0 - r7
                    int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                L46:
                    android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                    android.view.Window r0 = r0.getWindow()     // Catch: java.lang.Throwable -> Lc4
                    android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                    int r1 = r0.getPaddingLeft()     // Catch: java.lang.Throwable -> Lc4
                    int r2 = r0.getPaddingRight()     // Catch: java.lang.Throwable -> Lc4
                    int r3 = r0.getPaddingBottom()     // Catch: java.lang.Throwable -> Lc4
                    if (r7 != 0) goto Lba
                    int r7 = r0.getPaddingTop()     // Catch: java.lang.Throwable -> Lc4
                    int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                    r5 = 1
                    if (r4 != r5) goto L7c
                    android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                    android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                    android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                    int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                    if (r4 != r5) goto L7c
                    float r8 = com.bytedance.sdk.openadsdk.utils.wc.fxn()     // Catch: java.lang.Throwable -> Lc4
                L79:
                    int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                    int r7 = r7 + r8
                    goto La1
                L7c:
                    int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                    if (r4 != r8) goto La1
                    android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                    android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                    android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                    int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                    if (r4 != r8) goto La1
                    boolean r8 = r4     // Catch: java.lang.Throwable -> Lc4
                    if (r8 == 0) goto L98
                    float r8 = com.bytedance.sdk.openadsdk.utils.wc.fxn()     // Catch: java.lang.Throwable -> Lc4
                    int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                    int r1 = r1 + r8
                L98:
                    boolean r8 = r5     // Catch: java.lang.Throwable -> Lc4
                    if (r8 == 0) goto La1
                    float r8 = com.bytedance.sdk.openadsdk.utils.wc.fxn()     // Catch: java.lang.Throwable -> Lc4
                    goto L79
                La1:
                    boolean r8 = r0.isAttachedToWindow()     // Catch: java.lang.Throwable -> Lc4
                    if (r8 == 0) goto Lac
                    r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                    r6.fxn = r5     // Catch: java.lang.Throwable -> Lc4
                Lac:
                    float r7 = r6     // Catch: java.lang.Throwable -> Lc4
                    r8 = 1120403456(0x42c80000, float:100.0)
                    int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                    if (r7 != 0) goto Lc4
                    r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                    r0.setBackgroundColor(r7)     // Catch: java.lang.Throwable -> Lc4
                    return
                Lba:
                    boolean r7 = r6.fxn     // Catch: java.lang.Throwable -> Lc4
                    if (r7 == 0) goto Lc4
                    r7 = 0
                    r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                    r6.fxn = r7     // Catch: java.lang.Throwable -> Lc4
                Lc4:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.kg.AnonymousClass1.fxn(int, int):void");
            }
        }

        public void fxn(Activity activity) {
            Window window;
            if (this.fxn == null || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.getDecorView().removeOnLayoutChangeListener(this.fxn);
            this.fxn = null;
        }

        public void fxn(Activity activity, int i, float f) {
            if (this.fxn == null) {
                try {
                    boolean z = com.bytedance.sdk.openadsdk.core.rmu.hm().ci() == 1;
                    boolean zGff = wc.gff(activity);
                    if (zGff || z) {
                        try {
                            this.fxn = new fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.kg.1
                                final /* synthetic */ float bh;
                                boolean fxn;
                                final /* synthetic */ Activity gff;
                                final /* synthetic */ boolean hm;
                                final /* synthetic */ int kg;
                                final /* synthetic */ boolean rb;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(int i2, Activity activity2, boolean zGff2, boolean z2, float f2) {
                                    super();
                                    i = i2;
                                    activity = activity2;
                                    z = zGff2;
                                    z = z2;
                                    f = f2;
                                }

                                @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.fxn
                                public void fxn(int v, int v2) {
                                    /*
                                        this = this;
                                        int r7 = r2     // Catch: java.lang.Throwable -> Lc4
                                        r8 = 2
                                        if (r7 != r8) goto L2d
                                        android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Configuration r7 = r7.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7.orientation     // Catch: java.lang.Throwable -> Lc4
                                        if (r7 != r8) goto L2d
                                        android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                        android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7.getWidth()     // Catch: java.lang.Throwable -> Lc4
                                        android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = com.bytedance.sdk.openadsdk.utils.wc.rlu(r0)     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = r0 - r7
                                        int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                                        goto L46
                                    L2d:
                                        android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                        android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7.getHeight()     // Catch: java.lang.Throwable -> Lc4
                                        android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = com.bytedance.sdk.openadsdk.utils.wc.mvp(r0)     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = r0 - r7
                                        int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                                    L46:
                                        android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.view.Window r0 = r0.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                        android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                        int r1 = r0.getPaddingLeft()     // Catch: java.lang.Throwable -> Lc4
                                        int r2 = r0.getPaddingRight()     // Catch: java.lang.Throwable -> Lc4
                                        int r3 = r0.getPaddingBottom()     // Catch: java.lang.Throwable -> Lc4
                                        if (r7 != 0) goto Lba
                                        int r7 = r0.getPaddingTop()     // Catch: java.lang.Throwable -> Lc4
                                        int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                                        r5 = 1
                                        if (r4 != r5) goto L7c
                                        android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                        int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                                        if (r4 != r5) goto L7c
                                        float r8 = com.bytedance.sdk.openadsdk.utils.wc.fxn()     // Catch: java.lang.Throwable -> Lc4
                                    L79:
                                        int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7 + r8
                                        goto La1
                                    L7c:
                                        int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                                        if (r4 != r8) goto La1
                                        android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                        int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                                        if (r4 != r8) goto La1
                                        boolean r8 = r4     // Catch: java.lang.Throwable -> Lc4
                                        if (r8 == 0) goto L98
                                        float r8 = com.bytedance.sdk.openadsdk.utils.wc.fxn()     // Catch: java.lang.Throwable -> Lc4
                                        int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                                        int r1 = r1 + r8
                                    L98:
                                        boolean r8 = r5     // Catch: java.lang.Throwable -> Lc4
                                        if (r8 == 0) goto La1
                                        float r8 = com.bytedance.sdk.openadsdk.utils.wc.fxn()     // Catch: java.lang.Throwable -> Lc4
                                        goto L79
                                    La1:
                                        boolean r8 = r0.isAttachedToWindow()     // Catch: java.lang.Throwable -> Lc4
                                        if (r8 == 0) goto Lac
                                        r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                                        r6.fxn = r5     // Catch: java.lang.Throwable -> Lc4
                                    Lac:
                                        float r7 = r6     // Catch: java.lang.Throwable -> Lc4
                                        r8 = 1120403456(0x42c80000, float:100.0)
                                        int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                                        if (r7 != 0) goto Lc4
                                        r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                                        r0.setBackgroundColor(r7)     // Catch: java.lang.Throwable -> Lc4
                                        return
                                    Lba:
                                        boolean r7 = r6.fxn     // Catch: java.lang.Throwable -> Lc4
                                        if (r7 == 0) goto Lc4
                                        r7 = 0
                                        r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                                        r6.fxn = r7     // Catch: java.lang.Throwable -> Lc4
                                    Lc4:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.kg.AnonymousClass1.fxn(int, int):void");
                                }
                            };
                            activity2.getWindow().getDecorView().addOnLayoutChangeListener(this.fxn);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(boolean r11) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.fxn(boolean):void");
    }

    public float[] fxn(int i) {
        float[] fArrKg = new float[2];
        Activity activity = this.kg.zk;
        View decorView = activity.getWindow().getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35 && this.kg.kg.tj() == 100.0f) {
            fArrKg[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArrKg[1] = decorView.getHeight() - decorView.getPaddingTop();
        } else {
            fArrKg[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArrKg[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        }
        fArrKg[0] = wc.gff(activity, fArrKg[0]);
        float fGff = wc.gff(activity, fArrKg[1]);
        fArrKg[1] = fGff;
        if (fArrKg[0] < 10.0f || fGff < 10.0f) {
            fArrKg = kg(this.fxn);
        }
        if (i2 != 26 && i2 != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i) {
                if (i == 2) {
                    float f = fArrKg[0];
                    float f2 = fArrKg[1];
                    if (f < f2) {
                        fArrKg[1] = f;
                        fArrKg[0] = f2;
                        return fArrKg;
                    }
                } else {
                    float f3 = fArrKg[0];
                    float f4 = fArrKg[1];
                    if (f3 > f4) {
                        fArrKg[1] = f3;
                        fArrKg[0] = f4;
                    }
                }
            }
        }
        return fArrKg;
    }

    public void fxn() {
        wc.fxn(this.kg.zk);
        this.kg.zk.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.2

            /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx$2$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    wc.fxn(dgx.this.kg.zk);
                }
            }

            public AnonymousClass2() {
            }

            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (dgx.this.kg.zk.isFinishing()) {
                            return;
                        }
                        dgx.this.kg.zk.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.dgx.2.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                wc.fxn(dgx.this.kg.zk);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        dx.gff("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }

    private static void fxn(Activity activity, int i) {
        if (activity.getRequestedOrientation() == i) {
            return;
        }
        activity.setRequestedOrientation(i);
    }
}
