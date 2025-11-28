package com.shortreel.base.util.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$styleable;

/* loaded from: classes6.dex */
public class BubbleLayout extends ConstraintLayout {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Path f13922O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOooOoOooO f13923O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f13924O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f13925O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f13926O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f13927O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f13928O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f13929O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f13930O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public int f13931O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f13932O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f13933O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public EnumC5487oOooooOooo f13934O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int f13935O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f13936O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f13937OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int f13938OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f13939OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int f13940Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public int[] f13941Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public int f13942Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public int f13943Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public int f13944Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public int f13945OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public int f13946OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public int f13947OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public int f13948OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public Region f13949OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public int f13950OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public int f13951OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public Bitmap f13952Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public RectF f13953Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public Rect f13954Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public Paint f13955OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public Paint f13956Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public Paint f13957OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public int f13958OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public int f13959OoooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Paint f13960oOOoooOOoo;

    /* renamed from: com.shortreel.base.util.view.BubbleLayout$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
    }

    /* renamed from: com.shortreel.base.util.view.BubbleLayout$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        LEFT(1),
        TOP(2),
        RIGHT(3),
        BOTTOM(4);

        int value;

        oOooOoOooO(int i) {
            this.value = i;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static oOooOoOooO m12335oOooooOooo(int i) {
            return i != 1 ? i != 2 ? i != 3 ? BOTTOM : RIGHT : TOP : LEFT;
        }
    }

    /* renamed from: com.shortreel.base.util.view.BubbleLayout$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC5487oOooooOooo {
        LEFT(0),
        TOP(1),
        RIGHT(2),
        BOTTOM(3),
        CENTER(4);

        int value;

        EnumC5487oOooooOooo(int i) {
            this.value = i;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static EnumC5487oOooooOooo m12337oOooooOooo(int i) {
            return i != 0 ? i != 1 ? i != 2 ? (i == 3 || i != 4) ? BOTTOM : CENTER : RIGHT : TOP : LEFT;
        }
    }

    public BubbleLayout(Context context) {
        this(context, null);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m12331O000oO000o() {
        int i = this.f13924O0O0oO0O0o + this.f13935O0oooO0ooo;
        int iOrdinal = this.f13923O00ooO00oo.ordinal();
        if (iOrdinal == 0) {
            setPadding(this.f13933O0oOoO0oOo + i, i, this.f13937OOOoOOOo + i, this.f13938OOo0OOo0 + i);
            return;
        }
        if (iOrdinal == 1) {
            setPadding(i, this.f13933O0oOoO0oOo + i, this.f13937OOOoOOOo + i, this.f13938OOo0OOo0 + i);
        } else if (iOrdinal == 2) {
            setPadding(i, i, this.f13933O0oOoO0oOo + i + this.f13937OOOoOOOo, this.f13938OOo0OOo0 + i);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            setPadding(i, i, this.f13937OOOoOOOo + i, this.f13933O0oOoO0oOo + i + this.f13938OOo0OOo0);
        }
    }

    public int getArrowDownLeftRadius() {
        return this.f13948OoOO0OoOO0;
    }

    public int getArrowDownRightRadius() {
        return this.f13951OoOoOoOo;
    }

    public int getArrowTopLeftRadius() {
        return this.f13946OoO0oOoO0o;
    }

    public int getArrowTopRightRadius() {
        return this.f13945OoO0OOoO0O;
    }

    public int getBubbleColor() {
        return this.f13940Oo00oOo00o;
    }

    public int getBubbleRadius() {
        return this.f13939OOoOOOoO;
    }

    public int getLDR() {
        int i = this.f13947OoO0OoO0;
        return i == -1 ? this.f13939OOoOOOoO : i;
    }

    public int getLTR() {
        int i = this.f13942Oo0OoOo0Oo;
        return i == -1 ? this.f13939OOoOOOoO : i;
    }

    public oOooOoOooO getLook() {
        return this.f13923O00ooO00oo;
    }

    public int getLookLength() {
        return this.f13933O0oOoO0oOo;
    }

    public int getLookPosition() {
        return this.f13931O0oO0O0oO0;
    }

    public int getLookWidth() {
        return this.f13932O0oOOO0oOO;
    }

    public Paint getPaint() {
        return this.f13960oOOoooOOoo;
    }

    public Path getPath() {
        return this.f13922O000oO000o;
    }

    public int getRDR() {
        int i = this.f13944Oo0oOOo0oO;
        return i == -1 ? this.f13939OOoOOOoO : i;
    }

    public int getRTR() {
        int i = this.f13943Oo0o0Oo0o0;
        return i == -1 ? this.f13939OOoOOOoO : i;
    }

    public int getShadowColor() {
        return this.f13936O0ooO0oo;
    }

    public int getShadowRadius() {
        return this.f13935O0oooO0ooo;
    }

    public int getShadowX() {
        return this.f13937OOOoOOOo;
    }

    public int getShadowY() {
        return this.f13938OOo0OOo0;
    }

    @Override // android.view.View
    public void invalidate() {
        m12332oOOoooOOoo();
        super.invalidate();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m12332oOOoooOOoo() {
        oOooOoOooO oooooooooo;
        int i;
        this.f13960oOOoooOOoo.setShadowLayer(this.f13935O0oooO0ooo, this.f13937OOOoOOOo, this.f13938OOo0OOo0, this.f13936O0ooO0oo);
        this.f13957OoooOOoooO.setColor(this.f13959OoooOooo);
        this.f13957OoooOOoooO.setStrokeWidth(this.f13958OooooOoooo);
        this.f13957OoooOOoooO.setStyle(Paint.Style.STROKE);
        int i2 = this.f13935O0oooO0ooo;
        int i3 = this.f13937OOOoOOOo;
        int i4 = 0;
        int i5 = (i3 < 0 ? -i3 : 0) + i2;
        oOooOoOooO oooooooooo2 = this.f13923O00ooO00oo;
        this.f13927O0OooO0Ooo = i5 + (oooooooooo2 == oOooOoOooO.LEFT ? this.f13933O0oOoO0oOo : 0);
        int i6 = this.f13938OOo0OOo0;
        int i7 = (i6 < 0 ? -i6 : 0) + i2;
        oOooOoOooO oooooooooo3 = oOooOoOooO.TOP;
        this.f13928O0o00O0o00 = i7 + (oooooooooo2 == oooooooooo3 ? this.f13933O0oOoO0oOo : 0);
        this.f13929O0o0OO0o0O = ((this.f13925O0OOoO0OOo - i2) + (i3 > 0 ? -i3 : 0)) - (oooooooooo2 == oOooOoOooO.RIGHT ? this.f13933O0oOoO0oOo : 0);
        int i8 = (this.f13926O0Oo0O0Oo0 - i2) + (i6 > 0 ? -i6 : 0);
        oOooOoOooO oooooooooo4 = oOooOoOooO.BOTTOM;
        this.f13930O0o0oO0o0o = i8 - (oooooooooo2 == oooooooooo4 ? this.f13933O0oOoO0oOo : 0);
        int i9 = this.f13940Oo00oOo00o;
        if (i9 != 0 && this.f13941Oo0OOOo0OO == null) {
            this.f13960oOOoooOOoo.setColor(i9);
            this.f13960oOOoooOOoo.setShader(null);
        } else if (i9 == 0 && this.f13941Oo0OOOo0OO != null) {
            this.f13960oOOoooOOoo.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, this.f13941Oo0OOOo0OO, (float[]) null, Shader.TileMode.CLAMP));
        }
        this.f13922O000oO000o.reset();
        int i10 = this.f13931O0oO0O0oO0;
        int i11 = this.f13933O0oOoO0oOo + i10;
        int i12 = this.f13930O0o0oO0o0o;
        if (i11 > i12) {
            i10 = i12 - this.f13932O0oOOO0oOO;
        }
        EnumC5487oOooooOooo enumC5487oOooooOooo = this.f13934O0oo0O0oo0;
        EnumC5487oOooooOooo enumC5487oOooooOooo2 = EnumC5487oOooooOooo.CENTER;
        if (enumC5487oOooooOooo == enumC5487oOooooOooo2) {
            i10 = (i12 - this.f13928O0o00O0o00) / 2;
        }
        int iMax = Math.max(i10, this.f13935O0oooO0ooo);
        EnumC5487oOooooOooo enumC5487oOooooOooo3 = this.f13934O0oo0O0oo0;
        if (enumC5487oOooooOooo3 == EnumC5487oOooooOooo.LEFT) {
            i = this.f13931O0oO0O0oO0;
            int i13 = this.f13933O0oOoO0oOo + i;
            int i14 = this.f13929O0o0OO0o0O;
            i4 = i13 > i14 ? i14 - this.f13932O0oOOO0oOO : i;
        } else if (enumC5487oOooooOooo3 == EnumC5487oOooooOooo.RIGHT) {
            int i15 = this.f13929O0o0OO0o0O;
            i4 = i15 - this.f13931O0oO0O0oO0;
            if (this.f13933O0oOoO0oOo + i4 > i15) {
                i = i15 - this.f13932O0oOOO0oOO;
            }
        } else if (enumC5487oOooooOooo3 == enumC5487oOooooOooo2 && ((oooooooooo = this.f13923O00ooO00oo) == oooooooooo3 || oooooooooo == oooooooooo4)) {
            i4 = (this.f13929O0o0OO0o0O - this.f13927O0OooO0Ooo) / 2;
        }
        int iMax2 = Math.max(i4, this.f13935O0oooO0ooo);
        int iOrdinal = this.f13923O00ooO00oo.ordinal();
        if (iOrdinal == 0) {
            if (iMax >= getLTR() + this.f13951OoOoOoOo) {
                this.f13922O000oO000o.moveTo(this.f13927O0OooO0Ooo, iMax - r2);
                Path path = this.f13922O000oO000o;
                int i16 = this.f13951OoOoOoOo;
                int i17 = this.f13933O0oOoO0oOo;
                int i18 = this.f13932O0oOOO0oOO;
                path.rCubicTo(0.0f, i16, -i17, i16 + ((i18 / 2.0f) - this.f13945OoO0OOoO0O), -i17, (i18 / 2.0f) + i16);
            } else {
                this.f13922O000oO000o.moveTo(this.f13927O0OooO0Ooo - this.f13933O0oOoO0oOo, iMax + (this.f13932O0oOOO0oOO / 2.0f));
            }
            int i19 = this.f13932O0oOOO0oOO + iMax;
            int ldr = this.f13930O0o0oO0o0o - getLDR();
            int i20 = this.f13948OoOO0OoOO0;
            if (i19 < ldr - i20) {
                Path path2 = this.f13922O000oO000o;
                float f = this.f13946OoO0oOoO0o;
                int i21 = this.f13933O0oOoO0oOo;
                int i22 = this.f13932O0oOOO0oOO;
                path2.rCubicTo(0.0f, f, i21, i22 / 2.0f, i21, (i22 / 2.0f) + i20);
                this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo, this.f13930O0o0oO0o0o - getLDR());
            }
            this.f13922O000oO000o.quadTo(this.f13927O0OooO0Ooo, this.f13930O0o0oO0o0o, r2 + getLDR(), this.f13930O0o0oO0o0o);
            this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O - getRDR(), this.f13930O0o0oO0o0o);
            Path path3 = this.f13922O000oO000o;
            int i23 = this.f13929O0o0OO0o0O;
            path3.quadTo(i23, this.f13930O0o0oO0o0o, i23, r5 - getRDR());
            this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O, this.f13928O0o00O0o00 + getRTR());
            this.f13922O000oO000o.quadTo(this.f13929O0o0OO0o0O, this.f13928O0o00O0o00, r2 - getRTR(), this.f13928O0o00O0o00);
            this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo + getLTR(), this.f13928O0o00O0o00);
            if (iMax >= getLTR() + this.f13951OoOoOoOo) {
                Path path4 = this.f13922O000oO000o;
                int i24 = this.f13927O0OooO0Ooo;
                path4.quadTo(i24, this.f13928O0o00O0o00, i24, r3 + getLTR());
            } else {
                this.f13922O000oO000o.quadTo(this.f13927O0OooO0Ooo, this.f13928O0o00O0o00, r2 - this.f13933O0oOoO0oOo, iMax + (this.f13932O0oOOO0oOO / 2.0f));
            }
        } else if (iOrdinal == 1) {
            if (iMax2 >= getLTR() + this.f13948OoOO0OoOO0) {
                this.f13922O000oO000o.moveTo(iMax2 - r2, this.f13928O0o00O0o00);
                Path path5 = this.f13922O000oO000o;
                int i25 = this.f13948OoOO0OoOO0;
                int i26 = this.f13932O0oOOO0oOO;
                int i27 = this.f13933O0oOoO0oOo;
                path5.rCubicTo(i25, 0.0f, ((i26 / 2.0f) - this.f13946OoO0oOoO0o) + i25, -i27, (i26 / 2.0f) + i25, -i27);
            } else {
                this.f13922O000oO000o.moveTo(iMax2 + (this.f13932O0oOOO0oOO / 2.0f), this.f13928O0o00O0o00 - this.f13933O0oOoO0oOo);
            }
            int i28 = this.f13932O0oOOO0oOO + iMax2;
            int rtr = this.f13929O0o0OO0o0O - getRTR();
            int i29 = this.f13951OoOoOoOo;
            if (i28 < rtr - i29) {
                Path path6 = this.f13922O000oO000o;
                float f2 = this.f13945OoO0OOoO0O;
                int i30 = this.f13932O0oOOO0oOO;
                int i31 = this.f13933O0oOoO0oOo;
                path6.rCubicTo(f2, 0.0f, i30 / 2.0f, i31, (i30 / 2.0f) + i29, i31);
                this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O - getRTR(), this.f13928O0o00O0o00);
            }
            Path path7 = this.f13922O000oO000o;
            int i32 = this.f13929O0o0OO0o0O;
            path7.quadTo(i32, this.f13928O0o00O0o00, i32, r5 + getRTR());
            this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O, this.f13930O0o0oO0o0o - getRDR());
            this.f13922O000oO000o.quadTo(this.f13929O0o0OO0o0O, this.f13930O0o0oO0o0o, r2 - getRDR(), this.f13930O0o0oO0o0o);
            this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo + getLDR(), this.f13930O0o0oO0o0o);
            Path path8 = this.f13922O000oO000o;
            int i33 = this.f13927O0OooO0Ooo;
            path8.quadTo(i33, this.f13930O0o0oO0o0o, i33, r5 - getLDR());
            this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo, this.f13928O0o00O0o00 + getLTR());
            if (iMax2 >= getLTR() + this.f13948OoOO0OoOO0) {
                this.f13922O000oO000o.quadTo(this.f13927O0OooO0Ooo, this.f13928O0o00O0o00, r1 + getLTR(), this.f13928O0o00O0o00);
            } else {
                this.f13922O000oO000o.quadTo(this.f13927O0OooO0Ooo, this.f13928O0o00O0o00, iMax2 + (this.f13932O0oOOO0oOO / 2.0f), r4 - this.f13933O0oOoO0oOo);
            }
        } else if (iOrdinal == 2) {
            if (iMax >= getRTR() + this.f13948OoOO0OoOO0) {
                this.f13922O000oO000o.moveTo(this.f13929O0o0OO0o0O, iMax - r2);
                Path path9 = this.f13922O000oO000o;
                int i34 = this.f13948OoOO0OoOO0;
                int i35 = this.f13933O0oOoO0oOo;
                int i36 = this.f13932O0oOOO0oOO;
                path9.rCubicTo(0.0f, i34, i35, i34 + ((i36 / 2.0f) - this.f13946OoO0oOoO0o), i35, (i36 / 2.0f) + i34);
            } else {
                this.f13922O000oO000o.moveTo(this.f13929O0o0OO0o0O + this.f13933O0oOoO0oOo, iMax + (this.f13932O0oOOO0oOO / 2.0f));
            }
            int i37 = this.f13932O0oOOO0oOO + iMax;
            int rdr = this.f13930O0o0oO0o0o - getRDR();
            int i38 = this.f13951OoOoOoOo;
            if (i37 < rdr - i38) {
                Path path10 = this.f13922O000oO000o;
                float f3 = this.f13945OoO0OOoO0O;
                int i39 = this.f13933O0oOoO0oOo;
                int i40 = this.f13932O0oOOO0oOO;
                path10.rCubicTo(0.0f, f3, -i39, i40 / 2.0f, -i39, (i40 / 2.0f) + i38);
                this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O, this.f13930O0o0oO0o0o - getRDR());
            }
            this.f13922O000oO000o.quadTo(this.f13929O0o0OO0o0O, this.f13930O0o0oO0o0o, r2 - getRDR(), this.f13930O0o0oO0o0o);
            this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo + getLDR(), this.f13930O0o0oO0o0o);
            Path path11 = this.f13922O000oO000o;
            int i41 = this.f13927O0OooO0Ooo;
            path11.quadTo(i41, this.f13930O0o0oO0o0o, i41, r5 - getLDR());
            this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo, this.f13928O0o00O0o00 + getLTR());
            this.f13922O000oO000o.quadTo(this.f13927O0OooO0Ooo, this.f13928O0o00O0o00, r2 + getLTR(), this.f13928O0o00O0o00);
            this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O - getRTR(), this.f13928O0o00O0o00);
            if (iMax >= getRTR() + this.f13948OoOO0OoOO0) {
                Path path12 = this.f13922O000oO000o;
                int i42 = this.f13929O0o0OO0o0O;
                path12.quadTo(i42, this.f13928O0o00O0o00, i42, r3 + getRTR());
            } else {
                this.f13922O000oO000o.quadTo(this.f13929O0o0OO0o0O, this.f13928O0o00O0o00, r2 + this.f13933O0oOoO0oOo, iMax + (this.f13932O0oOOO0oOO / 2.0f));
            }
        } else if (iOrdinal == 3) {
            if (iMax2 >= getLDR() + this.f13951OoOoOoOo) {
                this.f13922O000oO000o.moveTo(iMax2 - r2, this.f13930O0o0oO0o0o);
                Path path13 = this.f13922O000oO000o;
                int i43 = this.f13951OoOoOoOo;
                int i44 = this.f13932O0oOOO0oOO;
                int i45 = this.f13933O0oOoO0oOo;
                path13.rCubicTo(i43, 0.0f, ((i44 / 2.0f) - this.f13945OoO0OOoO0O) + i43, i45, (i44 / 2.0f) + i43, i45);
            } else {
                this.f13922O000oO000o.moveTo(iMax2 + (this.f13932O0oOOO0oOO / 2.0f), this.f13930O0o0oO0o0o + this.f13933O0oOoO0oOo);
            }
            int i46 = this.f13932O0oOOO0oOO + iMax2;
            int rdr2 = this.f13929O0o0OO0o0O - getRDR();
            int i47 = this.f13948OoOO0OoOO0;
            if (i46 < rdr2 - i47) {
                Path path14 = this.f13922O000oO000o;
                float f4 = this.f13946OoO0oOoO0o;
                int i48 = this.f13932O0oOOO0oOO;
                int i49 = this.f13933O0oOoO0oOo;
                path14.rCubicTo(f4, 0.0f, i48 / 2.0f, -i49, (i48 / 2.0f) + i47, -i49);
                this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O - getRDR(), this.f13930O0o0oO0o0o);
            }
            Path path15 = this.f13922O000oO000o;
            int i50 = this.f13929O0o0OO0o0O;
            path15.quadTo(i50, this.f13930O0o0oO0o0o, i50, r5 - getRDR());
            this.f13922O000oO000o.lineTo(this.f13929O0o0OO0o0O, this.f13928O0o00O0o00 + getRTR());
            this.f13922O000oO000o.quadTo(this.f13929O0o0OO0o0O, this.f13928O0o00O0o00, r2 - getRTR(), this.f13928O0o00O0o00);
            this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo + getLTR(), this.f13928O0o00O0o00);
            Path path16 = this.f13922O000oO000o;
            int i51 = this.f13927O0OooO0Ooo;
            path16.quadTo(i51, this.f13928O0o00O0o00, i51, r5 + getLTR());
            this.f13922O000oO000o.lineTo(this.f13927O0OooO0Ooo, this.f13930O0o0oO0o0o - getLDR());
            if (iMax2 >= getLDR() + this.f13951OoOoOoOo) {
                this.f13922O000oO000o.quadTo(this.f13927O0OooO0Ooo, this.f13930O0o0oO0o0o, r1 + getLDR(), this.f13930O0o0oO0o0o);
            } else {
                this.f13922O000oO000o.quadTo(this.f13927O0OooO0Ooo, this.f13930O0o0oO0o0o, iMax2 + (this.f13932O0oOOO0oOO / 2.0f), r4 + this.f13933O0oOoO0oOo);
            }
        }
        this.f13922O000oO000o.close();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m12333oOoOoOoO(TypedArray typedArray) {
        this.f13923O00ooO00oo = oOooOoOooO.m12335oOooooOooo(typedArray.getInt(R$styleable.BubbleLayout_lookAt, oOooOoOooO.BOTTOM.value));
        this.f13931O0oO0O0oO0 = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_lookPosition, 0);
        this.f13934O0oo0O0oo0 = EnumC5487oOooooOooo.m12337oOooooOooo(typedArray.getInt(R$styleable.BubbleLayout_lookGravity, EnumC5487oOooooOooo.LEFT.value));
        this.f13932O0oOOO0oOO = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_lookWidth, PhoneUtils.m12278oOooooOooo(getContext(), 13.0f));
        this.f13933O0oOoO0oOo = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_lookLength, PhoneUtils.m12278oOooooOooo(getContext(), 12.0f));
        this.f13935O0oooO0ooo = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_shadowRadius, PhoneUtils.m12278oOooooOooo(getContext(), 3.3f));
        this.f13937OOOoOOOo = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_shadowX, PhoneUtils.m12278oOooooOooo(getContext(), 1.0f));
        this.f13938OOo0OOo0 = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_shadowY, PhoneUtils.m12278oOooooOooo(getContext(), 1.0f));
        this.f13939OOoOOOoO = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleRadius, PhoneUtils.m12278oOooooOooo(getContext(), 8.0f));
        this.f13942Oo0OoOo0Oo = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleLeftTopRadius, -1);
        this.f13943Oo0o0Oo0o0 = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleRightTopRadius, -1);
        this.f13944Oo0oOOo0oO = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleRightDownRadius, -1);
        this.f13947OoO0OoO0 = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleLeftDownRadius, -1);
        this.f13946OoO0oOoO0o = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleArrowTopLeftRadius, PhoneUtils.m12278oOooooOooo(getContext(), 3.0f));
        this.f13945OoO0OOoO0O = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleArrowTopRightRadius, PhoneUtils.m12278oOooooOooo(getContext(), 3.0f));
        this.f13948OoOO0OoOO0 = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleArrowDownLeftRadius, PhoneUtils.m12278oOooooOooo(getContext(), 6.0f));
        this.f13951OoOoOoOo = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleArrowDownRightRadius, PhoneUtils.m12278oOooooOooo(getContext(), 6.0f));
        this.f13924O0O0oO0O0o = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubblePadding, PhoneUtils.m12278oOooooOooo(getContext(), 8.0f));
        this.f13936O0ooO0oo = typedArray.getColor(R$styleable.BubbleLayout_shadowColor, -7829368);
        this.f13940Oo00oOo00o = typedArray.getColor(R$styleable.BubbleLayout_bubbleColor, -1);
        this.f13941Oo0OOOo0OO = null;
        String string = typedArray.getString(R$styleable.BubbleLayout_bubbleColorList);
        if (!TextUtils.isEmpty(string)) {
            if (string.contains(",")) {
                String[] strArrSplit = string.split(",");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    this.f13940Oo00oOo00o = 0;
                    this.f13941Oo0OOOo0OO = new int[strArrSplit.length];
                    for (int i = 0; i < strArrSplit.length; i++) {
                        this.f13941Oo0OOOo0OO[i] = Color.parseColor(String.format("#%s", strArrSplit[i]));
                    }
                }
            } else {
                this.f13940Oo00oOo00o = Color.parseColor("#" + string);
            }
        }
        int resourceId = typedArray.getResourceId(R$styleable.BubbleLayout_bubbleBgRes, -1);
        this.f13950OoOooOoOoo = resourceId;
        if (resourceId != -1) {
            this.f13952Ooo00Ooo00 = BitmapFactory.decodeResource(getResources(), this.f13950OoOooOoOoo);
        }
        this.f13959OoooOooo = typedArray.getColor(R$styleable.BubbleLayout_bubbleBorderColor, ViewCompat.MEASURED_STATE_MASK);
        this.f13958OooooOoooo = typedArray.getDimensionPixelOffset(R$styleable.BubbleLayout_bubbleBorderSize, 0);
        typedArray.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f13922O000oO000o, this.f13960oOOoooOOoo);
        if (this.f13952Ooo00Ooo00 != null) {
            this.f13922O000oO000o.computeBounds(this.f13953Ooo0OOoo0O, true);
            int iSaveLayer = canvas.saveLayer(this.f13953Ooo0OOoo0O, null, 31);
            canvas.drawPath(this.f13922O000oO000o, this.f13956Oooo0Oooo0);
            float fWidth = this.f13953Ooo0OOoo0O.width() / this.f13953Ooo0OOoo0O.height();
            if (fWidth > (this.f13952Ooo00Ooo00.getWidth() * 1.0f) / this.f13952Ooo00Ooo00.getHeight()) {
                int height = (int) ((this.f13952Ooo00Ooo00.getHeight() - (this.f13952Ooo00Ooo00.getWidth() / fWidth)) / 2.0f);
                this.f13954Ooo0oOoo0o.set(0, height, this.f13952Ooo00Ooo00.getWidth(), ((int) (this.f13952Ooo00Ooo00.getWidth() / fWidth)) + height);
            } else {
                int width = (int) ((this.f13952Ooo00Ooo00.getWidth() - (this.f13952Ooo00Ooo00.getHeight() * fWidth)) / 2.0f);
                this.f13954Ooo0oOoo0o.set(width, 0, ((int) (this.f13952Ooo00Ooo00.getHeight() * fWidth)) + width, this.f13952Ooo00Ooo00.getHeight());
            }
            canvas.drawBitmap(this.f13952Ooo00Ooo00, this.f13954Ooo0oOoo0o, this.f13953Ooo0OOoo0O, this.f13955OooOoOooOo);
            canvas.restoreToCount(iSaveLayer);
        }
        if (this.f13958OooooOoooo != 0) {
            canvas.drawPath(this.f13922O000oO000o, this.f13957OoooOOoooO);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f13931O0oO0O0oO0 = bundle.getInt("mLookPosition");
        this.f13932O0oOOO0oOO = bundle.getInt("mLookWidth");
        this.f13933O0oOoO0oOo = bundle.getInt("mLookLength");
        this.f13936O0ooO0oo = bundle.getInt("mShadowColor");
        this.f13935O0oooO0ooo = bundle.getInt("mShadowRadius");
        this.f13937OOOoOOOo = bundle.getInt("mShadowX");
        this.f13938OOo0OOo0 = bundle.getInt("mShadowY");
        this.f13939OOoOOOoO = bundle.getInt("mBubbleRadius");
        this.f13942Oo0OoOo0Oo = bundle.getInt("mLTR");
        this.f13943Oo0o0Oo0o0 = bundle.getInt("mRTR");
        this.f13944Oo0oOOo0oO = bundle.getInt("mRDR");
        this.f13947OoO0OoO0 = bundle.getInt("mLDR");
        this.f13924O0O0oO0O0o = bundle.getInt("mBubblePadding");
        this.f13946OoO0oOoO0o = bundle.getInt("mArrowTopLeftRadius");
        this.f13945OoO0OOoO0O = bundle.getInt("mArrowTopRightRadius");
        this.f13948OoOO0OoOO0 = bundle.getInt("mArrowDownLeftRadius");
        this.f13951OoOoOoOo = bundle.getInt("mArrowDownRightRadius");
        this.f13925O0OOoO0OOo = bundle.getInt("mWidth");
        this.f13926O0Oo0O0Oo0 = bundle.getInt("mHeight");
        this.f13927O0OooO0Ooo = bundle.getInt("mLeft");
        this.f13928O0o00O0o00 = bundle.getInt("mTop");
        this.f13929O0o0OO0o0O = bundle.getInt("mRight");
        this.f13930O0o0oO0o0o = bundle.getInt("mBottom");
        int i = bundle.getInt("mBubbleBgRes");
        this.f13950OoOooOoOoo = i;
        if (i != -1) {
            this.f13952Ooo00Ooo00 = BitmapFactory.decodeResource(getResources(), this.f13950OoOooOoOoo);
        }
        this.f13958OooooOoooo = bundle.getInt("mBubbleBorderSize");
        this.f13959OoooOooo = bundle.getInt("mBubbleBorderColor");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mLookPosition", this.f13931O0oO0O0oO0);
        bundle.putInt("mLookWidth", this.f13932O0oOOO0oOO);
        bundle.putInt("mLookLength", this.f13933O0oOoO0oOo);
        bundle.putInt("mShadowColor", this.f13936O0ooO0oo);
        bundle.putInt("mShadowRadius", this.f13935O0oooO0ooo);
        bundle.putInt("mShadowX", this.f13937OOOoOOOo);
        bundle.putInt("mShadowY", this.f13938OOo0OOo0);
        bundle.putInt("mBubbleRadius", this.f13939OOoOOOoO);
        bundle.putInt("mLTR", this.f13942Oo0OoOo0Oo);
        bundle.putInt("mRTR", this.f13943Oo0o0Oo0o0);
        bundle.putInt("mRDR", this.f13944Oo0oOOo0oO);
        bundle.putInt("mLDR", this.f13947OoO0OoO0);
        bundle.putInt("mBubblePadding", this.f13924O0O0oO0O0o);
        bundle.putInt("mArrowTopLeftRadius", this.f13946OoO0oOoO0o);
        bundle.putInt("mArrowTopRightRadius", this.f13945OoO0OOoO0O);
        bundle.putInt("mArrowDownLeftRadius", this.f13948OoOO0OoOO0);
        bundle.putInt("mArrowDownRightRadius", this.f13951OoOoOoOo);
        bundle.putInt("mWidth", this.f13925O0OOoO0OOo);
        bundle.putInt("mHeight", this.f13926O0Oo0O0Oo0);
        bundle.putInt("mLeft", this.f13927O0OooO0Ooo);
        bundle.putInt("mTop", this.f13928O0o00O0o00);
        bundle.putInt("mRight", this.f13929O0o0OO0o0O);
        bundle.putInt("mBottom", this.f13930O0o0oO0o0o);
        bundle.putInt("mBubbleBgRes", this.f13950OoOooOoOoo);
        bundle.putInt("mBubbleBorderColor", this.f13959OoooOooo);
        bundle.putInt("mBubbleBorderSize", this.f13958OooooOoooo);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f13925O0OOoO0OOo = i;
        this.f13926O0Oo0O0Oo0 = i2;
        m12332oOOoooOOoo();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            RectF rectF = new RectF();
            this.f13922O000oO000o.computeBounds(rectF, true);
            this.f13949OoOoOOoOoO.setPath(this.f13922O000oO000o, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
            this.f13949OoOoOOoOoO.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void postInvalidate() {
        m12332oOOoooOOoo();
        super.postInvalidate();
    }

    public void setArrowDownLeftRadius(int i) {
        this.f13948OoOO0OoOO0 = i;
    }

    public void setArrowDownRightRadius(int i) {
        this.f13951OoOoOoOo = i;
    }

    public void setArrowTopLeftRadius(int i) {
        this.f13946OoO0oOoO0o = i;
    }

    public void setArrowTopRightRadius(int i) {
        this.f13945OoO0OOoO0O = i;
    }

    public void setBubbleBorderColor(int i) {
        this.f13959OoooOooo = i;
    }

    public void setBubbleBorderSize(int i) {
        this.f13958OooooOoooo = i;
    }

    public void setBubbleColor(int i) {
        this.f13941Oo0OOOo0OO = null;
        this.f13940Oo00oOo00o = i;
    }

    public void setBubbleImageBg(Bitmap bitmap) {
        this.f13952Ooo00Ooo00 = bitmap;
    }

    public void setBubbleImageBgRes(int i) {
        this.f13952Ooo00Ooo00 = BitmapFactory.decodeResource(getResources(), i);
    }

    public void setBubblePadding(int i) {
        this.f13924O0O0oO0O0o = i;
    }

    public void setBubbleRadius(int i) {
        this.f13939OOoOOOoO = i;
    }

    public void setLDR(int i) {
        this.f13947OoO0OoO0 = i;
    }

    public void setLTR(int i) {
        this.f13942Oo0OoOo0Oo = i;
    }

    public void setLook(oOooOoOooO oooooooooo) {
        this.f13923O00ooO00oo = oooooooooo;
        m12331O000oO000o();
    }

    public void setLookLength(int i) {
        this.f13933O0oOoO0oOo = i;
        m12331O000oO000o();
    }

    public void setLookPosition(int i) {
        this.f13931O0oO0O0oO0 = i;
    }

    public void setLookWidth(int i) {
        this.f13932O0oOOO0oOO = i;
    }

    public void setOnClickEdgeListener(oOoOoOoO oooooooo) {
    }

    public void setRDR(int i) {
        this.f13944Oo0oOOo0oO = i;
    }

    public void setRTR(int i) {
        this.f13943Oo0o0Oo0o0 = i;
    }

    public void setShadowColor(int i) {
        this.f13936O0ooO0oo = i;
    }

    public void setShadowRadius(int i) {
        this.f13935O0oooO0ooo = i;
    }

    public void setShadowX(int i) {
        this.f13937OOOoOOOo = i;
    }

    public void setShadowY(int i) {
        this.f13938OOo0OOo0 = i;
    }

    public BubbleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13949OoOoOOoOoO = new Region();
        this.f13950OoOooOoOoo = -1;
        this.f13952Ooo00Ooo00 = null;
        this.f13953Ooo0OOoo0O = new RectF();
        this.f13954Ooo0oOoo0o = new Rect();
        this.f13955OooOoOooOo = new Paint(5);
        this.f13956Oooo0Oooo0 = new Paint(5);
        this.f13959OoooOooo = ViewCompat.MEASURED_STATE_MASK;
        this.f13958OooooOoooo = 0;
        this.f13957OoooOOoooO = new Paint(5);
        setLayerType(1, null);
        setWillNotDraw(false);
        m12333oOoOoOoO(context.obtainStyledAttributes(attributeSet, R$styleable.BubbleLayout, i, 0));
        Paint paint = new Paint(5);
        this.f13960oOOoooOOoo = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f13922O000oO000o = new Path();
        this.f13955OooOoOooOo.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        m12331O000oO000o();
    }

    public void setBubbleColor(int... iArr) {
        this.f13940Oo00oOo00o = 0;
        this.f13941Oo0OOOo0OO = iArr;
    }
}
