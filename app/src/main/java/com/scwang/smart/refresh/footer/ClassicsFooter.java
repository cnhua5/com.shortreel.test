package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.footer.classics.R$layout;
import com.scwang.smart.refresh.footer.classics.R$string;
import com.scwang.smart.refresh.footer.classics.R$styleable;
import p029O0o0O0o0.C0939oOooooOooo;
import p063OO0oOO0o.EnumC1055oOooooOooo;
import p192o00o00.O00ooO00oo;
import p192o00o00.oOoOoOoO;

/* loaded from: classes6.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements oOoOoOoO {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static String f13675OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public static String f13676OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public static String f13677OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public static String f13678OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static String f13679Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public static String f13680Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public static String f13681Ooo0oOoo0o;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String f13682Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public String f13683Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public String f13684Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public String f13685Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public String f13686Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean f13687OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public String f13688OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public String f13689OoO0OoO0;

    /* renamed from: com.scwang.smart.refresh.footer.ClassicsFooter$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f13690oOooOoOooO;

        static {
            int[] iArr = new int[EnumC1055oOooooOooo.values().length];
            f13690oOooOoOooO = iArr;
            try {
                iArr[EnumC1055oOooooOooo.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13690oOooOoOooO[EnumC1055oOooooOooo.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13690oOooOoOooO[EnumC1055oOooooOooo.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13690oOooOoOooO[EnumC1055oOooooOooo.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13690oOooOoOooO[EnumC1055oOooooOooo.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13690oOooOoOooO[EnumC1055oOooooOooo.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p102Oo00Oo00.O000oO000o
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo2173O0OOoO0OOo(O00ooO00oo o00ooO00oo, EnumC1055oOooooOooo enumC1055oOooooOooo, EnumC1055oOooooOooo enumC1055oOooooOooo2) {
        ImageView imageView = this.f13663O0OOoO0OOo;
        if (this.f13687OoO0OOoO0O) {
            return;
        }
        switch (oOooOoOooO.f13690oOooOoOooO[enumC1055oOooooOooo2.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                this.f13662O0O0oO0O0o.setText(this.f13684Oo0OoOo0Oo);
                return;
            case 5:
                this.f13662O0O0oO0O0o.setText(this.f13683Oo0OOOo0OO);
                imageView.animate().rotation(0.0f);
                return;
            case 6:
                this.f13662O0O0oO0O0o.setText(this.f13685Oo0o0Oo0o0);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        this.f13662O0O0oO0O0o.setText(this.f13682Oo00oOo00o);
        imageView.animate().rotation(180.0f);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean mo12148oOooOoOooO(boolean z) {
        if (this.f13687OoO0OOoO0O == z) {
            return true;
        }
        this.f13687OoO0OOoO0O = z;
        ImageView imageView = this.f13663O0OOoO0OOo;
        if (z) {
            this.f13662O0O0oO0O0o.setText(this.f13688OoO0oOoO0o);
            imageView.setVisibility(8);
            return true;
        }
        this.f13662O0O0oO0O0o.setText(this.f13682Oo00oOo00o);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo12147oOooooOooo(O00ooO00oo o00ooO00oo, boolean z) {
        super.mo12147oOooooOooo(o00ooO00oo, z);
        if (this.f13687OoO0OOoO0O) {
            return 0;
        }
        this.f13662O0O0oO0O0o.setText(z ? this.f13686Oo0oOOo0oO : this.f13689OoO0OoO0);
        return this.f13671O0oOoO0oOo;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.f13841O000oO000o == p063OO0oOO0o.oOoOoOoO.f1664O00ooO00oo) {
            super.setPrimaryColors(iArr);
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f13687OoO0OOoO0O = false;
        View.inflate(context, R$layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.f13663O0OOoO0OOo = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f13664O0Oo0O0Oo0 = imageView2;
        this.f13662O0O0oO0O0o = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlDrawableMarginRight, p078OOOoOOOo.oOoOoOoO.m1611oOoOoOoO(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f13671O0oOoO0oOo = typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlFinishDuration, this.f13671O0oOoO0oOo);
        this.f13841O000oO000o = p063OO0oOO0o.oOoOoOoO.f1667O0Oo0O0Oo0[typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f13841O000oO000o.f1670oOooOoOooO)];
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableArrow)) {
            this.f13663O0OOoO0OOo.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.f13663O0OOoO0OOo.getDrawable() == null) {
            p036O0oOO0oO.oOooOoOooO oooooooooo = new p036O0oOO0oO.oOooOoOooO();
            this.f13666O0o00O0o00 = oooooooooo;
            oooooooooo.m523oOooOoOooO(-10066330);
            this.f13663O0OOoO0OOo.setImageDrawable(this.f13666O0o00O0o00);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f13664O0Oo0O0Oo0.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.f13664O0Oo0O0Oo0.getDrawable() == null) {
            C0939oOooooOooo c0939oOooooOooo = new C0939oOooooOooo();
            this.f13667O0o0OO0o0O = c0939oOooooOooo;
            c0939oOooooOooo.m523oOooOoOooO(-10066330);
            this.f13664O0Oo0O0Oo0.setImageDrawable(this.f13667O0o0OO0o0O);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f13662O0O0oO0O0o.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlTextSizeTitle, p078OOOoOOOo.oOoOoOoO.m1611oOoOoOoO(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m12145O0o0OO0o0O(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlAccentColor)) {
            super.mo12144O0o00O0o00(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextPulling)) {
            this.f13682Oo00oOo00o = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f13675OoOO0OoOO0;
            if (str != null) {
                this.f13682Oo00oOo00o = str;
            } else {
                this.f13682Oo00oOo00o = context.getString(R$string.srl_footer_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRelease)) {
            this.f13683Oo0OOOo0OO = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f13678OoOoOoOo;
            if (str2 != null) {
                this.f13683Oo0OOOo0OO = str2;
            } else {
                this.f13683Oo0OOOo0OO = context.getString(R$string.srl_footer_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextLoading)) {
            this.f13684Oo0OoOo0Oo = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f13676OoOoOOoOoO;
            if (str3 != null) {
                this.f13684Oo0OoOo0Oo = str3;
            } else {
                this.f13684Oo0OoOo0Oo = context.getString(R$string.srl_footer_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f13685Oo0o0Oo0o0 = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f13677OoOooOoOoo;
            if (str4 != null) {
                this.f13685Oo0o0Oo0o0 = str4;
            } else {
                this.f13685Oo0o0Oo0o0 = context.getString(R$string.srl_footer_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFinish)) {
            this.f13686Oo0oOOo0oO = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f13679Ooo00Ooo00;
            if (str5 != null) {
                this.f13686Oo0oOOo0oO = str5;
            } else {
                this.f13686Oo0oOOo0oO = context.getString(R$string.srl_footer_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFailed)) {
            this.f13689OoO0OoO0 = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f13680Ooo0OOoo0O;
            if (str6 != null) {
                this.f13689OoO0OoO0 = str6;
            } else {
                this.f13689OoO0OoO0 = context.getString(R$string.srl_footer_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextNothing)) {
            this.f13688OoO0oOoO0o = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f13681Ooo0oOoo0o;
            if (str7 != null) {
                this.f13688OoO0oOoO0o = str7;
            } else {
                this.f13688OoO0oOoO0o = context.getString(R$string.srl_footer_nothing);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f13662O0O0oO0O0o.setText(isInEditMode() ? this.f13684Oo0OoOo0Oo : this.f13682Oo00oOo00o);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }
}
