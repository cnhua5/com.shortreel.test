package com.thinkup.expressad.foundation.om.o;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.om.o;
import com.thinkup.expressad.widget.FeedBackButton;
import com.thinkup.expressad.widget.FeedbackRadioGroup;
import com.thinkup.expressad.widget.o.m;
import com.thinkup.expressad.widget.o.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public final class o {
    private static int nm = -1;
    private static String o0n;
    private o0 m;
    private String mm;
    private String mn;
    private FeedBackButton n;
    private String o;
    private int o0;
    private n o00;
    private List<C0570o> o0o;
    private int oo;
    private int om = -1;
    private int on = -1;
    private int m0 = -1;
    private int mo = -1;
    private float n0 = 1.0f;
    private int no = oom.m(o0n.m().on(), 20.0f);
    private int nn = nm;
    private m o0m = new m() { // from class: com.thinkup.expressad.foundation.om.o.o.1
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void m() {
            o.m(o.this);
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void n() {
            o.n(o.this);
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void o() {
            o.o(o.this);
        }
    };

    /* renamed from: com.thinkup.expressad.foundation.om.o.o$1 */
    public class AnonymousClass1 implements m {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void m() {
            o.m(o.this);
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void n() {
            o.n(o.this);
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void o() {
            o.o(o.this);
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.om.o.o$2 */
    public class AnonymousClass2 implements m {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void m() {
            o.m(o.this);
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void n() {
            o.n(o.this);
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void o() {
            o.o(o.this);
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.om.o.o$3 */
    public class AnonymousClass3 implements CompoundButton.OnCheckedChangeListener {
        public AnonymousClass3() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                String unused = o.o0n = (String) compoundButton.getText();
            }
            if (o.this.o00 != null) {
                o.this.o00.o(!TextUtils.isEmpty(o.o0n));
            }
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.om.o.o$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o.this.o();
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.om.o.o$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o.this.o();
        }
    }

    public o(String str) {
        this.o0o = new ArrayList();
        this.o = str;
        if (this.o0o == null) {
            this.o0o = new ArrayList();
        }
        on();
        nm();
        m0();
    }

    private void m0() {
        try {
            com.thinkup.expressad.foundation.om.m.o();
            if (com.thinkup.expressad.foundation.om.m.o(o0n.m().on()) != null) {
                com.thinkup.expressad.om.m.o();
                com.thinkup.expressad.foundation.m.m.n().om();
                com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
                if (oVarM == null) {
                    com.thinkup.expressad.om.m.o();
                    oVarM = com.thinkup.expressad.om.m.n();
                }
                o.m mVarMom = oVarM.mom();
                if (mVarMom == null) {
                    return;
                }
                on();
                com.thinkup.expressad.foundation.om.m.o();
                this.o00 = new n(com.thinkup.expressad.foundation.om.m.o(o0n.m().on()), this.o0m);
                FeedbackRadioGroup feedbackRadioGroupO = o(mVarMom);
                this.o00.n(mVarMom.n());
                this.o00.m(mVarMom.m());
                this.o00.o(mVarMom.o());
                this.o00.o(feedbackRadioGroupO);
                this.o00.o(!TextUtils.isEmpty(o0n));
                o(feedbackRadioGroupO, mVarMom);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mm() {
        List<C0570o> list = this.o0o;
        if (list != null) {
            for (C0570o c0570o : list) {
                if (c0570o != null) {
                    c0570o.o();
                }
            }
        }
        o0n = "";
    }

    private void mn() {
        List<C0570o> list = this.o0o;
        if (list != null) {
            Iterator<C0570o> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    private void mo() {
        List<C0570o> list = this.o0o;
        if (list != null) {
            for (C0570o c0570o : list) {
                if (c0570o != null) {
                    c0570o.m();
                }
            }
        }
        o0n = "";
    }

    private String n0() {
        return this.o;
    }

    private void nm() {
        Context contextOn = o0n.m().on();
        if (contextOn != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(contextOn);
                this.n = feedBackButton;
                int i = 8;
                if (this.nn != 8) {
                    i = 0;
                }
                feedBackButton.setVisibility(i);
                this.n.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.foundation.om.o.o.4
                    public AnonymousClass4() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        o.this.o();
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private int nn() {
        return this.o0;
    }

    private void no() {
        FeedBackButton feedBackButton = this.n;
        if (feedBackButton != null) {
            int i = this.om;
            if (i >= 0) {
                feedBackButton.setX(i);
            }
            int i2 = this.on;
            if (i2 >= 0) {
                this.n.setY(i2);
            }
            float f = this.n0;
            if (f >= 0.0f) {
                this.n.setAlpha(f);
                this.n.setEnabled(this.n0 != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
            int i3 = this.m0;
            if (i3 > 0) {
                this.n.setWidth(i3);
                if (layoutParams != null) {
                    layoutParams.width = this.m0;
                }
            }
            int i4 = this.mo;
            if (i4 > 0) {
                this.n.setHeight(i4);
                if (layoutParams != null) {
                    layoutParams.height = this.mo;
                }
            }
            if (layoutParams != null) {
                this.n.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.mm)) {
                    this.n.setTextColor(Color.parseColor(this.mm));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i5 = this.no;
            if (i5 > 0) {
                gradientDrawable.setCornerRadius(i5);
            }
            if (TextUtils.isEmpty(this.mn)) {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            } else {
                gradientDrawable.setColor(Color.parseColor(this.mn));
            }
            try {
                this.n.setBackgroundDrawable(gradientDrawable);
            } catch (Throwable unused) {
            }
        }
    }

    private int o00() {
        return this.oo;
    }

    private void on() {
        if (this.o0m == null) {
            this.o0m = new m() { // from class: com.thinkup.expressad.foundation.om.o.o.2
                public AnonymousClass2() {
                }

                @Override // com.thinkup.expressad.widget.o.m
                public final void m() {
                    o.m(o.this);
                }

                @Override // com.thinkup.expressad.widget.o.m
                public final void n() {
                    o.n(o.this);
                }

                @Override // com.thinkup.expressad.widget.o.m
                public final void o() {
                    o.o(o.this);
                }
            };
        }
    }

    public final void m() {
        n nVar = this.o00;
        if (nVar == null || !nVar.isShowing()) {
            return;
        }
        this.o00.cancel();
    }

    public final FeedBackButton n() {
        if (this.n == null) {
            nm();
        }
        return this.n;
    }

    public final o0 oo() {
        return this.m;
    }

    public final void o() {
        com.thinkup.expressad.foundation.om.m.o();
        Activity activityO = com.thinkup.expressad.foundation.om.m.o(o0n.m().on());
        n nVar = this.o00;
        if (nVar == null || nVar.getContext() != activityO) {
            m0();
        }
        Context contextOn = o0n.m().on();
        FeedBackButton feedBackButton = this.n;
        if (feedBackButton != null) {
            contextOn = feedBackButton.getContext();
        }
        com.thinkup.expressad.foundation.om.m.o();
        boolean zO = com.thinkup.expressad.foundation.om.m.o(contextOn, this.o00);
        List<C0570o> list = this.o0o;
        if (list != null) {
            for (C0570o c0570o : list) {
                if (c0570o != null) {
                    c0570o.o(zO);
                }
            }
        }
    }

    public final void o0() {
        FeedBackButton feedBackButton = this.n;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.n.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.n.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.n);
            }
        }
        n nVar = this.o00;
        if (nVar != null) {
            nVar.o((m) null);
        }
        this.o00 = null;
        this.o0o = null;
        this.n = null;
        this.o0m = null;
    }

    /* renamed from: com.thinkup.expressad.foundation.om.o.o$o */
    public static class C0570o implements m {
        private String m;
        private com.thinkup.expressad.foundation.om.o o;

        public C0570o(String str, com.thinkup.expressad.foundation.om.o oVar) {
            this.o = oVar;
            this.m = str;
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void m() {
            com.thinkup.expressad.foundation.om.m.n = false;
            com.thinkup.expressad.foundation.om.o oVar = this.o;
            if (oVar != null) {
                oVar.m();
            }
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void n() {
        }

        @Override // com.thinkup.expressad.widget.o.m
        public final void o() {
            com.thinkup.expressad.foundation.om.m.n = false;
            com.thinkup.expressad.foundation.om.o oVar = this.o;
            if (oVar != null) {
                String unused = o.o0n;
                oVar.n();
            }
        }

        public final void o(boolean z) {
            com.thinkup.expressad.foundation.om.m.n = true;
            com.thinkup.expressad.foundation.om.o oVar = this.o;
            if (oVar == null || !z) {
                return;
            }
            oVar.o();
        }
    }

    private void m(C0570o c0570o) {
        List<C0570o> list = this.o0o;
        if (list != null) {
            list.remove(c0570o);
        }
    }

    public final void n(int i) {
        this.oo = i;
    }

    public static /* synthetic */ void n(o oVar) {
        List<C0570o> list = oVar.o0o;
        if (list != null) {
            Iterator<C0570o> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public final void m(int i) {
        this.o0 = i;
    }

    public static /* synthetic */ void m(o oVar) {
        List<C0570o> list = oVar.o0o;
        if (list != null) {
            for (C0570o c0570o : list) {
                if (c0570o != null) {
                    c0570o.m();
                }
            }
        }
        o0n = "";
    }

    public final void o(int i) {
        this.nn = i;
        FeedBackButton feedBackButton = this.n;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i);
        }
    }

    private void o(FeedbackRadioGroup feedbackRadioGroup, o.m mVar) throws Resources.NotFoundException {
        ColorStateList colorStateList;
        JSONArray jSONArrayO0 = mVar.o0();
        Context contextOn = o0n.m().on();
        if (jSONArrayO0 == null || jSONArrayO0.length() <= 0 || contextOn == null) {
            return;
        }
        int iO = mn.o(contextOn, "thinkup_cm_feedback_choice_btn_bg", mn.n);
        Resources resourcesO = mn.o(contextOn);
        int iO2 = mn.o(contextOn, "thinkup_cm_feedback_rb_text_color_color_list", "color");
        if (resourcesO != null) {
            try {
                colorStateList = resourcesO.getColorStateList(iO2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            colorStateList = null;
        }
        int iM = oom.m(contextOn, 14.0f);
        int iM2 = oom.m(contextOn, 7.0f);
        int iM3 = oom.m(contextOn, 6.0f);
        for (int i = 0; i < jSONArrayO0.length(); i++) {
            String strOptString = jSONArrayO0.optString(i);
            RadioButton radioButton = new RadioButton(contextOn);
            radioButton.setButtonDrawable((Drawable) null);
            radioButton.setBackgroundResource(iO);
            radioButton.setText(strOptString);
            if (colorStateList != null) {
                radioButton.setTextColor(colorStateList);
            }
            radioButton.setPadding(iM, iM2, iM, iM2);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-2, -2);
            int i2 = iM3 / 4;
            layoutParams.setMargins(iM3, i2, iM3, i2);
            o(radioButton);
            feedbackRadioGroup.addView(radioButton, layoutParams);
        }
    }

    private static FeedbackRadioGroup o(o.m mVar) {
        JSONArray jSONArrayO0 = mVar.o0();
        Context contextOn = o0n.m().on();
        if (jSONArrayO0 == null || jSONArrayO0.length() <= 0 || contextOn == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(contextOn);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    private void o(RadioButton radioButton) {
        radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.thinkup.expressad.foundation.om.o.o.3
            public AnonymousClass3() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    String unused = o.o0n = (String) compoundButton.getText();
                }
                if (o.this.o00 != null) {
                    o.this.o00.o(!TextUtils.isEmpty(o.o0n));
                }
            }
        });
    }

    public final void o(C0570o c0570o) {
        if (this.o0o == null) {
            this.o0o = new ArrayList();
        }
        this.o0o.add(c0570o);
    }

    private void o(boolean z) {
        List<C0570o> list = this.o0o;
        if (list != null) {
            for (C0570o c0570o : list) {
                if (c0570o != null) {
                    c0570o.o(z);
                }
            }
        }
    }

    public final void o(int i, int i2, int i3, int i4, int i5, float f, String str, String str2) {
        this.om = i;
        this.on = i2;
        this.m0 = i3;
        this.mo = i4;
        this.mm = str;
        this.mn = str2;
        this.n0 = f;
        this.no = i5;
        no();
    }

    public final void o(o0 o0Var) {
        this.m = o0Var;
    }

    public final void o(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.n;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.n0);
            feedBackButton.setEnabled(this.n0 != 0.0f);
            feedBackButton.setVisibility(this.nn != 8 ? 0 : 8);
            this.n = feedBackButton;
            o0 o0Var = this.m;
            if (o0Var != null && !o0Var.mm()) {
                no();
            }
            feedBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.foundation.om.o.o.5
                public AnonymousClass5() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    o.this.o();
                }
            });
        }
    }

    public static /* synthetic */ void o(o oVar) {
        List<C0570o> list = oVar.o0o;
        if (list != null) {
            for (C0570o c0570o : list) {
                if (c0570o != null) {
                    c0570o.o();
                }
            }
        }
        o0n = "";
    }
}
