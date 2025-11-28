package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rmu extends Dialog {
    private static final String[] kg = {"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    private ImageView bh;
    private final Handler fxn;
    private String gff;
    private TextView hm;
    private Button rb;

    public rmu(@NonNull Context context) {
        super(context, jz.bh(context, "tt_privacy_dialog_theme_ad_report"));
        this.fxn = new Handler(Looper.getMainLooper());
        this.gff = "";
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(fxn(getContext()), new ViewGroup.LayoutParams(wc.gff(getContext()), (int) (wc.rb(getContext()) * 0.9d)));
        kg();
        if (getWindow() != null) {
            getWindow().setGravity(80);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.fxn.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.rmu.3
                @Override // java.lang.Runnable
                public void run() {
                    rmu.this.hm.setText(rmu.this.gff);
                }
            }, 1000L);
        } catch (Exception e) {
            ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e);
        }
    }

    private void kg() {
        final String strBh = qhf.bh();
        final String strTw = qhf.tw();
        final String str = "Android " + Build.VERSION.RELEASE;
        final String str2 = Build.BRAND + " " + Build.MODEL;
        this.rb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.rmu.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) rmu.this.getContext().getSystemService("clipboard");
                if (clipboardManager != null) {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = {BuildConfig.VERSION_NAME, strBh, strTw, str, str2, rmu.this.gff};
                    for (int i = 0; i < rmu.kg.length; i++) {
                        sb.append(rmu.kg[i]);
                        sb.append(": ");
                        sb.append(strArr[i]);
                        sb.append("\n");
                    }
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("pangle sdk build info", sb));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        this.bh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.rmu.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                rmu.this.hm.setText("loading ...");
                rmu.this.cancel();
            }
        });
    }

    public void fxn(String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        JSONObject jSONObjectPc;
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectPc = new JSONObject(str);
            } else {
                jSONObjectPc = jzVar.pc();
            }
            this.gff = com.bytedance.sdk.component.utils.fxn.fxn(jSONObjectPc).toString();
        } catch (JSONException e) {
            dx.gff("TTPrivacyAdReportDialog", e.getMessage());
        }
    }

    private View fxn(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        rbVar.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_ad_report_info_bg"));
        rbVar.setOrientation(1);
        rbVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        sgVar.setLayoutParams(new ViewGroup.LayoutParams(-1, fxn(44.0f)));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(fxn(191.0f), fxn(24.0f));
        layoutParams2.addRule(13);
        twVar.setGravity(17);
        twVar.setText("Ad Report");
        twVar.setTextColor(Color.parseColor("#161823"));
        twVar.setTextSize(1, 17.0f);
        twVar.setLayoutParams(layoutParams2);
        this.bh = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(fxn(40.0f), fxn(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = fxn(8.0f);
        this.bh.setPadding(fxn(12.0f), fxn(14.0f), fxn(12.0f), fxn(14.0f));
        this.bh.setImageResource(jz.hm(context, "tt_ad_xmark"));
        this.bh.setLayoutParams(layoutParams3);
        View view = new View(context);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, fxn(0.5f));
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = fxn(16.0f);
        layoutParams5.rightMargin = fxn(16.0f);
        layoutParams5.weight = 1.0f;
        layoutParams5.setMarginStart(fxn(16.0f));
        layoutParams5.setMarginEnd(fxn(16.0f));
        scrollView.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        rbVar2.setOrientation(1);
        rbVar2.setLayoutParams(layoutParams6);
        String strBh = qhf.bh();
        String strTw = qhf.tw();
        String str = "Android " + Build.VERSION.RELEASE;
        String str2 = Build.BRAND + " " + Build.MODEL;
        com.bytedance.sdk.openadsdk.core.bh.rb rbVarFxn = fxn(context, "SDK version", BuildConfig.VERSION_NAME);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVarFxn2 = fxn(context, "App", strBh);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVarFxn3 = fxn(context, "App version", strTw);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVarFxn4 = fxn(context, "OS", str);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVarFxn5 = fxn(context, "Device", str2);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVarFxn6 = fxn(context, "Creative info", "loading ...");
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, fxn(76.0f));
        rbVar3.setBackgroundColor(-1);
        rbVar3.setLayoutParams(layoutParams7);
        this.rb = new Button(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int iFxn = fxn(16.0f);
        layoutParams8.setMargins(iFxn, iFxn, iFxn, iFxn);
        this.rb.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_ad_report_info_button_bg"));
        this.rb.setText("copy all");
        this.rb.setTextColor(Color.parseColor("#333333"));
        this.rb.setTextSize(14.0f);
        this.rb.setLayoutParams(layoutParams8);
        rbVar.addView(sgVar);
        sgVar.addView(twVar);
        sgVar.addView(this.bh);
        rbVar.addView(view);
        rbVar.addView(scrollView);
        scrollView.addView(rbVar2);
        rbVar2.addView(rbVarFxn);
        rbVar2.addView(rbVarFxn2);
        rbVar2.addView(rbVarFxn3);
        rbVar2.addView(rbVarFxn4);
        rbVar2.addView(rbVarFxn5);
        rbVar2.addView(rbVarFxn6);
        rbVar.addView(rbVar3);
        rbVar3.addView(this.rb);
        return rbVar;
    }

    private com.bytedance.sdk.openadsdk.core.bh.rb fxn(Context context, String str, String str2) {
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, str.equals("Creative info") ? -2 : fxn(74.0f));
        rbVar.setOrientation(1);
        rbVar.setPadding(0, fxn(16.0f), 0, fxn(16.0f));
        rbVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = fxn(7.0f);
        twVar.setIncludeFontPadding(false);
        twVar.setText(str);
        twVar.setTextColor(Color.parseColor("#333333"));
        twVar.setTextSize(16.0f);
        twVar.setTypeface(Typeface.defaultFromStyle(1));
        twVar.setLayoutParams(layoutParams2);
        rbVar.addView(twVar);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        if (str.equals("Creative info")) {
            this.hm = twVar2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        twVar2.setIncludeFontPadding(false);
        twVar2.setTextColor(Color.parseColor("#666666"));
        twVar2.setText(str2);
        twVar2.setTextSize(14.0f);
        twVar2.setLayoutParams(layoutParams3);
        rbVar.addView(twVar2);
        return rbVar;
    }

    private int fxn(float f) {
        return wc.kg(getContext(), f);
    }
}
