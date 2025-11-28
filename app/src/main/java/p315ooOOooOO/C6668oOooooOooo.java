package p315ooOOooOO;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: ooOOˡooOOႋˡ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C6668oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f19043O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f19044O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f19045O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final float f19046O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final float f19047O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public oOoOoOoO f19048O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public VelocityTracker f19049oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ScaleGestureDetector f19050oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f19051oOooOoOooO = -1;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f19052oOooooOooo = 0;

    public C6668oOooooOooo(Context context, oOoOoOoO oooooooo) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f19047O0Oo0O0Oo0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f19046O0OOoO0OOo = viewConfiguration.getScaledTouchSlop();
        this.f19048O0OooO0Ooo = oooooooo;
        this.f19050oOoOoOoO = new ScaleGestureDetector(context, new oOooOoOooO());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m18967O000oO000o() {
        return this.f19050oOoOoOoO.isInProgress();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m18968O00ooO00oo(MotionEvent motionEvent) {
        try {
            if (motionEvent.getPointerCount() > 1) {
                this.f19050oOoOoOoO.onTouchEvent(motionEvent);
            }
            return m18969O0O0oO0O0o(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean m18969O0O0oO0O0o(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f19051oOooOoOooO = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f19049oOOoooOOoo = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f19044O00ooO00oo = m18972oOooooOooo(motionEvent);
            this.f19045O0O0oO0O0o = m18971oOoOoOoO(motionEvent);
            this.f19043O000oO000o = false;
        } else if (action == 1) {
            this.f19051oOooOoOooO = -1;
            if (this.f19043O000oO000o && this.f19049oOOoooOOoo != null) {
                this.f19044O00ooO00oo = m18972oOooooOooo(motionEvent);
                this.f19045O0O0oO0O0o = m18971oOoOoOoO(motionEvent);
                this.f19049oOOoooOOoo.addMovement(motionEvent);
                this.f19049oOOoooOOoo.computeCurrentVelocity(1000);
                float xVelocity = this.f19049oOOoooOOoo.getXVelocity();
                float yVelocity = this.f19049oOOoooOOoo.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f19047O0Oo0O0Oo0) {
                    this.f19048O0OooO0Ooo.onFling(this.f19044O00ooO00oo, this.f19045O0O0oO0O0o, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker = this.f19049oOOoooOOoo;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f19049oOOoooOOoo = null;
            }
        } else if (action == 2) {
            float fM18972oOooooOooo = m18972oOooooOooo(motionEvent);
            float fM18971oOoOoOoO = m18971oOoOoOoO(motionEvent);
            float f = fM18972oOooooOooo - this.f19044O00ooO00oo;
            float f2 = fM18971oOoOoOoO - this.f19045O0O0oO0O0o;
            if (!this.f19043O000oO000o) {
                this.f19043O000oO000o = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f19046O0OOoO0OOo);
            }
            if (this.f19043O000oO000o) {
                this.f19048O0OooO0Ooo.onDrag(f, f2);
                this.f19044O00ooO00oo = fM18972oOooooOooo;
                this.f19045O0O0oO0O0o = fM18971oOoOoOoO;
                VelocityTracker velocityTracker2 = this.f19049oOOoooOOoo;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f19051oOooOoOooO = -1;
            VelocityTracker velocityTracker3 = this.f19049oOOoooOOoo;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f19049oOOoooOOoo = null;
            }
        } else if (action == 6) {
            int iM18963oOooooOooo = AbstractC6666O0o0OO0o0O.m18963oOooooOooo(motionEvent.getAction());
            if (motionEvent.getPointerId(iM18963oOooooOooo) == this.f19051oOooOoOooO) {
                int i = iM18963oOooooOooo == 0 ? 1 : 0;
                this.f19051oOooOoOooO = motionEvent.getPointerId(i);
                this.f19044O00ooO00oo = motionEvent.getX(i);
                this.f19045O0O0oO0O0o = motionEvent.getY(i);
            }
        }
        int i2 = this.f19051oOooOoOooO;
        this.f19052oOooooOooo = motionEvent.findPointerIndex(i2 != -1 ? i2 : 0);
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m18970oOOoooOOoo() {
        return this.f19043O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final float m18971oOoOoOoO(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f19052oOooooOooo);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final float m18972oOooooOooo(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f19052oOooooOooo);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    /* renamed from: ooOOˡooOOႋˡ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements ScaleGestureDetector.OnScaleGestureListener {
        public oOooOoOooO() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            if (scaleFactor < 0.0f) {
                return true;
            }
            C6668oOooooOooo.this.f19048O0OooO0Ooo.onScale(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }
}
