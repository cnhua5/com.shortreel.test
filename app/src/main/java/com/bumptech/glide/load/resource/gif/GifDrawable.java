package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.load.resource.gif.oOooOoOooO;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO;
import p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* loaded from: classes3.dex */
public class GifDrawable extends Drawable implements oOooOoOooO.oOooooOooo, Animatable, Animatable2Compat {

    /* renamed from: O000oŠO000o͗Š */
    public boolean f8101O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public boolean f8102O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean f8103O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean f8104O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int f8105O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public int f8106O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean f8107O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public Paint f8108O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public Rect f8109O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public List f8110O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş */
    public final oOooOoOooO f8111oOOoooOOoo;

    /* renamed from: com.bumptech.glide.load.resource.gif.GifDrawable$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends Drawable.ConstantState {

        /* renamed from: oOooOęoOooOၑę */
        public final com.bumptech.glide.load.resource.gif.oOooOoOooO f8112oOooOoOooO;

        public oOooOoOooO(com.bumptech.glide.load.resource.gif.oOooOoOooO oooooooooo) {
            this.f8112oOooOoOooO = oooooooooo;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }

    public GifDrawable(Context context, InterfaceC1189oOooOoOooO interfaceC1189oOooOoOooO, InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O, int i, int i2, Bitmap bitmap) {
        this(new oOooOoOooO(new com.bumptech.glide.load.resource.gif.oOooOoOooO(ComponentCallbacks2C2758oOooooOooo.m6901oOoOoOoO(context), interfaceC1189oOooOoOooO, i, i2, interfaceC1194O0o0OO0o0O, bitmap)));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    private Paint m6844O0OOoO0OOo() {
        if (this.f8108O0o0OO0o0O == null) {
            this.f8108O0o0OO0o0O = new Paint(2);
        }
        return this.f8108O0o0OO0o0O;
    }

    /* renamed from: O000oŠO000o͗Š */
    public Bitmap m6845O000oO000o() {
        return this.f8111oOOoooOOoo.f8112oOooOoOooO.m6861O000oO000o();
    }

    /* renamed from: O00ooťO00ooӂť */
    public int m6846O00ooO00oo() {
        return this.f8111oOOoooOOoo.f8112oOooOoOooO.m6862O00ooO00oo();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int m6847O0O0oO0O0o() {
        return this.f8111oOOoooOOoo.f8112oOooOoOooO.m6874oOOoooOOoo();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int m6848O0Oo0O0Oo0() {
        return this.f8111oOOoooOOoo.f8112oOooOoOooO.m6864O0OooO0Ooo();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final void m6849O0OooO0Ooo() {
        List list = this.f8110O0oO0O0oO0;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((Animatable2Compat.AnimationCallback) this.f8110O0oO0O0oO0.get(i)).onAnimationEnd(this);
            }
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m6850O0o00O0o00() {
        this.f8103O0O0oO0O0o = true;
        this.f8111oOOoooOOoo.f8112oOooOoOooO.m6876oOooOoOooO();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m6851O0o0OO0o0O() {
        this.f8105O0Oo0O0Oo0 = 0;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public void m6852O0o0oO0o0o(InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O, Bitmap bitmap) {
        this.f8111oOOoooOOoo.f8112oOooOoOooO.m6869O0oOOO0oOO(interfaceC1194O0o0OO0o0O, bitmap);
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final void m6853O0oO0O0oO0() {
        AbstractC6160O0OooO0Ooo.m16105oOooooOooo(!this.f8103O0O0oO0O0o, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f8111oOOoooOOoo.f8112oOooOoOooO.m6862O00ooO00oo() == 1) {
            invalidateSelf();
        } else {
            if (this.f8101O000oO000o) {
                return;
            }
            this.f8101O000oO000o = true;
            this.f8111oOOoooOOoo.f8112oOooOoOooO.m6873O0ooO0oo(this);
            invalidateSelf();
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final void m6854O0oOOO0oOO() {
        this.f8101O000oO000o = false;
        this.f8111oOOoooOOoo.f8112oOooOoOooO.m6872O0oooO0ooo(this);
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void clearAnimationCallbacks() {
        List list = this.f8110O0oO0O0oO0;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f8103O0O0oO0O0o) {
            return;
        }
        if (this.f8107O0o00O0o00) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m6855oOOoooOOoo());
            this.f8107O0o00O0o00 = false;
        }
        canvas.drawBitmap(this.f8111oOOoooOOoo.f8112oOooOoOooO.m6875oOoOoOoO(), (Rect) null, m6855oOOoooOOoo(), m6844O0OOoO0OOo());
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f8111oOOoooOOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f8111oOOoooOOoo.f8112oOooOoOooO.m6863O0OOoO0OOo();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f8111oOOoooOOoo.f8112oOooOoOooO.m6865O0o00O0o00();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f8101O000oO000o;
    }

    /* renamed from: oOOooşoOOooವş */
    public final Rect m6855oOOoooOOoo() {
        if (this.f8109O0o0oO0o0o == null) {
            this.f8109O0o0oO0o0o = new Rect();
        }
        return this.f8109O0o0oO0o0o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public ByteBuffer m6856oOoOoOoO() {
        return this.f8111oOOoooOOoo.f8112oOooOoOooO.m6877oOooooOooo();
    }

    @Override // com.bumptech.glide.load.resource.gif.oOooOoOooO.oOooooOooo
    /* renamed from: oOooOęoOooOၑę */
    public void mo6857oOooOoOooO() {
        if (m6858oOooooOooo() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m6847O0O0oO0O0o() == m6846O00ooO00oo() - 1) {
            this.f8105O0Oo0O0Oo0++;
        }
        int i = this.f8106O0OooO0Ooo;
        if (i == -1 || this.f8105O0Oo0O0Oo0 < i) {
            return;
        }
        stop();
        m6849O0OooO0Ooo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: oOoooĚoOoooюĚ */
    public final Drawable.Callback m6858oOooooOooo() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f8107O0o00O0o00 = true;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback == null) {
            return;
        }
        if (this.f8110O0oO0O0oO0 == null) {
            this.f8110O0oO0O0oO0 = new ArrayList();
        }
        this.f8110O0oO0O0oO0.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m6844O0OOoO0OOo().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m6844O0OOoO0OOo().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        AbstractC6160O0OooO0Ooo.m16105oOooooOooo(!this.f8103O0O0oO0O0o, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f8104O0OOoO0OOo = z;
        if (!z) {
            m6854O0oOOO0oOO();
        } else if (this.f8102O00ooO00oo) {
            m6853O0oO0O0oO0();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f8102O00ooO00oo = true;
        m6851O0o0OO0o0O();
        if (this.f8104O0OOoO0OOo) {
            m6853O0oO0O0oO0();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f8102O00ooO00oo = false;
        m6854O0oOOO0oOO();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        List list = this.f8110O0oO0O0oO0;
        if (list == null || animationCallback == null) {
            return false;
        }
        return list.remove(animationCallback);
    }

    public GifDrawable(oOooOoOooO oooooooooo) {
        this.f8104O0OOoO0OOo = true;
        this.f8106O0OooO0Ooo = -1;
        this.f8111oOOoooOOoo = (oOooOoOooO) AbstractC6160O0OooO0Ooo.m16100O000oO000o(oooooooooo);
    }
}
