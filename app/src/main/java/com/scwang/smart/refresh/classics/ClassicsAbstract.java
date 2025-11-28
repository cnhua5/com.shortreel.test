package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import p029O0o0O0o0.oOooOoOooO;
import p063OO0oOO0o.oOoOoOoO;
import p192o00o00.InterfaceC6331oOooOoOooO;
import p192o00o00.O000oO000o;
import p192o00o00.O00ooO00oo;

/* loaded from: classes6.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract<?>> extends SimpleComponent implements InterfaceC6331oOooOoOooO {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final int f13659OOOoOOOo = R$id.srl_classics_title;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static final int f13660OOo0OOo0 = R$id.srl_classics_arrow;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static final int f13661OOoOOOoO = R$id.srl_classics_progress;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public TextView f13662O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ImageView f13663O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public ImageView f13664O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public O000oO000o f13665O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public oOooOoOooO f13666O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public oOooOoOooO f13667O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f13668O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f13669O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f13670O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f13671O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f13672O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int f13673O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f13674O0ooO0oo;

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13671O0oOoO0oOo = 500;
        this.f13672O0oo0O0oo0 = 20;
        this.f13674O0ooO0oo = 20;
        this.f13673O0oooO0ooo = 0;
        this.f13841O000oO000o = oOoOoOoO.f1668oOOoooOOoo;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void mo12141O00ooO00oo(O00ooO00oo o00ooO00oo, int i, int i2) {
        ImageView imageView = this.f13664O0Oo0O0Oo0;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f13664O0Oo0O0Oo0.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US);
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void mo12142O0O0oO0O0o(O000oO000o o000oO000o, int i, int i2) {
        this.f13665O0OooO0Ooo = o000oO000o;
        o000oO000o.mo12182oOooOoOooO(this, this.f13670O0oOOO0oOO);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public ClassicsAbstract m12143O0OooO0Ooo() {
        return this;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public ClassicsAbstract mo12144O0o00O0o00(int i) {
        this.f13668O0o0oO0o0o = true;
        this.f13662O0O0oO0O0o.setTextColor(i);
        oOooOoOooO oooooooooo = this.f13666O0o00O0o00;
        if (oooooooooo != null) {
            oooooooooo.m523oOooOoOooO(i);
            this.f13663O0OOoO0OOo.invalidateDrawable(this.f13666O0o00O0o00);
        }
        oOooOoOooO oooooooooo2 = this.f13667O0o0OO0o0O;
        if (oooooooooo2 != null) {
            oooooooooo2.m523oOooOoOooO(i);
            this.f13664O0Oo0O0Oo0.invalidateDrawable(this.f13667O0o0OO0o0O);
        }
        return m12143O0OooO0Ooo();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public ClassicsAbstract m12145O0o0OO0o0O(int i) {
        this.f13669O0oO0O0oO0 = true;
        this.f13670O0oOOO0oOO = i;
        O000oO000o o000oO000o = this.f13665O0OooO0Ooo;
        if (o000oO000o != null) {
            o000oO000o.mo12182oOooOoOooO(this, i);
        }
        return m12143O0OooO0Ooo();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo12146oOOoooOOoo(O00ooO00oo o00ooO00oo, int i, int i2) {
        mo12141O00ooO00oo(o00ooO00oo, i, i2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int mo12147oOooooOooo(O00ooO00oo o00ooO00oo, boolean z) {
        ImageView imageView = this.f13664O0Oo0O0Oo0;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.f13671O0oOoO0oOo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f13663O0OOoO0OOo;
        ImageView imageView2 = this.f13664O0Oo0O0Oo0;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f13664O0Oo0O0Oo0.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f13673O0oooO0ooo == 0) {
            this.f13672O0oo0O0oo0 = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f13674O0ooO0oo = paddingBottom;
            if (this.f13672O0oo0O0oo0 == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iM1611oOoOoOoO = this.f13672O0oo0O0oo0;
                if (iM1611oOoOoOoO == 0) {
                    iM1611oOoOoOoO = p078OOOoOOOo.oOoOoOoO.m1611oOoOoOoO(20.0f);
                }
                this.f13672O0oo0O0oo0 = iM1611oOoOoOoO;
                int iM1611oOoOoOoO2 = this.f13674O0ooO0oo;
                if (iM1611oOoOoOoO2 == 0) {
                    iM1611oOoOoOoO2 = p078OOOoOOOo.oOoOoOoO.m1611oOoOoOoO(20.0f);
                }
                this.f13674O0ooO0oo = iM1611oOoOoOoO2;
                setPadding(paddingLeft, this.f13672O0oo0O0oo0, paddingRight, iM1611oOoOoOoO2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i3 = this.f13673O0oooO0ooo;
            if (size < i3) {
                int i4 = (size - i3) / 2;
                setPadding(getPaddingLeft(), i4, getPaddingRight(), i4);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f13672O0oo0O0oo0, getPaddingRight(), this.f13674O0ooO0oo);
        }
        super.onMeasure(i, i2);
        if (this.f13673O0oooO0ooo == 0) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                int measuredHeight = getChildAt(i5).getMeasuredHeight();
                if (this.f13673O0oooO0ooo < measuredHeight) {
                    this.f13673O0oooO0ooo = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f13669O0oO0O0oO0) {
                m12145O0o0OO0o0O(iArr[0]);
                this.f13669O0oO0O0oO0 = false;
            }
            if (this.f13668O0o0oO0o0o) {
                return;
            }
            if (iArr.length > 1) {
                mo12144O0o00O0o00(iArr[1]);
            }
            this.f13668O0o0oO0o0o = false;
        }
    }
}
