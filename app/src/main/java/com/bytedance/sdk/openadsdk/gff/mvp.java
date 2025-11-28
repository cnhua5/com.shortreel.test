package com.bytedance.sdk.openadsdk.gff;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.Locale;

/* loaded from: classes4.dex */
public class mvp extends Dialog {
    private com.bytedance.sdk.openadsdk.core.bh.hm bh;
    private com.bytedance.sdk.openadsdk.core.bh.rb fxn;
    private com.bytedance.sdk.openadsdk.core.bh.kg gff;
    private com.bytedance.sdk.openadsdk.core.bh.tw hm;
    private fxn kg;
    private com.bytedance.sdk.openadsdk.core.bh.tw rb;

    /* renamed from: sg, reason: collision with root package name */
    private final hie f20190sg;

    public interface fxn {
        void fxn();

        void fxn(int i, FilterWord filterWord, String str);

        void gff();

        void kg();
    }

    public mvp(@NonNull Context context, hie hieVar) {
        super(context, jz.bh(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
        this.f20190sg = hieVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        kg();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVarFxn = fxn(rmu.fxn());
        this.fxn = rbVarFxn;
        setContentView(rbVarFxn);
        fxn(this.fxn);
        gff();
        fxn();
        hm();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        fxn fxnVar = this.kg;
        if (fxnVar != null) {
            fxnVar.fxn();
        }
    }

    private void fxn(View view) {
        fxn((EditText) this.gff);
        hie hieVar = this.f20190sg;
        if (hieVar != null) {
            String strSg = hieVar.sg();
            if (!TextUtils.isEmpty(strSg)) {
                this.gff.setText(strSg);
                this.hm.setText(String.format(Locale.getDefault(), "%d%s", Integer.valueOf(strSg.length()), "/200"));
            }
            this.rb.setEnabled(!TextUtils.isEmpty(strSg));
        }
        this.rb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gff.mvp.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String string = mvp.this.gff.getText().toString();
                if (mvp.this.kg != null) {
                    mvp.this.kg.fxn(4, hie.fxn, string);
                }
                mvp.this.dismiss();
            }
        });
        this.bh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.gff.mvp.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (mvp.this.kg != null) {
                    mvp.this.kg.kg();
                }
                mvp.this.dismiss();
            }
        });
        this.gff.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.sdk.openadsdk.gff.mvp.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                com.bytedance.sdk.openadsdk.core.bh.tw twVar;
                int iRound = Math.round(charSequence.length());
                mvp.this.hm.setText(iRound + "/200");
                boolean z = true;
                if (iRound <= 0) {
                    twVar = mvp.this.rb;
                    if (mvp.this.f20190sg == null || TextUtils.isEmpty(mvp.this.f20190sg.sg())) {
                        z = false;
                    }
                } else if (mvp.this.rb.isEnabled()) {
                    return;
                } else {
                    twVar = mvp.this.rb;
                }
                twVar.setEnabled(z);
            }
        });
    }

    private void gff() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    private void hm() {
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.gff.mvp.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (mvp.this.kg != null) {
                    mvp.this.kg.gff();
                }
            }
        });
    }

    public void kg() {
        InputMethodManager inputMethodManager;
        com.bytedance.sdk.openadsdk.core.bh.kg kgVar = this.gff;
        if (kgVar == null || (inputMethodManager = (InputMethodManager) kgVar.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.fxn.getWindowToken(), 0);
    }

    public static void fxn(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.bytedance.sdk.openadsdk.gff.mvp.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    int type = Character.getType(charSequence.charAt(i));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(200)});
    }

    public void fxn(fxn fxnVar) {
        this.kg = fxnVar;
    }

    public void fxn() {
        com.bytedance.sdk.openadsdk.core.bh.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    public void fxn(String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        hie hieVar = this.f20190sg;
        if (hieVar != null) {
            hieVar.fxn(str, jzVar);
        }
    }

    private com.bytedance.sdk.openadsdk.core.bh.rb fxn(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        rbVar.setOrientation(1);
        rbVar.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_dislike_dialog_bg"));
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        sgVar.setLayoutParams(new LinearLayout.LayoutParams(-1, wc.kg(context, 48.0f)));
        this.bh = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        int iKg = wc.kg(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iKg, iKg);
        layoutParams.addRule(16);
        layoutParams.addRule(11);
        int iKg2 = wc.kg(context, 10.0f);
        layoutParams.topMargin = iKg2;
        layoutParams.rightMargin = iKg2;
        this.bh.setLayoutParams(layoutParams);
        this.bh.setClickable(true);
        this.bh.setFocusable(true);
        this.bh.setImageDrawable(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_titlebar_close_seletor"));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = wc.kg(context, 12.0f);
        twVar.setLayoutParams(layoutParams2);
        twVar.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        twVar.setGravity(17);
        twVar.setSingleLine(true);
        twVar.setText(jz.fxn(context, "tt_other_reason"));
        twVar.setTextColor(Color.parseColor("#161823"));
        twVar.setTextSize(15.0f);
        twVar.setTypeface(Typeface.defaultFromStyle(0));
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, wc.kg(context, 0.5f)));
        view.setBackgroundColor(Color.argb(51, 22, 24, 35));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        rbVar2.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.bh.kg kgVar = new com.bytedance.sdk.openadsdk.core.bh.kg(context);
        this.gff = kgVar;
        kgVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200), new InputFilter.AllCaps()});
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = wc.kg(context, 16.0f);
        layoutParams3.rightMargin = wc.kg(context, 16.0f);
        layoutParams3.topMargin = wc.kg(context, 11.5f);
        this.gff.setLayoutParams(layoutParams3);
        this.gff.setLines(4);
        this.gff.setGravity(48);
        this.gff.setTextSize(15.0f);
        this.gff.setTextColor(Color.rgb(22, 24, 35));
        this.gff.setHintTextColor(Color.parseColor("#57161823"));
        this.gff.setBackground(null);
        this.gff.setImeOptions(268435456);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iKg3 = wc.kg(context, 16.0f);
        int iKg4 = wc.kg(context, 17.0f);
        rbVar3.setPadding(iKg3, iKg4, iKg3, iKg4);
        rbVar3.setLayoutParams(layoutParams4);
        rbVar3.setOrientation(0);
        this.hm = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.gravity = GravityCompat.START;
        this.hm.setLayoutParams(layoutParams5);
        this.hm.setText(String.format("0%s", "/200"));
        this.hm.setGravity(GravityCompat.START);
        this.hm.setTextColor(Color.parseColor("#57161823"));
        this.hm.setTextSize(15.0f);
        this.rb = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = GravityCompat.END;
        this.rb.setLayoutParams(layoutParams6);
        this.rb.setTextSize(14.0f);
        this.rb.setTextColor(-1);
        this.rb.setVisibility(0);
        this.rb.setSingleLine(true);
        int iKg5 = wc.kg(context, 27.0f);
        int iKg6 = wc.kg(context, 5.0f);
        this.rb.setPadding(iKg5, iKg6, iKg5, iKg6);
        int iKg7 = wc.kg(context, 6.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = iKg7;
        gradientDrawable.setCornerRadius(f);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        this.rb.setBackground(stateListDrawable);
        this.rb.setText(jz.fxn(context, "tt_done"));
        this.rb.setEnabled(false);
        rbVar.addView(sgVar);
        rbVar.addView(view);
        rbVar.addView(rbVar2);
        sgVar.addView(this.bh);
        sgVar.addView(twVar);
        rbVar2.addView(this.gff);
        rbVar2.addView(rbVar3);
        rbVar3.addView(this.hm);
        rbVar3.addView(this.rb);
        return rbVar;
    }
}
