package com.kwai.network.feature.reward.kwai.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.kwai.network.a.d5;
import com.kwai.network.a.nd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/kwai/network/feature/reward/kwai/view/AdGestureLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "event", "onTouchEvent", "Lcom/kwai/network/feature/reward/kwai/view/OnAdGestureCallback;", "delegateGestureDetector", "", "setDelegateGestureDetector", "(Lcom/kwai/network/feature/reward/kwai/view/OnAdGestureCallback;)V", "Landroid/view/GestureDetector;", "gestureDetector", "Landroid/view/GestureDetector;", "isLongPress", "Z", "Companion", "reward_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class AdGestureLayout extends FrameLayout {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f13226O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public GestureDetector f13227oOOoooOOoo;

    /* renamed from: com.kwai.network.feature.reward.kwai.view.AdGestureLayout$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ d5 f13228O000oO000o;

        public oOooOoOooO(d5 d5Var) {
            this.f13228O000oO000o = d5Var;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            nd.a("AdGestureLayout", "onDoubleTap");
            return this.f13228O000oO000o.onDoubleTap(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
            Intrinsics.checkNotNullParameter(e1, "e1");
            Intrinsics.checkNotNullParameter(e2, "e2");
            nd.a("AdGestureLayout", "onFling");
            return this.f13228O000oO000o.onFling(e1, e2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLongPress(e);
            nd.a("AdGestureLayout", "onLongPress");
            AdGestureLayout.this.f13226O000oO000o = true;
            this.f13228O000oO000o.onLongPress(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
            Intrinsics.checkNotNullParameter(e1, "e1");
            Intrinsics.checkNotNullParameter(e2, "e2");
            nd.a("AdGestureLayout", "onScroll");
            return this.f13228O000oO000o.onScroll(e1, e2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            nd.a("AdGestureLayout", "onSingleTapConfirmed");
            this.f13228O000oO000o.onSingleTapConfirmed(e);
            return super.onSingleTapConfirmed(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            nd.a("AdGestureLayout", "onSingleTapUp");
            return this.f13228O000oO000o.onSingleTapUp(e);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdGestureLayout(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        StringBuilder sb = new StringBuilder();
        sb.append("dispatchTouchEvent ev:");
        sb.append(ev != null ? Integer.valueOf(ev.getAction()) : null);
        Log.d("AdGestureLayout", sb.toString());
        GestureDetector gestureDetector = this.f13227oOOoooOOoo;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(ev);
        }
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            nd.b("AdGestureLayout", "dispatchTouchEvent error", e);
            return false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        StringBuilder sb = new StringBuilder();
        sb.append("onInterceptTouchEvent ev:");
        sb.append(ev != null ? Integer.valueOf(ev.getAction()) : null);
        nd.a("AdGestureLayout", sb.toString());
        if (this.f13227oOOoooOOoo == null) {
            return super.onInterceptTouchEvent(ev);
        }
        if (ev != null && ev.getAction() == 0) {
            nd.a("AdGestureLayout", "requestDisallowInterceptTouchEvent");
            this.f13226O000oO000o = false;
        }
        return this.f13226O000oO000o || super.onInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        StringBuilder sb = new StringBuilder();
        sb.append("onTouchEvent ev:");
        sb.append(event != null ? Integer.valueOf(event.getAction()) : null);
        nd.a("AdGestureLayout", sb.toString());
        return true;
    }

    public final void setDelegateGestureDetector(@Nullable d5 d5Var) {
        if (d5Var != null) {
            this.f13227oOOoooOOoo = new GestureDetector(getContext(), new oOooOoOooO(d5Var));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdGestureLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdGestureLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
