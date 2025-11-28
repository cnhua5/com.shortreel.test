package com.thinkup.expressad.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.om.m;
import com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener;
import com.thinkup.expressad.playercommon.PlayerView;
import com.thinkup.expressad.video.bt.o.n;
import com.thinkup.expressad.video.widget.SoundImageView;
import com.thinkup.expressad.widget.FeedBackButton;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUBTVideoView extends BTBaseView {
    private static boolean m0n = false;
    private static final String mmm = "2";
    private static final String o00 = "thinkup_reward_videoview_item";
    private int m00;
    private String m0m;
    private int m0o;
    private ProgressBar mm0;
    private com.thinkup.expressad.video.o.o mmo;
    private boolean mo0;
    private boolean mom;
    private RelativeLayout mon;
    private boolean moo;
    private SoundImageView o0m;
    private TextView o0n;
    private PlayerView o0o;
    private com.thinkup.expressad.videocommon.m.o om0;
    private int omm;
    private int omn;
    private int omo;
    private o on0;
    private int onm;
    private boolean onn;
    private int ono;
    private View oo0;
    private ImageView oom;
    private WebView oon;
    private FeedBackButton ooo;

    /* renamed from: com.thinkup.expressad.video.bt.module.TUBTVideoView$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            TUBTVideoView.this.o0o.isSilent();
            if (TUBTVideoView.this.oon != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.nm);
                    jSONObject.put("id", TUBTVideoView.this.o0);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("mute", TUBTVideoView.this.ono);
                    jSONObject.put("data", jSONObject2);
                    m0.o();
                    com.thinkup.core.express.o0.o.o(TUBTVideoView.this.oon, "onPlayerMuteBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    int unused = TUBTVideoView.this.ono;
                } catch (Exception e) {
                    n.o();
                    n.o(TUBTVideoView.this.oon, e.getMessage());
                }
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.bt.module.TUBTVideoView$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            if (TUBTVideoView.this.oon != null) {
                BTBaseView.o(TUBTVideoView.this.oon, "onPlayerCloseBtnClicked", TUBTVideoView.this.o0);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.bt.module.TUBTVideoView$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            if (TUBTVideoView.this.oon != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.nm);
                    jSONObject.put("id", TUBTVideoView.this.o0);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(view.getX()));
                    jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(view.getY()));
                    jSONObject.put("data", jSONObject2);
                    m0.o();
                    com.thinkup.core.express.o0.o.o(TUBTVideoView.this.oon, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception unused) {
                    n.o();
                    n.o(TUBTVideoView.this.oon, "onClicked", TUBTVideoView.this.o0);
                }
            }
        }
    }

    public static final class o extends DefaultVideoPlayerStatusListener {
        private WebView m;
        private int mn;
        private String n;
        private int n0;
        private TUBTVideoView o;
        private String o0;
        private int om;
        private boolean on;
        private int oo;
        private boolean m0 = false;
        private boolean mo = false;
        private boolean mm = false;
        private boolean no = false;

        public o(TUBTVideoView tUBTVideoView, WebView webView) {
            this.o = tUBTVideoView;
            this.m = webView;
            this.n = tUBTVideoView.o0;
            this.o0 = tUBTVideoView.n;
        }

        private static void m() {
        }

        private void n() {
            this.o = null;
            this.m = null;
            boolean unused = TUBTVideoView.m0n = false;
        }

        private int o() {
            return this.oo;
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onBufferingEnd() {
            try {
                super.onBufferingEnd();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) throws JSONException {
            try {
                super.onBufferingStart(str);
                if (!str.equals("mediaplayer prepare timeout") && !str.equals("play buffering tiemout")) {
                    return;
                }
                if (this.m != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", BTBaseView.nm);
                        jSONObject.put("id", this.n);
                        jSONObject.put("data", new JSONObject());
                        m0.o();
                        com.thinkup.core.express.o0.o.o(this.m, "onPlayerTimeout", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e) {
                        n.o();
                        n.o(this.m, e.getMessage());
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() throws JSONException {
            super.onPlayCompleted();
            TUBTVideoView tUBTVideoView = this.o;
            o0 o0Var = tUBTVideoView.m;
            if (o0Var == null) {
                tUBTVideoView.o0n.setText("0");
            } else if (o0Var.mo() > 0) {
                this.o.o0n.setText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_complete", "string"));
            } else {
                this.o.o0n.setText("0");
            }
            this.o.o0o.setClickable(false);
            WebView webView = this.m;
            if (webView != null) {
                BTBaseView.o(webView, "onPlayerFinish", this.n);
            }
            this.oo = this.om;
            boolean unused = TUBTVideoView.m0n = true;
            this.o.stop();
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) throws JSONException {
            super.onPlayError(str);
            if (this.m != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.nn);
                    jSONObject.put("id", this.n);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error", str);
                    jSONObject2.put("id", this.n);
                    jSONObject.put("data", jSONObject2);
                    m0.o();
                    com.thinkup.core.express.o0.o.o(this.m, "onPlayerFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    n.o();
                    n.o(this.m, e.getMessage());
                }
            }
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlayProgress(int i, int i2) throws JSONException {
            int i3;
            String str;
            int iMo;
            String strValueOf;
            super.onPlayProgress(i, i2);
            TUBTVideoView tUBTVideoView = this.o;
            if (tUBTVideoView.m0) {
                o0 o0Var = tUBTVideoView.m;
                if (o0Var != null) {
                    iMo = o0Var.mo();
                    m.o().o(this.o.m.mom() + "_1", i);
                } else {
                    iMo = 0;
                }
                if (iMo > i2 || iMo <= 0) {
                    iMo = i2;
                }
                int i4 = iMo <= 0 ? i2 - i : iMo - i;
                if (i4 <= 0) {
                    strValueOf = iMo <= 0 ? "0" : (String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_complete", "string"));
                } else if (iMo <= 0) {
                    strValueOf = String.valueOf(i4);
                } else {
                    strValueOf = i4 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left", "string")));
                }
                o0 o0Var2 = this.o.m;
                if (o0Var2 != null && o0Var2.oom0() == 1) {
                    int iMin = Math.min(this.o.m.on(), i2);
                    if (iMin >= iMo || iMin < 0) {
                        int i5 = iMo - i;
                        if (this.o.m.om0() == 287) {
                            if (i5 > 0) {
                                strValueOf = i5 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string")));
                            } else if (i5 == 0) {
                                this.o.o0n.setVisibility(4);
                            }
                        }
                    } else {
                        int i6 = iMin - i;
                        if (i6 > 0) {
                            strValueOf = i6 + ((String) this.o.getContext().getResources().getText(mn.o(o0n.m().on(), "thinkup_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (this.o.m.om0() == 287 && i6 == 0) {
                            this.o.o0n.setVisibility(4);
                        }
                    }
                }
                this.o.o0n.setText(strValueOf);
            }
            this.om = i2;
            this.oo = i;
            this.o.mm0.setMax(this.om);
            this.o.mm0.setProgress(this.oo);
            if (this.m != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.nm);
                    jSONObject.put("id", this.n);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", this.n);
                    jSONObject2.put("progress", TUBTVideoView.m(i, i2));
                    jSONObject2.put("time", String.valueOf(i));
                    jSONObject2.put("duration", String.valueOf(i2));
                    jSONObject.put("data", jSONObject2);
                    m0.o();
                    com.thinkup.core.express.o0.o.o(this.m, "onPlayerProgressChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    n.o();
                    n.o(this.m, e.getMessage());
                }
            }
            try {
                int i7 = this.mn;
                if (i7 == 100 || this.no || i7 == 0 || (i3 = this.n0) < 0 || i < (i2 * i3) / 100) {
                    return;
                }
                if (this.o.m.om0() == 94 || this.o.m.om0() == 287) {
                    str = this.o.m.noo() + this.o.m.on00() + this.o.m.mnm();
                } else {
                    str = this.o.m.on00() + this.o.m.mnm() + this.o.m.ono();
                }
                com.thinkup.expressad.videocommon.m.o oVarO = com.thinkup.expressad.videocommon.m.n.o().o(this.o0, str);
                if (oVarO != null) {
                    oVarO.mo();
                    this.no = true;
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onPlayStarted(int i) throws JSONException {
            super.onPlayStarted(i);
            if (!this.on) {
                this.o.mm0.setMax(i);
                WebView webView = this.m;
                if (webView != null) {
                    BTBaseView.o(webView, "onPlayerPlay", this.n);
                }
                this.on = true;
            }
            boolean unused = TUBTVideoView.m0n = false;
        }

        @Override // com.thinkup.expressad.playercommon.DefaultVideoPlayerStatusListener, com.thinkup.expressad.playercommon.VideoPlayerStatusListener
        public final void onVideoDownloadResume() {
            String str;
            if (this.o.m.om0() == 94 || this.o.m.om0() == 287) {
                str = this.o.m.noo() + this.o.m.on00() + this.o.m.mnm();
            } else {
                str = this.o.m.on00() + this.o.m.mnm() + this.o.m.ono();
            }
            com.thinkup.expressad.videocommon.m.o oVarO = com.thinkup.expressad.videocommon.m.n.o().o(this.o0, str);
            if (oVarO != null) {
                oVarO.mo();
                this.no = true;
            }
        }

        public final void o(int i, int i2) {
            this.mn = i;
            this.n0 = i2;
        }
    }

    public TUBTVideoView(Context context) {
        super(context);
        this.omo = 0;
        this.omm = 0;
        this.omn = 0;
        this.ono = 2;
        this.onn = false;
        this.m00 = 2;
        this.m0o = 1;
        this.mo0 = false;
        this.moo = false;
        this.mom = false;
    }

    private int om() {
        return com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.n, false).om0();
    }

    public int getMute() {
        return this.ono;
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public void init(Context context) {
        int iFindLayout = findLayout(o00);
        if (iFindLayout > 0) {
            this.om.inflate(iFindLayout, this);
            this.m0 = m();
            o();
        }
        m0n = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.mom) {
            n.o();
            this.m00 = n.oo(this.n);
        }
        View view = this.oo0;
        if (view != null) {
            view.setVisibility(this.omm == 0 ? 8 : 0);
        }
        SoundImageView soundImageView = this.o0m;
        if (soundImageView != null) {
            soundImageView.setVisibility(this.omn == 0 ? 8 : 0);
        }
        TextView textView = this.o0n;
        if (textView != null) {
            textView.setVisibility(this.omo == 0 ? 8 : 0);
            if (this.o0n.getVisibility() == 0 && m.o().m()) {
                this.m.n0(this.n);
                m.o().o(this.n + "_1", this.m);
                m.o().o(this.n + "_1", this.ooo);
            }
        }
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public void onDestory() {
        try {
            PlayerView playerView = this.o0o;
            if (playerView != null) {
                playerView.setOnClickListener(null);
                this.o0o.release();
                this.o0o = null;
            }
            SoundImageView soundImageView = this.o0m;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(null);
            }
            View view = this.oo0;
            if (view != null) {
                view.setOnClickListener(null);
            }
            if (this.oon != null) {
                this.oon = null;
            }
            if (this.mmo != null) {
                this.mmo = null;
            }
            setOnClickListener(null);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void onPause() {
        PlayerView playerView = this.o0o;
        if (playerView != null) {
            boolean zIsPlayIng = playerView.isPlayIng();
            this.moo = zIsPlayIng;
            this.o0o.setIsBTVideoPlaying(zIsPlayIng);
            this.o0o.onPause();
        }
    }

    public void onResume(com.thinkup.expressad.video.o.o oVar) {
        PlayerView playerView = this.o0o;
        if (playerView != null) {
            playerView.setDesk(true);
            this.o0o.setIsCovered(false);
            if (this.moo) {
                this.o0o.onResume();
            }
        }
        this.mmo = oVar;
    }

    public void onStop() {
        PlayerView playerView = this.o0o;
        if (playerView != null) {
            playerView.setIsCovered(true);
        }
    }

    public void pause() {
        try {
            PlayerView playerView = this.o0o;
            if (playerView != null) {
                playerView.pause();
                WebView webView = this.oon;
                if (webView != null) {
                    BTBaseView.o(webView, "onPlayerPause", this.o0);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void play() {
        o oVar;
        try {
            if (this.mom) {
                if (this.onn) {
                    this.o0o.playVideo(0);
                    this.onn = false;
                } else {
                    this.o0o.start(false);
                }
                WebView webView = this.oon;
                if (webView != null) {
                    BTBaseView.o(webView, "onPlayerPlay", this.o0);
                    return;
                }
                return;
            }
            if (this.m00 == 1) {
                playMute();
            } else {
                playUnMute();
            }
            if (!this.o0o.playVideo() && (oVar = this.on0) != null) {
                oVar.onPlayError("play video failed");
            }
            this.mom = true;
            WebView webView2 = this.oon;
            if (webView2 != null) {
                BTBaseView.o(webView2, "onPlayerPlay", this.o0);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public boolean playMute() {
        try {
            PlayerView playerView = this.o0o;
            if (playerView != null && this.oon != null) {
                playerView.closeSound();
                this.o0m.setSoundStatus(false);
                this.ono = 1;
                BTBaseView.o(this.oon, "onPlayerMute", this.o0);
                com.thinkup.expressad.video.o.o oVar = this.mmo;
                if (oVar != null) {
                    oVar.o(true);
                }
                return true;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return false;
    }

    public boolean playUnMute() {
        try {
            PlayerView playerView = this.o0o;
            if (playerView != null && this.oon != null) {
                playerView.openSound();
                this.o0m.setSoundStatus(true);
                this.ono = 2;
                BTBaseView.o(this.oon, "onUnmute", this.o0);
                com.thinkup.expressad.video.o.o oVar = this.mmo;
                if (oVar != null) {
                    oVar.o(false);
                }
                return true;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return false;
    }

    public void preLoadData() {
        String str;
        if (this.m.om0() == 94 || this.m.om0() == 287) {
            str = this.m.noo() + this.m.on00() + this.m.mnm();
        } else {
            str = this.m.on00() + this.m.mnm() + this.m.ono();
        }
        com.thinkup.expressad.videocommon.m.o oVarO = com.thinkup.expressad.videocommon.m.n.o().o(this.n, str);
        if (oVarO != null) {
            this.om0 = oVarO;
        }
        this.onm = oo();
        String strO0 = o0();
        this.m0m = strO0;
        if (this.m0 && !TextUtils.isEmpty(strO0) && this.m != null) {
            o oVar = new o(this, this.oon);
            this.on0 = oVar;
            o0 o0Var = this.m;
            int iOom = (o0Var == null || o0Var.o0oo() == -1) ? com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.n, false).oom() : o0Var.o0oo();
            oVar.o(iOom, com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.n, false).om0());
            this.o0o.setDesk(false);
            this.o0o.initBufferIngParam(this.onm);
            this.o0o.initVFPData(this.m0m, this.m.mnm(), this.m.o0oo(), this.on0);
            soundOperate(this.ono, -1, null);
        }
        m0n = false;
    }

    public void resume() {
        try {
            PlayerView playerView = this.o0o;
            if (playerView != null) {
                if (this.onn) {
                    playerView.playVideo(0);
                    this.onn = false;
                } else {
                    playerView.onResume();
                }
                WebView webView = this.oon;
                if (webView != null) {
                    BTBaseView.o(webView, "onPlayerResume", this.o0);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public void setCampaign(o0 o0Var) {
        super.setCampaign(o0Var);
        if (o0Var == null || o0Var.mo() <= 0) {
            this.o0n.setBackgroundResource(mn.o(o0n.m().on(), "thinkup_reward_shape_progress", mn.n));
            this.o0n.setWidth(oom.m(o0n.m().on(), 30.0f));
            return;
        }
        this.o0n.setBackgroundResource(mn.o(o0n.m().on(), "thinkup_reward_video_time_count_num_bg", mn.n));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, oom.m(o0n.m().on(), 30.0f));
        int iM = oom.m(o0n.m().on(), 5.0f);
        layoutParams.setMargins(iM, 0, 0, 0);
        this.o0n.setPadding(iM, 0, iM, 0);
        this.o0n.setLayoutParams(layoutParams);
    }

    public void setCloseViewVisable(int i) {
        this.oo0.setVisibility(i == 0 ? 4 : 0);
    }

    public void setCountDownTextViewVisable(int i) {
        this.o0n.setVisibility(i == 0 ? 4 : 0);
    }

    public void setCreateWebView(WebView webView) {
        this.oon = webView;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        if (i <= 0) {
            i = this.mon.getPaddingLeft();
        }
        if (i2 <= 0) {
            i2 = this.mon.getPaddingRight();
        }
        if (i3 <= 0) {
            i3 = this.mon.getPaddingTop();
        }
        if (i4 <= 0) {
            i4 = this.mon.getPaddingBottom();
        }
        String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        this.mon.setPadding(i, i3, i2, i4);
    }

    public void setOrientation(int i) {
        this.m0o = i;
    }

    public void setPlaybackParams(float f) {
        PlayerView playerView = this.o0o;
        if (playerView != null) {
            playerView.setPlaybackParams(f);
        }
    }

    public void setProgressBarState(int i) {
        ProgressBar progressBar = this.mm0;
        if (progressBar != null) {
            progressBar.setVisibility(i == 0 ? 8 : 0);
        }
    }

    public void setShowClose(int i) {
        this.omm = i;
    }

    public void setShowMute(int i) {
        this.omn = i;
    }

    public void setShowTime(int i) {
        this.omo = i;
    }

    public void setSoundImageViewVisble(int i) {
        this.o0m.setVisibility(i == 0 ? 4 : 0);
    }

    public void setVolume(float f, float f2) {
        PlayerView playerView = this.o0o;
        if (playerView != null) {
            playerView.setVolume(f, f2);
        }
    }

    public void soundOperate(int i, int i2, String str) {
        if (this.m0) {
            this.ono = i;
            if (i == 1) {
                this.o0m.setSoundStatus(false);
                this.o0o.closeSound();
            } else if (i == 2) {
                this.o0m.setSoundStatus(true);
                this.o0o.openSound();
            }
            if (i2 == 1) {
                this.o0m.setVisibility(8);
            } else if (i2 == 2) {
                this.o0m.setVisibility(0);
            }
        }
    }

    public void stop() {
        try {
            PlayerView playerView = this.o0o;
            if (playerView != null) {
                playerView.pause();
                this.o0o.stop();
                try {
                    this.o0o.prepare();
                    this.o0o.justSeekTo(0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                WebView webView = this.oon;
                if (webView != null) {
                    BTBaseView.o(webView, "onPlayerStop", this.o0);
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private boolean m() {
        try {
            this.o0o = (PlayerView) findViewById(findID("thinkup_vfpv"));
            this.o0m = (SoundImageView) findViewById(findID("thinkup_sound_switch"));
            this.o0n = (TextView) findViewById(findID("thinkup_tv_count"));
            this.oo0 = findViewById(findID("thinkup_rl_playing_close"));
            this.mon = (RelativeLayout) findViewById(findID("thinkup_top_control"));
            this.mm0 = (ProgressBar) findViewById(findID("thinkup_video_progress_bar"));
            this.o0o.setIsBTVideo(true);
            this.ooo = (FeedBackButton) findViewById(findID("thinkup_native_endcard_feed_btn"));
            this.oom = (ImageView) findViewById(findID("thinkup_iv_link"));
            return isNotNULL(this.o0o, this.o0m, this.o0n, this.oo0);
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    private void n() {
        String str;
        if (this.m.om0() == 94 || this.m.om0() == 287) {
            str = this.m.noo() + this.m.on00() + this.m.mnm();
        } else {
            str = this.m.on00() + this.m.mnm() + this.m.ono();
        }
        com.thinkup.expressad.videocommon.m.o oVarO = com.thinkup.expressad.videocommon.m.n.o().o(this.n, str);
        if (oVarO != null) {
            this.om0 = oVarO;
        }
    }

    private String o0() {
        String strMnm = "";
        try {
            strMnm = this.m.mnm();
            com.thinkup.expressad.videocommon.m.o oVar = this.om0;
            if (oVar != null && oVar.mn() == 5) {
                String strOo = this.om0.oo();
                if (!omo.o(strOo)) {
                    if (new File(strOo).exists()) {
                        return strOo;
                    }
                }
            }
            return strMnm;
        } catch (Throwable th) {
            th.getMessage();
            return strMnm;
        }
    }

    private static int oo() {
        try {
            com.thinkup.expressad.videocommon.oo.o oVarM = com.thinkup.expressad.videocommon.oo.n.o().m();
            if (oVarM == null) {
                com.thinkup.expressad.videocommon.oo.n.o();
                com.thinkup.expressad.videocommon.oo.n.n();
            }
            if (oVarM != null) {
                return (int) oVarM.on();
            }
            return 5;
        } catch (Throwable th) {
            th.printStackTrace();
            return 5;
        }
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public final void o() {
        super.o();
        if (this.m0) {
            this.o0m.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.bt.module.TUBTVideoView.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    TUBTVideoView.this.o0o.isSilent();
                    if (TUBTVideoView.this.oon != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.nm);
                            jSONObject.put("id", TUBTVideoView.this.o0);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("mute", TUBTVideoView.this.ono);
                            jSONObject.put("data", jSONObject2);
                            m0.o();
                            com.thinkup.core.express.o0.o.o(TUBTVideoView.this.oon, "onPlayerMuteBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                            int unused = TUBTVideoView.this.ono;
                        } catch (Exception e) {
                            n.o();
                            n.o(TUBTVideoView.this.oon, e.getMessage());
                        }
                    }
                }
            });
            this.oo0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.bt.module.TUBTVideoView.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    if (TUBTVideoView.this.oon != null) {
                        BTBaseView.o(TUBTVideoView.this.oon, "onPlayerCloseBtnClicked", TUBTVideoView.this.o0);
                    }
                }
            });
            setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.bt.module.TUBTVideoView.3
                public AnonymousClass3() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    if (TUBTVideoView.this.oon != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.nm);
                            jSONObject.put("id", TUBTVideoView.this.o0);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(view.getX()));
                            jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(view.getY()));
                            jSONObject.put("data", jSONObject2);
                            m0.o();
                            com.thinkup.core.express.o0.o.o(TUBTVideoView.this.oon, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        } catch (Exception unused) {
                            n.o();
                            n.o(TUBTVideoView.this.oon, "onClicked", TUBTVideoView.this.o0);
                        }
                    }
                }
            });
        }
    }

    private int o(o0 o0Var) {
        if (o0Var != null) {
            if (o0Var.o0oo() != -1) {
                return o0Var.o0oo();
            }
            return com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.n, false).oom();
        }
        return com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.n, false).oom();
    }

    public TUBTVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.omo = 0;
        this.omm = 0;
        this.omn = 0;
        this.ono = 2;
        this.onn = false;
        this.m00 = 2;
        this.m0o = 1;
        this.mo0 = false;
        this.moo = false;
        this.mom = false;
    }

    public static String m(int i, int i2) {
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
}
