package p174o000oo000o;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p173o000Oo000O.oOoOoOoO;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: o000oƣo000o০ƣ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O0Oo0O0Oo0 extends AbstractC6143oOooOoOooO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean f16109O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int f16110O0OooO0Ooo = R$id.glide_custom_view_target_tag;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f16111O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public View.OnAttachStateChangeListener f16112O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f16113O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f16114O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final View f16115oOOoooOOoo;

    /* renamed from: o000oƣo000o০ƣ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static Integer f16116O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public ViewTreeObserverOnPreDrawListenerC0679oOooOoOooO f16117oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean f16118oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final View f16119oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final List f16120oOooooOooo = new ArrayList();

        /* renamed from: o000oƣo000o০ƣ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0679oOooOoOooO implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final WeakReference f16121oOOoooOOoo;

            public ViewTreeObserverOnPreDrawListenerC0679oOooOoOooO(oOooOoOooO oooooooooo) {
                this.f16121oOOoooOOoo = new WeakReference(oooooooooo);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                oOooOoOooO oooooooooo = (oOooOoOooO) this.f16121oOOoooOOoo.get();
                if (oooooooooo == null) {
                    return true;
                }
                oooooooooo.m16000oOooOoOooO();
                return true;
            }
        }

        public oOooOoOooO(View view) {
            this.f16119oOooOoOooO = view;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static int m15991oOoOoOoO(Context context) {
            if (f16116O000oO000o == null) {
                Display defaultDisplay = ((WindowManager) AbstractC6160O0OooO0Ooo.m16100O000oO000o((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f16116O000oO000o = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f16116O000oO000o.intValue();
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int m15992O000oO000o(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f16118oOoOoOoO && this.f16119oOooOoOooO.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f16119oOooOoOooO.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m15991oOoOoOoO(this.f16119oOooOoOooO.getContext());
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int m15993O00ooO00oo() {
            int paddingTop = this.f16119oOooOoOooO.getPaddingTop() + this.f16119oOooOoOooO.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f16119oOooOoOooO.getLayoutParams();
            return m15992O000oO000o(this.f16119oOooOoOooO.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int m15994O0O0oO0O0o() {
            int paddingLeft = this.f16119oOooOoOooO.getPaddingLeft() + this.f16119oOooOoOooO.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f16119oOooOoOooO.getLayoutParams();
            return m15992O000oO000o(this.f16119oOooOoOooO.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final boolean m15995O0OOoO0OOo(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final boolean m15996O0Oo0O0Oo0(int i, int i2) {
            return m15995O0OOoO0OOo(i) && m15995O0OOoO0OOo(i2);
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final void m15997O0OooO0Ooo(int i, int i2) {
            Iterator it = new ArrayList(this.f16120oOooooOooo).iterator();
            while (it.hasNext()) {
                ((O0O0oO0O0o) it.next()).mo15900oOOoooOOoo(i, i2);
            }
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public void m15998O0o00O0o00(O0O0oO0O0o o0O0oO0O0o) {
            this.f16120oOooooOooo.remove(o0O0oO0O0o);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m15999oOOoooOOoo(O0O0oO0O0o o0O0oO0O0o) {
            int iM15994O0O0oO0O0o = m15994O0O0oO0O0o();
            int iM15993O00ooO00oo = m15993O00ooO00oo();
            if (m15996O0Oo0O0Oo0(iM15994O0O0oO0O0o, iM15993O00ooO00oo)) {
                o0O0oO0O0o.mo15900oOOoooOOoo(iM15994O0O0oO0O0o, iM15993O00ooO00oo);
                return;
            }
            if (!this.f16120oOooooOooo.contains(o0O0oO0O0o)) {
                this.f16120oOooooOooo.add(o0O0oO0O0o);
            }
            if (this.f16117oOOoooOOoo == null) {
                ViewTreeObserver viewTreeObserver = this.f16119oOooOoOooO.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0679oOooOoOooO viewTreeObserverOnPreDrawListenerC0679oOooOoOooO = new ViewTreeObserverOnPreDrawListenerC0679oOooOoOooO(this);
                this.f16117oOOoooOOoo = viewTreeObserverOnPreDrawListenerC0679oOooOoOooO;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0679oOooOoOooO);
            }
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m16000oOooOoOooO() {
            if (this.f16120oOooooOooo.isEmpty()) {
                return;
            }
            int iM15994O0O0oO0O0o = m15994O0O0oO0O0o();
            int iM15993O00ooO00oo = m15993O00ooO00oo();
            if (m15996O0Oo0O0Oo0(iM15994O0O0oO0O0o, iM15993O00ooO00oo)) {
                m15997O0OooO0Ooo(iM15994O0O0oO0O0o, iM15993O00ooO00oo);
                m16001oOooooOooo();
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m16001oOooooOooo() {
            ViewTreeObserver viewTreeObserver = this.f16119oOooOoOooO.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f16117oOOoooOOoo);
            }
            this.f16117oOOoooOOoo = null;
            this.f16120oOooooOooo.clear();
        }
    }

    public O0Oo0O0Oo0(View view) {
        this.f16115oOOoooOOoo = (View) AbstractC6160O0OooO0Ooo.m16100O000oO000o(view);
        this.f16111O000oO000o = new oOooOoOooO(view);
    }

    @Override // p174o000oo000o.AbstractC6143oOooOoOooO, p174o000oo000o.O0OOoO0OOo
    /* renamed from: O000oŠO000o͗Š */
    public void mo15976O000oO000o(Drawable drawable) {
        super.mo15976O000oO000o(drawable);
        m15988O0OooO0Ooo();
    }

    @Override // p174o000oo000o.O0OOoO0OOo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo15983O0O0oO0O0o(O0O0oO0O0o o0O0oO0O0o) {
        this.f16111O000oO000o.m15999oOOoooOOoo(o0O0oO0O0o);
    }

    @Override // p174o000oo000o.O0OOoO0OOo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo15984O0OOoO0OOo(O0O0oO0O0o o0O0oO0O0o) {
        this.f16111O000oO000o.m15998O0o00O0o00(o0O0oO0O0o);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final Object m15987O0Oo0O0Oo0() {
        return this.f16115oOOoooOOoo.getTag(f16110O0OooO0Ooo);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m15988O0OooO0Ooo() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f16112O00ooO00oo;
        if (onAttachStateChangeListener == null || this.f16114O0OOoO0OOo) {
            return;
        }
        this.f16115oOOoooOOoo.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f16114O0OOoO0OOo = true;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m15989O0o00O0o00() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f16112O00ooO00oo;
        if (onAttachStateChangeListener == null || !this.f16114O0OOoO0OOo) {
            return;
        }
        this.f16115oOOoooOOoo.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f16114O0OOoO0OOo = false;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m15990O0o0OO0o0O(Object obj) {
        f16109O0Oo0O0Oo0 = true;
        this.f16115oOOoooOOoo.setTag(f16110O0OooO0Ooo, obj);
    }

    @Override // p174o000oo000o.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo15985oOoOoOoO(oOoOoOoO oooooooo) {
        m15990O0o0OO0o0O(oooooooo);
    }

    @Override // p174o000oo000o.O0OOoO0OOo
    /* renamed from: oOooOęoOooOၑę */
    public oOoOoOoO mo15986oOooOoOooO() {
        Object objM15987O0Oo0O0Oo0 = m15987O0Oo0O0Oo0();
        if (objM15987O0Oo0O0Oo0 == null) {
            return null;
        }
        if (objM15987O0Oo0O0Oo0 instanceof oOoOoOoO) {
            return (oOoOoOoO) objM15987O0Oo0O0Oo0;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p174o000oo000o.AbstractC6143oOooOoOooO, p174o000oo000o.O0OOoO0OOo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo6881oOooooOooo(Drawable drawable) {
        super.mo6881oOooooOooo(drawable);
        this.f16111O000oO000o.m16001oOooooOooo();
        if (this.f16113O0O0oO0O0o) {
            return;
        }
        m15989O0o00O0o00();
    }

    public String toString() {
        return "Target for: " + this.f16115oOOoooOOoo;
    }
}
