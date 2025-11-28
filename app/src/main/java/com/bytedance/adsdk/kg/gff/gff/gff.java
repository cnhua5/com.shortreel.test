package com.bytedance.adsdk.kg.gff.gff;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.kg.dx;
import com.bytedance.adsdk.kg.hie;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class gff extends hm {
    private final List<TextView> dgx;
    private final List<String> hie;
    private final LinearLayout.LayoutParams jq;
    private String mvp;
    private LinearLayout tw;

    public gff(com.bytedance.adsdk.kg.jq jqVar, rb rbVar, Context context) {
        List<hie.fxn> listGff;
        super(jqVar, rbVar);
        this.jq = new LinearLayout.LayoutParams(-2, -2);
        this.hie = new ArrayList();
        this.dgx = new ArrayList();
        com.bytedance.adsdk.kg.hie hieVar = ((hm) this).f19888sg;
        if (hieVar == null || (listGff = hieVar.gff()) == null || listGff.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.tw = linearLayout;
        int i = 0;
        linearLayout.setOrientation(0);
        kg(listGff.get(0).f19902sg);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        this.tw.addView(linearLayout2);
        List<String> listMvp = mvp();
        while (i < listGff.size()) {
            hie.fxn fxnVar = listGff.get(i);
            TextView textView = new TextView(context);
            fxn(textView, fxnVar, (listMvp == null || i >= listMvp.size()) ? "" : listMvp.get(i));
            int i2 = fxnVar.bh;
            if (i2 != 0) {
                this.jq.bottomMargin = (int) (i2 * com.bytedance.adsdk.kg.bh.bh.fxn());
                linearLayout2.addView(textView, this.jq);
            } else {
                linearLayout2.addView(textView);
            }
            i++;
        }
        float fFxn = com.bytedance.adsdk.kg.bh.bh.fxn();
        fxn(this.tw, (int) (((hm) this).f19888sg.fxn() * fFxn), (int) (((hm) this).f19888sg.kg() * fFxn));
    }

    private void fxn(TextView textView, hie.fxn fxnVar, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(fxnVar.gff)) {
            textView.setTextColor(Color.parseColor(fxnVar.gff));
        }
        if (!TextUtils.isEmpty(fxnVar.hm)) {
            textView.setBackgroundColor(Color.parseColor(fxnVar.hm));
        }
        textView.setGravity(17);
        textView.setTextSize(fxnVar.rb);
    }

    private void gff(float f) {
        List<hie.fxn> listGff;
        com.bytedance.adsdk.kg.hie hieVar = ((hm) this).f19888sg;
        if (hieVar == null || (listGff = hieVar.gff()) == null || listGff.size() <= 0) {
            return;
        }
        this.tw.setOrientation(0);
        this.tw.setGravity(17);
        if (this.tw.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.tw.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.tw.removeAllViews();
        if (linearLayout.getChildCount() != listGff.size()) {
            return;
        }
        List<String> listMvp = mvp();
        this.dgx.clear();
        int i = 0;
        while (i < listGff.size()) {
            hie.fxn fxnVar = listGff.get(i);
            TextView textView = (TextView) linearLayout.getChildAt(i);
            this.dgx.add(textView);
            fxn(textView, fxnVar, (listMvp == null || i >= listMvp.size()) ? "" : listMvp.get(i));
            i++;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < listGff.size(); i2++) {
            hie.fxn fxnVar2 = listGff.get(i2);
            TextView textView2 = this.dgx.get(i2);
            textView2.setAlpha(f);
            linearLayout.setAlpha(f);
            int i3 = fxnVar2.bh;
            if (i3 != 0) {
                this.jq.bottomMargin = (int) (i3 * com.bytedance.adsdk.kg.bh.bh.fxn());
                linearLayout.addView(textView2, this.jq);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.tw.setAlpha(f);
        this.tw.addView(linearLayout);
        float fFxn = com.bytedance.adsdk.kg.bh.bh.fxn();
        fxn(this.tw, (int) (((hm) this).f19888sg.fxn() * fFxn), (int) (((hm) this).f19888sg.kg() * fFxn));
    }

    private void kg(String str) {
        if (TextUtils.isEmpty(str)) {
            this.tw.setGravity(17);
            return;
        }
        str.getClass();
        if (str.equals("left")) {
            this.tw.setGravity(3);
        } else if (str.equals("right")) {
            this.tw.setGravity(5);
        } else {
            this.tw.setGravity(17);
        }
    }

    private List<String> mvp() {
        com.bytedance.adsdk.kg.jq jqVar;
        dx dxVarBx;
        List<hie.fxn> listGff;
        if (((hm) this).f19888sg == null || (jqVar = this.kg) == null || (dxVarBx = jqVar.bx()) == null) {
            return null;
        }
        String strHm = ((hm) this).f19888sg.hm();
        if ((!TextUtils.isEmpty(strHm) || !TextUtils.isEmpty(this.mvp)) && (listGff = ((hm) this).f19888sg.gff()) != null) {
            String strFxn = this.mvp;
            if (TextUtils.isEmpty(strFxn)) {
                strFxn = dxVarBx.fxn(strHm);
            }
            if (!TextUtils.isEmpty(strFxn)) {
                int length = strFxn.length();
                this.hie.clear();
                for (int i = 0; i < listGff.size(); i++) {
                    hie.fxn fxnVar = listGff.get(i);
                    int iMax = fxnVar.fxn;
                    int iMax2 = fxnVar.kg;
                    if (iMax < 0) {
                        iMax = Math.max(iMax + length, 0);
                    }
                    if (iMax2 < 0) {
                        iMax2 = Math.max(iMax2 + length, 0);
                    }
                    if (iMax + iMax2 > length) {
                        this.hie.add("");
                    } else {
                        if (listGff.size() == 1 && iMax == 0 && iMax2 == 0) {
                            iMax2 = length;
                        }
                        this.hie.add(strFxn.substring(iMax, iMax2 + iMax));
                    }
                }
                return this.hie;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.hm, com.bytedance.adsdk.kg.gff.gff.fxn
    public void kg(Canvas canvas, Matrix matrix, int i) {
        if (this.tw != null) {
            canvas.save();
            canvas.concat(matrix);
            fxn(i);
            gff(bh());
            this.tw.draw(canvas);
            canvas.restore();
            return;
        }
        super.kg(canvas, matrix, i);
    }

    private static void fxn(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void fxn(String str) {
        this.mvp = str;
    }
}
