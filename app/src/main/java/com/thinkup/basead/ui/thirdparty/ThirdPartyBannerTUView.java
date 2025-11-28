package com.thinkup.basead.ui.thirdparty;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.thinkup.basead.mixad.om.m;
import com.thinkup.basead.ui.BaseBannerTUView;
import com.thinkup.basead.ui.BaseTUView;
import com.thinkup.basead.ui.CloseImageView;
import com.thinkup.basead.ui.ScanningAnimButton;
import com.thinkup.core.common.mn.oo.o.o0;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class ThirdPartyBannerTUView extends BaseBannerTUView implements o0 {
    private FrameLayout m0;
    private TextView mm;
    private TextView mn;
    private LinearLayout mo;
    private ScanningAnimButton n0;
    private View nm;
    private View nn;
    private RoundImageView no;
    private List<Integer> o00;
    private TextView o0m;
    private String o0n;
    private boolean o0o;
    private com.thinkup.core.common.mn.on.o0 om;
    private FrameLayout on;
    private ViewGroup oo;
    private com.thinkup.basead.mixad.om.m oo0;
    private Context ooo;

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyBannerTUView$1 */
    public class AnonymousClass1 implements m.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(((BaseTUView) ThirdPartyBannerTUView.this).moo.omm(), str)) {
                ThirdPartyBannerTUView.this.no.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyBannerTUView$2 */
    public class AnonymousClass2 implements m.o {
        final /* synthetic */ RoundImageView m;
        final /* synthetic */ String o;

        public AnonymousClass2(String str, RoundImageView roundImageView) {
            this.o = str;
            this.m = roundImageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(this.o, str)) {
                this.m.setImageBitmap(bitmap);
            }
        }
    }

    public ThirdPartyBannerTUView(Context context) {
        super(context);
        this.o0o = false;
        this.o0n = "";
        this.ooo = context;
    }

    private void m0() {
        this.o0o = this.om.o00();
        this.o00 = new ArrayList();
        if (!this.om.isNativeExpress()) {
            for (int i : this.om.m0()) {
                this.o00.add(Integer.valueOf(i));
            }
        }
        this.o0n = this.om.nm();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void mm() {
        /*
            Method dump skipped, instructions count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyBannerTUView.mm():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void mn() {
        /*
            r8 = this;
            android.content.Context r0 = r8.ooo
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.content.Context r1 = r8.getContext()
            java.lang.String r2 = "myoffer_banner_ad_layout_template"
            java.lang.String r3 = "layout"
            int r1 = com.thinkup.core.common.ooo.o0o.o(r1, r2, r3)
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r8, r2)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r8.oo = r0
            android.content.Context r0 = r8.getContext()
            r1 = 1134559232(0x43a00000, float:320.0)
            int r0 = com.thinkup.core.common.ooo.o0o.o(r0, r1)
            android.content.Context r3 = r8.getContext()
            r4 = 1112014848(0x42480000, float:50.0)
            int r3 = com.thinkup.core.common.ooo.o0o.o(r3, r4)
            java.lang.String r5 = r8.o0n
            r5.getClass()
            int r6 = r5.hashCode()
            r7 = -1
            switch(r6) {
                case -559799608: goto L5f;
                case 1507809730: goto L54;
                case 1507809854: goto L49;
                case 1622564786: goto L3e;
                default: goto L3c;
            }
        L3c:
            r2 = r7
            goto L68
        L3e:
            java.lang.String r2 = "728x90"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L47
            goto L3c
        L47:
            r2 = 3
            goto L68
        L49:
            java.lang.String r2 = "320x90"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L52
            goto L3c
        L52:
            r2 = 2
            goto L68
        L54:
            java.lang.String r2 = "320x50"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L5d
            goto L3c
        L5d:
            r2 = 1
            goto L68
        L5f:
            java.lang.String r6 = "300x250"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L68
            goto L3c
        L68:
            r5 = 1119092736(0x42b40000, float:90.0)
            switch(r2) {
                case 0: goto La3;
                case 1: goto L92;
                case 2: goto L81;
                case 3: goto L6e;
                default: goto L6d;
            }
        L6d:
            goto Lb7
        L6e:
            android.content.Context r0 = r8.getContext()
            r1 = 1144258560(0x44340000, float:720.0)
            int r0 = com.thinkup.core.common.ooo.o0o.o(r0, r1)
            android.content.Context r1 = r8.getContext()
            int r3 = com.thinkup.core.common.ooo.o0o.o(r1, r5)
            goto Lb7
        L81:
            android.content.Context r0 = r8.getContext()
            int r0 = com.thinkup.core.common.ooo.o0o.o(r0, r1)
            android.content.Context r1 = r8.getContext()
            int r3 = com.thinkup.core.common.ooo.o0o.o(r1, r5)
            goto Lb7
        L92:
            android.content.Context r0 = r8.getContext()
            int r0 = com.thinkup.core.common.ooo.o0o.o(r0, r1)
            android.content.Context r1 = r8.getContext()
            int r3 = com.thinkup.core.common.ooo.o0o.o(r1, r4)
            goto Lb7
        La3:
            android.content.Context r0 = r8.getContext()
            r1 = 1133903872(0x43960000, float:300.0)
            int r0 = com.thinkup.core.common.ooo.o0o.o(r0, r1)
            android.content.Context r1 = r8.getContext()
            r2 = 1132068864(0x437a0000, float:250.0)
            int r3 = com.thinkup.core.common.ooo.o0o.o(r1, r2)
        Lb7:
            android.content.res.Resources r1 = r8.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.widthPixels
            int r0 = java.lang.Math.min(r0, r1)
            android.view.ViewGroup r1 = r8.oo
            android.view.ViewGroup$LayoutParams r2 = new android.view.ViewGroup$LayoutParams
            r2.<init>(r0, r3)
            r1.setLayoutParams(r2)
            android.view.ViewGroup r0 = r8.oo
            r8.addView(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyBannerTUView.mn():void");
    }

    private void n(View view) {
        if (view != null) {
            this.mn0.add(view);
        }
    }

    private void n0() {
        String str;
        this.oo = new FrameLayout(this.ooo);
        String str2 = this.o0n;
        str2.getClass();
        switch (str2) {
            case "300x250":
                str = "myoffer_banner_native_ad_layout_300x250";
                break;
            case "320x90":
                com.thinkup.core.common.mn.on.o0 o0Var = this.om;
                if (o0Var.getAdMediaView(this) != null || !TextUtils.isEmpty(o0Var.getMainImageUrl())) {
                    str = "myoffer_banner_native_ad_layout_320x90";
                    break;
                } else {
                    str = "myoffer_banner_native_ad_layout_no_main_res_320x90";
                    break;
                }
                break;
            case "728x90":
                str = "myoffer_banner_native_ad_layout_728x90";
                break;
            default:
                str = "myoffer_banner_native_ad_layout_320x50";
                break;
        }
        this.oo.addView((ViewGroup) LayoutInflater.from(this.ooo).inflate(o0o.o(getContext(), str, "layout"), (ViewGroup) this, false));
        addView(this.oo);
    }

    private void nm() {
        this.on = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_main_resouce_container", "id"));
        this.m0 = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_banner_icon_container", "id"));
        this.mo = (LinearLayout) findViewById(o0o.o(getContext(), "ll_title_desc", "id"));
        this.no = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_banner_icon", "id"));
        this.mm = (TextView) findViewById(o0o.o(getContext(), "myoffer_banner_ad_title", "id"));
        this.mn = (TextView) findViewById(o0o.o(getContext(), "myoffer_banner_desc", "id"));
        this.n0 = (ScanningAnimButton) findViewById(o0o.o(getContext(), "myoffer_banner_ad_install_btn", "id"));
        this.o0m = (TextView) findViewById(o0o.o(getContext(), "myoffer_banner_ad_from", "id"));
        CloseImageView closeImageView = (CloseImageView) findViewById(o0o.o(getContext(), "myoffer_banner_close", "id"));
        this.m = closeImageView;
        ScanningAnimButton scanningAnimButton = this.n0;
        if (scanningAnimButton != null) {
            scanningAnimButton.startAnimation(1);
        }
        o(this.o0m, this.om.getAdFrom());
        if (closeImageView != null) {
            if (this.o0o) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
        }
        View adIconView = this.om.getAdIconView();
        this.nm = adIconView;
        if (adIconView != null) {
            if (adIconView.getParent() != null && (this.nm.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.nm.getParent()).removeView(this.nm);
            }
            this.m0.removeAllViews();
            this.m0.addView(this.nm, new FrameLayout.LayoutParams(-1, -1));
        } else if (TextUtils.isEmpty(this.moo.omm()) || this.no == null) {
            FrameLayout frameLayout = this.m0;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        } else {
            this.m0.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.m0.getLayoutParams();
            this.no.setRadiusInDip(6);
            this.no.setNeedRadiu(true);
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.moo.omm()), layoutParams.width, layoutParams.height, new AnonymousClass1());
        }
        o(this.mm, this.moo.om0());
        String strOnm = this.moo.onm();
        o(this.n0, strOnm);
        if (TextUtils.isEmpty(strOnm)) {
            ScanningAnimButton scanningAnimButton2 = this.n0;
            if (scanningAnimButton2 != null) {
                scanningAnimButton2.setVisibility(8);
            }
        } else {
            ScanningAnimButton scanningAnimButton3 = this.n0;
            if (scanningAnimButton3 != null) {
                scanningAnimButton3.setVisibility(0);
            }
        }
        o(this.mn, this.moo.omo());
        if (this.on != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 17;
            this.nn = this.om.getAdMediaView(this.on);
            String mainImageUrl = this.om.getMainImageUrl();
            if (this.nn != null) {
                this.on.setVisibility(0);
                if (this.nn.getParent() != null) {
                    ((ViewGroup) this.nn.getParent()).removeView(this.nn);
                }
                this.on.addView(this.nn, layoutParams2);
            } else if (TextUtils.isEmpty(mainImageUrl)) {
                this.on.setVisibility(8);
            } else {
                this.on.setVisibility(0);
                RoundImageView roundImageView = new RoundImageView(getContext());
                this.on.addView(roundImageView, layoutParams2);
                com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, mainImageUrl), new AnonymousClass2(mainImageUrl, roundImageView));
            }
        }
        View adLogoView = this.om.getAdLogoView();
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.moo, this.mo0);
        this.o0 = oVar;
        oVar.o(adLogoView);
        this.o0.m(this);
    }

    private void no() {
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_banner_template_view", "id"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        View adMediaView = this.om.getAdMediaView(frameLayout);
        this.nn = adMediaView;
        if (adMediaView != null) {
            if (adMediaView.getParent() != null) {
                ((ViewGroup) this.nn.getParent()).removeView(this.nn);
            }
            frameLayout.addView(this.nn, layoutParams);
        }
        CloseImageView closeImageView = (CloseImageView) findViewById(o0o.o(getContext(), "myoffer_banner_close", "id"));
        this.m = closeImageView;
        if (closeImageView != null) {
            if (this.o0o) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
        }
    }

    private boolean o0m() {
        return this.om.isNativeExpress();
    }

    private void o0o() {
        ArrayList arrayList = new ArrayList();
        if (this.m0 != null) {
            arrayList.add(this.on);
        }
        FrameLayout frameLayout = this.m0;
        if (frameLayout != null) {
            arrayList.add(frameLayout);
        }
        this.oo0 = new m.o().o(arrayList).o(this.mm).m(this.mn).n(this.n0).o();
    }

    @Override // com.thinkup.core.common.mn.oo.o.o0
    public void destroyNativeAd() {
        com.thinkup.core.common.mn.on.o0 o0Var = this.om;
        if (o0Var != null) {
            o0Var.clear(this.oo);
            this.om.destroy();
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.thinkup.basead.mixad.om.m mVar = this.oo0;
        if (mVar != null) {
            mVar.o(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getClickedArea() {
        com.thinkup.basead.mixad.om.m mVar = this.oo0;
        return mVar != null ? mVar.o() : com.thinkup.basead.mixad.om.m.o;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
    }

    @Override // com.thinkup.basead.ui.BaseBannerTUView, com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    private void m(View view) {
        RoundImageView roundImageView;
        int i = this.mo0.om;
        FrameLayout.LayoutParams layoutParamsO = com.thinkup.basead.mixad.om.o.o(i, o(32.0f), o(8.0f));
        com.thinkup.core.basead.m.o0 o0Var = new com.thinkup.core.basead.m.o0();
        int[] iArrM0 = this.om.m0();
        if (iArrM0 == null) {
            n(this);
        } else {
            for (int i2 : iArrM0) {
                if (i2 == 1) {
                    View view2 = this.nm;
                    if (view2 != null) {
                        n(view2);
                        o0Var.m(this.nm);
                    } else if (!TextUtils.isEmpty(this.om.getIconImageUrl()) && (roundImageView = this.no) != null) {
                        n(roundImageView);
                        o0Var.m(this.no);
                    }
                    n(this.nn);
                    View view3 = this.nn;
                    if (view3 != null) {
                        o0Var.n(view3);
                    }
                } else if (i2 == 2) {
                    n(this.mm);
                    o0Var.o(this.mm);
                } else if (i2 == 3) {
                    n(this.mn);
                    o0Var.o0(this.mn);
                } else if (i2 == 4) {
                    n(this.n0);
                    o0Var.oo(this.n0);
                } else if (i2 == 5) {
                    n(this);
                }
            }
        }
        CloseImageView closeImageView = this.m;
        if (closeImageView != null) {
            o0Var.mo(closeImageView);
        }
        if (this.o0 != null && i == 34) {
            o0Var.om(this.o0m);
            this.o0.o(this.om, o0Var, false);
        }
        com.thinkup.core.common.mn.on.o0 o0Var2 = this.om;
        if (o0Var2 != null) {
            o0Var2.registerListener(view, this.mn0, layoutParamsO, o0Var);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o(int i, Runnable runnable) {
    }

    private static void o(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0457  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, android.view.ViewGroup, com.thinkup.basead.ui.BaseBannerTUView, com.thinkup.basead.ui.BaseTUView, com.thinkup.basead.ui.thirdparty.ThirdPartyBannerTUView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ThirdPartyBannerTUView(android.content.Context r17, com.thinkup.core.api.BaseAd r18, com.thinkup.core.common.on.oom r19, com.thinkup.core.common.on.ooo<?> r20, com.thinkup.basead.on.o r21) {
        /*
            Method dump skipped, instructions count: 1496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyBannerTUView.<init>(android.content.Context, com.thinkup.core.api.BaseAd, com.thinkup.core.common.on.oom, com.thinkup.core.common.on.ooo, com.thinkup.basead.on.o):void");
    }

    private int o(float f) {
        return o0o.o(getContext(), f);
    }

    private static boolean o(float f, float f2, View view) {
        if (view == null) {
            return false;
        }
        float x = view.getX();
        float y = view.getY();
        return f >= x && f <= ((float) view.getWidth()) + x && f2 >= y && f2 <= ((float) view.getHeight()) + y;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(com.thinkup.core.api.BaseAd r14) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyBannerTUView.o(com.thinkup.core.api.BaseAd):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int m(Context context) {
        String str = this.o0n;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -559799608:
                if (str.equals(oon.n)) {
                    c = 0;
                    break;
                }
                break;
            case 1507809730:
                if (str.equals(oon.o)) {
                    c = 1;
                    break;
                }
                break;
            case 1507809854:
                if (str.equals(oon.m)) {
                    c = 2;
                    break;
                }
                break;
            case 1622564786:
                if (str.equals(oon.o0)) {
                    c = 3;
                    break;
                }
                break;
        }
        float f = 50.0f;
        switch (c) {
            case 0:
                f = 250.0f;
                break;
            case 2:
            case 3:
                f = 90.0f;
                break;
        }
        return o0o.o(context, f);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int o(Context context) {
        String str = this.o0n;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -559799608:
                if (str.equals(oon.n)) {
                    c = 0;
                    break;
                }
                break;
            case 1507809730:
                if (str.equals(oon.o)) {
                    c = 1;
                    break;
                }
                break;
            case 1507809854:
                if (str.equals(oon.m)) {
                    c = 2;
                    break;
                }
                break;
            case 1622564786:
                if (str.equals(oon.o0)) {
                    c = 3;
                    break;
                }
                break;
        }
        float f = 320.0f;
        switch (c) {
            case 0:
                f = 300.0f;
                break;
            case 3:
                f = 728.0f;
                break;
        }
        return o0o.o(context, f);
    }
}
