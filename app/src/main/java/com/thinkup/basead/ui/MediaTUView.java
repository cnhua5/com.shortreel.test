package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.BaseMediaTUView;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.ui.o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class MediaTUView extends BaseMediaTUView implements o {
    public static final String TAG = "tpn_thinkup_" + MediaTUView.class.getSimpleName();
    protected TextView mm;
    protected TextView mn;
    protected ImageView n0;
    protected RoundImageView nm;
    protected TextView nn;
    protected ImageView no;
    protected ImageView o00;
    private SimplePlayerMediaView o0m;
    RelativeLayout o0o;

    /* renamed from: com.thinkup.basead.ui.MediaTUView$1 */
    public class AnonymousClass1 implements m.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(MediaTUView.this.o.omm(), str)) {
                MediaTUView.this.nm.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.MediaTUView$2 */
    public class AnonymousClass2 implements m.o {

        /* renamed from: com.thinkup.basead.ui.MediaTUView$2$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap o;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int width = MediaTUView.this.getWidth();
                int height = MediaTUView.this.getHeight();
                if (width <= 0 || height <= 0) {
                    return;
                }
                int[] iArrO = mon.o(width, height, bitmap.getWidth() / bitmap.getHeight());
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) MediaTUView.this.no.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iArrO[0];
                    layoutParams.height = iArrO[1];
                    layoutParams.addRule(13);
                    MediaTUView.this.no.setLayoutParams(layoutParams);
                }
            }
        }

        /* renamed from: com.thinkup.basead.ui.MediaTUView$2$2 */
        public class C05012 implements m0.o {
            public C05012() {
            }

            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o() {
            }

            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o(Bitmap bitmap) {
                MediaTUView.this.n0.setVisibility(0);
                MediaTUView.this.n0.setScaleType(ImageView.ScaleType.FIT_XY);
                MediaTUView.this.n0.setImageBitmap(bitmap);
            }
        }

        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
            Log.e(MediaTUView.TAG, "load: image load fail:".concat(String.valueOf(str2)));
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(MediaTUView.this.o.on0(), str)) {
                MediaTUView.this.no.setVisibility(0);
                MediaTUView.this.no.setImageBitmap(bitmap);
                MediaTUView.this.post(new Runnable() { // from class: com.thinkup.basead.ui.MediaTUView.2.1
                    final /* synthetic */ Bitmap o;

                    public AnonymousClass1(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int width = MediaTUView.this.getWidth();
                        int height = MediaTUView.this.getHeight();
                        if (width <= 0 || height <= 0) {
                            return;
                        }
                        int[] iArrO = mon.o(width, height, bitmap.getWidth() / bitmap.getHeight());
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) MediaTUView.this.no.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = iArrO[0];
                            layoutParams.height = iArrO[1];
                            layoutParams.addRule(13);
                            MediaTUView.this.no.setLayoutParams(layoutParams);
                        }
                    }
                });
                m0.o(MediaTUView.this.getContext(), bitmap2, new m0.o() { // from class: com.thinkup.basead.ui.MediaTUView.2.2
                    public C05012() {
                    }

                    @Override // com.thinkup.core.common.ooo.m0.o
                    public final void o() {
                    }

                    @Override // com.thinkup.core.common.ooo.m0.o
                    public final void o(Bitmap bitmap2) {
                        MediaTUView.this.n0.setVisibility(0);
                        MediaTUView.this.n0.setScaleType(ImageView.ScaleType.FIT_XY);
                        MediaTUView.this.n0.setImageBitmap(bitmap2);
                    }
                });
            }
        }
    }

    public MediaTUView(Context context, ooo oooVar, oom oomVar, boolean z, BaseMediaTUView.o oVar) {
        super(context, oooVar, oomVar, z, oVar);
    }

    private String m() {
        int i = this.m0;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "myoffer_media_ad_view" : "myoffer_template_text_float" : "myoffer_template_top_text" : "myoffer_template_top_image" : "myoffer_template_left_text" : "myoffer_template_left_image";
    }

    private void n() {
        FrameLayout frameLayout;
        TextView textView;
        if (o()) {
            int i = this.m0;
            if (i == 3 || i == 4 || i == 5) {
                ViewGroup viewGroup = (ViewGroup) findViewById(o0o.o(getContext(), "myoffer_title_desc", "id"));
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams).leftMargin = getResources().getDimensionPixelSize(o0o.o(getContext(), "myoffer_template_margin_white", "dimen"));
                        viewGroup.setLayoutParams(layoutParams);
                    }
                }
            } else if ((i == 1 || i == 2) && (textView = this.mm) != null) {
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams2).leftMargin = 0;
                    this.mm.setLayoutParams(layoutParams2);
                }
            }
        }
        if (TextUtils.isEmpty(this.o.om0()) && this.m0 == 6) {
            ViewGroup.LayoutParams layoutParams3 = this.nn.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams3).topMargin = 0;
                this.nn.setLayoutParams(layoutParams3);
            }
        }
        if (TextUtils.isEmpty(this.o.omo())) {
            int i2 = this.m0;
            if (i2 == 2 || i2 == 1) {
                ViewGroup.LayoutParams layoutParams4 = this.mn.getLayoutParams();
                if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams4;
                    layoutParams5.addRule(13);
                    layoutParams5.removeRule(12);
                }
            }
            if (this.m0 != 5 || (frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_template_bg_desc", "id"))) == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }
    }

    private void o0() {
        SimplePlayerMediaView simplePlayerMediaView = (SimplePlayerMediaView) findViewById(o0o.o(getContext(), "myoffer_media_ad_simple_player_view_no_g2c", "id"));
        this.o0m = simplePlayerMediaView;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setVisibility(0);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void destroyPlayerView(int i) {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.destroyPlayerView(i);
        }
    }

    @Override // com.thinkup.basead.ui.BaseMediaTUView
    public List<View> getClickViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mn);
        if (this.m.m0m() != 1) {
            arrayList.add(this.mm);
            arrayList.add(this.no);
            arrayList.add(this.nm);
            arrayList.add(this.nn);
            oon oonVar = this.m;
            if (oonVar != null && oonVar.m0m() == 0) {
                arrayList.add(this.n0);
                arrayList.add(this.o0o);
            }
        }
        return arrayList;
    }

    @Override // com.thinkup.basead.ui.BaseMediaTUView
    public List<View> getContainerClickViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.n0);
        arrayList.add(this.o0o);
        return arrayList;
    }

    @Override // com.thinkup.basead.ui.BaseMediaTUView
    public View getMonitorClickView() {
        return this.mn;
    }

    @Override // com.thinkup.basead.ui.o
    public long getVideoCurrentPosition() {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            return simplePlayerMediaView.getVideoCurrentPosition();
        }
        return 0L;
    }

    @Override // com.thinkup.basead.ui.BaseMediaTUView
    public void init(int i, int i2, int i3) {
        FrameLayout frameLayout;
        TextView textView;
        ooo oooVar;
        View viewFindViewById;
        super.init(i, i2, i3);
        int i4 = this.m0;
        View viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? i4 != 5 ? "myoffer_media_ad_view" : "myoffer_template_text_float" : "myoffer_template_top_text" : "myoffer_template_top_image" : "myoffer_template_left_text" : "myoffer_template_left_image", "layout"), (ViewGroup) null, false);
        FrameLayout frameLayout2 = this.om;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            this.om.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        this.mm = (TextView) findViewById(o0o.o(getContext(), "myoffer_banner_ad_title", "id"));
        this.mn = (TextView) findViewById(o0o.o(getContext(), "myoffer_media_ad_cta", "id"));
        this.n0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_media_ad_bg_blur", "id"));
        this.no = (ImageView) findViewById(o0o.o(getContext(), "myoffer_media_ad_main_image", "id"));
        this.o00 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_ad_logo", "id"));
        this.nm = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_media_ad_icon", "id"));
        this.nn = (TextView) findViewById(o0o.o(getContext(), "myoffer_banner_ad_desc", "id"));
        this.o0o = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_media_ad_container", "id"));
        String strOm0 = this.o.om0();
        if (TextUtils.isEmpty(strOm0)) {
            this.mm.setVisibility(8);
        } else {
            this.mm.setText(strOm0);
        }
        String strOnm = this.o.onm();
        if (TextUtils.isEmpty(strOnm)) {
            this.mn.setText(o0o.o(getContext(), "myoffer_cta_learn_more", "string"));
        } else {
            this.mn.setText(strOnm);
        }
        String strOmo = this.o.omo();
        if (TextUtils.isEmpty(strOmo)) {
            this.nn.setVisibility(8);
        } else {
            this.nn.setText(strOmo);
        }
        if (TextUtils.isEmpty(this.o.omm())) {
            this.nm.setVisibility(8);
        } else {
            this.nm.setRadiusInDip(6);
            this.nm.setNeedRadiu(true);
            ViewGroup.LayoutParams layoutParams = this.nm.getLayoutParams();
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.o.omm()), layoutParams.width, layoutParams.height, new m.o() { // from class: com.thinkup.basead.ui.MediaTUView.1
                public AnonymousClass1() {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (TextUtils.equals(MediaTUView.this.o.omm(), str)) {
                        MediaTUView.this.nm.setImageBitmap(bitmap);
                    }
                }
            });
        }
        com.thinkup.basead.ui.om.o oVar = new com.thinkup.basead.ui.om.o(this.o, this.n);
        this.mo = oVar;
        oVar.m(this);
        if (!com.thinkup.basead.m.oo.o(this.o) && (viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_media_ad_main_image_container", "id"))) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams2).bottomMargin = o0o.o(getContext(), 84.0f);
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        o(i, i2);
        if ((this.mn instanceof ScanningAnimButton) && (oooVar = this.o) != null && oooVar.o0m() != null) {
            ((ScanningAnimButton) this.mn).startAnimation(this.o.o0m().ooo0());
        }
        if (o()) {
            int i5 = this.m0;
            if (i5 == 3 || i5 == 4 || i5 == 5) {
                ViewGroup viewGroup = (ViewGroup) findViewById(o0o.o(getContext(), "myoffer_title_desc", "id"));
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                    if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams3).leftMargin = getResources().getDimensionPixelSize(o0o.o(getContext(), "myoffer_template_margin_white", "dimen"));
                        viewGroup.setLayoutParams(layoutParams3);
                    }
                }
            } else if ((i5 == 1 || i5 == 2) && (textView = this.mm) != null) {
                ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
                if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams4).leftMargin = 0;
                    this.mm.setLayoutParams(layoutParams4);
                }
            }
        }
        if (TextUtils.isEmpty(this.o.om0()) && this.m0 == 6) {
            ViewGroup.LayoutParams layoutParams5 = this.nn.getLayoutParams();
            if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams5).topMargin = 0;
                this.nn.setLayoutParams(layoutParams5);
            }
        }
        if (TextUtils.isEmpty(this.o.omo())) {
            int i6 = this.m0;
            if (i6 == 2 || i6 == 1) {
                ViewGroup.LayoutParams layoutParams6 = this.mn.getLayoutParams();
                if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                    layoutParams7.addRule(13);
                    layoutParams7.removeRule(12);
                }
            }
            if (this.m0 != 5 || (frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_template_bg_desc", "id"))) == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void initPlayerView(ooo oooVar, oom oomVar, o.InterfaceC0509o interfaceC0509o, com.thinkup.basead.mm.oo ooVar) {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.initPlayerView(oooVar, oomVar, interfaceC0509o, ooVar);
        }
    }

    public void o(int i, int i2) {
        if (!com.thinkup.basead.m.oo.o(this.o, this.n)) {
            this.no.setScaleType(ImageView.ScaleType.FIT_CENTER);
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.o.on0()), i, i2, new AnonymousClass2());
            return;
        }
        SimplePlayerMediaView simplePlayerMediaView = (SimplePlayerMediaView) findViewById(o0o.o(getContext(), "myoffer_media_ad_simple_player_view_no_g2c", "id"));
        this.o0m = simplePlayerMediaView;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setVisibility(0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.thinkup.basead.ui.o
    public void pauseVideo() {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.pauseVideo();
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void resumeVideo() {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.resumeVideo();
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setAutoPlay(String str) {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setAutoPlay(str);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setIsMuted(boolean z) {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setIsMuted(z);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setPlayerOnClickListener(View.OnClickListener onClickListener) {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setPlayerOnClickListener(onClickListener);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setTUImproveClickViewController(mn mnVar) {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setTUImproveClickViewController(mnVar);
        }
    }

    @Override // com.thinkup.basead.ui.o
    public void setVideoListener(o.InterfaceC0518o interfaceC0518o) {
        SimplePlayerMediaView simplePlayerMediaView = this.o0m;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setVideoListener(interfaceC0518o);
        }
    }

    private void m(int i, int i2) {
        this.no.setScaleType(ImageView.ScaleType.FIT_CENTER);
        com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.o.on0()), i, i2, new AnonymousClass2());
    }

    public boolean o() {
        return TextUtils.isEmpty(this.o.omm());
    }
}
