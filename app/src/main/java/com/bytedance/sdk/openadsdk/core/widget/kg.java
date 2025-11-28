package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class kg extends Dialog {
    private com.bytedance.sdk.openadsdk.core.bh.fxn bh;
    private boolean ckl;
    private String dgx;
    public InterfaceC0209kg fxn;
    private com.bytedance.sdk.openadsdk.core.bh.tw gff;
    private String hie;
    private com.bytedance.sdk.openadsdk.core.bh.tw hm;
    private String jq;
    private com.bytedance.sdk.openadsdk.core.bh.hm kg;
    private String mvp;
    private com.bytedance.sdk.openadsdk.core.bh.fxn rb;
    private int rlu;

    /* renamed from: sg, reason: collision with root package name */
    private View f20174sg;
    private final Context tw;
    private OnBackInvokedCallback zu;

    public static class fxn implements OnBackInvokedCallback {
        private final WeakReference<kg> fxn;

        public fxn(kg kgVar) {
            this.fxn = new WeakReference<>(kgVar);
        }

        public void onBackInvoked() {
            kg kgVar = this.fxn.get();
            if (kgVar != null) {
                com.bytedance.sdk.component.utils.dx.fxn("CustomCommonDialog", "onBackInvoked");
                kgVar.onBackPressed();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.kg$kg, reason: collision with other inner class name */
    public interface InterfaceC0209kg {
        void fxn();

        void kg();
    }

    public kg(Context context) {
        super(context, jz.bh(context, "tt_custom_dialog"));
        this.rlu = -1;
        this.ckl = false;
        this.tw = context;
    }

    private void fxn() {
        this.bh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.kg.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InterfaceC0209kg interfaceC0209kg = kg.this.fxn;
                if (interfaceC0209kg != null) {
                    interfaceC0209kg.fxn();
                }
            }
        });
        this.rb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.kg.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InterfaceC0209kg interfaceC0209kg = kg.this.fxn;
                if (interfaceC0209kg != null) {
                    interfaceC0209kg.kg();
                }
            }
        });
    }

    private void gff() {
        if (this.zu == null || !com.bytedance.sdk.openadsdk.utils.jz.fxn()) {
            return;
        }
        com.bytedance.sdk.component.utils.dx.fxn("CustomCommonDialog", "isAtLeastT unregisterOnBackInvokedCallback");
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.zu);
    }

    private void kg() {
        if (TextUtils.isEmpty(this.hie)) {
            this.gff.setVisibility(8);
        } else {
            this.gff.setText(this.hie);
            this.gff.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.jq)) {
            this.hm.setText(this.jq);
        }
        if (TextUtils.isEmpty(this.dgx)) {
            this.bh.setText(jz.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), "tt_postive_txt"));
        } else {
            this.bh.setText(this.dgx);
        }
        if (TextUtils.isEmpty(this.mvp)) {
            this.rb.setText(jz.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), "tt_negtive_txt"));
        } else {
            this.rb.setText(this.mvp);
        }
        int i = this.rlu;
        if (i != -1) {
            this.kg.setImageResource(i);
            this.kg.setVisibility(0);
        } else {
            this.kg.setVisibility(8);
        }
        if (this.ckl) {
            this.f20174sg.setVisibility(8);
            this.rb.setVisibility(8);
        } else {
            this.rb.setVisibility(0);
            this.f20174sg.setVisibility(0);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        gff();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        com.bytedance.sdk.component.utils.dx.fxn("CustomCommonDialog", "onBackPressed");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(fxn(this.tw));
        if (com.bytedance.sdk.openadsdk.utils.jz.fxn()) {
            com.bytedance.sdk.component.utils.dx.fxn("CustomCommonDialog", "isAtLeastT registerOnBackInvokedCallback");
            this.zu = new fxn(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.zu);
        }
        setCanceledOnTouchOutside(false);
        kg();
        fxn();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        kg();
    }

    private View fxn(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        sgVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        rbVar.setMinimumWidth(fxn(260.0f));
        rbVar.setPadding(0, fxn(32.0f), 0, 0);
        rbVar.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_custom_dialog_bg"));
        rbVar.setOrientation(1);
        rbVar.setLayoutParams(layoutParams);
        this.gff = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = fxn(16.0f);
        layoutParams2.rightMargin = fxn(16.0f);
        layoutParams2.bottomMargin = fxn(16.0f);
        this.gff.setGravity(17);
        this.gff.setVisibility(0);
        this.gff.setTextColor(Color.parseColor("#333333"));
        this.gff.setTextSize(18.0f);
        this.gff.setLayoutParams(layoutParams2);
        this.kg = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = fxn(16.0f);
        layoutParams3.rightMargin = fxn(16.0f);
        layoutParams3.bottomMargin = fxn(10.0f);
        this.kg.setMaxHeight(fxn(150.0f));
        this.kg.setMaxWidth(fxn(150.0f));
        this.kg.setVisibility(0);
        this.kg.setLayoutParams(layoutParams3);
        this.hm = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = fxn(20.0f);
        layoutParams4.rightMargin = fxn(20.0f);
        this.hm.setGravity(17);
        this.hm.setLineSpacing(fxn(3.0f), 1.2f);
        this.hm.setTextSize(18.0f);
        this.hm.setTextColor(Color.parseColor("#000000"));
        this.hm.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = fxn(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        rbVar2.setOrientation(0);
        rbVar2.setLayoutParams(layoutParams6);
        com.bytedance.sdk.openadsdk.core.bh.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.bh.fxn(context);
        this.rb = fxnVar;
        fxnVar.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = fxn(10.0f);
        layoutParams7.weight = 1.0f;
        this.rb.setPadding(0, fxn(16.0f), 0, fxn(16.0f));
        this.rb.setBackground(null);
        this.rb.setGravity(17);
        this.rb.setSingleLine(true);
        this.rb.setTextColor(Color.parseColor("#999999"));
        this.rb.setTextSize(16.0f);
        this.rb.setLayoutParams(layoutParams7);
        this.f20174sg = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.f20174sg.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.f20174sg.setLayoutParams(layoutParams8);
        this.bh = new com.bytedance.sdk.openadsdk.core.bh.fxn(context);
        this.rb.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = fxn(10.0f);
        layoutParams9.weight = 1.0f;
        this.bh.setPadding(0, fxn(16.0f), 0, fxn(16.0f));
        this.bh.setBackground(null);
        this.bh.setGravity(17);
        this.bh.setSingleLine(true);
        this.bh.setTextColor(Color.parseColor("#38ADFF"));
        this.bh.setTextSize(16.0f);
        this.bh.setLayoutParams(layoutParams9);
        sgVar.addView(rbVar);
        rbVar.addView(this.gff);
        rbVar.addView(this.kg);
        rbVar.addView(this.hm);
        rbVar.addView(view);
        rbVar.addView(rbVar2);
        rbVar2.addView(this.rb);
        rbVar2.addView(this.f20174sg);
        rbVar2.addView(this.bh);
        return sgVar;
    }

    public kg gff(String str) {
        this.mvp = str;
        return this;
    }

    public kg kg(String str) {
        this.dgx = str;
        return this;
    }

    private int fxn(float f) {
        return wc.kg(getContext(), f);
    }

    public kg fxn(InterfaceC0209kg interfaceC0209kg) {
        this.fxn = interfaceC0209kg;
        return this;
    }

    public kg fxn(String str) {
        this.jq = str;
        return this;
    }
}
