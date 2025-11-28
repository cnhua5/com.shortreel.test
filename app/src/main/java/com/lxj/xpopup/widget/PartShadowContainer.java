package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.O000oO000o;
import java.util.ArrayList;
import java.util.Iterator;
import p311ooOO0ooOO0.InterfaceC6617oOooooOooo;

/* loaded from: classes6.dex */
public class PartShadowContainer extends FrameLayout {
    private InterfaceC6617oOooooOooo listener;
    public ArrayList<Rect> notDismissArea;
    public BasePopupView popupView;
    private float x;
    private float y;

    public PartShadowContainer(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View childAt = getChildAt(0);
        int[] iArr = new int[2];
        childAt.getLocationInWindow(iArr);
        int i = iArr[0];
        if (!O000oO000o.m12071OOOoOOOo(motionEvent.getRawX(), motionEvent.getRawY(), new Rect(i, iArr[1], childAt.getMeasuredWidth() + i, iArr[1] + childAt.getMeasuredHeight()))) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.x = motionEvent.getX();
                this.y = motionEvent.getY();
            } else if (action == 1 || action == 2 || action == 3) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.x, 2.0d) + Math.pow(motionEvent.getY() - this.y, 2.0d))) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    ArrayList<Rect> arrayList = this.notDismissArea;
                    if (arrayList == null || arrayList.isEmpty()) {
                        InterfaceC6617oOooooOooo interfaceC6617oOooooOooo = this.listener;
                        if (interfaceC6617oOooooOooo != null) {
                            interfaceC6617oOooooOooo.mo12048oOooOoOooO();
                        }
                    } else {
                        Iterator<Rect> it = this.notDismissArea.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (O000oO000o.m12071OOOoOOOo(motionEvent.getRawX(), motionEvent.getRawY(), it.next())) {
                                    break;
                                }
                            } else {
                                InterfaceC6617oOooooOooo interfaceC6617oOooooOooo2 = this.listener;
                                if (interfaceC6617oOooooOooo2 != null) {
                                    interfaceC6617oOooooOooo2.mo12048oOooOoOooO();
                                }
                            }
                        }
                    }
                }
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        return true;
    }

    public void setOnClickOutsideListener(InterfaceC6617oOooooOooo interfaceC6617oOooooOooo) {
        this.listener = interfaceC6617oOooooOooo;
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PartShadowContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
