package com.thinkup.expressad.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView;
import com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener;
import com.thinkup.expressad.playercommon.PlayerView;
import com.thinkup.expressad.reward.player.n;
import com.thinkup.expressad.video.dynview.om.m0;
import com.thinkup.expressad.video.dynview.widget.TUBaitClickView;
import com.thinkup.expressad.video.dynview.widget.TUSegmentsProgressBar;
import com.thinkup.expressad.video.module.o.o.mo;
import com.thinkup.expressad.video.signal.mm;
import com.thinkup.expressad.video.signal.om;
import com.thinkup.expressad.video.widget.SoundImageView;
import com.thinkup.expressad.widget.FeedBackButton;
import com.thinkup.expressad.widget.rewardpopview.TUAcquireRewardPopView;
import com.thinkup.expressad.widget.rewardpopview.n;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUVideoView extends TUBaseView implements mm, om {
    public static final String TAG = "TUVideoView";
    private static final float om0 = 720.0f;
    private static int omm = 0;
    private static int omn = 0;
    private static final float omo = 0.1f;
    private static int on0 = 0;
    private static int onm = 0;
    private static final String onn = "2";
    private static int ono = 0;
    private static boolean oo0o = false;
    private static final int oom = 1;
    private static final float oon = 1280.0f;
    private static final String ooo = "thinkup_reward_videoview_item";
    private PlayerView m00;
    private TextView m0m;
    private View m0n;
    private SoundImageView m0o;
    public List<o0> mCampOrderViewData;
    public int mCampaignSize;
    public int mCurrPlayNum;
    public int mCurrentPlayProgressTime;
    public int mMuteSwitch;
    private ImageView mm0;
    private TUSegmentsProgressBar mmm;
    private com.thinkup.expressad.video.dynview.om.o mmn;
    private boolean mmo;
    private int mn0;
    private TUClickCTAView mnm;
    private com.thinkup.expressad.video.signal.factory.m mnn;
    private FrameLayout mno;
    private RelativeLayout mo0;
    private ProgressBar mom;
    private FeedBackButton mon;
    private ImageView moo;
    private int n00;
    private boolean n0m;
    private com.thinkup.expressad.video.module.o.o n0n;
    private RelativeLayout n0o;
    n nm;
    private com.thinkup.expressad.video.o.o nm0;
    private boolean nmm;
    private boolean nmn;
    private boolean nmo;
    private String nn0;
    private int nnm;
    private int nnn;
    private int nno;
    private int no0;
    private CollapsibleWebView nom;
    private RelativeLayout non;
    private RelativeLayout noo;
    private int o000;
    private com.thinkup.expressad.widget.o.m o00m;
    private String o00n;
    private com.thinkup.expressad.widget.o.o o00o;
    private boolean o0m0;
    private boolean o0mm;
    private boolean o0mn;
    private boolean o0mo;
    private boolean o0n0;
    private boolean o0nm;
    private int o0nn;
    private boolean o0no;
    private double o0o0;
    private boolean o0om;
    private boolean o0on;
    private double o0oo;
    private AlphaAnimation om00;
    private int om0m;
    private int om0n;
    private TUBaitClickView om0o;
    private boolean omm0;
    private int ommm;
    private m ommn;
    private boolean ommo;
    private boolean omn0;
    private Runnable omnm;
    private Runnable omno;
    private int omo0;
    private com.thinkup.expressad.widget.rewardpopview.n omom;
    private TUAcquireRewardPopView omon;
    private int omoo;
    private boolean oo00;
    private int oo0m;
    private String oo0n;
    private boolean oom0;
    private boolean oomm;
    private boolean oomn;
    private boolean oomo;
    private boolean oon0;
    private boolean oonm;
    private boolean oonn;
    private boolean oono;
    private int ooo0;
    private int ooom;
    private boolean ooon;
    private int oooo;
    public TextView tvFlag;

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$11 */
    public class AnonymousClass11 implements Runnable {
        public AnonymousClass11() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TUVideoView.this.om0n <= 0) {
                TUVideoView.this.showRewardPopView();
                TUVideoView tUVideoView = TUVideoView.this;
                tUVideoView.removeCallbacks(tUVideoView.omnm);
            } else {
                TUVideoView.nm0(TUVideoView.this);
                TUVideoView tUVideoView2 = TUVideoView.this;
                tUVideoView2.postDelayed(tUVideoView2.omnm, 1000L);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$12 */
    public class AnonymousClass12 implements View.OnClickListener {
        public AnonymousClass12() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            if (TUVideoView.this.oo != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, TUVideoView.this.m00.buildH5JsonObject(0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                TUVideoView.this.oo.o(1, jSONObject);
            }
            TUVideoView.this.setCTALayoutVisibleOrGone();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$13 */
    public class AnonymousClass13 implements View.OnClickListener {
        public AnonymousClass13() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            if (TUVideoView.this.oo != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, TUVideoView.this.m00.buildH5JsonObject(0));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                TUVideoView.this.oo.o(1, jSONObject);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$14 */
    public class AnonymousClass14 implements View.OnClickListener {
        public AnonymousClass14() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Integer num = 2;
            if (TUVideoView.this.m00 != null && TUVideoView.this.m00.isSilent()) {
                num = 1;
            }
            if (num.intValue() == 1) {
                TUVideoView.this.mMuteSwitch = 2;
            } else {
                TUVideoView.this.mMuteSwitch = 1;
            }
            com.thinkup.expressad.video.module.o.o oVar = TUVideoView.this.oo;
            if (oVar != null) {
                oVar.o(5, num);
            }
            if (TUVideoView.this.nm0 != null) {
                TUVideoView.this.nm0.o(num.intValue() == 2);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$15 */
    public class AnonymousClass15 implements View.OnClickListener {
        public AnonymousClass15() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!TUVideoView.this.oo00) {
                o0 o0Var = TUVideoView.this.m;
                if (o0Var == null || o0Var.mm0() == null || TUVideoView.this.m.mm0().m() != 5002010 || !TUVideoView.this.oomn) {
                    TUVideoView.this.on();
                    return;
                }
                TUVideoView tUVideoView = TUVideoView.this;
                if (tUVideoView.oo != null) {
                    TUVideoView.mo(tUVideoView);
                    TUVideoView tUVideoView2 = TUVideoView.this;
                    tUVideoView2.oo.o(2, tUVideoView2.m(tUVideoView2.oomn));
                    return;
                }
                return;
            }
            TUVideoView.on(TUVideoView.this);
            o0 o0Var2 = TUVideoView.this.m;
            if (o0Var2 != null && o0Var2.mm0() != null && TUVideoView.this.m.mm0().m() == 5002010 && TUVideoView.this.oomn) {
                TUVideoView tUVideoView3 = TUVideoView.this;
                if (tUVideoView3.oo != null) {
                    TUVideoView.mo(tUVideoView3);
                    TUVideoView tUVideoView4 = TUVideoView.this;
                    tUVideoView4.oo.o(2, tUVideoView4.m(tUVideoView4.oomn));
                    return;
                }
                return;
            }
            if (TUVideoView.this.oomm) {
                TUVideoView.this.on();
                return;
            }
            com.thinkup.expressad.video.module.o.o oVar = TUVideoView.this.oo;
            if (oVar != null) {
                oVar.o(123, "");
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$16 */
    public class AnonymousClass16 implements com.thinkup.expressad.widget.o.m {
        public AnonymousClass16() {
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void m() {
            TUVideoView.n0(TUVideoView.this);
            TUVideoView.o0m(TUVideoView.this);
            TUVideoView tUVideoView = TUVideoView.this;
            tUVideoView.setShowingAlertViewCover(tUVideoView.nmo);
            if (TUVideoView.this.oo00 && TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0m) {
                TUVideoView tUVideoView2 = TUVideoView.this;
                if (tUVideoView2.oo != null) {
                    TUVideoView.mo(tUVideoView2);
                    TUVideoView tUVideoView3 = TUVideoView.this;
                    tUVideoView3.oo.o(2, tUVideoView3.m(tUVideoView3.oomn));
                    return;
                }
                return;
            }
            if (TUVideoView.this.oo00 && TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0n) {
                TUVideoView.this.mn();
                return;
            }
            TUVideoView tUVideoView4 = TUVideoView.this;
            if (tUVideoView4.oo != null) {
                TUVideoView.mo(tUVideoView4);
                TUVideoView.this.oo.o(2, "");
            }
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void n() {
            o();
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void o() {
            TUVideoView.n0(TUVideoView.this);
            TUVideoView tUVideoView = TUVideoView.this;
            tUVideoView.setShowingAlertViewCover(tUVideoView.nmo);
            if (TUVideoView.this.oo00 && (TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0n || TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0m)) {
                TUVideoView.nn(TUVideoView.this);
                com.thinkup.expressad.video.module.o.o oVar = TUVideoView.this.oo;
                if (oVar != null) {
                    oVar.o(124, "");
                }
                TUVideoView.o00(TUVideoView.this);
                TUVideoView.this.gonePlayingCloseView();
            }
            TUVideoView.this.mn();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$17 */
    public class AnonymousClass17 implements com.thinkup.expressad.foundation.on.o0.n {
        public AnonymousClass17() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            int iM = oom.m(TUVideoView.this.o, 12.0f);
            ImageView imageView = new ImageView(TUVideoView.this.o);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageBitmap(bitmap);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (iM * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight())), iM);
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            layoutParams.bottomMargin = oom.m(TUVideoView.this.o, 5.0f);
            layoutParams.rightMargin = oom.m(TUVideoView.this.o, 12.0f);
            TUVideoView.this.addView(imageView, layoutParams);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$18 */
    public class AnonymousClass18 implements Runnable {
        public AnonymousClass18() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUVideoView.o0n(TUVideoView.this);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$19 */
    public class AnonymousClass19 implements Runnable {
        final /* synthetic */ int m;
        final /* synthetic */ int n;
        final /* synthetic */ int o;
        final /* synthetic */ int o0;

        public AnonymousClass19(int i, int i2, int i3, int i4) {
            i = i;
            i = i2;
            i = i3;
            i = i4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TUVideoView.this.mo0 == null) {
                return;
            }
            TUVideoView.this.mo0.setVisibility(0);
            o0 o0Var = TUVideoView.this.m;
            if (o0Var != null && !o0Var.mm() && TUVideoView.this.m.oo() != 2) {
                TUVideoView.this.mo0.setPadding(i, i, i, i);
                TUVideoView.this.mo0.startAnimation(TUVideoView.this.om00);
            }
            TUVideoView.this.mo0.setVisibility(0);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$2 */
    public class AnonymousClass2 implements com.thinkup.expressad.foundation.on.o0.n {

        /* renamed from: com.thinkup.expressad.video.module.TUVideoView$2$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap o;

            /* renamed from: com.thinkup.expressad.video.module.TUVideoView$2$1$1 */
            public class RunnableC05981 implements Runnable {
                final /* synthetic */ Bitmap o;

                public RunnableC05981(Bitmap bitmap) {
                    bitmap = bitmap;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUVideoView.this.moo.setVisibility(0);
                    TUVideoView.this.moo.setImageBitmap(bitmap);
                }
            }

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    TUVideoView.this.moo.post(new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.2.1.1
                        final /* synthetic */ Bitmap o;

                        public RunnableC05981(Bitmap bitmap) {
                            bitmap = bitmap;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            TUVideoView.this.moo.setVisibility(0);
                            TUVideoView.this.moo.setImageBitmap(bitmap);
                        }
                    });
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }

        public AnonymousClass2() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    com.thinkup.expressad.foundation.on.mo.o.m().execute(new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.2.1
                        final /* synthetic */ Bitmap o;

                        /* renamed from: com.thinkup.expressad.video.module.TUVideoView$2$1$1 */
                        public class RunnableC05981 implements Runnable {
                            final /* synthetic */ Bitmap o;

                            public RunnableC05981(Bitmap bitmap) {
                                bitmap = bitmap;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                TUVideoView.this.moo.setVisibility(0);
                                TUVideoView.this.moo.setImageBitmap(bitmap);
                            }
                        }

                        public AnonymousClass1(Bitmap bitmap2) {
                            bitmap = bitmap2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                TUVideoView.this.moo.post(new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.2.1.1
                                    final /* synthetic */ Bitmap o;

                                    public RunnableC05981(Bitmap bitmap2) {
                                        bitmap = bitmap2;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        TUVideoView.this.moo.setVisibility(0);
                                        TUVideoView.this.moo.setImageBitmap(bitmap);
                                    }
                                });
                            } catch (Exception e) {
                                e.getMessage();
                            }
                        }
                    });
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$4 */
    public class AnonymousClass4 extends WebViewClient {
        public AnonymousClass4() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$5 */
    public class AnonymousClass5 implements CommonWebView.o {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.o
        public final void o() {
            if (TUVideoView.this.non != null) {
                TUVideoView.this.non.setVisibility(0);
            }
            if (TUVideoView.this.nom != null) {
                TUVideoView.this.nom.setCustomizedToolBarMarginWidthPixel(0, 0, 0, 0);
            }
            TUVideoView.this.mn();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$6 */
    public class AnonymousClass6 implements CommonWebView.o {
        public AnonymousClass6() {
        }

        @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.o
        public final void o() {
            if (TUVideoView.this.non != null) {
                TUVideoView.this.non.setVisibility(8);
            }
            if (TUVideoView.this.nom != null) {
                TUVideoView.this.nom.setCustomizedToolBarMarginWidthPixel(0, TUVideoView.this.ommm, 0, 0);
            }
            TUVideoView.this.mm();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$7 */
    public class AnonymousClass7 implements View.OnClickListener {
        public AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (TUVideoView.this.non != null) {
                TUVideoView.this.non.setVisibility(0);
            }
            if (TUVideoView.this.noo != null) {
                TUVideoView.this.noo.setVisibility(8);
            }
            if (TUVideoView.this.oomn) {
                return;
            }
            TUVideoView.this.mn();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$8 */
    public class AnonymousClass8 implements Runnable {
        public AnonymousClass8() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TUVideoView.this.mno != null) {
                TUVideoView.this.mno.setVisibility(8);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$9 */
    public class AnonymousClass9 implements View.OnClickListener {
        public AnonymousClass9() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            TUVideoView.m(TUVideoView.this);
        }
    }

    public static final class m extends DefaultVideoPlayerStatusListener {
        private int m;
        private boolean mm;
        private String mn;
        private int n;
        private o0 n0;
        private int nm;
        private int no;
        private TUVideoView o;
        private int o0;
        private boolean oo;
        private o om = new o();
        private boolean on = false;
        private boolean m0 = false;
        private boolean mo = false;
        private boolean nn = false;

        public m(TUVideoView tUVideoView) {
            this.o = tUVideoView;
        }

        private o0 o0() {
            return this.n0;
        }

        private static void om() {
        }

        private void oo() {
            TUVideoView tUVideoView = this.o;
            if (tUVideoView == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tUVideoView.m0m.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = oom.m(o0n.m().on(), 25.0f);
                this.o.m0m.setLayoutParams(layoutParams);
            }
            int iM = oom.m(o0n.m().on(), 5.0f);
            this.o.m0m.setPadding(iM, 0, iM, 0);
        }

        public final int m() {
            return this.o0;
        }

        public final void n() {
            this.o = null;
            boolean unused = TUVideoView.oo0o = false;
        }

        public final void o(o0 o0Var) {
            this.n0 = o0Var;
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onBufferingEnd() {
            com.thinkup.expressad.video.module.o.o oVar;
            try {
                super.onBufferingEnd();
                TUVideoView tUVideoView = this.o;
                if (tUVideoView == null || (oVar = tUVideoView.oo) == null) {
                    return;
                }
                oVar.o(14, "");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) {
            com.thinkup.expressad.video.module.o.o oVar;
            try {
                super.onBufferingStart(str);
                TUVideoView tUVideoView = this.o;
                if (tUVideoView == null || (oVar = tUVideoView.oo) == null) {
                    return;
                }
                oVar.o(13, "");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() throws JSONException {
            com.thinkup.expressad.video.module.o.o oVar;
            TUVideoView tUVideoView;
            super.onPlayCompleted();
            TUVideoView.on0(this.o);
            if (this.n0 != null) {
                this.o.m0m.setText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_complete", "string"));
                this.n0.o00(100);
                if (this.n0.oo() == 2) {
                    this.o.m0n.setVisibility(4);
                    if (this.o.mon != null) {
                        this.o.mon.setClickable(false);
                    }
                    if (this.o.m0o != null) {
                        this.o.m0o.setClickable(false);
                    }
                }
            } else {
                this.o.m0m.setText("0");
            }
            this.o.m00.setClickable(false);
            String strM = this.o.m(true);
            o0 o0Var = this.n0;
            if (o0Var != null && o0Var.mn() == 5 && (tUVideoView = this.o) != null && tUVideoView.mmn != null) {
                TUVideoView tUVideoView2 = this.o;
                if (tUVideoView2.mCampaignSize > tUVideoView2.mCurrPlayNum) {
                    HashMap map = new HashMap();
                    map.put(com.thinkup.expressad.foundation.on.on.o.m.nom, Integer.valueOf(this.o.mCurrPlayNum));
                    int i = this.o.mMuteSwitch;
                    if (i != 0) {
                        map.put("mute", Integer.valueOf(i));
                    }
                    this.o.mmn.o(map);
                    return;
                }
            }
            TUVideoView tUVideoView3 = this.o;
            if (tUVideoView3 != null && (oVar = tUVideoView3.oo) != null) {
                oVar.o(121, "");
                this.o.oo.o(11, strM);
            }
            int i2 = this.n;
            this.m = i2;
            this.o.mCurrentPlayProgressTime = i2;
            boolean unused = TUVideoView.oo0o = true;
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) {
            com.thinkup.expressad.video.module.o.o oVar;
            super.onPlayError(str);
            TUVideoView tUVideoView = this.o;
            if (tUVideoView == null || (oVar = tUVideoView.oo) == null) {
                return;
            }
            oVar.o(12, str);
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlayProgress(int i, int i2) {
            String str;
            o0 o0Var;
            com.thinkup.expressad.video.module.o.o oVar;
            int iMo;
            String strValueOf;
            String str2;
            int i3;
            super.onPlayProgress(i, i2);
            if (this.o.om) {
                o0 o0Var2 = this.n0;
                int i4 = 0;
                if (o0Var2 != null) {
                    iMo = o0Var2.mo();
                    if (iMo <= 0) {
                        iMo = i2;
                    }
                    com.thinkup.expressad.foundation.om.m.o().o(this.n0.mom() + "_1", i);
                } else {
                    iMo = 0;
                }
                String str3 = "0";
                if (this.n0.mm() && this.n0.mn() == 5) {
                    try {
                        int i5 = this.o.mn0;
                        TUVideoView tUVideoView = this.o;
                        if (tUVideoView != null) {
                            String strValueOf2 = (String) tUVideoView.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_complete", "string"));
                            String str4 = (String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left", "string"));
                            if (iMo >= 0) {
                                if (this.n0.oom0() == 1) {
                                    int iMin = Math.min(this.o.nno, iMo);
                                    if (iMin >= iMo || iMin <= 0) {
                                        i3 = iMo - i;
                                        if (this.mm) {
                                            if (i3 <= 0) {
                                                this.o.m0m.setVisibility(4);
                                            } else {
                                                str4 = (String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string"));
                                            }
                                        }
                                    } else {
                                        i3 = iMin - i;
                                        if (i3 <= 0) {
                                            i3 = iMo - i;
                                            if (this.mm) {
                                                this.o.m0m.setVisibility(4);
                                            }
                                        } else {
                                            str4 = (String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string"));
                                        }
                                    }
                                } else {
                                    i3 = iMo - i;
                                }
                                if (i3 > 0) {
                                    strValueOf2 = i3 + str4;
                                }
                            } else {
                                i3 = i5 - i;
                                if (i3 <= 0) {
                                    if (iMo <= 0) {
                                    }
                                    this.om.o = i;
                                    this.o.m0m.setText(str3);
                                    if (this.o.mom != null && this.o.mom.getVisibility() == 0) {
                                        this.o.mom.setProgress(i);
                                    }
                                    if (i3 < this.o.omoo && this.o.omon != null && this.o.nmn) {
                                        this.o.omon.onTimeLessThanReduce(i3);
                                    }
                                } else if (iMo <= 0) {
                                    strValueOf2 = String.valueOf(i3);
                                } else {
                                    strValueOf2 = i3 + str4;
                                }
                            }
                            str3 = strValueOf2;
                            this.om.o = i;
                            this.o.m0m.setText(str3);
                            if (this.o.mom != null) {
                                this.o.mom.setProgress(i);
                            }
                            if (i3 < this.o.omoo) {
                                this.o.omon.onTimeLessThanReduce(i3);
                            }
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                } else {
                    TUVideoView tUVideoView2 = this.o;
                    if (tUVideoView2 != null) {
                        if (this.mm) {
                            str2 = String.format("%s", Integer.valueOf(i2 - i));
                        } else {
                            if (iMo > i2) {
                                iMo = i2;
                            }
                            int i6 = iMo <= 0 ? i2 - i : iMo - i;
                            if (i6 > 0) {
                                if (iMo <= 0) {
                                    strValueOf = String.valueOf(i6);
                                } else {
                                    strValueOf = i6 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left", "string")));
                                }
                                str3 = strValueOf;
                                i4 = i6;
                            } else if (iMo > 0) {
                                str3 = (String) tUVideoView2.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_complete", "string"));
                            }
                            if (i4 < this.o.omoo && this.o.omon != null && this.o.nmn) {
                                this.o.omon.onTimeLessThanReduce(i4);
                            }
                            str2 = str3;
                        }
                        o0 o0Var3 = this.n0;
                        if (o0Var3 != null && o0Var3.oom0() == 1) {
                            int iMin2 = Math.min(this.o.nno, i2);
                            if (iMin2 >= iMo || iMin2 < 0) {
                                int i7 = iMo - i;
                                if (this.mm) {
                                    if (i7 > 0) {
                                        str2 = i7 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string")));
                                    } else if (i7 == 0) {
                                        this.o.m0m.setVisibility(4);
                                    }
                                }
                            } else {
                                int i8 = iMin2 - i;
                                if (i8 > 0) {
                                    str2 = i8 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string")));
                                } else if (this.mm && i8 == 0) {
                                    this.o.m0m.setVisibility(4);
                                }
                            }
                        }
                        this.o.m0m.setText(str2);
                        if (this.o.mom != null && this.o.mom.getVisibility() == 0) {
                            this.o.mom.setProgress(i);
                        }
                    }
                    this.om.o = i;
                }
            }
            this.n = i2;
            TUVideoView tUVideoView3 = this.o;
            tUVideoView3.mCurrentPlayProgressTime = i;
            o oVar2 = this.om;
            oVar2.o = i;
            oVar2.m = i2;
            oVar2.n = tUVideoView3.oono;
            this.m = i;
            TUVideoView tUVideoView4 = this.o;
            if (tUVideoView4 != null && (oVar = tUVideoView4.oo) != null) {
                oVar.o(15, this.om);
            }
            if (this.o.oo00 && !this.o.ooon && this.o.ooo0 == com.thinkup.expressad.foundation.on.o.mn0n) {
                this.o.on();
            }
            try {
                TUVideoView tUVideoView5 = this.o;
                if (tUVideoView5 != null && tUVideoView5.mmm != null) {
                    int i9 = (i * 100) / i2;
                    this.o.mmm.setProgress(i9, this.o.mCurrPlayNum - 1);
                    this.n0.o00(i9);
                }
                TUVideoView tUVideoView6 = this.o;
                if (tUVideoView6 != null) {
                    int i10 = tUVideoView6.no0 != -5 ? this.o.no0 : this.o.n00;
                    if (i10 != -1 && i == i10 && (o0Var = this.o.m) != null && o0Var.mm()) {
                        this.o.setCTALayoutVisibleOrGone();
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            int i11 = this.no;
            if (i11 == 100 || this.nn || i11 == 0) {
                return;
            }
            if (this.nm > i11) {
                this.nm = i11 / 2;
            }
            int i12 = this.nm;
            if (i12 < 0 || i < (i2 * i12) / 100) {
                return;
            }
            if (this.n0.om0() == 94 || this.n0.om0() == 287) {
                str = this.n0.noo() + this.n0.on00() + this.n0.mnm();
            } else {
                str = this.n0.on00() + this.n0.mnm() + this.n0.ono();
            }
            com.thinkup.expressad.videocommon.m.o oVarO = com.thinkup.expressad.videocommon.m.n.o().o(this.mn, str);
            if (oVarO != null) {
                oVarO.mo();
                this.nn = true;
            }
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:105:0x0071  */
        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onPlayStarted(int r10) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUVideoView.m.onPlayStarted(int):void");
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onVideoDownloadResume() {
            String str;
            if (this.n0.om0() == 94 || this.n0.om0() == 287) {
                str = this.n0.noo() + this.n0.on00() + this.n0.mnm();
            } else {
                str = this.n0.on00() + this.n0.mnm() + this.n0.ono();
            }
            com.thinkup.expressad.videocommon.m.o oVarO = com.thinkup.expressad.videocommon.m.n.o().o(this.mn, str);
            if (oVarO != null) {
                oVarO.mo();
                this.nn = true;
            }
        }

        private void m(int i) {
            TUVideoView tUVideoView = this.o;
            if (tUVideoView == null || tUVideoView.m0m == null) {
                return;
            }
            String str = "thinkup_reward_video_time_count_num_bg";
            if (this.n0.mn() == 5) {
                TUVideoView tUVideoView2 = this.o;
                if (tUVideoView2.mCurrPlayNum > 1 && i <= 0) {
                    tUVideoView2.m0m.setBackgroundResource(mn.o(o0n.m().on(), "thinkup_reward_video_time_count_num_bg", mn.n));
                    oo();
                    return;
                }
            }
            if (i <= 0) {
                str = "thinkup_reward_shape_progress";
            } else if (!this.mm || this.n0.mn() == 5) {
                oo();
            }
            o0 o0Var = this.n0;
            if (o0Var != null && o0Var.oom0() == 1 && this.mm) {
                oo();
            }
            this.o.m0m.setBackgroundResource(mn.o(o0n.m().on(), str, mn.n));
        }

        public final void o(boolean z) {
            this.mm = z;
        }

        public final void o(String str) {
            this.mn = str;
        }

        public final int o() {
            return this.m;
        }

        public final void o(int i, int i2) {
            this.no = i;
            this.nm = i2;
        }

        private void o(int i) {
            if (i > 0) {
                this.o.m0m.setBackgroundResource(mn.o(o0n.m().on(), "thinkup_reward_video_time_count_num_bg", mn.n));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, oom.m(o0n.m().on(), 30.0f));
                int iM = oom.m(o0n.m().on(), 5.0f);
                layoutParams.addRule(1, mn.o(o0n.m().on(), "thinkup_native_endcard_feed_btn", "id"));
                layoutParams.setMargins(iM, 0, 0, 0);
                this.o.m0m.setPadding(iM, 0, iM, 0);
                this.o.m0m.setLayoutParams(layoutParams);
                return;
            }
            this.o.m0m.setBackgroundResource(mn.o(o0n.m().on(), "thinkup_reward_shape_progress", mn.n));
        }

        private void m(int i, int i2, int i3) {
            String strValueOf;
            TUVideoView tUVideoView = this.o;
            if (tUVideoView == null) {
                return;
            }
            if (!this.mm) {
                if (i > i2) {
                    i = i2;
                }
                int i4 = i <= 0 ? i2 - i3 : i - i3;
                if (i4 <= 0) {
                    strValueOf = i <= 0 ? "0" : (String) tUVideoView.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_complete", "string"));
                    i4 = 0;
                } else if (i <= 0) {
                    strValueOf = String.valueOf(i4);
                } else {
                    strValueOf = i4 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left", "string")));
                }
                if (i4 < this.o.omoo && this.o.omon != null && this.o.nmn) {
                    this.o.omon.onTimeLessThanReduce(i4);
                }
            } else {
                strValueOf = String.format("%s", Integer.valueOf(i2 - i3));
            }
            o0 o0Var = this.n0;
            if (o0Var != null && o0Var.oom0() == 1) {
                int iMin = Math.min(this.o.nno, i2);
                if (iMin >= i || iMin < 0) {
                    int i5 = i - i3;
                    if (this.mm) {
                        if (i5 > 0) {
                            strValueOf = i5 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (i5 == 0) {
                            this.o.m0m.setVisibility(4);
                        }
                    }
                } else {
                    int i6 = iMin - i3;
                    if (i6 > 0) {
                        strValueOf = i6 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string")));
                    } else if (this.mm && i6 == 0) {
                        this.o.m0m.setVisibility(4);
                    }
                }
            }
            this.o.m0m.setText(strValueOf);
            if (this.o.mom == null || this.o.mom.getVisibility() != 0) {
                return;
            }
            this.o.mom.setProgress(i3);
        }

        private void o(int i, int i2, int i3) {
            int i4;
            TUVideoView tUVideoView = this.o;
            if (tUVideoView == null) {
                return;
            }
            String strValueOf = (String) tUVideoView.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_complete", "string"));
            String str = (String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left", "string"));
            if (i >= 0) {
                if (this.n0.oom0() == 1) {
                    int iMin = Math.min(this.o.nno, i);
                    if (iMin >= i || iMin <= 0) {
                        i4 = i - i3;
                        if (this.mm) {
                            if (i4 <= 0) {
                                this.o.m0m.setVisibility(4);
                            } else {
                                str = (String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string"));
                            }
                        }
                    } else {
                        i4 = iMin - i3;
                        if (i4 > 0) {
                            str = (String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string"));
                        } else {
                            i4 = i - i3;
                            if (this.mm) {
                                this.o.m0m.setVisibility(4);
                            }
                        }
                    }
                } else {
                    i4 = i - i3;
                }
                if (i4 > 0) {
                    strValueOf = i4 + str;
                }
            } else {
                i4 = i2 - i3;
                if (i4 <= 0) {
                    if (i <= 0) {
                        strValueOf = "0";
                    }
                } else if (i <= 0) {
                    strValueOf = String.valueOf(i4);
                } else {
                    strValueOf = i4 + str;
                }
            }
            this.om.o = i3;
            this.o.m0m.setText(strValueOf);
            if (this.o.mom != null && this.o.mom.getVisibility() == 0) {
                this.o.mom.setProgress(i3);
            }
            if (i4 >= this.o.omoo || this.o.omon == null || !this.o.nmn) {
                return;
            }
            this.o.omon.onTimeLessThanReduce(i4);
        }
    }

    public static class o {
        public int m;
        public boolean n;
        public int o;

        public final String toString() {
            return "ProgressData{curPlayPosition=" + this.o + ", allDuration=" + this.m + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public TUVideoView(Context context) {
        super(context);
        this.mMuteSwitch = 0;
        this.mn0 = 0;
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.n0m = false;
        this.nmo = false;
        this.nmm = false;
        this.nmn = false;
        this.o00n = "";
        this.o0om = false;
        this.o0on = false;
        this.o0m0 = false;
        this.o0mo = false;
        this.o0mm = false;
        this.o0mn = false;
        this.o0n0 = false;
        this.o0no = false;
        this.o0nm = false;
        this.oo00 = false;
        this.oo0m = 2;
        this.ooon = false;
        this.oom0 = false;
        this.oomo = false;
        this.oomm = true;
        this.oomn = false;
        this.oon0 = false;
        this.oono = false;
        this.oonm = false;
        this.oonn = false;
        this.om0m = 0;
        this.om0n = 5;
        this.omo0 = 5;
        this.omoo = 5;
        this.omm0 = false;
        this.ommo = false;
        this.ommm = 0;
        this.ommn = new m(this);
        this.omn0 = false;
        this.omno = new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.8
            public AnonymousClass8() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (TUVideoView.this.mno != null) {
                    TUVideoView.this.mno.setVisibility(8);
                }
            }
        };
        this.omnm = new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.11
            public AnonymousClass11() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (TUVideoView.this.om0n <= 0) {
                    TUVideoView.this.showRewardPopView();
                    TUVideoView tUVideoView = TUVideoView.this;
                    tUVideoView.removeCallbacks(tUVideoView.omnm);
                } else {
                    TUVideoView.nm0(TUVideoView.this);
                    TUVideoView tUVideoView2 = TUVideoView.this;
                    tUVideoView2.postDelayed(tUVideoView2.omnm, 1000L);
                }
            }
        };
    }

    public static /* synthetic */ boolean mn0(TUVideoView tUVideoView) {
        tUVideoView.ommo = true;
        return true;
    }

    public static /* synthetic */ boolean mo(TUVideoView tUVideoView) {
        tUVideoView.omm0 = true;
        return true;
    }

    public static /* synthetic */ boolean n0(TUVideoView tUVideoView) {
        tUVideoView.nmo = false;
        return false;
    }

    public static /* synthetic */ int nm0(TUVideoView tUVideoView) {
        int i = tUVideoView.om0n;
        tUVideoView.om0n = i - 1;
        return i;
    }

    public static /* synthetic */ boolean nn(TUVideoView tUVideoView) {
        tUVideoView.oom0 = true;
        return true;
    }

    public static /* synthetic */ boolean no0(TUVideoView tUVideoView) {
        tUVideoView.nmn = false;
        return false;
    }

    public static /* synthetic */ boolean o00(TUVideoView tUVideoView) {
        tUVideoView.oono = true;
        return true;
    }

    public static /* synthetic */ boolean o0m(TUVideoView tUVideoView) {
        tUVideoView.oomo = true;
        return true;
    }

    public static /* synthetic */ boolean o0n(TUVideoView tUVideoView) {
        tUVideoView.o0no = true;
        return true;
    }

    private static void o0o() {
    }

    public static /* synthetic */ void omn(TUVideoView tUVideoView) {
        String strOo;
        o0 o0Var = tUVideoView.m;
        if (o0Var == null || !o0Var.mm() || tUVideoView.n0m) {
            return;
        }
        if (!TextUtils.isEmpty(tUVideoView.m.o0on())) {
            strOo = tUVideoView.m.o0on();
        } else if (tUVideoView.m.mm0() == null) {
            return;
        } else {
            strOo = tUVideoView.m.mm0().oo();
        }
        if (TextUtils.isEmpty(strOo)) {
            return;
        }
        try {
            String strO = omm.o(strOo, "guideShow");
            String strO2 = omm.o(strOo, "guideDelay");
            String strO3 = omm.o(strOo, "guideTime");
            String strO4 = omm.o(strOo, "guideRewardTime");
            if (!TextUtils.isEmpty(strO)) {
                tUVideoView.om0m = Integer.parseInt(strO);
            }
            if (!TextUtils.isEmpty(strO2)) {
                int i = Integer.parseInt(strO2);
                tUVideoView.om0n = i;
                if (i > 10 || i < 3) {
                    tUVideoView.om0n = 5;
                }
            }
            if (!TextUtils.isEmpty(strO3)) {
                int i2 = Integer.parseInt(strO3);
                tUVideoView.omo0 = i2;
                if (i2 > 10 || i2 < 3) {
                    tUVideoView.omo0 = 5;
                }
            }
            if (!TextUtils.isEmpty(strO4)) {
                int i3 = Integer.parseInt(strO4);
                tUVideoView.omoo = i3;
                if (i3 > 10 || i3 < 5) {
                    tUVideoView.omoo = 5;
                }
            }
            int i4 = tUVideoView.om0m;
            if (i4 > 0 && i4 <= 2) {
                int iOmo = tUVideoView.omo();
                if (iOmo == 0 || iOmo > tUVideoView.om0n) {
                    int i5 = iOmo - tUVideoView.om0n;
                    if (i5 >= 0 && tUVideoView.omoo > i5) {
                        tUVideoView.omoo = i5;
                    }
                    int iOmm = tUVideoView.omm();
                    if (tUVideoView.omoo >= iOmm) {
                        tUVideoView.omoo = iOmm - tUVideoView.om0n;
                    }
                    if (tUVideoView.om0n >= iOmm) {
                        return;
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(tUVideoView.m.on0m());
                    com.thinkup.expressad.om.m.o();
                    o0n.m().o00();
                    com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
                    tUVideoView.omom = new n.o("", tUVideoView.o00n, tUVideoView.om0m, oVarM != null ? oVarM.omm() : "US").o(tUVideoView.omo0).m(tUVideoView.omoo).o(tUVideoView.new AnonymousClass10()).o(arrayList).o();
                    tUVideoView.postDelayed(tUVideoView.omnm, 1000L);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static /* synthetic */ boolean on(TUVideoView tUVideoView) {
        tUVideoView.oonm = true;
        return true;
    }

    public static /* synthetic */ boolean on0(TUVideoView tUVideoView) {
        tUVideoView.oomn = true;
        return true;
    }

    public static /* synthetic */ boolean oo0(TUVideoView tUVideoView) {
        tUVideoView.mmo = true;
        return true;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void alertWebViewShowed() {
        this.nmo = true;
        setShowingAlertViewCover(true);
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void closeVideoOperate(int i, int i2) {
        if (i == 1) {
            this.oonm = true;
            if (getVisibility() == 0) {
                on();
            }
        }
        if (i2 == 1) {
            gonePlayingCloseView();
        } else if (i2 == 2) {
            if (this.oono && getVisibility() == 0) {
                return;
            }
            no();
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void defaultShow() {
        super.defaultShow();
        this.o0om = true;
        showVideoLocation(0, 0, oom.om(this.o), oom.oo(this.o), 0, 0, 0, 0, 0);
        videoOperate(1);
        if (this.nno == 0) {
            closeVideoOperate(-1, 2);
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void dismissAllAlert() {
        com.thinkup.expressad.widget.o.o oVar = this.o00o;
        if (oVar != null) {
            oVar.dismiss();
        }
        com.thinkup.expressad.video.module.o.o oVar2 = this.oo;
        if (oVar2 != null) {
            oVar2.o(125, "");
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public int getBorderViewHeight() {
        return onm;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public int getBorderViewLeft() {
        return on0;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public int getBorderViewRadius() {
        return omm;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public int getBorderViewTop() {
        return omn;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public int getBorderViewWidth() {
        return ono;
    }

    public int getCloseAlert() {
        return this.nnn;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public String getCurrentProgress() {
        try {
            int iO = this.ommn.o();
            o0 o0Var = this.m;
            int iOnmo = o0Var != null ? o0Var.onmo() : 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", o(iO, iOnmo));
            jSONObject.put("time", iO);
            jSONObject.put("duration", String.valueOf(iOnmo));
            return jSONObject.toString();
        } catch (Throwable th) {
            th.getMessage();
            return JsonUtils.EMPTY_JSON;
        }
    }

    public int getMute() {
        return this.oo0m;
    }

    public String getUnitId() {
        return this.o00n;
    }

    public int getVideoSkipTime() {
        return this.nno;
    }

    public void gonePlayingCloseView() {
        if (this.om && this.m0n.getVisibility() != 8) {
            this.m0n.setVisibility(8);
            this.o0mm = false;
        }
        if (this.omn0 || this.o0no || this.o0mn) {
            return;
        }
        this.omn0 = true;
        int i = this.nno;
        if (i >= 0) {
            if (i == 0) {
                this.o0no = true;
            } else {
                new Handler().postDelayed(new AnonymousClass18(), this.nno * 1000);
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void hideAlertView(int i) {
        if (this.nmo) {
            this.nmo = false;
            this.ooon = true;
            setShowingAlertViewCover(false);
            com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.o00n, false);
            if (i == 0) {
                mn();
                if (this.oo00) {
                    int i2 = this.ooo0;
                    if (i2 == com.thinkup.expressad.foundation.on.o.mn0n || i2 == com.thinkup.expressad.foundation.on.o.mn0m) {
                        this.oom0 = true;
                        com.thinkup.expressad.video.module.o.o oVar = this.oo;
                        if (oVar != null) {
                            oVar.o(124, "");
                        }
                        o0 o0Var = this.m;
                        if (o0Var != null && o0Var.mm0() != null && this.m.mm0().m() == 5002010) {
                            no();
                            return;
                        } else {
                            this.oono = true;
                            gonePlayingCloseView();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            this.oomo = true;
            boolean z = this.oo00;
            if (z && this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0n) {
                mn();
                return;
            }
            if (z && this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0m) {
                com.thinkup.expressad.video.module.o.o oVar2 = this.oo;
                if (oVar2 != null) {
                    this.omm0 = true;
                    oVar2.o(2, m(this.oomn));
                    return;
                }
                return;
            }
            com.thinkup.expressad.video.module.o.o oVar3 = this.oo;
            if (oVar3 != null) {
                this.omm0 = true;
                oVar3.o(2, "");
            }
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void init(Context context) {
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public boolean isH5Canvas() {
        return getLayoutParams().height < oom.oo(this.o.getApplicationContext());
    }

    public boolean isInstallDialogShowing() {
        return this.nmm;
    }

    public boolean isMiniCardShowing() {
        return this.o0mo;
    }

    public boolean isRewardPopViewShowing() {
        return this.nmn;
    }

    public boolean isShowingAlertView() {
        return this.nmo;
    }

    public boolean isShowingTransparent() {
        return this.o0nm;
    }

    public boolean isfront() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int childCount = viewGroup.getChildCount();
        int i = iIndexOfChild + 1;
        boolean z = false;
        while (i <= childCount - 1) {
            if (viewGroup.getChildAt(i).getVisibility() == 0 && this.o0mo) {
                return false;
            }
            i++;
            z = true;
        }
        return z;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void notifyCloseBtn(int i) {
        if (i == 0) {
            this.o0mn = true;
            this.o0no = false;
        } else if (i == 1) {
            this.o0n0 = true;
        }
    }

    public void notifyVideoClose() {
        this.omm0 = true;
        this.oo.o(2, "");
    }

    public void onActivityPause() {
        try {
            TUAcquireRewardPopView tUAcquireRewardPopView = this.omon;
            if (tUAcquireRewardPopView != null) {
                tUAcquireRewardPopView.onPause();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void onActivityResume() {
        try {
            TUAcquireRewardPopView tUAcquireRewardPopView = this.omon;
            if (tUAcquireRewardPopView != null) {
                tUAcquireRewardPopView.onResume();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void onActivityStop() {
        try {
            TUAcquireRewardPopView tUAcquireRewardPopView = this.omon;
            if (tUAcquireRewardPopView != null) {
                tUAcquireRewardPopView.onStop();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void onBackPress() {
        boolean z;
        if (this.o0mo || this.nmo || this.oom0) {
            return;
        }
        o0 o0Var = this.m;
        if (o0Var != null && o0Var.mm0() != null && this.m.mm0().m() == 5002010 && (z = this.oomn)) {
            com.thinkup.expressad.video.module.o.o oVar = this.oo;
            if (oVar != null) {
                this.omm0 = true;
                oVar.o(2, m(z));
                return;
            }
            return;
        }
        if (this.o0mm) {
            on();
            return;
        }
        boolean z2 = this.o0mn;
        if (z2 && this.o0n0) {
            on();
        } else {
            if (z2 || !this.o0no) {
                return;
            }
            on();
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o0 o0Var = this.m;
        if ((o0Var == null || !o0Var.mm()) && this.om && this.o0om) {
            nn();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.omno != null) {
                getHandler().removeCallbacks(this.omno);
            }
            if (this.om0m != 0) {
                removeCallbacks(this.omnm);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.om
    public void preLoadData(com.thinkup.expressad.video.signal.factory.m mVar) {
        o0 o0Var;
        this.mnn = mVar;
        if (!this.om) {
            com.thinkup.expressad.video.module.o.o oVar = this.oo;
            if (oVar != null) {
                oVar.o(12, "TUVideoView initSuccess false");
            }
        } else if (!TextUtils.isEmpty(this.nn0) && (o0Var = this.m) != null) {
            if (o0Var != null && omo.m(o0Var.n00())) {
                String[] strArrSplit = this.m.n00().split(TextureRenderKeys.KEY_IS_X);
                if (strArrSplit.length == 2) {
                    if (oom.m(strArrSplit[0]) > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        this.o0o0 = oom.m(strArrSplit[0]);
                    }
                    if (oom.m(strArrSplit[1]) > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        this.o0oo = oom.m(strArrSplit[1]);
                    }
                }
                if (this.o0o0 <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                    this.o0o0 = 1280.0d;
                }
                if (this.o0oo <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                    this.o0oo = 720.0d;
                }
            }
            com.thinkup.expressad.reward.player.n nVar = this.nm;
            if (nVar != null) {
                nVar.n();
            }
            this.m00.setTempEventListener(this.nm);
            this.m00.initBufferIngParam(this.nnm);
            this.m00.initVFPData(this.nn0, this.m.mnm(), this.m.o0oo(), this.ommn);
            soundOperate(this.oo0m, -1, null);
        }
        oo0o = false;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void progressBarOperate(int i) {
        ProgressBar progressBar;
        if (this.om) {
            if (i == 1) {
                ProgressBar progressBar2 = this.mom;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                    return;
                }
                return;
            }
            if (i != 2 || (progressBar = this.mom) == null) {
                return;
            }
            progressBar.setVisibility(0);
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void progressOperate(int i, int i2) {
        PlayerView playerView;
        if (this.om) {
            o0 o0Var = this.m;
            int iOnmo = o0Var != null ? o0Var.onmo() : 0;
            if (i > 0 && i <= iOnmo && (playerView = this.m00) != null) {
                playerView.seekTo(i * 1000);
            }
            if (i2 == 1) {
                this.m0m.setVisibility(8);
            } else if (i2 == 2) {
                this.m0m.setVisibility(0);
            }
            if (this.m0m.getVisibility() == 0) {
                o0n();
            }
        }
    }

    public void releasePlayer() {
        try {
            PlayerView playerView = this.m00;
            if (playerView != null && !this.o0m0) {
                playerView.release();
            }
            m mVar = this.ommn;
            if (mVar != null) {
                mVar.n();
            }
            if (this.n0n != null) {
                this.n0n = null;
            }
            if (this.nm0 != null) {
                this.nm0 = null;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void setBufferTimeout(int i) {
        this.nnm = i;
    }

    public void setCTALayoutVisibleOrGone() {
        o0 o0Var = this.m;
        if (o0Var == null || this.mno == null) {
            return;
        }
        if (o0Var.mm0() == null || this.m.mm0().m() != 902) {
            int i = this.no0;
            if (i != -5) {
                if (i == -3) {
                    return;
                }
                if (this.mnm == null) {
                    oom();
                }
                if (this.no0 == -1) {
                    if (this.mno.getVisibility() != 0) {
                        this.mno.setVisibility(0);
                        postDelayed(this.omno, 3000L);
                    } else {
                        this.mno.setVisibility(8);
                        getHandler().removeCallbacks(this.omno);
                    }
                }
                if (this.no0 >= 0) {
                    this.mno.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.n00 < -1) {
                return;
            }
            if (this.mnm == null) {
                oom();
            }
            int i2 = this.n00;
            if (i2 >= 0) {
                this.mno.setVisibility(0);
                return;
            }
            if (i2 == -1) {
                if (this.mno.getVisibility() != 0) {
                    this.mno.setVisibility(0);
                    postDelayed(this.omno, 3000L);
                } else {
                    this.mno.setVisibility(8);
                    getHandler().removeCallbacks(this.omno);
                }
            }
        }
    }

    public void setCamPlayOrderCallback(com.thinkup.expressad.video.dynview.om.o oVar, List<o0> list, int i, int i2) {
        TUSegmentsProgressBar tUSegmentsProgressBar;
        this.mmn = oVar;
        this.mCampaignSize = list.size();
        this.mCurrPlayNum = i;
        this.mn0 = i2;
        this.mCampOrderViewData = list;
        o0 o0Var = this.m;
        if (o0Var == null) {
            return;
        }
        if (o0Var.mn() != 5) {
            o0 o0Var2 = this.m;
            if (o0Var2 == null || o0Var2.oomo() != 1 || (tUSegmentsProgressBar = this.mmm) == null) {
                return;
            }
            tUSegmentsProgressBar.init(1, 3);
            this.mmm.setVisibility(0);
            return;
        }
        TUSegmentsProgressBar tUSegmentsProgressBar2 = this.mmm;
        if (tUSegmentsProgressBar2 == null || this.mCampOrderViewData == null) {
            return;
        }
        if (this.mCampaignSize > 1) {
            tUSegmentsProgressBar2.setVisibility(0);
            this.mmm.init(this.mCampaignSize, 2);
            for (int i3 = 0; i3 < this.mCampOrderViewData.size(); i3++) {
                int iOoon = this.mCampOrderViewData.get(i3).ooon();
                if (iOoon > 0) {
                    this.mmm.setProgress(iOoon, i3);
                }
                if (this.mCampOrderViewData.get(i3).mnmo) {
                    this.n0m = true;
                }
            }
            return;
        }
        o0 o0Var3 = this.m;
        if (o0Var3 == null || o0Var3.oomo() != 1) {
            this.mmm.setVisibility(8);
            return;
        }
        TUSegmentsProgressBar tUSegmentsProgressBar3 = this.mmm;
        if (tUSegmentsProgressBar3 != null) {
            tUSegmentsProgressBar3.init(1, 3);
            this.mmm.setVisibility(0);
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void setCampaign(o0 o0Var) {
        super.setCampaign(o0Var);
        m mVar = this.ommn;
        if (mVar != null) {
            mVar.o(o0Var);
            m mVar2 = this.ommn;
            int iOom = (o0Var == null || o0Var.o0oo() == -1) ? com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.o00n, false).oom() : o0Var.o0oo();
            mVar2.o(iOom, com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.o00n, false).om0());
        }
    }

    public void setCloseAlert(int i) {
        this.nnn = i;
    }

    public void setContainerViewOnNotifyListener(com.thinkup.expressad.video.module.o.o oVar) {
        this.n0n = oVar;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void setCover(boolean z) {
        if (this.om) {
            this.m00.setIsCovered(z);
        }
    }

    public void setDialogRole(int i) {
        this.oomm = i == 1;
    }

    public void setIVRewardEnable(int i, int i2, int i3) {
        this.ooo0 = i;
        this.oooo = i2;
        this.ooom = i3;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void setInstallDialogState(boolean z) {
        this.nmm = z;
        this.m00.setIsCovered(z);
    }

    public void setIsIV(boolean z) {
        this.oo00 = z;
        m mVar = this.ommn;
        if (mVar != null) {
            mVar.o(z);
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void setMiniEndCardState(boolean z) {
        this.o0mo = z;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        RelativeLayout relativeLayout;
        TUVideoView tUVideoView;
        try {
            String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            int i5 = layoutParams.leftMargin;
            int i6 = layoutParams.rightMargin;
            int i7 = layoutParams.topMargin;
            int i8 = layoutParams.bottomMargin;
            this.ommm = i3;
            if (Math.max(Math.max(i5, i6), Math.max(i7, i8)) <= Math.max(Math.max(i, i2), Math.max(i3, i4)) && (relativeLayout = this.mo0) != null) {
                tUVideoView = this;
                try {
                    relativeLayout.postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.19
                        final /* synthetic */ int m;
                        final /* synthetic */ int n;
                        final /* synthetic */ int o;
                        final /* synthetic */ int o0;

                        public AnonymousClass19(int i9, int i32, int i22, int i42) {
                            i = i9;
                            i = i32;
                            i = i22;
                            i = i42;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (TUVideoView.this.mo0 == null) {
                                return;
                            }
                            TUVideoView.this.mo0.setVisibility(0);
                            o0 o0Var = TUVideoView.this.m;
                            if (o0Var != null && !o0Var.mm() && TUVideoView.this.m.oo() != 2) {
                                TUVideoView.this.mo0.setPadding(i, i, i, i);
                                TUVideoView.this.mo0.startAnimation(TUVideoView.this.om00);
                            }
                            TUVideoView.this.mo0.setVisibility(0);
                        }
                    }, 200L);
                } catch (Exception e) {
                    e = e;
                    e.getMessage();
                    return;
                }
            } else {
                tUVideoView = this;
            }
            if (tUVideoView.m0m.getVisibility() == 0) {
                o0n();
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void setPlayURL(String str) {
        this.nn0 = str;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void setScaleFitXY(int i) {
        this.o0nn = i;
    }

    public void setShowingAlertViewCover(boolean z) {
        TUAcquireRewardPopView tUAcquireRewardPopView;
        if (z && (tUAcquireRewardPopView = this.omon) != null && this.nmn && this.nmo) {
            tUAcquireRewardPopView.onPause();
        }
        this.m00.setIsCovered(z);
    }

    public void setShowingTransparent(boolean z) {
        this.o0nm = z;
    }

    public void setSoundListener(com.thinkup.expressad.video.o.o oVar) {
        this.nm0 = oVar;
    }

    public void setSoundState(int i) {
        this.oo0m = i;
    }

    public void setTempEventListener(com.thinkup.expressad.reward.player.n nVar) {
        this.nm = nVar;
    }

    public void setUnitId(String str) {
        this.o00n = str;
        m mVar = this.ommn;
        if (mVar != null) {
            mVar.o(str);
        }
    }

    public void setVideoLayout(o0 o0Var) {
        if (o0Var != null) {
            this.m = o0Var;
            this.mo = o0Var.mm();
        }
        if (this.mo) {
            new com.thinkup.expressad.video.dynview.mm.n();
            com.thinkup.expressad.video.dynview.n nVarO = com.thinkup.expressad.video.dynview.mm.n.o(this, o0Var);
            com.thinkup.expressad.video.dynview.m.o();
            com.thinkup.expressad.video.dynview.m.o(nVarO, new AnonymousClass1(this, nVarO));
            return;
        }
        int iFindLayout = findLayout(ooo);
        if (iFindLayout > 0) {
            this.n.inflate(iFindLayout, this);
            om();
        }
        oo0o = false;
        o0 o0Var2 = this.m;
        if (o0Var2 == null || o0Var2.oo() != 2 || this.tvFlag == null) {
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals(com.thinkup.expressad.video.dynview.o.o.mno)) {
            this.tvFlag.setText("AD");
        } else {
            this.tvFlag.setText("广告");
        }
    }

    public void setVideoSkipTime(int i) {
        this.nno = i;
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void setVisible(int i) {
        setVisibility(i);
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void showAlertView() {
        o0 o0Var;
        if (this.o0mo) {
            return;
        }
        if (this.o00m == null) {
            this.o00m = new com.thinkup.expressad.widget.o.m() { // from class: com.thinkup.expressad.video.module.TUVideoView.16
                public AnonymousClass16() {
                }

                @Override // com.thinkup.expressad.widget.o.m
                public final void m() {
                    TUVideoView.n0(TUVideoView.this);
                    TUVideoView.o0m(TUVideoView.this);
                    TUVideoView tUVideoView = TUVideoView.this;
                    tUVideoView.setShowingAlertViewCover(tUVideoView.nmo);
                    if (TUVideoView.this.oo00 && TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0m) {
                        TUVideoView tUVideoView2 = TUVideoView.this;
                        if (tUVideoView2.oo != null) {
                            TUVideoView.mo(tUVideoView2);
                            TUVideoView tUVideoView3 = TUVideoView.this;
                            tUVideoView3.oo.o(2, tUVideoView3.m(tUVideoView3.oomn));
                            return;
                        }
                        return;
                    }
                    if (TUVideoView.this.oo00 && TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0n) {
                        TUVideoView.this.mn();
                        return;
                    }
                    TUVideoView tUVideoView4 = TUVideoView.this;
                    if (tUVideoView4.oo != null) {
                        TUVideoView.mo(tUVideoView4);
                        TUVideoView.this.oo.o(2, "");
                    }
                }

                @Override // com.thinkup.expressad.widget.o.m
                public final void n() {
                    o();
                }

                @Override // com.thinkup.expressad.widget.o.m
                public final void o() {
                    TUVideoView.n0(TUVideoView.this);
                    TUVideoView tUVideoView = TUVideoView.this;
                    tUVideoView.setShowingAlertViewCover(tUVideoView.nmo);
                    if (TUVideoView.this.oo00 && (TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0n || TUVideoView.this.ooo0 == com.thinkup.expressad.foundation.on.o.mn0m)) {
                        TUVideoView.nn(TUVideoView.this);
                        com.thinkup.expressad.video.module.o.o oVar = TUVideoView.this.oo;
                        if (oVar != null) {
                            oVar.o(124, "");
                        }
                        TUVideoView.o00(TUVideoView.this);
                        TUVideoView.this.gonePlayingCloseView();
                    }
                    TUVideoView.this.mn();
                }
            };
        }
        if (this.o00o == null) {
            this.o00o = new com.thinkup.expressad.widget.o.o(getContext(), this.o00m);
        }
        if (this.oo00) {
            this.o00o.o(this.ooo0, this.o00n);
        } else {
            this.o00o.m();
        }
        PlayerView playerView = this.m00;
        if (playerView != null) {
            if (playerView.isComplete() && ((o0Var = this.m) == null || o0Var.mm0() == null || this.m.mm0().m() != 5002010)) {
                return;
            }
            this.o00o.show();
            this.ooon = true;
            this.nmo = true;
            setShowingAlertViewCover(true);
            com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.o00n, false);
            this.oo0n = com.thinkup.expressad.videocommon.oo.o0.mo0();
        }
    }

    public void showBaitClickView() {
        int i;
        TUBaitClickView tUBaitClickView;
        o0 o0Var = this.m;
        if (o0Var == null || !o0Var.mm() || this.m.mm0() == null) {
            return;
        }
        String strOo = this.m.mm0().oo();
        if (TextUtils.isEmpty(strOo)) {
            return;
        }
        try {
            String strO = omm.o(strOo, "bait_click");
            if (TextUtils.isEmpty(strO) || (i = Integer.parseInt(strO)) == 0 || (tUBaitClickView = this.om0o) == null) {
                return;
            }
            tUBaitClickView.setVisibility(0);
            this.om0o.init(i);
            this.om0o.startAnimation();
            this.om0o.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoView.9
                public AnonymousClass9() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    TUVideoView.m(TUVideoView.this);
                }
            });
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void showIVRewardAlertView(String str) {
        this.oo.o(8, "");
    }

    public void showMoreOfferInPlayTemplate() {
        o0 o0Var = this.m;
        if (o0Var == null || this.n0o == null || !o0Var.mm() || this.m.mm0() == null) {
            return;
        }
        TextUtils.isEmpty(this.m.mm0().oo());
    }

    public void showRewardPopView() {
        com.thinkup.expressad.widget.rewardpopview.n nVar;
        TUAcquireRewardPopView tUAcquireRewardPopView = this.omon;
        if (tUAcquireRewardPopView == null || (nVar = this.omom) == null) {
            return;
        }
        try {
            tUAcquireRewardPopView.init(nVar);
            this.omon.setVisibility(0);
            setCover(true);
            mm();
            this.nmn = true;
            o0 o0Var = this.m;
            if (o0Var != null) {
                o0Var.mnmo = true;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void showVideoLocation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        float f;
        if (this.om) {
            this.mo0.setPadding(0, 0, 0, 0);
            setVisibility(0);
            if (this.mo0.getVisibility() != 0) {
                this.mo0.setVisibility(0);
            }
            if (this.m0m.getVisibility() == 0) {
                o0n();
            }
            int iOm = oom.om(this.o);
            int iOo = oom.oo(this.o);
            if (i3 <= 0 || i4 <= 0 || iOm < i3 || iOo < i4 || this.o0om) {
                nn();
                return;
            }
            omn = i6;
            on0 = i7;
            ono = i8 + 4;
            onm = i9 + 4;
            float f2 = i3 / i4;
            try {
                f = (float) (this.o0o0 / this.o0oo);
            } catch (Throwable th) {
                th.getMessage();
                f = 0.0f;
            }
            if (i5 > 0) {
                omm = i5;
                if (i5 > 0) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(oom.m(getContext(), i5));
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setStroke(1, 0);
                    setBackground(gradientDrawable);
                    this.m00.setBackground(gradientDrawable);
                    setClipToOutline(true);
                    this.m00.setClipToOutline(true);
                }
            }
            if (Math.abs(f2 - f) > 0.1f && this.o0nn != 1) {
                nn();
                videoOperate(1);
                return;
            }
            nn();
            if (!this.o0nm) {
                setLayoutParam(i2, i, i3, i4);
                return;
            }
            setLayoutCenter(i3, i4);
            com.thinkup.expressad.video.module.o.o oVar = this.oo;
            if (oVar != null) {
                if (oo0o) {
                    oVar.o(114, "");
                } else {
                    oVar.o(116, "");
                }
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void soundOperate(int i, int i2) {
        soundOperate(i, i2, "2");
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void videoOperate(int i) {
        if (this.om) {
            if (i == 1) {
                if (getVisibility() == 0 && isfront()) {
                    RelativeLayout relativeLayout = this.non;
                    if ((relativeLayout != null && relativeLayout.getVisibility() != 0) || this.nmo || com.thinkup.expressad.foundation.om.m.n || this.o0mo) {
                        return;
                    }
                    mn();
                    return;
                }
                return;
            }
            if (i == 2) {
                if (getVisibility() == 0) {
                    mm();
                    return;
                }
                return;
            }
            if (i == 3) {
                if (this.o0m0) {
                    return;
                }
                this.m00.stop();
                o0 o0Var = this.m;
                if (o0Var == null || o0Var.mm0() == null || this.m.mm0().m() != 5002010) {
                    this.m00.release();
                    this.o0m0 = true;
                    return;
                }
                return;
            }
            if (i == 5) {
                this.nmm = true;
                if (this.o0m0) {
                    return;
                }
                mm();
                return;
            }
            if (i == 4) {
                this.nmm = false;
                if (this.o0m0 || isMiniCardShowing()) {
                    return;
                }
                mn();
                return;
            }
            if (i != 6 || this.o0m0) {
                return;
            }
            this.m00.release();
            this.o0m0 = true;
        }
    }

    private boolean m0() {
        try {
            this.m00 = (PlayerView) findViewById(filterFindViewId(this.oonn, "thinkup_vfpv"));
            this.m0o = (SoundImageView) findViewById(filterFindViewId(this.oonn, "thinkup_sound_switch"));
            this.m0m = (TextView) findViewById(filterFindViewId(this.oonn, "thinkup_tv_count"));
            View viewFindViewById = findViewById(filterFindViewId(this.oonn, "thinkup_rl_playing_close"));
            this.m0n = viewFindViewById;
            viewFindViewById.setVisibility(4);
            this.mo0 = (RelativeLayout) findViewById(filterFindViewId(this.oonn, "thinkup_top_control"));
            this.moo = (ImageView) findViewById(filterFindViewId(this.oonn, "thinkup_videoview_bg"));
            this.mom = (ProgressBar) findViewById(filterFindViewId(this.oonn, "thinkup_video_progress_bar"));
            this.mon = (FeedBackButton) findViewById(filterFindViewId(this.oonn, "thinkup_native_endcard_feed_btn"));
            this.mm0 = (ImageView) findViewById(filterFindViewId(this.oonn, "thinkup_iv_link"));
            this.noo = (RelativeLayout) findViewById(filterFindViewId(this.oonn, "thinkup_reward_scale_webview_layout"));
            this.non = (RelativeLayout) findViewById(filterFindViewId(this.oonn, "thinkup_reward_header_layout"));
            if (this.noo != null) {
                CollapsibleWebView collapsibleWebView = new CollapsibleWebView(getContext());
                this.nom = collapsibleWebView;
                this.noo.addView(collapsibleWebView, new RelativeLayout.LayoutParams(-1, -1));
            }
            oom.o(this.mm0, this.m, this.o, false);
            this.mmm = (TUSegmentsProgressBar) findViewById(filterFindViewId(this.oonn, "thinkup_reward_segment_progressbar"));
            this.mno = (FrameLayout) findViewById(filterFindViewId(this.oonn, "thinkup_reward_cta_layout"));
            this.om0o = (TUBaitClickView) findViewById(filterFindViewId(this.oonn, "thinkup_animation_click_view"));
            this.n0o = (RelativeLayout) findViewById(filterFindViewId(this.oonn, "thinkup_reward_moreoffer_layout"));
            this.omon = (TUAcquireRewardPopView) findViewById(filterFindViewId(this.oonn, "thinkup_reward_popview"));
            try {
                String strOoom = this.m.ooom();
                if (TextUtils.isEmpty(strOoom)) {
                    strOoom = com.thinkup.expressad.m.nmo;
                }
                if (!TextUtils.isEmpty(strOoom)) {
                    com.thinkup.expressad.foundation.on.o0.m.o(this.o).o(strOoom, new com.thinkup.expressad.foundation.on.o0.n() { // from class: com.thinkup.expressad.video.module.TUVideoView.17
                        public AnonymousClass17() {
                        }

                        @Override // com.thinkup.expressad.foundation.on.o0.n
                        public final void o(String str, String str2) {
                        }

                        @Override // com.thinkup.expressad.foundation.on.o0.n
                        public final void o(Bitmap bitmap, String str) {
                            int iM = oom.m(TUVideoView.this.o, 12.0f);
                            ImageView imageView = new ImageView(TUVideoView.this.o);
                            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                            imageView.setImageBitmap(bitmap);
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (iM * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight())), iM);
                            layoutParams.addRule(11);
                            layoutParams.addRule(12);
                            layoutParams.bottomMargin = oom.m(TUVideoView.this.o, 5.0f);
                            layoutParams.rightMargin = oom.m(TUVideoView.this.o, 12.0f);
                            TUVideoView.this.addView(imageView, layoutParams);
                        }
                    });
                }
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.getLocalizedMessage();
                }
            }
            this.tvFlag = (TextView) findViewById(filterFindViewId(this.oonn, "thinkup_tv_flag"));
            return isNotNULL(this.m00, this.m0o, this.m0m, this.m0n);
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void mm() {
        try {
            if (this.m00 != null) {
                o0 o0Var = this.m;
                if (o0Var != null && !o0Var.mnmo) {
                    removeCallbacks(this.omnm);
                }
                this.m00.setIsCovered(this.nmm || this.nmo || this.nmn);
                this.m00.onPause();
                o0 o0Var2 = this.m;
                if (o0Var2 == null || o0Var2.mon() == null || this.m.o0no()) {
                    return;
                }
                this.m.o0nm();
                Context contextOn = o0n.m().on();
                o0 o0Var3 = this.m;
                com.thinkup.expressad.m.o.o(contextOn, o0Var3, this.o00n, o0Var3.mon().no(), false);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void mn() {
        m mVar;
        RelativeLayout relativeLayout;
        try {
            o0 o0Var = this.m;
            if (o0Var == null || o0Var.mm0() == null || this.m.mm0().m() != 5002010 || (relativeLayout = this.non) == null || relativeLayout.getVisibility() == 0) {
                if (this.o0on) {
                    TUAcquireRewardPopView tUAcquireRewardPopView = this.omon;
                    if (tUAcquireRewardPopView != null && this.nmn) {
                        tUAcquireRewardPopView.onResume();
                    }
                    if (this.nmn) {
                        return;
                    }
                    this.m00.setIsCovered(false);
                    n0();
                    return;
                }
                boolean zPlayVideo = this.m00.playVideo();
                o0 o0Var2 = this.m;
                if (o0Var2 != null && o0Var2.moo() != 2 && !zPlayVideo && (mVar = this.ommn) != null) {
                    mVar.onPlayError("play video failed");
                }
                this.o0on = true;
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void mo() {
        o0 o0Var = this.m;
        if (o0Var == null || !omo.m(o0Var.n00())) {
            return;
        }
        String[] strArrSplit = this.m.n00().split(TextureRenderKeys.KEY_IS_X);
        if (strArrSplit.length == 2) {
            if (oom.m(strArrSplit[0]) > AudioStats.AUDIO_AMPLITUDE_NONE) {
                this.o0o0 = oom.m(strArrSplit[0]);
            }
            if (oom.m(strArrSplit[1]) > AudioStats.AUDIO_AMPLITUDE_NONE) {
                this.o0oo = oom.m(strArrSplit[1]);
            }
        }
        if (this.o0o0 <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            this.o0o0 = 1280.0d;
        }
        if (this.o0oo <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            this.o0oo = 720.0d;
        }
    }

    private void n0() {
        if (this.oomn) {
            if (!this.oon0) {
                this.m00.seekToEndFrame();
            }
            this.oon0 = true;
        } else {
            this.m00.onResume();
        }
        o0 o0Var = this.m;
        if (o0Var == null || o0Var.mnmo) {
            return;
        }
        post(this.omnm);
    }

    private void nm() {
        if (this.omn0 || this.o0no || this.o0mn) {
            return;
        }
        this.omn0 = true;
        int i = this.nno;
        if (i >= 0) {
            if (i == 0) {
                this.o0no = true;
            } else {
                new Handler().postDelayed(new AnonymousClass18(), this.nno * 1000);
            }
        }
    }

    private void nn() {
        o0 o0Var = this.m;
        if (o0Var == null || o0Var.oo() == 2) {
            return;
        }
        o00();
    }

    private void no() {
        if (!this.om || this.m0n.getVisibility() == 0) {
            return;
        }
        if (!this.mo || this.mmo) {
            this.m0n.setVisibility(0);
        }
        this.o0mm = true;
    }

    private void o00() {
        int iM;
        int iN;
        float fOm = oom.om(this.o);
        float fOo = oom.oo(this.o);
        double d = this.o0o0;
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            double d2 = this.o0oo;
            if (d2 > AudioStats.AUDIO_AMPLITUDE_NONE && fOm > 0.0f && fOo > 0.0f) {
                double d3 = d / d2;
                double dO = oom.o(Double.valueOf(d3));
                double dO2 = oom.o(Double.valueOf(fOm / fOo));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.m00.getLayoutParams();
                if (dO > dO2) {
                    double d4 = (fOm * this.o0oo) / this.o0o0;
                    layoutParams.width = -1;
                    layoutParams.height = (int) d4;
                    layoutParams.gravity = 17;
                } else if (dO < dO2) {
                    layoutParams.width = (int) (fOo * d3);
                    layoutParams.height = -1;
                    layoutParams.gravity = 17;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                }
                try {
                    o0 o0Var = this.m;
                    if (o0Var != null && o0Var.mm()) {
                        if (this.m.mm0() != null) {
                            iM = this.m.mm0().m();
                            iN = this.m.mm0().n();
                        } else {
                            int i = this.o.getResources().getConfiguration().orientation;
                            iM = 904;
                            iN = 0;
                        }
                        if (iM == 102 || iM == 202) {
                            if (iN == 1) {
                                layoutParams.width = -1;
                                layoutParams.gravity = 17;
                                layoutParams.height = (int) (this.o0oo / (this.o0o0 / fOm));
                            } else {
                                layoutParams.height = -1;
                                layoutParams.gravity = 17;
                                layoutParams.width = (int) (fOo * d3);
                            }
                        }
                        if (iM == 202 && !TextUtils.isEmpty(this.m.onoo())) {
                            o(this.m.onoo());
                        }
                        if (iM == 302 || iM == 802 || iM == 5002010) {
                            double d5 = this.o0o0;
                            double d6 = this.o0oo;
                            if (d5 / d6 > 1.0d) {
                                layoutParams.width = -1;
                                layoutParams.height = (int) ((d6 * fOm) / d5);
                            } else {
                                int iM2 = oom.m(getContext(), 220.0f);
                                layoutParams.width = (int) ((this.o0o0 * iM2) / this.o0oo);
                                layoutParams.height = iM2;
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                this.m00.setLayoutParams(layoutParams);
                setMatchParent();
                return;
            }
        }
        o0m();
    }

    private void o0m() {
        try {
            setLayoutParam(0, 0, -1, -1);
            if (isLandscape() || !this.om) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.m00.getLayoutParams();
            int iOm = oom.om(this.o);
            layoutParams.width = -1;
            layoutParams.height = (iOm * 9) / 16;
            layoutParams.gravity = 17;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void o0n() {
        o0 o0Var = this.m;
        if (o0Var != null) {
            o0Var.n0(this.o00n);
            com.thinkup.expressad.foundation.om.m.o().o(this.o00n + "_1", this.m);
        }
        if (!com.thinkup.expressad.foundation.om.m.o().m()) {
            FeedBackButton feedBackButton = this.mon;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        this.m.n0(this.o00n);
        com.thinkup.expressad.foundation.om.m.o().o(this.o00n + "_1", this.m);
        com.thinkup.expressad.foundation.om.m.o().o(this.o00n + "_1", this.mon);
    }

    public void om() {
        this.om = m0();
        n();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.om00 = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    private void om0() {
        String strOo;
        o0 o0Var = this.m;
        if (o0Var == null || !o0Var.mm() || this.n0m) {
            return;
        }
        if (!TextUtils.isEmpty(this.m.o0on())) {
            strOo = this.m.o0on();
        } else if (this.m.mm0() == null) {
            return;
        } else {
            strOo = this.m.mm0().oo();
        }
        if (TextUtils.isEmpty(strOo)) {
            return;
        }
        try {
            String strO = omm.o(strOo, "guideShow");
            String strO2 = omm.o(strOo, "guideDelay");
            String strO3 = omm.o(strOo, "guideTime");
            String strO4 = omm.o(strOo, "guideRewardTime");
            if (!TextUtils.isEmpty(strO)) {
                this.om0m = Integer.parseInt(strO);
            }
            if (!TextUtils.isEmpty(strO2)) {
                int i = Integer.parseInt(strO2);
                this.om0n = i;
                if (i > 10 || i < 3) {
                    this.om0n = 5;
                }
            }
            if (!TextUtils.isEmpty(strO3)) {
                int i2 = Integer.parseInt(strO3);
                this.omo0 = i2;
                if (i2 > 10 || i2 < 3) {
                    this.omo0 = 5;
                }
            }
            if (!TextUtils.isEmpty(strO4)) {
                int i3 = Integer.parseInt(strO4);
                this.omoo = i3;
                if (i3 > 10 || i3 < 5) {
                    this.omoo = 5;
                }
            }
            int i4 = this.om0m;
            if (i4 > 0 && i4 <= 2) {
                int iOmo = omo();
                if (iOmo == 0 || iOmo > this.om0n) {
                    int i5 = iOmo - this.om0n;
                    if (i5 >= 0 && this.omoo > i5) {
                        this.omoo = i5;
                    }
                    int iOmm = omm();
                    if (this.omoo >= iOmm) {
                        this.omoo = iOmm - this.om0n;
                    }
                    if (this.om0n >= iOmm) {
                        return;
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(this.m.on0m());
                    com.thinkup.expressad.om.m.o();
                    o0n.m().o00();
                    com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
                    this.omom = new n.o("", this.o00n, this.om0m, oVarM != null ? oVarM.omm() : "US").o(this.omo0).m(this.omoo).o(new AnonymousClass10()).o(arrayList).o();
                    postDelayed(this.omnm, 1000L);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private int omm() {
        try {
            m mVar = this.ommn;
            int iM = mVar != null ? mVar.m() : 0;
            return iM == 0 ? this.m.onmo() : iM;
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    public int omo() {
        int iMo = 0;
        try {
            int iOmm = omm();
            o0 o0Var = this.m;
            if (o0Var != null) {
                iMo = o0Var.mo();
                if (this.m.mn() != 5 && iMo > iOmm) {
                    iMo = iOmm;
                }
                if (iMo > 0) {
                    return iMo;
                }
            }
            return iOmm;
        } catch (Throwable th) {
            th.getMessage();
            return iMo;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x014d A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:137:0x0000, B:139:0x0006, B:141:0x000c, B:143:0x001b, B:145:0x001f, B:147:0x0023, B:149:0x0027, B:153:0x0034, B:156:0x003c, B:158:0x0042, B:160:0x0046, B:162:0x004a, B:164:0x004e, B:166:0x0052, B:168:0x005e, B:170:0x0062, B:172:0x0066, B:174:0x006a, B:176:0x0076, B:178:0x007a, B:180:0x008a, B:182:0x0097, B:184:0x00a4, B:186:0x00ad, B:188:0x00b1, B:190:0x00b5, B:192:0x00c1, B:194:0x00c5, B:196:0x00c9, B:198:0x00cd, B:200:0x00d9, B:202:0x00dd, B:203:0x00e0, B:205:0x00e6, B:207:0x00ec, B:209:0x00f0, B:211:0x00f7, B:213:0x00fb, B:215:0x00ff, B:217:0x0103, B:219:0x010a, B:181:0x0091, B:221:0x010e, B:223:0x0112, B:225:0x0118, B:227:0x012d, B:236:0x013e, B:238:0x0142, B:240:0x0146, B:242:0x014d, B:244:0x0151, B:246:0x0155, B:248:0x015b, B:250:0x015f), top: B:254:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void on() {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUVideoView.on():void");
    }

    private void oo() {
        o0 o0Var = this.m;
        if (o0Var == null || !o0Var.mm() || this.mno == null) {
            return;
        }
        if (this.mnm == null) {
            oom();
        }
        if (this.mno.getVisibility() != 0) {
            this.mno.setVisibility(0);
            postDelayed(this.omno, 3000L);
        } else {
            this.mno.setVisibility(8);
            getHandler().removeCallbacks(this.omno);
        }
    }

    private int oo0() {
        return com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.o00n, false).om0();
    }

    private void oom() {
        if (this.mno == null) {
            return;
        }
        if (this.mnm == null) {
            TUClickCTAView tUClickCTAView = new TUClickCTAView(getContext());
            this.mnm = tUClickCTAView;
            tUClickCTAView.setCampaign(this.m);
            this.mnm.setUnitId(this.o00n);
            com.thinkup.expressad.video.module.o.o oVar = this.n0n;
            if (oVar != null) {
                this.mnm.setNotifyListener(new mo(oVar));
            }
            this.mnm.preLoadData(this.mnn);
        }
        this.mno.addView(this.mnm);
    }

    private void oon() throws JSONException {
        JSONObject jSONObject;
        JSONException e;
        if (this.n0n != null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e2) {
                jSONObject = null;
                e = e2;
            }
            try {
                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, o(0));
            } catch (JSONException e3) {
                e = e3;
                e.printStackTrace();
                this.n0n.o(105, jSONObject);
            }
            this.n0n.o(105, jSONObject);
        }
    }

    private void ooo() {
        CollapsibleWebView collapsibleWebView = this.nom;
        if (collapsibleWebView == null || this.m == null || !TextUtils.isEmpty(collapsibleWebView.getUrl())) {
            return;
        }
        this.nom.loadUrl(this.m.nmm());
        this.nom.setToolBarTitle(this.m.on0m());
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
        if (oVarM == null) {
            com.thinkup.expressad.om.m.o();
            oVarM = com.thinkup.expressad.om.m.n();
        }
        this.nom.setPageLoadTimtout((int) oVarM.o0o());
        this.nom.setPageLoadListener(new CollapsibleWebView.o() { // from class: com.thinkup.expressad.video.module.TUVideoView.3
            public AnonymousClass3() {
            }

            private void o0() {
                if (TUVideoView.this.ommo) {
                    return;
                }
                TUVideoView.mn0(TUVideoView.this);
                if (TUVideoView.this.noo == null || TUVideoView.this.noo.getVisibility() != 0) {
                    return;
                }
                TUVideoView.this.noo.setVisibility(8);
            }

            @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
            public final void m() {
            }

            @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
            public final void n() {
                o0();
            }

            @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
            public final void o() throws JSONException {
                JSONObject jSONObject;
                if (TUVideoView.this.ommo) {
                    return;
                }
                TUVideoView.mn0(TUVideoView.this);
                if (TUVideoView.this.noo != null && TUVideoView.this.noo.getVisibility() != 0) {
                    TUVideoView.this.noo.setVisibility(0);
                }
                Context context = TUVideoView.this.getContext();
                TUVideoView tUVideoView = TUVideoView.this;
                com.thinkup.expressad.m.o.o(context, tUVideoView.m, tUVideoView.getUnitId(), TUVideoView.this.m.nnm(), true, false, com.thinkup.expressad.m.m.o.mn);
                if (TUVideoView.this.n0n != null) {
                    JSONObject jSONObject2 = null;
                    try {
                        jSONObject = new JSONObject();
                    } catch (JSONException e) {
                        e = e;
                    }
                    try {
                        jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, TUVideoView.this.o(0));
                    } catch (JSONException e2) {
                        e = e2;
                        jSONObject2 = jSONObject;
                        e.printStackTrace();
                        jSONObject = jSONObject2;
                        TUVideoView.this.n0n.o(131, jSONObject);
                    }
                    TUVideoView.this.n0n.o(131, jSONObject);
                }
            }

            @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
            public final void o(Map<String, String> map) {
                if (map != null) {
                    map.get("url");
                    map.get(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
                }
                o0();
            }
        });
        this.nom.setWebViewClient(new WebViewClient() { // from class: com.thinkup.expressad.video.module.TUVideoView.4
            public AnonymousClass4() {
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            }
        });
        this.nom.setCollapseListener(new CommonWebView.o() { // from class: com.thinkup.expressad.video.module.TUVideoView.5
            public AnonymousClass5() {
            }

            @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.o
            public final void o() {
                if (TUVideoView.this.non != null) {
                    TUVideoView.this.non.setVisibility(0);
                }
                if (TUVideoView.this.nom != null) {
                    TUVideoView.this.nom.setCustomizedToolBarMarginWidthPixel(0, 0, 0, 0);
                }
                TUVideoView.this.mn();
            }
        });
        this.nom.setExpandListener(new CommonWebView.o() { // from class: com.thinkup.expressad.video.module.TUVideoView.6
            public AnonymousClass6() {
            }

            @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.o
            public final void o() {
                if (TUVideoView.this.non != null) {
                    TUVideoView.this.non.setVisibility(8);
                }
                if (TUVideoView.this.nom != null) {
                    TUVideoView.this.nom.setCustomizedToolBarMarginWidthPixel(0, TUVideoView.this.ommm, 0, 0);
                }
                TUVideoView.this.mm();
            }
        });
        this.nom.setExitsClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoView.7
            public AnonymousClass7() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUVideoView.this.non != null) {
                    TUVideoView.this.non.setVisibility(0);
                }
                if (TUVideoView.this.noo != null) {
                    TUVideoView.this.noo.setVisibility(8);
                }
                if (TUVideoView.this.oomn) {
                    return;
                }
                TUVideoView.this.mn();
            }
        });
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public final void n() {
        super.n();
        if (this.om) {
            if (!this.mo) {
                this.m00.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoView.13
                    public AnonymousClass13() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        if (TUVideoView.this.oo != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, TUVideoView.this.m00.buildH5JsonObject(0));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            TUVideoView.this.oo.o(1, jSONObject);
                        }
                    }
                });
            } else if (com.thinkup.expressad.video.dynview.mo.n.o(this.m) == -1 || com.thinkup.expressad.video.dynview.mo.n.o(this.m) == 100) {
                this.m00.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoView.12
                    public AnonymousClass12() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        if (TUVideoView.this.oo != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, TUVideoView.this.m00.buildH5JsonObject(0));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            TUVideoView.this.oo.o(1, jSONObject);
                        }
                        TUVideoView.this.setCTALayoutVisibleOrGone();
                    }
                });
            }
            SoundImageView soundImageView = this.m0o;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoView.14
                    public AnonymousClass14() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Integer num = 2;
                        if (TUVideoView.this.m00 != null && TUVideoView.this.m00.isSilent()) {
                            num = 1;
                        }
                        if (num.intValue() == 1) {
                            TUVideoView.this.mMuteSwitch = 2;
                        } else {
                            TUVideoView.this.mMuteSwitch = 1;
                        }
                        com.thinkup.expressad.video.module.o.o oVar = TUVideoView.this.oo;
                        if (oVar != null) {
                            oVar.o(5, num);
                        }
                        if (TUVideoView.this.nm0 != null) {
                            TUVideoView.this.nm0.o(num.intValue() == 2);
                        }
                    }
                });
            }
            this.m0n.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoView.15
                public AnonymousClass15() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (!TUVideoView.this.oo00) {
                        o0 o0Var = TUVideoView.this.m;
                        if (o0Var == null || o0Var.mm0() == null || TUVideoView.this.m.mm0().m() != 5002010 || !TUVideoView.this.oomn) {
                            TUVideoView.this.on();
                            return;
                        }
                        TUVideoView tUVideoView = TUVideoView.this;
                        if (tUVideoView.oo != null) {
                            TUVideoView.mo(tUVideoView);
                            TUVideoView tUVideoView2 = TUVideoView.this;
                            tUVideoView2.oo.o(2, tUVideoView2.m(tUVideoView2.oomn));
                            return;
                        }
                        return;
                    }
                    TUVideoView.on(TUVideoView.this);
                    o0 o0Var2 = TUVideoView.this.m;
                    if (o0Var2 != null && o0Var2.mm0() != null && TUVideoView.this.m.mm0().m() == 5002010 && TUVideoView.this.oomn) {
                        TUVideoView tUVideoView3 = TUVideoView.this;
                        if (tUVideoView3.oo != null) {
                            TUVideoView.mo(tUVideoView3);
                            TUVideoView tUVideoView4 = TUVideoView.this;
                            tUVideoView4.oo.o(2, tUVideoView4.m(tUVideoView4.oomn));
                            return;
                        }
                        return;
                    }
                    if (TUVideoView.this.oomm) {
                        TUVideoView.this.on();
                        return;
                    }
                    com.thinkup.expressad.video.module.o.o oVar = TUVideoView.this.oo;
                    if (oVar != null) {
                        oVar.o(123, "");
                    }
                }
            });
        }
    }

    @Override // com.thinkup.expressad.video.signal.mm
    public void soundOperate(int i, int i2, String str) {
        com.thinkup.expressad.video.module.o.o oVar;
        SoundImageView soundImageView;
        if (this.om) {
            this.oo0m = i;
            if (i == 1) {
                SoundImageView soundImageView2 = this.m0o;
                if (soundImageView2 != null) {
                    soundImageView2.setSoundStatus(false);
                }
                this.m00.closeSound();
            } else if (i == 2) {
                SoundImageView soundImageView3 = this.m0o;
                if (soundImageView3 != null) {
                    soundImageView3.setSoundStatus(true);
                }
                this.m00.openSound();
            }
            o0 o0Var = this.m;
            if (o0Var != null && o0Var.mm()) {
                SoundImageView soundImageView4 = this.m0o;
                if (soundImageView4 != null) {
                    soundImageView4.setVisibility(0);
                }
            } else if (i2 == 1) {
                SoundImageView soundImageView5 = this.m0o;
                if (soundImageView5 != null) {
                    soundImageView5.setVisibility(8);
                }
            } else if (i2 == 2 && (soundImageView = this.m0o) != null) {
                soundImageView.setVisibility(0);
            }
        }
        if (str == null || !str.equals("2") || (oVar = this.oo) == null) {
            return;
        }
        oVar.o(7, Integer.valueOf(i));
    }

    private void m() {
        o0 o0Var = this.m;
        if (o0Var == null || o0Var.oo() != 2 || this.tvFlag == null) {
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (!TextUtils.isEmpty(language) && language.equals(com.thinkup.expressad.video.dynview.o.o.mno)) {
            this.tvFlag.setText("广告");
        } else {
            this.tvFlag.setText("AD");
        }
    }

    private void o() {
        int iFindLayout = findLayout(ooo);
        if (iFindLayout > 0) {
            this.n.inflate(iFindLayout, this);
            om();
        }
        oo0o = false;
        o0 o0Var = this.m;
        if (o0Var == null || o0Var.oo() != 2 || this.tvFlag == null) {
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (!TextUtils.isEmpty(language) && language.equals(com.thinkup.expressad.video.dynview.o.o.mno)) {
            this.tvFlag.setText("广告");
        } else {
            this.tvFlag.setText("AD");
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$10 */
    public class AnonymousClass10 implements com.thinkup.expressad.widget.rewardpopview.o {
        public AnonymousClass10() {
        }

        @Override // com.thinkup.expressad.widget.rewardpopview.o
        public final void m() {
            if (TUVideoView.this.n0n != null) {
                TUVideoView.this.n0n.o(105, "");
            }
        }

        @Override // com.thinkup.expressad.widget.rewardpopview.o
        public final void o(int i) {
            TUVideoView.no0(TUVideoView.this);
            TUVideoView.this.setCover(false);
            int iOmo = TUVideoView.this.omo() - i;
            TUVideoView.this.m.o0(iOmo);
            TUVideoView.this.mn();
            com.thinkup.expressad.video.module.o.o oVar = TUVideoView.this.oo;
            if (oVar != null) {
                oVar.o(130, Integer.valueOf(iOmo));
            }
        }

        @Override // com.thinkup.expressad.widget.rewardpopview.o
        public final void o() {
            TUVideoView.no0(TUVideoView.this);
            TUVideoView.this.setCover(false);
            TUVideoView.this.mn();
        }
    }

    private void m(int i) {
        if (i > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(oom.m(getContext(), i));
            gradientDrawable.setColor(-1);
            gradientDrawable.setStroke(1, 0);
            setBackground(gradientDrawable);
            this.m00.setBackground(gradientDrawable);
            setClipToOutline(true);
            this.m00.setClipToOutline(true);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$3 */
    public class AnonymousClass3 implements CollapsibleWebView.o {
        public AnonymousClass3() {
        }

        private void o0() {
            if (TUVideoView.this.ommo) {
                return;
            }
            TUVideoView.mn0(TUVideoView.this);
            if (TUVideoView.this.noo == null || TUVideoView.this.noo.getVisibility() != 0) {
                return;
            }
            TUVideoView.this.noo.setVisibility(8);
        }

        @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
        public final void n() {
            o0();
        }

        @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
        public final void o() throws JSONException {
            JSONObject jSONObject;
            if (TUVideoView.this.ommo) {
                return;
            }
            TUVideoView.mn0(TUVideoView.this);
            if (TUVideoView.this.noo != null && TUVideoView.this.noo.getVisibility() != 0) {
                TUVideoView.this.noo.setVisibility(0);
            }
            Context context = TUVideoView.this.getContext();
            TUVideoView tUVideoView = TUVideoView.this;
            com.thinkup.expressad.m.o.o(context, tUVideoView.m, tUVideoView.getUnitId(), TUVideoView.this.m.nnm(), true, false, com.thinkup.expressad.m.m.o.mn);
            if (TUVideoView.this.n0n != null) {
                JSONObject jSONObject2 = null;
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException e) {
                    e = e;
                }
                try {
                    jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, TUVideoView.this.o(0));
                } catch (JSONException e2) {
                    e = e2;
                    jSONObject2 = jSONObject;
                    e.printStackTrace();
                    jSONObject = jSONObject2;
                    TUVideoView.this.n0n.o(131, jSONObject);
                }
                TUVideoView.this.n0n.o(131, jSONObject);
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.o
        public final void o(Map<String, String> map) {
            if (map != null) {
                map.get("url");
                map.get(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION);
            }
            o0();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoView$1 */
    public class AnonymousClass1 implements m0 {
        final /* synthetic */ com.thinkup.expressad.video.dynview.n m;
        final /* synthetic */ ViewGroup o;

        /* renamed from: com.thinkup.expressad.video.module.TUVideoView$1$1 */
        public class C05971 extends com.thinkup.expressad.widget.o {
            public C05971() {
            }

            @Override // com.thinkup.expressad.widget.o
            public final void o(View view) throws JSONException {
                if (TUVideoView.this.m.mm0() == null || TUVideoView.this.m.mm0().m() != 902) {
                    TUVideoView.m(TUVideoView.this);
                } else {
                    TUVideoView.o(TUVideoView.this);
                }
            }
        }

        public AnonymousClass1(ViewGroup viewGroup, com.thinkup.expressad.video.dynview.n nVar) {
            this.o = viewGroup;
            this.m = nVar;
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.o oVar) {
            if (this.o != null && oVar.o() != null) {
                oVar.o().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                this.o.addView(oVar.o());
            }
            if (oVar.m() != null) {
                Iterator<View> it = oVar.m().iterator();
                while (it.hasNext()) {
                    it.next().setOnClickListener(new com.thinkup.expressad.widget.o() { // from class: com.thinkup.expressad.video.module.TUVideoView.1.1
                        public C05971() {
                        }

                        @Override // com.thinkup.expressad.widget.o
                        public final void o(View view) throws JSONException {
                            if (TUVideoView.this.m.mm0() == null || TUVideoView.this.m.mm0().m() != 902) {
                                TUVideoView.m(TUVideoView.this);
                            } else {
                                TUVideoView.o(TUVideoView.this);
                            }
                        }
                    });
                }
            }
            TUVideoView.this.oonn = oVar.n();
            TUVideoView.this.om();
            boolean unused = TUVideoView.oo0o = false;
            TUVideoView.this.n00 = this.m.mm();
            TUVideoView.this.no0 = this.m.n0();
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.n.m mVar) {
            mVar.m();
        }
    }

    private void o(ViewGroup viewGroup, o0 o0Var) {
        new com.thinkup.expressad.video.dynview.mm.n();
        com.thinkup.expressad.video.dynview.n nVarO = com.thinkup.expressad.video.dynview.mm.n.o(viewGroup, o0Var);
        com.thinkup.expressad.video.dynview.m.o();
        com.thinkup.expressad.video.dynview.m.o(nVarO, new AnonymousClass1(viewGroup, nVarO));
    }

    private static String o(int i, int i2) {
        if (i2 != 0) {
            double d = i / i2;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(oom.o(Double.valueOf(d)));
                return sb.toString();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return String.valueOf(i2);
    }

    private boolean m(int i, int i2) {
        return i > 0 && i2 > 0 && oom.om(this.o) >= i && oom.oo(this.o) >= i2;
    }

    public String m(boolean z) throws JSONException {
        if (!this.oo00) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.ooon) {
                jSONObject.put("Alert_window_status", com.thinkup.expressad.foundation.on.o.mnom);
            }
            if (this.oomo) {
                jSONObject.put("Alert_window_status", com.thinkup.expressad.foundation.on.o.mnm0);
            }
            if (this.oom0) {
                jSONObject.put("Alert_window_status", com.thinkup.expressad.foundation.on.o.mnon);
            }
            jSONObject.put("complete_info", z ? 1 : 2);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private int o(o0 o0Var) {
        if (o0Var != null) {
            if (o0Var.o0oo() != -1) {
                return o0Var.o0oo();
            }
            return com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.o00n, false).oom();
        }
        return com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.o00n, false).oom();
    }

    private void o(String str) {
        com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(str, new AnonymousClass2());
    }

    public static /* synthetic */ void o(TUVideoView tUVideoView) {
        o0 o0Var = tUVideoView.m;
        if (o0Var == null || !o0Var.mm() || tUVideoView.mno == null) {
            return;
        }
        if (tUVideoView.mnm == null) {
            tUVideoView.oom();
        }
        if (tUVideoView.mno.getVisibility() != 0) {
            tUVideoView.mno.setVisibility(0);
            tUVideoView.postDelayed(tUVideoView.omno, 3000L);
        } else {
            tUVideoView.mno.setVisibility(8);
            tUVideoView.getHandler().removeCallbacks(tUVideoView.omno);
        }
    }

    public static /* synthetic */ void m(TUVideoView tUVideoView) throws JSONException {
        JSONObject jSONObject;
        JSONException e;
        if (tUVideoView.n0n != null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e2) {
                jSONObject = null;
                e = e2;
            }
            try {
                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, tUVideoView.o(0));
            } catch (JSONException e3) {
                e = e3;
                e.printStackTrace();
                tUVideoView.n0n.o(105, jSONObject);
            }
            tUVideoView.n0n.o(105, jSONObject);
        }
    }

    public TUVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMuteSwitch = 0;
        this.mn0 = 0;
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.n0m = false;
        this.nmo = false;
        this.nmm = false;
        this.nmn = false;
        this.o00n = "";
        this.o0om = false;
        this.o0on = false;
        this.o0m0 = false;
        this.o0mo = false;
        this.o0mm = false;
        this.o0mn = false;
        this.o0n0 = false;
        this.o0no = false;
        this.o0nm = false;
        this.oo00 = false;
        this.oo0m = 2;
        this.ooon = false;
        this.oom0 = false;
        this.oomo = false;
        this.oomm = true;
        this.oomn = false;
        this.oon0 = false;
        this.oono = false;
        this.oonm = false;
        this.oonn = false;
        this.om0m = 0;
        this.om0n = 5;
        this.omo0 = 5;
        this.omoo = 5;
        this.omm0 = false;
        this.ommo = false;
        this.ommm = 0;
        this.ommn = new m(this);
        this.omn0 = false;
        this.omno = new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.8
            public AnonymousClass8() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (TUVideoView.this.mno != null) {
                    TUVideoView.this.mno.setVisibility(8);
                }
            }
        };
        this.omnm = new Runnable() { // from class: com.thinkup.expressad.video.module.TUVideoView.11
            public AnonymousClass11() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (TUVideoView.this.om0n <= 0) {
                    TUVideoView.this.showRewardPopView();
                    TUVideoView tUVideoView = TUVideoView.this;
                    tUVideoView.removeCallbacks(tUVideoView.omnm);
                } else {
                    TUVideoView.nm0(TUVideoView.this);
                    TUVideoView tUVideoView2 = TUVideoView.this;
                    tUVideoView2.postDelayed(tUVideoView2.omnm, 1000L);
                }
            }
        };
    }
}
