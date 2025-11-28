package com.kwai.network.a;

import android.text.Layout;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class yk {

    @NonNull
    public final xn a;

    public yk(@NonNull xn xnVar) {
        this.a = xnVar;
    }

    public boolean a(MotionEvent motionEvent) {
        Spannable spannable;
        xn xnVar = this.a;
        if (xnVar != null && (spannable = xnVar.getSpannable()) != null && motionEvent != null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - xnVar.getTotalPaddingLeft();
            int totalPaddingTop = y - xnVar.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + xnVar.getScrollX();
            int scrollY = totalPaddingTop + xnVar.getScrollY();
            Layout layout = xnVar.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                clickableSpanArr[0].onClick(xnVar);
                return true;
            }
        }
        return false;
    }
}
