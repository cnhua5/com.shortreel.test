package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.ui.component.o;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.image.RecycleImageView;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class SdkBannerTUView extends BaseBannerTUView {
    private static final int m0 = 1;
    private static final int mo = 2;
    private final View.OnClickListener mm;
    private final View.OnClickListener mn;
    SimplePlayerBannerMediaView om;
    private int on;
    String oo;

    /* renamed from: com.thinkup.basead.ui.SdkBannerTUView$3, reason: invalid class name */
    public class AnonymousClass3 implements m.o {
        final /* synthetic */ RoundImageView o;

        public AnonymousClass3(RoundImageView roundImageView) {
            this.o = roundImageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(SdkBannerTUView.this.moo.omm(), str)) {
                this.o.setImageBitmap(bitmap);
            }
        }
    }

    public SdkBannerTUView(Context context) {
        super(context);
        this.mm = new View.OnClickListener() { // from class: com.thinkup.basead.ui.SdkBannerTUView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SdkBannerTUView.super.o(1, 3);
            }
        };
        this.mn = new View.OnClickListener() { // from class: com.thinkup.basead.ui.SdkBannerTUView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SdkBannerTUView sdkBannerTUView = SdkBannerTUView.this;
                View view2 = sdkBannerTUView.mnn;
                if (view2 == null || view2 != view) {
                    SdkBannerTUView.super.o(1, 2);
                } else {
                    SdkBannerTUView.super.o(1, 1);
                }
            }
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m0() {
        /*
            Method dump skipped, instructions count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.SdkBannerTUView.m0():void");
    }

    private void mm() {
        RoundImageView roundImageView = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_banner_icon", "id"));
        TextView textView = (TextView) findViewById(o0o.o(getContext(), "myoffer_banner_ad_title", "id"));
        TextView textView2 = (TextView) findViewById(o0o.o(getContext(), "myoffer_banner_desc", "id"));
        Button button = (Button) findViewById(o0o.o(getContext(), "myoffer_banner_ad_install_btn", "id"));
        this.mnn = button;
        this.m = (CloseImageView) findViewById(o0o.o(getContext(), "myoffer_banner_close", "id"));
        if (this.mo0.nn.ono() == 0) {
            this.m.setVisibility(0);
            o((m) this.m, false);
        } else {
            com.thinkup.basead.ui.om.m.o((View) this.m, true);
        }
        if (roundImageView != null) {
            if (TextUtils.isEmpty(this.moo.omm())) {
                roundImageView.setVisibility(0);
                com.thinkup.basead.ui.om.m.o((View) roundImageView, false);
            } else {
                ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
                roundImageView.setVisibility(0);
                roundImageView.setRadiusInDip(6);
                roundImageView.setNeedRadiu(true);
                this.mn0.add(roundImageView);
                com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.moo.omm()), layoutParams.width, layoutParams.height, new AnonymousClass3(roundImageView));
            }
        }
        if (TextUtils.isEmpty(this.moo.onm())) {
            button.setVisibility(8);
        } else {
            button.setText(this.moo.onm());
            button.setVisibility(0);
            this.mn0.add(button);
            this.mno = button;
        }
        if (TextUtils.isEmpty(this.moo.om0())) {
            textView.setVisibility(8);
        } else {
            textView.setText(this.moo.om0());
            textView.setVisibility(0);
            this.mn0.add(textView);
        }
        if (textView2 != null) {
            if (TextUtils.isEmpty(this.moo.omo())) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(this.moo.omo());
                textView2.setVisibility(0);
                this.mn0.add(textView2);
            }
        }
        o((ViewGroup) findViewById(o0o.o(getContext(), "myoffer_main_resouce_container", "id")), (String) null);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        SimplePlayerBannerMediaView simplePlayerBannerMediaView = this.om;
        if (simplePlayerBannerMediaView != null) {
            simplePlayerBannerMediaView.destroyPlayerView(4);
        }
    }

    private void m(String str) {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_banner_root", "id"));
        this.m = (CloseImageView) findViewById(o0o.o(getContext(), "myoffer_banner_close", "id"));
        if (this.mo0.nn.ono() == 0) {
            this.m.setVisibility(0);
            if (TextUtils.equals(oon.o0, this.oo)) {
                ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
                layoutParams.width = o0o.o(getContext(), 23.0f);
                layoutParams.height = o0o.o(getContext(), 23.0f);
                this.m.setLayoutParams(layoutParams);
            }
            o((m) this.m, false);
        } else {
            com.thinkup.basead.ui.om.m.o((View) this.m, true);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        relativeLayout.setLayoutParams(layoutParams2);
        o(this, str);
    }

    private int o(String str) {
        ooo oooVar = this.moo;
        int i = 1;
        if (!(oooVar instanceof nn0) ? !(oooVar instanceof n0o) || TextUtils.equals(str, oooVar.on0()) : ((nn0) oooVar).oom0() != 1) {
            i = 2;
        }
        this.on = i;
        return i;
    }

    @Override // com.thinkup.basead.ui.BaseBannerTUView
    public final void n() {
        super.n();
        if (this.on == 1) {
            setOnClickListener(this.mm);
            return;
        }
        if (this.mo0.nn.m0m() == 1) {
            View view = this.mnn;
            if (view != null) {
                view.setOnClickListener(this.mn);
            }
        } else {
            int size = this.mn0.size();
            for (int i = 0; i < size; i++) {
                View view2 = this.mn0.get(i);
                if (view2 != null) {
                    view2.setOnClickListener(this.mn);
                }
            }
        }
        if (this.mo0.nn.m0m() == 0) {
            setOnClickListener(this.mm);
        }
    }

    public SdkBannerTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
        this.mm = new View.OnClickListener() { // from class: com.thinkup.basead.ui.SdkBannerTUView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SdkBannerTUView.super.o(1, 3);
            }
        };
        this.mn = new View.OnClickListener() { // from class: com.thinkup.basead.ui.SdkBannerTUView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SdkBannerTUView sdkBannerTUView = SdkBannerTUView.this;
                View view2 = sdkBannerTUView.mnn;
                if (view2 == null || view2 != view) {
                    SdkBannerTUView.super.o(1, 2);
                } else {
                    SdkBannerTUView.super.o(1, 1);
                }
            }
        };
        m();
        n();
    }

    private void o(ViewGroup viewGroup, final String str) {
        if (viewGroup != null) {
            if (com.thinkup.basead.m.oo.o(this.moo, this.mo0)) {
                SimplePlayerBannerMediaView simplePlayerBannerMediaView = new SimplePlayerBannerMediaView(getContext());
                this.om = simplePlayerBannerMediaView;
                simplePlayerBannerMediaView.setmIsPureMode(this.on == 1);
                viewGroup.addView(this.om, 0, new RelativeLayout.LayoutParams(-1, -1));
                this.om.setTUImproveClickViewController(this.n0o);
                this.om.setIsMuted(true);
                this.om.initPlayerView(this.moo, this.mo0, new o.InterfaceC0509o() { // from class: com.thinkup.basead.ui.SdkBannerTUView.4
                    @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
                    public final com.thinkup.basead.o0.o m() {
                        return SdkBannerTUView.this.no0();
                    }

                    @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
                    public final mm o() {
                        return SdkBannerTUView.this.mo();
                    }
                }, this.nm0);
                this.om.setPlayerOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.SdkBannerTUView.5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SdkBannerTUView.this.mn.onClick(view);
                    }
                });
            } else {
                if (TextUtils.isEmpty(str)) {
                    str = this.moo.o0((ooo) this.mo0.nn);
                }
                if (TextUtils.isEmpty(str)) {
                    str = this.moo.omm();
                }
                if (!TextUtils.isEmpty(str)) {
                    final RecycleImageView recycleImageView = new RecycleImageView(getContext());
                    recycleImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    final RecycleImageView recycleImageView2 = new RecycleImageView(getContext());
                    recycleImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    viewGroup.addView(recycleImageView2, 0, new RelativeLayout.LayoutParams(-1, -1));
                    com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, str), new m.o() { // from class: com.thinkup.basead.ui.SdkBannerTUView.6
                        @Override // com.thinkup.core.common.res.m.o
                        public final void onFail(String str2, String str3) {
                        }

                        @Override // com.thinkup.core.common.res.m.o
                        public final void onSuccess(String str2, Bitmap bitmap) {
                            if (TextUtils.equals(str, str2)) {
                                recycleImageView.setImageBitmap(bitmap);
                                m0.o(SdkBannerTUView.this.getContext(), bitmap, new m0.o() { // from class: com.thinkup.basead.ui.SdkBannerTUView.6.1
                                    @Override // com.thinkup.core.common.ooo.m0.o
                                    public final void o() {
                                    }

                                    @Override // com.thinkup.core.common.ooo.m0.o
                                    public final void o(Bitmap bitmap2) {
                                        recycleImageView2.setImageBitmap(bitmap2);
                                    }
                                });
                            }
                        }
                    });
                    viewGroup.addView(recycleImageView, 1, new RelativeLayout.LayoutParams(-1, -1));
                    this.mn0.add(recycleImageView);
                } else {
                    viewGroup.setVisibility(8);
                    return;
                }
            }
            viewGroup.setVisibility(0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    @Override // com.thinkup.basead.ui.BaseTUView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            Method dump skipped, instructions count: 872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.SdkBannerTUView.o():void");
    }
}
