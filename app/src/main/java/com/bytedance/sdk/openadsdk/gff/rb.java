package com.bytedance.sdk.openadsdk.gff;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.gff.hie;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class rb extends com.bytedance.sdk.openadsdk.core.bh.rb implements View.OnClickListener, hie.gff {
    private StateListDrawable bh;
    private final hie hm;
    private FilterWord rb;

    /* renamed from: sg, reason: collision with root package name */
    private final int f20191sg;
    public static FilterWord fxn = new FilterWord("100:1", "GOOD");
    public static FilterWord kg = new FilterWord("100:2", "NOT_BAD");
    public static FilterWord gff = new FilterWord("100:3", "BAD");

    public rb(@NonNull Context context, int i, hie hieVar) {
        super(context);
        this.f20191sg = i;
        this.hm = hieVar;
        if (hieVar != null) {
            hieVar.fxn(this);
        }
        fxn(i);
        fxn();
        kg();
    }

    private void fxn(int i) {
        if (i == 1) {
            this.rb = fxn;
        } else if (i == 2) {
            this.rb = kg;
        } else {
            if (i != 3) {
                return;
            }
            this.rb = gff;
        }
    }

    private void kg() {
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(getContext());
        twVar.setTextSize(this.hm.jq() ? 40 : 30);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.setMargins(0, wc.kg(getContext(), 12.0f), 0, wc.kg(getContext(), this.hm.jq() ? 8.0f : 4.0f));
        addView(twVar, layoutParams);
        fxn fxnVar = new fxn(getContext());
        fxnVar.setTextSize(this.hm.jq() ? 17 : 12);
        fxnVar.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        fxnVar.setMaxLines(1);
        fxnVar.setSingleLine();
        fxnVar.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, wc.kg(getContext(), 12.0f));
        addView(fxnVar, layoutParams2);
        int i = this.f20191sg;
        if (i == 1) {
            twVar.setText("😍");
            fxnVar.setText(jz.fxn(getContext(), "tt_good"));
        } else if (i == 2) {
            fxnVar.setText(jz.fxn(getContext(), "tt_not_bad"));
            twVar.setText("😐");
        } else {
            if (i != 3) {
                return;
            }
            fxnVar.setText(jz.fxn(getContext(), "tt_bad"));
            twVar.setText("😡");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isSelected()) {
            this.hm.fxn(hie.fxn);
        } else {
            this.hm.fxn(this.rb);
        }
    }

    private void fxn() {
        if (this.bh == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(wc.kg(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(wc.kg(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius(wc.kg(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.bh = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
            this.bh.addState(new int[0], gradientDrawable);
        }
        setBackground(this.bh);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    @Override // com.bytedance.sdk.openadsdk.gff.hie.gff
    public void fxn(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord == null || (filterWord2 = this.rb) == null) {
            return;
        }
        setSelected(filterWord.equals(filterWord2));
    }
}
