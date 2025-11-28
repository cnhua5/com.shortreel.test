package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.video.spherical.oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.video.spherical.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ViewOnTouchListenerC4968oOooooOooo extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, oOooOoOooO.InterfaceC0279oOooOoOooO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final oOooOoOooO f12074O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final float f12075O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final GestureDetector f12076O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final PointF f12078oOOoooOOoo = new PointF();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final PointF f12073O000oO000o = new PointF();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public volatile float f12077O0Oo0O0Oo0 = 3.1415927f;

    /* renamed from: com.google.android.exoplayer2.video.spherical.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onScrollChange(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public ViewOnTouchListenerC4968oOooooOooo(Context context, oOooOoOooO oooooooooo, float f) {
        this.f12074O00ooO00oo = oooooooooo;
        this.f12075O0O0oO0O0o = f;
        this.f12076O0OOoO0OOo = new GestureDetector(context, this);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f12078oOOoooOOoo.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // com.google.android.exoplayer2.video.spherical.oOooOoOooO.InterfaceC0279oOooOoOooO
    public void onOrientationChange(float[] fArr, float f) {
        this.f12077O0Oo0O0Oo0 = -f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f12078oOOoooOOoo.x) / this.f12075O0O0oO0O0o;
        float y = motionEvent2.getY();
        PointF pointF = this.f12078oOOoooOOoo;
        float f3 = (y - pointF.y) / this.f12075O0O0oO0O0o;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f12077O0Oo0O0Oo0;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        PointF pointF2 = this.f12073O000oO000o;
        pointF2.x -= (fCos * x) - (fSin * f3);
        float f4 = pointF2.y + (fSin * x) + (fCos * f3);
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        this.f12074O00ooO00oo.onScrollChange(this.f12073O000oO000o);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f12074O00ooO00oo.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f12076O0OOoO0OOo.onTouchEvent(motionEvent);
    }
}
