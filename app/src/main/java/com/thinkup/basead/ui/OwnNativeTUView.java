package com.thinkup.basead.ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.basead.ui.guidetoclickv2.o0;

/* loaded from: classes7.dex */
public class OwnNativeTUView extends FrameLayout implements o0 {
    private com.thinkup.basead.ui.om.n m;
    private o n;
    com.thinkup.basead.ui.guidetoclickv2.n o;

    public interface o {
        void m();

        void o();
    }

    public OwnNativeTUView(@NonNull Context context) {
        super(context);
    }

    private void m() {
        o oVar = this.n;
        if (oVar != null) {
            oVar.m();
        }
    }

    private boolean o(MotionEvent motionEvent) {
        synchronized (this) {
            try {
                com.thinkup.basead.ui.guidetoclickv2.n nVar = this.o;
                if (nVar != null) {
                    if (nVar.o(motionEvent)) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.thinkup.basead.ui.om.n nVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            com.thinkup.basead.ui.om.n nVar2 = this.m;
            if (nVar2 != null) {
                nVar2.o((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), (int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if ((action == 1 || action == 3) && (nVar = this.m) != null) {
            nVar.m((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.thinkup.basead.o0.o getAdClickRecord() {
        com.thinkup.basead.ui.om.n nVar = this.m;
        if (nVar != null) {
            return nVar.o();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (o(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            o();
        } else {
            m();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                o();
            } else {
                m();
            }
        }
    }

    public void releaseAllCallback() {
        this.o = null;
        this.m = null;
        this.n = null;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.o0
    public void setCallback(com.thinkup.basead.ui.guidetoclickv2.n nVar) {
        synchronized (this) {
            this.o = nVar;
        }
    }

    public void setClickRecordHelper(com.thinkup.basead.ui.om.n nVar) {
        this.m = nVar;
    }

    public void setLifeCallback(o oVar) {
        this.n = oVar;
    }

    public OwnNativeTUView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OwnNativeTUView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private void o() {
        o oVar = this.n;
        if (oVar != null) {
            oVar.o();
        }
    }
}
