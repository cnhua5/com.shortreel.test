package com.kwai.network.a;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.xk;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class vk extends GestureDetector.SimpleOnGestureListener implements xk.c, xk.e {

    @Nullable
    public xk.e a;

    @Nullable
    public xk.b b;

    @Nullable
    public xk.c c;

    @NonNull
    public List<xk.d> d = new ArrayList();
    public nl e;

    @Nullable
    public yk f;

    @Nullable
    public in g;

    public vk() {
    }

    public void a(MotionEvent motionEvent) {
        if (this.c != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.c.a(false);
            } else if (action == 1 || action == 3) {
                this.c.b(false);
            }
        }
        xk.e eVar = this.a;
        if (eVar != null) {
            ((vk) eVar).a(motionEvent);
        }
    }

    @Override // com.kwai.network.a.xk.c
    public void b(boolean z) {
        aa.c(this.g, "key = " + this.e.a + " onPressEnd");
        xk.c cVar = this.c;
        if (cVar != null) {
            cVar.b(false);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        aa.c(this.g, "key = " + this.e.a + " onDoubleTap");
        xk.b bVar = this.b;
        if (bVar != null) {
            tk tkVar = (tk) bVar;
            if (tkVar.a.b != null && tkVar.c != null) {
                aa.c(tkVar.d, "key  = " + tkVar.b.a + " invalid action =  onDoubleClick");
                tkVar.c.a(2, tkVar.b, tkVar.a.b);
            }
        }
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float x2 = motionEvent2.getX();
        float y2 = motionEvent2.getY();
        if (x2 - x > 120.0f) {
            for (xk.d dVar : this.d) {
                if (dVar != null) {
                    dVar.d();
                }
            }
        }
        if (x - x2 > 120.0f) {
            for (xk.d dVar2 : this.d) {
                if (dVar2 != null) {
                    dVar2.b();
                }
            }
        }
        if (y2 - y > 120.0f) {
            for (xk.d dVar3 : this.d) {
                if (dVar3 != null) {
                    dVar3.a();
                }
            }
        }
        if (y - y2 > 120.0f) {
            for (xk.d dVar4 : this.d) {
                if (dVar4 != null) {
                    dVar4.c();
                }
            }
        }
        return super.onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        aa.c(this.g, "key = " + this.e.a + " onLongPress");
        xk.b bVar = this.b;
        if (bVar != null) {
            tk tkVar = (tk) bVar;
            if (tkVar.a.c != null && tkVar.c != null) {
                aa.c(tkVar.d, "key = " + tkVar.b.a + " invalid action =  onLongPress");
                tkVar.c.a(1, tkVar.b, tkVar.a.c);
            }
        }
        super.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        xk.b bVar;
        aa.c(this.g, "key = " + this.e.a + " onSingleTapConfirmed");
        yk ykVar = this.f;
        if ((ykVar == null || !ykVar.a(motionEvent)) && (bVar = this.b) != null) {
            ((tk) bVar).a();
        }
        return super.onSingleTapConfirmed(motionEvent);
    }

    public vk(@Nullable yk ykVar) {
        this.f = ykVar;
    }

    @Override // com.kwai.network.a.xk.c
    public void a(boolean z) {
        aa.c(this.g, "key = " + this.e.a + " onPressStart");
        xk.c cVar = this.c;
        if (cVar != null) {
            cVar.a(false);
        }
    }
}
