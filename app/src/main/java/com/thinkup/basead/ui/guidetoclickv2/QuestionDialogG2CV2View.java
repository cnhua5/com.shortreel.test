package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class QuestionDialogG2CV2View extends BaseG2CV2View {
    private TextView o0;
    private String om;
    private String on;
    private TextView oo;

    public QuestionDialogG2CV2View(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_question_dialog", "layout"), this);
        TextView textView = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_question_answer1", "id"));
        this.o0 = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.QuestionDialogG2CV2View.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.o oVar = QuestionDialogG2CV2View.this.n;
                if (oVar != null) {
                    oVar.o(11, 17);
                }
            }
        });
        TextView textView2 = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_question_answer2", "id"));
        this.oo = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.QuestionDialogG2CV2View.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.o oVar = QuestionDialogG2CV2View.this.n;
                if (oVar != null) {
                    oVar.o(11, 17);
                }
            }
        });
        if (!TextUtils.isEmpty(this.om)) {
            this.o0.setText(this.om);
        }
        if (!TextUtils.isEmpty(this.on)) {
            this.oo.setText(this.on);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.QuestionDialogG2CV2View.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
    }

    public void setQuestionAnswer(String str, String str2) {
        this.om = str;
        this.on = str2;
    }
}
