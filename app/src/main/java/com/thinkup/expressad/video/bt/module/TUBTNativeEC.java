package com.thinkup.expressad.video.bt.module;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.express.o0.o;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.on.o0.m;
import com.thinkup.expressad.foundation.on.o0.n;
import com.thinkup.expressad.video.module.o.o.oo;
import com.thinkup.expressad.video.signal.o.mm;
import com.thinkup.expressad.videocommon.oo.o0;
import com.thinkup.expressad.videocommon.view.RoundImageView;
import com.thinkup.expressad.videocommon.view.StarLevelView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUBTNativeEC extends BTBaseView {
    private static final String o00 = "thinkup_reward_endcard_native_hor";
    private static final String o0o = "thinkup_reward_endcard_native_land";
    private int m00;
    private View m0m;
    private View m0n;
    private Runnable m0o;
    private String mo0;
    private WebView mom;
    private mm moo;
    private ViewGroup o0m;
    private ViewGroup o0n;
    private ImageView om0;
    private TextView omm;
    private TextView omn;
    private ImageView omo;
    private TextView on0;
    private boolean onm;
    private boolean onn;
    private StarLevelView ono;
    private RelativeLayout oo0;
    private RoundImageView oom;
    private ImageView oon;
    private ImageView ooo;

    public TUBTNativeEC(Context context) {
        super(context);
        this.onm = false;
        this.onn = false;
        this.m00 = 0;
    }

    public static /* synthetic */ boolean o(TUBTNativeEC tUBTNativeEC) {
        tUBTNativeEC.onn = true;
        return true;
    }

    @TargetApi(17)
    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            RenderScript renderScriptCreate = RenderScript.create(this.o.getApplicationContext());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(10.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            bitmap.recycle();
            renderScriptCreate.destroy();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public void init(Context context) {
        boolean zM;
        int iFindLayout = findLayout(isLandscape() ? o0o : o00);
        if (iFindLayout > 0) {
            if (isLandscape()) {
                ViewGroup viewGroup = (ViewGroup) this.om.inflate(iFindLayout, (ViewGroup) null);
                this.o0n = viewGroup;
                addView(viewGroup);
                zM = m(this.o0n);
            } else {
                ViewGroup viewGroup2 = (ViewGroup) this.om.inflate(iFindLayout, (ViewGroup) null);
                this.o0m = viewGroup2;
                addView(viewGroup2);
                zM = m(this.o0m);
            }
            this.m0 = zM;
            o();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        if (this.m0o == null) {
            this.m0o = new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUBTNativeEC.1
                @Override // java.lang.Runnable
                public final void run() {
                    TUBTNativeEC.o(TUBTNativeEC.this);
                    if (TUBTNativeEC.this.m0m != null) {
                        TUBTNativeEC.this.m0m.setVisibility(0);
                    }
                }
            };
        }
        Runnable runnable = this.m0o;
        if (runnable != null) {
            postDelayed(runnable, this.m00 * 1000);
        }
        if (!this.m0 && this.mom != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.o0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("unitId", this.mo0);
                jSONObject.put("data", jSONObject2);
                jSONObject.toString();
            } catch (JSONException e) {
                e.getMessage();
            }
            m0.o();
            o.o(this.mom, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        }
        if (this.mom != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", this.o0);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("unitId", this.mo0);
                jSONObject3.put("data", jSONObject4);
                jSONObject3.toString();
            } catch (JSONException e2) {
                e2.getMessage();
            }
            m0.o();
            o.o(this.mom, "onNativeECShow", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
        }
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public void onDestory() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.m0o;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        int i = configuration.orientation;
        this.on = i;
        if (i == 2) {
            removeView(this.o0m);
            o(this.o0n);
        } else {
            removeView(this.o0n);
            o(this.o0m);
        }
    }

    public void preLoadData() {
        Bitmap bitmapBlurBitmap;
        try {
            if (this.m == null || !this.m0) {
                return;
            }
            o0 o0Var = this.oo;
            if (o0Var != null) {
                this.m00 = o0Var.o00();
            }
            m.o(this.o.getApplicationContext()).o(this.m.onoo(), new oo(this.oom, this.m, this.mo0));
            m.o(this.o.getApplicationContext()).o(this.m.ono0(), new com.thinkup.expressad.video.module.o.o.mm(this.oon, oom.m(com.thinkup.expressad.foundation.m.m.n().oo(), 8.0f)));
            this.omm.setText(this.m.on0m());
            this.omn.setText(this.m.on0n());
            this.on0.setText(this.m.omnn() + ")");
            this.ono.removeAllViews();
            double dOmnm = this.m.omnm();
            if (dOmnm <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                dOmnm = 5.0d;
            }
            this.ono.initScore(dOmnm);
            try {
                Bitmap bitmapO = o(this.oom.getDrawable());
                if (bitmapO != null && (bitmapBlurBitmap = blurBitmap(bitmapO)) != null) {
                    this.ooo.setImageBitmap(bitmapBlurBitmap);
                }
            } catch (Throwable unused) {
                this.ooo.setVisibility(8);
            }
            if (!TextUtils.isEmpty(this.m.mo0()) && this.m.mo0().contains("alecfc=1")) {
                this.onm = true;
            }
            m.o(this.o.getApplicationContext()).o(TextUtils.isEmpty(this.m.ooom()) ? com.thinkup.expressad.m.nmo : this.m.ooom(), new n() { // from class: com.thinkup.expressad.video.bt.module.TUBTNativeEC.2
                @Override // com.thinkup.expressad.foundation.on.o0.n
                public final void o(String str, String str2) {
                }

                @Override // com.thinkup.expressad.foundation.on.o0.n
                public final void o(Bitmap bitmap, String str) {
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    try {
                        int iM = oom.m(TUBTNativeEC.this.o, 12.0f);
                        TUBTNativeEC.this.om0.getLayoutParams().height = iM;
                        TUBTNativeEC.this.om0.getLayoutParams().width = (int) (iM * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()));
                        TUBTNativeEC.this.om0.setImageBitmap(bitmap);
                        TUBTNativeEC.this.om0.setBackgroundColor(1426063360);
                    } catch (Throwable unused2) {
                    }
                }
            });
            oom.o(this.omo, this.m, this.o, true);
            if (this.onn) {
                return;
            }
            this.m0m.setVisibility(8);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void setCreateWebView(WebView webView) {
        this.mom = webView;
    }

    public void setJSCommon(mm mmVar) {
        this.moo = mmVar;
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public void setUnitId(String str) {
        this.mo0 = str;
    }

    private boolean m(int i) {
        if (isLandscape()) {
            ViewGroup viewGroup = (ViewGroup) this.om.inflate(i, (ViewGroup) null);
            this.o0n = viewGroup;
            addView(viewGroup);
            return m(this.o0n);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.om.inflate(i, (ViewGroup) null);
        this.o0m = viewGroup2;
        addView(viewGroup2);
        return m(this.o0m);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void n(int r3) {
        /*
            r2 = this;
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L10 org.json.JSONException -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L10 org.json.JSONException -> L15
            java.lang.String r0 = com.thinkup.expressad.foundation.on.o.mmoo     // Catch: java.lang.Throwable -> L10 org.json.JSONException -> L12
            org.json.JSONObject r3 = r2.o(r3)     // Catch: java.lang.Throwable -> L10 org.json.JSONException -> L12
            r1.put(r0, r3)     // Catch: java.lang.Throwable -> L10 org.json.JSONException -> L12
            goto L1a
        L10:
            r3 = move-exception
            goto L2c
        L12:
            r3 = move-exception
            r0 = r1
            goto L16
        L15:
            r3 = move-exception
        L16:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L10
            r1 = r0
        L1a:
            com.thinkup.expressad.video.signal.o.mm r3 = r2.moo     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L2b
            if (r1 == 0) goto L25
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L10
            goto L27
        L25:
            java.lang.String r0 = ""
        L27:
            r1 = 1
            r3.click(r1, r0)     // Catch: java.lang.Throwable -> L10
        L2b:
            return
        L2c:
            r3.getMessage()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.bt.module.TUBTNativeEC.n(int):void");
    }

    private void o(View view) {
        if (view == null) {
            init(this.o);
            preLoadData();
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        addView(view);
        m(view);
        o();
    }

    public TUBTNativeEC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.onm = false;
        this.onn = false;
        this.m00 = 0;
    }

    private boolean m(View view) {
        try {
            this.oo0 = (RelativeLayout) view.findViewById(findID("thinkup_native_ec_layout"));
            this.ooo = (ImageView) view.findViewById(findID("thinkup_iv_adbanner_bg"));
            this.oom = (RoundImageView) view.findViewById(findID("thinkup_iv_adbanner"));
            this.oon = (ImageView) view.findViewById(findID("thinkup_iv_icon"));
            this.om0 = (ImageView) view.findViewById(findID("thinkup_iv_flag"));
            this.omo = (ImageView) view.findViewById(findID("thinkup_iv_link"));
            this.omm = (TextView) view.findViewById(findID("thinkup_tv_apptitle"));
            this.omn = (TextView) view.findViewById(findID("thinkup_tv_appdesc"));
            this.on0 = (TextView) view.findViewById(findID("thinkup_tv_nuater"));
            this.ono = (StarLevelView) view.findViewById(findID("thinkup_sv_starlevel"));
            this.m0m = view.findViewById(findID("thinkup_iv_close"));
            View viewFindViewById = view.findViewById(findID("thinkup_tv_cta"));
            this.m0n = viewFindViewById;
            return isNotNULL(this.ooo, this.oom, this.oon, this.omm, this.omn, this.on0, this.ono, this.m0m, viewFindViewById);
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    @Override // com.thinkup.expressad.video.bt.module.BTBaseView
    public final void o() {
        if (this.m0) {
            this.oo0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.bt.module.TUBTNativeEC.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    if (TUBTNativeEC.this.onm) {
                        TUBTNativeEC.o(TUBTNativeEC.this, 1);
                        TUBTNativeEC.o(TUBTNativeEC.this, view.getX(), view.getY());
                    }
                }
            });
            this.m0m.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.bt.module.TUBTNativeEC.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    if (TUBTNativeEC.this.mom != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", TUBTNativeEC.this.o0);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("unitId", TUBTNativeEC.this.mo0);
                            jSONObject.put("data", jSONObject2);
                            jSONObject.toString();
                        } catch (JSONException e) {
                            e.getMessage();
                        }
                        m0.o();
                        o.o(TUBTNativeEC.this.mom, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }
            });
            this.m0n.setOnClickListener(new com.thinkup.expressad.widget.o() { // from class: com.thinkup.expressad.video.bt.module.TUBTNativeEC.5
                @Override // com.thinkup.expressad.widget.o
                public final void o(View view) throws JSONException {
                    TUBTNativeEC.o(TUBTNativeEC.this, 0);
                    TUBTNativeEC.o(TUBTNativeEC.this, view.getX(), view.getY());
                }
            });
            this.oon.setOnClickListener(new com.thinkup.expressad.widget.o() { // from class: com.thinkup.expressad.video.bt.module.TUBTNativeEC.6
                @Override // com.thinkup.expressad.widget.o
                public final void o(View view) throws JSONException {
                    TUBTNativeEC.o(TUBTNativeEC.this, 0);
                    TUBTNativeEC.o(TUBTNativeEC.this, view.getX(), view.getY());
                }
            });
            this.oom.setOnClickListener(new com.thinkup.expressad.widget.o() { // from class: com.thinkup.expressad.video.bt.module.TUBTNativeEC.7
                @Override // com.thinkup.expressad.widget.o
                public final void o(View view) throws JSONException {
                    TUBTNativeEC.o(TUBTNativeEC.this, 0);
                    TUBTNativeEC.o(TUBTNativeEC.this, view.getX(), view.getY());
                }
            });
        }
    }

    private static Bitmap o(Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private void o(float f, float f2) throws JSONException {
        if (this.mom != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", BTBaseView.nm);
                jSONObject.put("id", this.o0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(f));
                jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(f2));
                jSONObject.put("data", jSONObject2);
                m0.o();
                o.o(this.mom, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.thinkup.expressad.video.bt.o.n.o();
                com.thinkup.expressad.video.bt.o.n.o(this.mom, "onClicked", this.o0);
            }
        }
    }

    private int m() {
        String str;
        if (isLandscape()) {
            str = o0o;
        } else {
            str = o00;
        }
        return findLayout(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.expressad.video.bt.module.TUBTNativeEC r2, int r3) {
        /*
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L13 java.lang.Throwable -> L2a
            r1.<init>()     // Catch: org.json.JSONException -> L13 java.lang.Throwable -> L2a
            java.lang.String r0 = com.thinkup.expressad.foundation.on.o.mmoo     // Catch: org.json.JSONException -> L10 java.lang.Throwable -> L2a
            org.json.JSONObject r3 = r2.o(r3)     // Catch: org.json.JSONException -> L10 java.lang.Throwable -> L2a
            r1.put(r0, r3)     // Catch: org.json.JSONException -> L10 java.lang.Throwable -> L2a
            goto L18
        L10:
            r3 = move-exception
            r0 = r1
            goto L14
        L13:
            r3 = move-exception
        L14:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L2a
            r1 = r0
        L18:
            com.thinkup.expressad.video.signal.o.mm r2 = r2.moo     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L29
            if (r1 == 0) goto L23
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L2a
            goto L25
        L23:
            java.lang.String r3 = ""
        L25:
            r0 = 1
            r2.click(r0, r3)     // Catch: java.lang.Throwable -> L2a
        L29:
            return
        L2a:
            r2 = move-exception
            r2.getMessage()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.bt.module.TUBTNativeEC.o(com.thinkup.expressad.video.bt.module.TUBTNativeEC, int):void");
    }

    public static /* synthetic */ void o(TUBTNativeEC tUBTNativeEC, float f, float f2) throws JSONException {
        if (tUBTNativeEC.mom != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", BTBaseView.nm);
                jSONObject.put("id", tUBTNativeEC.o0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(f));
                jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(f2));
                jSONObject.put("data", jSONObject2);
                m0.o();
                o.o(tUBTNativeEC.mom, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.thinkup.expressad.video.bt.o.n.o();
                com.thinkup.expressad.video.bt.o.n.o(tUBTNativeEC.mom, "onClicked", tUBTNativeEC.o0);
            }
        }
    }
}
