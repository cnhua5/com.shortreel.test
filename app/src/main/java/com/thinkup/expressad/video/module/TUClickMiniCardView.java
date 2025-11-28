package com.thinkup.expressad.video.module;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.annotation.RequiresApi;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.express.o0.o;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.signal.factory.m;
import com.thinkup.expressad.videocommon.m.on;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUClickMiniCardView extends TUH5EndCardView {
    private static final float omn = 0.7f;
    private boolean on0;

    public TUClickMiniCardView(Context context) {
        super(context);
        this.on0 = false;
    }

    @Override // com.thinkup.expressad.video.module.TUH5EndCardView
    public final RelativeLayout.LayoutParams m() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    @Override // com.thinkup.expressad.video.module.TUH5EndCardView
    public final String o() {
        o0 o0Var = this.m;
        if (o0Var != null) {
            o0.n nVarMm0 = o0Var.mm0();
            strO0 = nVarMm0 != null ? nVarMm0.o0() : null;
            if (!TextUtils.isEmpty(strO0) && strO0.contains(".zip")) {
                String strM = on.o().m(strO0);
                if (!TextUtils.isEmpty(strM)) {
                    return strM;
                }
            }
        }
        return strO0;
    }

    @Override // com.thinkup.expressad.video.module.TUH5EndCardView, com.thinkup.expressad.video.module.TUBaseView
    @RequiresApi(api = 11)
    public void onSelfConfigurationChanged(Configuration configuration) throws JSONException {
        if (this.om) {
            o(this.o00);
        }
        super.onSelfConfigurationChanged(configuration);
    }

    @Override // com.thinkup.expressad.video.module.TUH5EndCardView
    @RequiresApi(api = 11)
    public final void oo() {
        super.oo();
        if (this.om) {
            setBackgroundResource(findColor("thinkup_reward_minicard_bg"));
            o(this.o00);
            setClickable(true);
        }
    }

    @Override // com.thinkup.expressad.video.module.TUH5EndCardView, com.thinkup.expressad.video.signal.om
    public void preLoadData(m mVar) {
        super.preLoadData(mVar);
        setCloseVisible(0);
    }

    public void resizeMiniCard(int i, int i2) {
        View viewFindViewById = ((Activity) this.o).getWindow().findViewById(R.id.content);
        int width = viewFindViewById.getWidth();
        int height = viewFindViewById.getHeight();
        if (i <= 0 || i2 <= 0 || i > width || i2 > height) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.o00.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        this.o00.setLayoutParams(layoutParams);
    }

    public void setMiniCardLocation(int i, int i2, int i3, int i4) {
        this.on0 = true;
        resizeMiniCard(i3, i4);
    }

    public void setRadius(int i) {
        if (i > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(oom.m(getContext(), i));
            gradientDrawable.setColor(-1);
            this.o0n.setBackground(gradientDrawable);
            this.o0n.setClipToOutline(true);
        }
    }

    public void setTUClickMiniCardViewClickable(boolean z) {
        setClickable(z);
    }

    public void setTUClickMiniCardViewTransparent() {
        setBackgroundColor(0);
    }

    @Override // com.thinkup.expressad.video.module.TUH5EndCardView, com.thinkup.expressad.video.signal.m0
    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.o0n;
        if (windVaneWebView != null) {
            windVaneWebView.post(new Runnable() { // from class: com.thinkup.expressad.video.module.TUClickMiniCardView.1
                @Override // java.lang.Runnable
                public final void run() {
                    String string = "";
                    try {
                        try {
                            TUClickMiniCardView.this.o0n.getLocationOnScreen(new int[2]);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("startX", oom.o(o0n.m().on(), r2[0]));
                            jSONObject.put("startY", oom.o(o0n.m().on(), r2[1]));
                            string = jSONObject.toString();
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        String strEncodeToString = Base64.encodeToString(string.toString().getBytes(), 2);
                        m0.o();
                        o.o((WebView) TUClickMiniCardView.this.o0n, "webviewshow", strEncodeToString);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public TUClickMiniCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.on0 = false;
    }

    @RequiresApi(api = 11)
    private void o(View view) {
        int iOm = oom.om(this.o);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) ((iOm * 0.7f) + 0.5f);
        layoutParams.height = (int) ((oom.oo(this.o) * 0.7f) + 0.5f);
        view.setLayoutParams(layoutParams);
    }
}
