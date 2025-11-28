package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.header.classics.R$id;
import com.scwang.smart.refresh.header.classics.R$layout;
import com.scwang.smart.refresh.header.classics.R$string;
import com.scwang.smart.refresh.header.classics.R$styleable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p029O0o0O0o0.C0939oOooooOooo;
import p063OO0oOO0o.EnumC1055oOooooOooo;
import p078OOOoOOOo.oOoOoOoO;
import p192o00o00.O00ooO00oo;
import p192o00o00.oOOoooOOoo;

/* loaded from: classes6.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements oOOoooOOoo {

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String f13700Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public Date f13701Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public TextView f13702Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public SharedPreferences f13703Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public DateFormat f13704Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public String f13705OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public String f13706OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public boolean f13707OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public String f13708OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public String f13709OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public String f13710OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public String f13711OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public String f13712Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public String f13713Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public static final int f13691Ooo0oOoo0o = R$id.srl_classics_update;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static String f13692OooOoOooOo = null;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public static String f13693Oooo0Oooo0 = null;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static String f13696OoooOooo = null;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public static String f13695OooooOoooo = null;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static String f13694OoooOOoooO = null;

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public static String f13697o0000o0000 = null;

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public static String f13699o000o000 = null;

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public static String f13698o000Oo000O = null;

    /* renamed from: com.scwang.smart.refresh.header.ClassicsHeader$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f13714oOooOoOooO;

        static {
            int[] iArr = new int[EnumC1055oOooooOooo.values().length];
            f13714oOooOoOooO = iArr;
            try {
                iArr[EnumC1055oOooooOooo.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13714oOooOoOooO[EnumC1055oOooooOooo.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13714oOooOoOooO[EnumC1055oOooooOooo.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13714oOooOoOooO[EnumC1055oOooooOooo.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13714oOooOoOooO[EnumC1055oOooooOooo.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13714oOooOoOooO[EnumC1055oOooooOooo.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13714oOooOoOooO[EnumC1055oOooooOooo.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, p102Oo00Oo00.O000oO000o
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo2173O0OOoO0OOo(O00ooO00oo o00ooO00oo, EnumC1055oOooooOooo enumC1055oOooooOooo, EnumC1055oOooooOooo enumC1055oOooooOooo2) {
        ImageView imageView = this.f13663O0OOoO0OOo;
        TextView textView = this.f13702Oo0OoOo0Oo;
        switch (oOooOoOooO.f13714oOooOoOooO[enumC1055oOooooOooo2.ordinal()]) {
            case 1:
                textView.setVisibility(this.f13707OoO0OoO0 ? 0 : 8);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.f13662O0O0oO0O0o.setText(this.f13705OoO0OOoO0O);
                imageView.setVisibility(8);
                return;
            case 5:
                this.f13662O0O0oO0O0o.setText(this.f13711OoOoOoOo);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.f13662O0O0oO0O0o.setText(this.f13713Ooo0OOoo0O);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                textView.setVisibility(this.f13707OoO0OoO0 ? 4 : 8);
                this.f13662O0O0oO0O0o.setText(this.f13708OoOO0OoOO0);
                return;
            default:
                return;
        }
        this.f13662O0O0oO0O0o.setText(this.f13706OoO0oOoO0o);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ClassicsHeader mo12144O0o00O0o00(int i) {
        this.f13702Oo0OoOo0Oo.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.mo12144O0o00O0o00(i);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public ClassicsHeader m12150O0oO0O0oO0(Date date) {
        this.f13701Oo0OOOo0OO = date;
        this.f13704Oo0oOOo0oO.setCalendar(Calendar.getInstance(TimeZone.getDefault(), Locale.getDefault()));
        this.f13702Oo0OoOo0Oo.setText(this.f13704Oo0oOOo0oO.format(date));
        if (this.f13703Oo0o0Oo0o0 != null && !isInEditMode()) {
            this.f13703Oo0o0Oo0o0.edit().putLong(this.f13700Oo00oOo00o, date.getTime()).apply();
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, p192o00o00.InterfaceC6331oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo12147oOooooOooo(O00ooO00oo o00ooO00oo, boolean z) {
        if (z) {
            this.f13662O0O0oO0O0o.setText(this.f13709OoOoOOoOoO);
            if (this.f13701Oo0OOOo0OO != null) {
                m12150O0oO0O0oO0(new Date());
            }
        } else {
            this.f13662O0O0oO0O0o.setText(this.f13710OoOooOoOoo);
        }
        return super.mo12147oOooooOooo(o00ooO00oo, z);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f13700Oo00oOo00o = "LAST_UPDATE_TIME";
        this.f13707OoO0OoO0 = true;
        View.inflate(context, R$layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.f13663O0OOoO0OOo = imageView;
        TextView textView = (TextView) findViewById(R$id.srl_classics_update);
        this.f13702Oo0OoOo0Oo = textView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f13664O0Oo0O0Oo0 = imageView2;
        this.f13662O0O0oO0O0o = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextTimeMarginTop, oOoOoOoO.m1611oOoOoOoO(0.0f));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlDrawableMarginRight, oOoOoOoO.m1611oOoOoOoO(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f13671O0oOoO0oOo = typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlFinishDuration, this.f13671O0oOoO0oOo);
        this.f13707OoO0OoO0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ClassicsHeader_srlEnableLastTime, this.f13707OoO0OoO0);
        this.f13841O000oO000o = p063OO0oOO0o.oOoOoOoO.f1667O0Oo0O0Oo0[typedArrayObtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.f13841O000oO000o.f1670oOooOoOooO)];
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableArrow)) {
            this.f13663O0OOoO0OOo.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.f13663O0OOoO0OOo.getDrawable() == null) {
            p036O0oOO0oO.oOooOoOooO oooooooooo = new p036O0oOO0oO.oOooOoOooO();
            this.f13666O0o00O0o00 = oooooooooo;
            oooooooooo.m523oOooOoOooO(-10066330);
            this.f13663O0OOoO0OOo.setImageDrawable(this.f13666O0o00O0o00);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f13664O0Oo0O0Oo0.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.f13664O0Oo0O0Oo0.getDrawable() == null) {
            C0939oOooooOooo c0939oOooooOooo = new C0939oOooooOooo();
            this.f13667O0o0OO0o0O = c0939oOooooOooo;
            c0939oOooooOooo.m523oOooOoOooO(-10066330);
            this.f13664O0Oo0O0Oo0.setImageDrawable(this.f13667O0o0OO0o0O);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.f13662O0O0oO0O0o.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTitle, oOoOoOoO.m1611oOoOoOoO(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTime)) {
            this.f13702Oo0OoOo0Oo.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTime, oOoOoOoO.m1611oOoOoOoO(12.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlPrimaryColor)) {
            super.m12145O0o0OO0o0O(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlAccentColor)) {
            mo12144O0o00O0o00(typedArrayObtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextPulling)) {
            this.f13706OoO0oOoO0o = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = f13692OooOoOooOo;
            if (str != null) {
                this.f13706OoO0oOoO0o = str;
            } else {
                this.f13706OoO0oOoO0o = context.getString(R$string.srl_header_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextLoading)) {
            this.f13708OoOO0OoOO0 = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = f13696OoooOooo;
            if (str2 != null) {
                this.f13708OoOO0OoOO0 = str2;
            } else {
                this.f13708OoOO0OoOO0 = context.getString(R$string.srl_header_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRelease)) {
            this.f13711OoOoOoOo = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = f13695OooooOoooo;
            if (str3 != null) {
                this.f13711OoOoOoOo = str3;
            } else {
                this.f13711OoOoOoOo = context.getString(R$string.srl_header_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFinish)) {
            this.f13709OoOoOOoOoO = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = f13694OoooOOoooO;
            if (str4 != null) {
                this.f13709OoOoOOoOoO = str4;
            } else {
                this.f13709OoOoOOoOoO = context.getString(R$string.srl_header_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFailed)) {
            this.f13710OoOooOoOoo = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = f13697o0000o0000;
            if (str5 != null) {
                this.f13710OoOooOoOoo = str5;
            } else {
                this.f13710OoOooOoOoo = context.getString(R$string.srl_header_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSecondary)) {
            this.f13713Ooo0OOoo0O = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f13698o000Oo000O;
            if (str6 != null) {
                this.f13713Ooo0OOoo0O = str6;
            } else {
                this.f13713Ooo0OOoo0O = context.getString(R$string.srl_header_secondary);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRefreshing)) {
            this.f13705OoO0OOoO0O = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f13693Oooo0Oooo0;
            if (str7 != null) {
                this.f13705OoO0OOoO0O = str7;
            } else {
                this.f13705OoO0OOoO0O = context.getString(R$string.srl_header_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextUpdate)) {
            this.f13712Ooo00Ooo00 = typedArrayObtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f13699o000o000;
            if (str8 != null) {
                this.f13712Ooo00Ooo00 = str8;
            } else {
                this.f13712Ooo00Ooo00 = context.getString(R$string.srl_header_update);
            }
        }
        this.f13704Oo0oOOo0oO = new SimpleDateFormat(this.f13712Ooo00Ooo00, Locale.getDefault());
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f13707OoO0OoO0 ? 0 : 8);
        this.f13662O0O0oO0O0o.setText(isInEditMode() ? this.f13705OoO0OOoO0O : this.f13706OoO0oOoO0o);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && ((FragmentActivity) context).getSupportFragmentManager().getFragments().size() > 0) {
                m12150O0oO0O0oO0(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f13700Oo00oOo00o += context.getClass().getName();
        this.f13703Oo0o0Oo0o0 = context.getSharedPreferences("ClassicsHeader", 0);
        m12150O0oO0O0oO0(new Date(this.f13703Oo0o0Oo0o0.getLong(this.f13700Oo00oOo00o, System.currentTimeMillis())));
    }
}
