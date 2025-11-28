package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.gff.hie;
import com.bytedance.sdk.openadsdk.gff.mvp;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class ckl extends com.bytedance.sdk.openadsdk.core.bh.gff implements hie.kg {
    private boolean bh;
    private View fxn;
    private fxn gff;
    private Context hm;
    private jz kg;
    private String rb;

    /* renamed from: sg */
    private final com.bytedance.sdk.openadsdk.gff.hie f20068sg;

    /* renamed from: com.bytedance.sdk.openadsdk.common.ckl$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ckl.this.f20068sg != null) {
                ckl.this.f20068sg.rb();
            } else {
                ckl.this.kg();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.common.ckl$2 */
    public class AnonymousClass2 implements mvp.fxn {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
        public void fxn() {
            ckl.this.setVisibility(8);
        }

        @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
        public void gff() {
            ckl.this.setVisibility(0);
        }

        @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
        public void kg() {
            ckl.this.setVisibility(0);
        }

        @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
        public void fxn(int i, FilterWord filterWord, String str) {
            ckl.this.f20068sg.gff(str);
            ckl.this.setVisibility(0);
        }
    }

    public interface fxn {
        void fxn(View view);

        void fxn(FilterWord filterWord);

        void kg(View view);
    }

    public ckl(@NonNull Context context, @NonNull jz jzVar) {
        this(context.getApplicationContext());
        this.kg = jzVar;
        this.hm = context;
        hm();
        rb();
    }

    private mvp.fxn bh() {
        return new mvp.fxn() { // from class: com.bytedance.sdk.openadsdk.common.ckl.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void fxn() {
                ckl.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void gff() {
                ckl.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void kg() {
                ckl.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.gff.mvp.fxn
            public void fxn(int i, FilterWord filterWord, String str) {
                ckl.this.f20068sg.gff(str);
                ckl.this.setVisibility(0);
            }
        };
    }

    private void hm() {
        this.f20068sg.fxn(this.kg.yup());
        this.f20068sg.fxn(this);
    }

    private void rb() {
        com.bytedance.sdk.openadsdk.gff.hie hieVar;
        jz jzVar = this.kg;
        if (jzVar == null || (hieVar = this.f20068sg) == null) {
            return;
        }
        hieVar.fxn(jzVar.au());
    }

    public void gff() {
        Context context = this.hm;
        if (context instanceof Activity) {
            boolean zIsFinishing = ((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.gff.mvp mvpVar = new com.bytedance.sdk.openadsdk.gff.mvp(this.hm, this.f20068sg);
            mvpVar.fxn(bh());
            mvpVar.fxn("", this.kg);
            if (zIsFinishing || mvpVar.isShowing()) {
                return;
            }
            mvpVar.show();
        }
    }

    public void kg() {
        setVisibility(8);
        this.bh = false;
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.kg(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.gff.hie hieVar = this.f20068sg;
        if (hieVar != null) {
            hieVar.fxn();
        }
    }

    public void setCallback(fxn fxnVar) {
        this.gff = fxnVar;
    }

    public void setDislikeSource(String str) {
        this.rb = str;
        this.f20068sg.kg(str);
    }

    private void fxn(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ckl.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ckl.this.f20068sg != null) {
                    ckl.this.f20068sg.rb();
                } else {
                    ckl.this.kg();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.fxn = new com.bytedance.sdk.openadsdk.gff.jq(context, this.f20068sg);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = wc.kg(getContext(), 20.0f);
        layoutParams.rightMargin = wc.kg(getContext(), 20.0f);
        this.fxn.setLayoutParams(layoutParams);
        this.fxn.setClickable(true);
        rb();
    }

    public ckl(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ckl(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ckl(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bh = false;
        this.f20068sg = new com.bytedance.sdk.openadsdk.gff.hie();
        fxn(context, attributeSet);
    }

    public void fxn() {
        if (this.fxn.getParent() == null) {
            addView(this.fxn);
        }
        setVisibility(0);
        this.bh = true;
        fxn fxnVar = this.gff;
        if (fxnVar != null) {
            fxnVar.fxn(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.gff.hie.kg
    public void fxn(int i) {
        if (com.bytedance.sdk.openadsdk.gff.hie.kg == i) {
            FilterWord filterWordKg = this.f20068sg.kg();
            if (filterWordKg == null || com.bytedance.sdk.openadsdk.gff.hie.fxn.equals(filterWordKg)) {
                return;
            }
            fxn fxnVar = this.gff;
            if (fxnVar != null) {
                try {
                    fxnVar.fxn(filterWordKg);
                } catch (Throwable unused) {
                }
            }
            kg();
            return;
        }
        if (com.bytedance.sdk.openadsdk.gff.hie.gff == i) {
            kg();
        } else if (com.bytedance.sdk.openadsdk.gff.hie.rb == i) {
            gff();
        }
    }
}
