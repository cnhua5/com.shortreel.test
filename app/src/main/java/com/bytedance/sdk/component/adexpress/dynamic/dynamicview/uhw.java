package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.ss.ttm.player.MediaFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class uhw extends bh {
    public uhw(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.tw += 6;
        if (this.mvp.qhf()) {
            com.bytedance.sdk.component.adexpress.bh.fxn fxnVar = new com.bytedance.sdk.component.adexpress.bh.fxn(context, this.mvp.sg(), this.mvp.rb(), 1, this.mvp.tw());
            this.ckl = fxnVar;
            fxnVar.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.ckl = textView;
            textView.setIncludeFontPadding(false);
        }
        this.ckl.setTag(Integer.valueOf(getClickArea()));
        addView(this.ckl, getWidgetLayoutParams());
    }

    private void dgx() {
        if (this.ckl instanceof com.bytedance.sdk.component.adexpress.bh.fxn) {
            String text = getText();
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(text);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (JSONException unused) {
                arrayList.add(text);
            }
            ((com.bytedance.sdk.component.adexpress.bh.fxn) this.ckl).setMaxLines(1);
            ((com.bytedance.sdk.component.adexpress.bh.fxn) this.ckl).setTextColor(this.mvp.sg());
            ((com.bytedance.sdk.component.adexpress.bh.fxn) this.ckl).setTextSize(this.mvp.rb());
            ((com.bytedance.sdk.component.adexpress.bh.fxn) this.ckl).setAnimationText(arrayList);
            ((com.bytedance.sdk.component.adexpress.bh.fxn) this.ckl).setAnimationType(this.mvp.zk());
            ((com.bytedance.sdk.component.adexpress.bh.fxn) this.ckl).setAnimationDuration(this.mvp.wc() * 1000);
            ((com.bytedance.sdk.component.adexpress.bh.fxn) this.ckl).fxn();
        }
    }

    private boolean fxn() {
        DynamicRootView dynamicRootView = this.zu;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.zu.getRenderRequest().hie() == 4) ? false : true;
    }

    private void hie() {
        int iFxn;
        if (TextUtils.equals(this.rlu.hie().kg(), "source") || TextUtils.equals(this.rlu.hie().kg(), "title") || TextUtils.equals(this.rlu.hie().kg(), "text_star")) {
            int[] iArrKg = com.bytedance.sdk.component.adexpress.dynamic.rb.dgx.kg(this.mvp.bh(), this.mvp.rb(), true);
            int iFxn2 = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), this.mvp.kg());
            int iFxn3 = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), this.mvp.gff());
            int iFxn4 = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), this.mvp.hm());
            int iFxn5 = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), this.mvp.fxn());
            int iMin = Math.min(iFxn2, iFxn5);
            if (TextUtils.equals(this.rlu.hie().kg(), "source") && (iFxn = ((this.tw - ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), this.mvp.rb()))) - iFxn2) - iFxn5) > 1 && iFxn <= iMin * 2) {
                int i = iFxn / 2;
                this.ckl.setPadding(iFxn3, iFxn2 - i, iFxn4, iFxn5 - (iFxn - i));
                return;
            }
            int i2 = (((iArrKg[1] + iFxn2) + iFxn5) - this.tw) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= iMin * 2) {
                int i3 = i2 / 2;
                this.ckl.setPadding(iFxn3, iFxn2 - i3, iFxn4, iFxn5 - (i2 - i3));
            } else if (i2 > iFxn2 + iFxn5) {
                final int i4 = (i2 - iFxn2) - iFxn5;
                this.ckl.setPadding(iFxn3, 0, iFxn4, 0);
                if (i4 <= ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), 1.0f)) + 1) {
                    ((TextView) this.ckl).setTextSize(this.mvp.rb() - 1.0f);
                } else if (i4 <= (((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.ckl).setTextSize(this.mvp.rb() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uhw.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = uhw.this.ckl.getLayoutParams();
                                uhw uhwVar = uhw.this;
                                layoutParams.height = uhwVar.tw + i4;
                                uhwVar.ckl.setLayoutParams(layoutParams);
                                uhw.this.ckl.setTranslationY(-i4);
                                ((ViewGroup) uhw.this.ckl.getParent()).setClipChildren(false);
                                ((ViewGroup) uhw.this.ckl.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } else if (iFxn2 > iFxn5) {
                this.ckl.setPadding(iFxn3, iFxn2 - (i2 - iMin), iFxn4, iFxn5 - iMin);
            } else {
                this.ckl.setPadding(iFxn3, iFxn2 - iMin, iFxn4, iFxn5 - (i2 - iMin));
            }
        }
        if (TextUtils.equals(this.rlu.hie().kg(), "fillButton")) {
            this.ckl.setTextAlignment(2);
            ((TextView) this.ckl).setGravity(17);
        }
    }

    public String getText() {
        String strBh = this.mvp.bh();
        if (TextUtils.isEmpty(strBh)) {
            if (!com.bytedance.sdk.component.adexpress.hm.kg() && TextUtils.equals(this.rlu.hie().kg(), "text_star")) {
                strBh = "5";
            }
            if (!com.bytedance.sdk.component.adexpress.hm.kg() && TextUtils.equals(this.rlu.hie().kg(), "score-count")) {
                strBh = "6870";
            }
        }
        return (TextUtils.equals(this.rlu.hie().kg(), "title") || TextUtils.equals(this.rlu.hie().kg(), MediaFormat.KEY_SUBTITLE)) ? strBh.replace("\n", "") : strBh;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() throws NumberFormatException {
        int i;
        double d;
        super.jq();
        if (TextUtils.isEmpty(getText())) {
            this.ckl.setVisibility(4);
            return true;
        }
        if (this.mvp.qhf()) {
            dgx();
            return true;
        }
        ((TextView) this.ckl).setText(this.mvp.bh());
        ((TextView) this.ckl).setTextDirection(5);
        this.ckl.setTextAlignment(this.mvp.tw());
        ((TextView) this.ckl).setTextColor(this.mvp.sg());
        ((TextView) this.ckl).setTextSize(this.mvp.rb());
        if (this.mvp.iwp()) {
            int iJz = this.mvp.jz();
            if (iJz > 0) {
                ((TextView) this.ckl).setLines(iJz);
                ((TextView) this.ckl).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.ckl).setMaxLines(1);
            ((TextView) this.ckl).setGravity(17);
            ((TextView) this.ckl).setEllipsize(TextUtils.TruncateAt.END);
        }
        com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar = this.rlu;
        if (twVar != null && twVar.hie() != null) {
            if (com.bytedance.sdk.component.adexpress.hm.kg() && fxn() && (TextUtils.equals(this.rlu.hie().kg(), "text_star") || TextUtils.equals(this.rlu.hie().kg(), "score-count") || TextUtils.equals(this.rlu.hie().kg(), "score-count-type-1") || TextUtils.equals(this.rlu.hie().kg(), "score-count-type-2"))) {
                setVisibility(8);
                return true;
            }
            if (TextUtils.equals(this.rlu.hie().kg(), "score-count") || TextUtils.equals(this.rlu.hie().kg(), "score-count-type-2")) {
                try {
                    try {
                        i = Integer.parseInt(getText());
                    } catch (Exception unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i = -1;
                }
                if (i < 0) {
                    if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                        setVisibility(8);
                        return true;
                    }
                    this.ckl.setVisibility(0);
                }
                if (TextUtils.equals(this.rlu.hie().kg(), "score-count-type-2")) {
                    ((TextView) this.ckl).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                    ((TextView) this.ckl).setGravity(17);
                    return true;
                }
                fxn((TextView) this.ckl, i, getContext(), "tt_comment_num");
            } else if (TextUtils.equals(this.rlu.hie().kg(), "text_star")) {
                try {
                    d = Double.parseDouble(getText());
                } catch (Exception unused3) {
                    d = -1.0d;
                }
                if (d < AudioStats.AUDIO_AMPLITUDE_NONE || d > 5.0d) {
                    if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                        setVisibility(8);
                        return true;
                    }
                    this.ckl.setVisibility(0);
                }
                ((TextView) this.ckl).setIncludeFontPadding(false);
                ((TextView) this.ckl).setText(String.format("%.1f", Double.valueOf(d)));
            } else if (TextUtils.equals("privacy-detail", this.rlu.hie().kg())) {
                ((TextView) this.ckl).setText("Permission list | Privacy policy");
            } else if (TextUtils.equals(this.rlu.hie().kg(), "development-name")) {
                ((TextView) this.ckl).setText(com.bytedance.sdk.component.utils.jz.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), "tt_text_privacy_development") + getText());
            } else if (TextUtils.equals(this.rlu.hie().kg(), "app-version")) {
                ((TextView) this.ckl).setText(com.bytedance.sdk.component.utils.jz.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), "tt_text_privacy_app_version") + getText());
            } else {
                ((TextView) this.ckl).setText(getText());
            }
            this.ckl.setTextAlignment(this.mvp.tw());
            ((TextView) this.ckl).setGravity(this.mvp.jq());
            if (com.bytedance.sdk.component.adexpress.hm.kg()) {
                hie();
            }
        }
        return true;
    }

    public void fxn(TextView textView, int i, Context context, String str) {
        textView.setText("(" + String.format(com.bytedance.sdk.component.utils.jz.fxn(context, str), Integer.valueOf(i)) + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }
}
