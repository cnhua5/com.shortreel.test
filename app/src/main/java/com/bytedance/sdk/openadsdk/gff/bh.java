package com.bytedance.sdk.openadsdk.gff;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class bh extends ScrollView {
    private final hie fxn;
    private final com.bytedance.sdk.openadsdk.core.bh.rb kg;

    public bh(Context context, hie hieVar) {
        super(context);
        this.fxn = hieVar;
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        this.kg = rbVar;
        rbVar.setOrientation(1);
        addView(rbVar, new FrameLayout.LayoutParams(-1, -2));
        if (hieVar.tw() == 0) {
            fxn();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    private void fxn() {
        if (this.fxn.tw() != 0) {
            return;
        }
        this.fxn.fxn(wc.gff(getContext()), wc.rb(getContext()));
    }

    private static List<FilterWord> gff(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = 0;
        int i2 = -1;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (list.get(i3).hasSecondOptions()) {
                i2 = i3;
            }
        }
        if (i2 != -1 && i2 <= list.size()) {
            i = i2;
        }
        FilterWord filterWord = list.get(i);
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            FilterWord next = it.next();
            if (!next.hasSecondOptions()) {
                filterWord.addOption(next);
                it.remove();
            }
        }
        return list;
    }

    private void kg(List<FilterWord> list) {
        this.kg.removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            FilterWord filterWord = list.get(i);
            if (filterWord != null) {
                this.kg.addView(new sg(getContext(), filterWord, this.fxn));
            }
            if (i < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int iKg = wc.kg(getContext(), this.fxn.jq() ? 16.0f : 8.0f);
                layoutParams.topMargin = iKg;
                layoutParams.bottomMargin = iKg;
                this.kg.addView(new dgx(getContext()), layoutParams);
            }
        }
    }

    public void fxn(List<FilterWord> list) {
        List<FilterWord> listGff = gff(list);
        if (listGff == null) {
            return;
        }
        kg(listGff);
    }
}
