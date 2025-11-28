package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.oOoOoOoO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class FlexboxLayout extends ViewGroup implements oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f12082O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f12083O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f12084O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f12085O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f12086O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Drawable f12087O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Drawable f12088O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f12089O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f12090O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public int f12091O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f12092O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int[] f12093O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public SparseIntArray f12094O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public List f12095O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public oOoOoOoO f12096O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public oOoOoOoO.C4970oOooooOooo f12097OOOoOOOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f12098oOOoooOOoo;

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public View mo10203O000oO000o(int i) {
        return m10217O0ooO0oo(i);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int mo10204O00ooO00oo(View view, int i, int i2) {
        int i3;
        int i4;
        if (mo10208O0OooO0Ooo()) {
            i3 = m10216O0oooO0ooo(i, i2) ? this.f12092O0oOOO0oOO : 0;
            if ((this.f12090O0o0oO0o0o & 4) <= 0) {
                return i3;
            }
            i4 = this.f12092O0oOOO0oOO;
        } else {
            i3 = m10216O0oooO0ooo(i, i2) ? this.f12091O0oO0O0oO0 : 0;
            if ((this.f12089O0o0OO0o0O & 4) <= 0) {
                return i3;
            }
            i4 = this.f12091O0oO0O0oO0;
        }
        return i3 + i4;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int mo10205O0O0oO0O0o(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void mo10206O0OOoO0OOo(C4971oOooooOooo c4971oOooooOooo) {
        if (mo10208O0OooO0Ooo()) {
            if ((this.f12090O0o0oO0o0o & 4) > 0) {
                int i = c4971oOooooOooo.f12174O000oO000o;
                int i2 = this.f12092O0oOOO0oOO;
                c4971oOooooOooo.f12174O000oO000o = i + i2;
                c4971oOooooOooo.f12175O00ooO00oo += i2;
                return;
            }
            return;
        }
        if ((this.f12089O0o0OO0o0O & 4) > 0) {
            int i3 = c4971oOooooOooo.f12174O000oO000o;
            int i4 = this.f12091O0oO0O0oO0;
            c4971oOooooOooo.f12174O000oO000o = i3 + i4;
            c4971oOooooOooo.f12175O00ooO00oo += i4;
        }
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void mo10207O0Oo0O0Oo0(int i, View view) {
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean mo10208O0OooO0Ooo() {
        int i = this.f12098oOOoooOOoo;
        return i == 0 || i == 1;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean m10209O0o00O0o00(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (((C4971oOooooOooo) this.f12095O0oooO0ooo.get(i2)).m10396oOoOoOoO() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean m10210O0o0OO0o0O(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewM10217O0ooO0oo = m10217O0ooO0oo(i - i3);
            if (viewM10217O0ooO0oo != null && viewM10217O0ooO0oo.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m10211O0o0oO0o0o(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f12095O0oooO0ooo.size();
        for (int i = 0; i < size; i++) {
            C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12095O0oooO0ooo.get(i);
            for (int i2 = 0; i2 < c4971oOooooOooo.f12177O0OOoO0OOo; i2++) {
                int i3 = c4971oOooooOooo.f12184O0oOOO0oOO + i2;
                View viewM10217O0ooO0oo = m10217O0ooO0oo(i3);
                if (viewM10217O0ooO0oo != null && viewM10217O0ooO0oo.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM10217O0ooO0oo.getLayoutParams();
                    if (m10216O0oooO0ooo(i3, i2)) {
                        m10214O0oOoO0oOo(canvas, z ? viewM10217O0ooO0oo.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewM10217O0ooO0oo.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f12092O0oOOO0oOO, c4971oOooooOooo.f12191oOooooOooo, c4971oOooooOooo.f12176O0O0oO0O0o);
                    }
                    if (i2 == c4971oOooooOooo.f12177O0OOoO0OOo - 1 && (this.f12090O0o0oO0o0o & 4) > 0) {
                        m10214O0oOoO0oOo(canvas, z ? (viewM10217O0ooO0oo.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f12092O0oOOO0oOO : viewM10217O0ooO0oo.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, c4971oOooooOooo.f12191oOooooOooo, c4971oOooooOooo.f12176O0O0oO0O0o);
                    }
                }
            }
            if (m10218OOOoOOOo(i)) {
                m10213O0oOOO0oOO(canvas, paddingLeft, z2 ? c4971oOooooOooo.f12188oOOoooOOoo : c4971oOooooOooo.f12191oOooooOooo - this.f12091O0oO0O0oO0, iMax);
            }
            if (m10219OOo0OOo0(i) && (this.f12089O0o0OO0o0O & 4) > 0) {
                m10213O0oOOO0oOO(canvas, paddingLeft, z2 ? c4971oOooooOooo.f12191oOooooOooo - this.f12091O0oO0O0oO0 : c4971oOooooOooo.f12188oOOoooOOoo, iMax);
            }
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m10212O0oO0O0oO0(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f12095O0oooO0ooo.size();
        for (int i = 0; i < size; i++) {
            C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12095O0oooO0ooo.get(i);
            for (int i2 = 0; i2 < c4971oOooooOooo.f12177O0OOoO0OOo; i2++) {
                int i3 = c4971oOooooOooo.f12184O0oOOO0oOO + i2;
                View viewM10217O0ooO0oo = m10217O0ooO0oo(i3);
                if (viewM10217O0ooO0oo != null && viewM10217O0ooO0oo.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM10217O0ooO0oo.getLayoutParams();
                    if (m10216O0oooO0ooo(i3, i2)) {
                        m10213O0oOOO0oOO(canvas, c4971oOooooOooo.f12190oOooOoOooO, z2 ? viewM10217O0ooO0oo.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewM10217O0ooO0oo.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f12091O0oO0O0oO0, c4971oOooooOooo.f12176O0O0oO0O0o);
                    }
                    if (i2 == c4971oOooooOooo.f12177O0OOoO0OOo - 1 && (this.f12089O0o0OO0o0O & 4) > 0) {
                        m10213O0oOOO0oOO(canvas, c4971oOooooOooo.f12190oOooOoOooO, z2 ? (viewM10217O0ooO0oo.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f12091O0oO0O0oO0 : viewM10217O0ooO0oo.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, c4971oOooooOooo.f12176O0O0oO0O0o);
                    }
                }
            }
            if (m10218OOOoOOOo(i)) {
                m10214O0oOoO0oOo(canvas, z ? c4971oOooooOooo.f12189oOoOoOoO : c4971oOooooOooo.f12190oOooOoOooO - this.f12092O0oOOO0oOO, paddingTop, iMax);
            }
            if (m10219OOo0OOo0(i) && (this.f12090O0o0oO0o0o & 4) > 0) {
                m10214O0oOoO0oOo(canvas, z ? c4971oOooooOooo.f12190oOooOoOooO - this.f12092O0oOOO0oOO : c4971oOooooOooo.f12189oOoOoOoO, paddingTop, iMax);
            }
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m10213O0oOOO0oOO(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f12087O0OooO0Ooo;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.f12091O0oO0O0oO0 + i2);
        this.f12087O0OooO0Ooo.draw(canvas);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m10214O0oOoO0oOo(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f12088O0o00O0o00;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.f12092O0oOOO0oOO + i, i3 + i2);
        this.f12088O0o00O0o00.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final boolean m10216O0oooO0ooo(int i, int i2) {
        return m10210O0o0OO0o0O(i, i2) ? mo10208O0OooO0Ooo() ? (this.f12090O0o0oO0o0o & 1) != 0 : (this.f12089O0o0OO0o0O & 1) != 0 : mo10208O0OooO0Ooo() ? (this.f12090O0o0oO0o0o & 2) != 0 : (this.f12089O0o0OO0o0O & 2) != 0;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public View m10217O0ooO0oo(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.f12093O0oOoO0oOo;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final boolean m10218OOOoOOOo(int i) {
        if (i >= 0 && i < this.f12095O0oooO0ooo.size()) {
            if (m10209O0o00O0o00(i)) {
                return mo10208O0OooO0Ooo() ? (this.f12089O0o0OO0o0O & 1) != 0 : (this.f12090O0o0oO0o0o & 1) != 0;
            }
            if (mo10208O0OooO0Ooo()) {
                return (this.f12089O0o0OO0o0O & 2) != 0;
            }
            if ((this.f12090O0o0oO0o0o & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final boolean m10219OOo0OOo0(int i) {
        if (i >= 0 && i < this.f12095O0oooO0ooo.size()) {
            for (int i2 = i + 1; i2 < this.f12095O0oooO0ooo.size(); i2++) {
                if (((C4971oOooooOooo) this.f12095O0oooO0ooo.get(i2)).m10396oOoOoOoO() > 0) {
                    return false;
                }
            }
            if (mo10208O0OooO0Ooo()) {
                return (this.f12089O0o0OO0o0O & 4) != 0;
            }
            if ((this.f12090O0o0oO0o0o & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m10220OOoOOOoO(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m10220OOoOOOoO(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m10221Oo00oOo00o(boolean r25, boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m10221Oo00oOo00o(boolean, boolean, int, int, int, int):void");
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m10222Oo0OOOo0OO(int i, int i2) {
        this.f12095O0oooO0ooo.clear();
        this.f12097OOOoOOOo.m10394oOooOoOooO();
        this.f12096O0ooO0oo.m10390oOoOoOoO(this.f12097OOOoOOOo, i, i2);
        this.f12095O0oooO0ooo = this.f12097OOOoOOOo.f12172oOooOoOooO;
        this.f12096O0ooO0oo.m10352O0oOoO0oOo(i, i2);
        if (this.f12084O0O0oO0O0o == 3) {
            for (C4971oOooooOooo c4971oOooooOooo : this.f12095O0oooO0ooo) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < c4971oOooooOooo.f12177O0OOoO0OOo; i3++) {
                    View viewM10217O0ooO0oo = m10217O0ooO0oo(c4971oOooooOooo.f12184O0oOOO0oOO + i3);
                    if (viewM10217O0ooO0oo != null && viewM10217O0ooO0oo.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewM10217O0ooO0oo.getLayoutParams();
                        iMax = this.f12082O000oO000o != 2 ? Math.max(iMax, viewM10217O0ooO0oo.getMeasuredHeight() + Math.max(c4971oOooooOooo.f12181O0o0OO0o0O - viewM10217O0ooO0oo.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewM10217O0ooO0oo.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((c4971oOooooOooo.f12181O0o0OO0o0O - viewM10217O0ooO0oo.getMeasuredHeight()) + viewM10217O0ooO0oo.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                c4971oOooooOooo.f12176O0O0oO0O0o = iMax;
            }
        }
        this.f12096O0ooO0oo.m10351O0oOOO0oOO(i, i2, getPaddingTop() + getPaddingBottom());
        this.f12096O0ooO0oo.m10385o00Ooo00Oo();
        m10224Oo0o0Oo0o0(this.f12098oOOoooOOoo, i, i2, this.f12097OOOoOOOo.f12173oOooooOooo);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m10223Oo0OoOo0Oo(int i, int i2) {
        this.f12095O0oooO0ooo.clear();
        this.f12097OOOoOOOo.m10394oOooOoOooO();
        this.f12096O0ooO0oo.m10342O00ooO00oo(this.f12097OOOoOOOo, i, i2);
        this.f12095O0oooO0ooo = this.f12097OOOoOOOo.f12172oOooOoOooO;
        this.f12096O0ooO0oo.m10352O0oOoO0oOo(i, i2);
        this.f12096O0ooO0oo.m10351O0oOOO0oOO(i, i2, getPaddingLeft() + getPaddingRight());
        this.f12096O0ooO0oo.m10385o00Ooo00Oo();
        m10224Oo0o0Oo0o0(this.f12098oOOoooOOoo, i, i2, this.f12097OOOoOOOo.f12173oOooooOooo);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m10224Oo0o0Oo0o0(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m10225Oo0oOOo0oO() {
        if (this.f12087O0OooO0Ooo == null && this.f12088O0o00O0o00 == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.f12094O0oo0O0oo0 == null) {
            this.f12094O0oo0O0oo0 = new SparseIntArray(getChildCount());
        }
        this.f12093O0oOoO0oOo = this.f12096O0ooO0oo.m10350O0oO0O0oO0(view, i, layoutParams, this.f12094O0oo0O0oo0);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getAlignContent() {
        return this.f12085O0OOoO0OOo;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getAlignItems() {
        return this.f12084O0O0oO0O0o;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f12087O0OooO0Ooo;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f12088O0o00O0o00;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getFlexDirection() {
        return this.f12098oOOoooOOoo;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C4971oOooooOooo> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f12095O0oooO0ooo.size());
        for (C4971oOooooOooo c4971oOooooOooo : this.f12095O0oooO0ooo) {
            if (c4971oOooooOooo.m10396oOoOoOoO() != 0) {
                arrayList.add(c4971oOooooOooo);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public List<C4971oOooooOooo> getFlexLinesInternal() {
        return this.f12095O0oooO0ooo;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getFlexWrap() {
        return this.f12082O000oO000o;
    }

    public int getJustifyContent() {
        return this.f12083O00ooO00oo;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getLargestMainSize() {
        Iterator it = this.f12095O0oooO0ooo.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((C4971oOooooOooo) it.next()).f12174O000oO000o);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getMaxLine() {
        return this.f12086O0Oo0O0Oo0;
    }

    public int getShowDividerHorizontal() {
        return this.f12089O0o0OO0o0O;
    }

    public int getShowDividerVertical() {
        return this.f12090O0o0oO0o0o;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getSumOfCrossSize() {
        int size = this.f12095O0oooO0ooo.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12095O0oooO0ooo.get(i2);
            if (m10218OOOoOOOo(i2)) {
                i += mo10208O0OooO0Ooo() ? this.f12091O0oO0O0oO0 : this.f12092O0oOOO0oOO;
            }
            if (m10219OOo0OOo0(i2)) {
                i += mo10208O0OooO0Ooo() ? this.f12091O0oO0O0oO0 : this.f12092O0oOOO0oOO;
            }
            i += c4971oOooooOooo.f12176O0O0oO0O0o;
        }
        return i;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int mo10226oOOoooOOoo(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int mo10227oOoOoOoO(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo10228oOooOoOooO(View view, int i, int i2, C4971oOooooOooo c4971oOooooOooo) {
        if (m10216O0oooO0ooo(i, i2)) {
            if (mo10208O0OooO0Ooo()) {
                int i3 = c4971oOooooOooo.f12174O000oO000o;
                int i4 = this.f12092O0oOOO0oOO;
                c4971oOooooOooo.f12174O000oO000o = i3 + i4;
                c4971oOooooOooo.f12175O00ooO00oo += i4;
                return;
            }
            int i5 = c4971oOooooOooo.f12174O000oO000o;
            int i6 = this.f12091O0oO0O0oO0;
            c4971oOooooOooo.f12174O000oO000o = i5 + i6;
            c4971oOooooOooo.f12175O00ooO00oo += i6;
        }
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public View mo10229oOooooOooo(int i) {
        return getChildAt(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f12088O0o00O0o00 == null && this.f12087O0OooO0Ooo == null) {
            return;
        }
        if (this.f12089O0o0OO0o0O == 0 && this.f12090O0o0oO0o0o == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i = this.f12098oOOoooOOoo;
        if (i == 0) {
            m10211O0o0oO0o0o(canvas, layoutDirection == 1, this.f12082O000oO000o == 2);
            return;
        }
        if (i == 1) {
            m10211O0o0oO0o0o(canvas, layoutDirection != 1, this.f12082O000oO000o == 2);
            return;
        }
        if (i == 2) {
            boolean z = layoutDirection == 1;
            if (this.f12082O000oO000o == 2) {
                z = !z;
            }
            m10212O0oO0O0oO0(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = layoutDirection == 1;
        if (this.f12082O000oO000o == 2) {
            z2 = !z2;
        }
        m10212O0oO0O0oO0(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        FlexboxLayout flexboxLayout;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        FlexboxLayout flexboxLayout2;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i13 = this.f12098oOOoooOOoo;
        if (i13 == 0) {
            if (layoutDirection == 1) {
                z2 = true;
                flexboxLayout = this;
                i5 = i;
                i8 = i2;
                i7 = i4;
                i6 = i3;
            } else {
                z2 = false;
                flexboxLayout = this;
                i5 = i;
                i6 = i3;
                i7 = i4;
                i8 = i2;
            }
            flexboxLayout.m10220OOoOOOoO(z2, i5, i8, i6, i7);
            return;
        }
        if (i13 == 1) {
            if (layoutDirection != 1) {
                z3 = true;
                flexboxLayout2 = this;
                i9 = i;
                i12 = i2;
                i11 = i4;
                i10 = i3;
            } else {
                z3 = false;
                flexboxLayout2 = this;
                i9 = i;
                i10 = i3;
                i11 = i4;
                i12 = i2;
            }
            flexboxLayout2.m10220OOoOOOoO(z3, i9, i12, i10, i11);
            return;
        }
        if (i13 == 2) {
            z4 = layoutDirection == 1;
            if (this.f12082O000oO000o == 2) {
                z4 = !z4;
            }
            m10221Oo00oOo00o(z4, false, i, i2, i3, i4);
            return;
        }
        if (i13 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f12098oOOoooOOoo);
        }
        z4 = layoutDirection == 1;
        if (this.f12082O000oO000o == 2) {
            z4 = !z4;
        }
        m10221Oo00oOo00o(z4, true, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f12094O0oo0O0oo0 == null) {
            this.f12094O0oo0O0oo0 = new SparseIntArray(getChildCount());
        }
        if (this.f12096O0ooO0oo.m10377OooooOoooo(this.f12094O0oo0O0oo0)) {
            this.f12093O0oOoO0oOo = this.f12096O0ooO0oo.m10349O0o0oO0o0o(this.f12094O0oo0O0oo0);
        }
        int i3 = this.f12098oOOoooOOoo;
        if (i3 == 0 || i3 == 1) {
            m10222Oo0OOOo0OO(i, i2);
            return;
        }
        if (i3 == 2 || i3 == 3) {
            m10223Oo0OoOo0Oo(i, i2);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f12098oOOoooOOoo);
    }

    public void setAlignContent(int i) {
        if (this.f12085O0OOoO0OOo != i) {
            this.f12085O0OOoO0OOo = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.f12084O0O0oO0O0o != i) {
            this.f12084O0O0oO0O0o = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f12087O0OooO0Ooo) {
            return;
        }
        this.f12087O0OooO0Ooo = drawable;
        if (drawable != null) {
            this.f12091O0oO0O0oO0 = drawable.getIntrinsicHeight();
        } else {
            this.f12091O0oO0O0oO0 = 0;
        }
        m10225Oo0oOOo0oO();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f12088O0o00O0o00) {
            return;
        }
        this.f12088O0o00O0o00 = drawable;
        if (drawable != null) {
            this.f12092O0oOOO0oOO = drawable.getIntrinsicWidth();
        } else {
            this.f12092O0oOOO0oOO = 0;
        }
        m10225Oo0oOOo0oO();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.f12098oOOoooOOoo != i) {
            this.f12098oOOoooOOoo = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public void setFlexLines(List<C4971oOooooOooo> list) {
        this.f12095O0oooO0ooo = list;
    }

    public void setFlexWrap(int i) {
        if (this.f12082O000oO000o != i) {
            this.f12082O000oO000o = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.f12083O00ooO00oo != i) {
            this.f12083O00ooO00oo = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f12086O0Oo0O0Oo0 != i) {
            this.f12086O0Oo0O0Oo0 = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f12089O0o0OO0o0O) {
            this.f12089O0o0OO0o0O = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f12090O0o0oO0o0o) {
            this.f12090O0o0oO0o0o = i;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12086O0Oo0O0Oo0 = -1;
        this.f12096O0ooO0oo = new oOoOoOoO(this);
        this.f12095O0oooO0ooo = new ArrayList();
        this.f12097OOOoOOOo = new oOoOoOoO.C4970oOooooOooo();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout, i, 0);
        this.f12098oOOoooOOoo = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexDirection, 0);
        this.f12082O000oO000o = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexWrap, 0);
        this.f12083O00ooO00oo = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_justifyContent, 0);
        this.f12084O0O0oO0O0o = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignItems, 0);
        this.f12085O0OOoO0OOo = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignContent, 0);
        this.f12086O0Oo0O0Oo0 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDivider, 0);
        if (i2 != 0) {
            this.f12090O0o0oO0o0o = i2;
            this.f12089O0o0OO0o0O = i2;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerVertical, 0);
        if (i3 != 0) {
            this.f12090O0o0oO0o0o = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i4 != 0) {
            this.f12089O0o0OO0o0O = i4;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new oOooOoOooO();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public float f12099O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public float f12100O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int f12101O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public float f12102O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f12103O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public int f12104O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public int f12105O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public int f12106O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public boolean f12107O0o0oO0o0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f12108oOOoooOOoo;

        /* renamed from: com.google.android.flexbox.FlexboxLayout$LayoutParams$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f12108oOOoooOOoo = 1;
            this.f12099O000oO000o = 0.0f;
            this.f12100O00ooO00oo = 1.0f;
            this.f12101O0O0oO0O0o = -1;
            this.f12102O0OOoO0OOo = -1.0f;
            this.f12103O0Oo0O0Oo0 = -1;
            this.f12104O0OooO0Ooo = -1;
            this.f12105O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
            this.f12106O0o0OO0o0O = ViewCompat.MEASURED_SIZE_MASK;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout_Layout);
            this.f12108oOOoooOOoo = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_order, 1);
            this.f12099O000oO000o = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f12100O00ooO00oo = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f12101O0O0oO0O0o = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f12102O0OOoO0OOo = typedArrayObtainStyledAttributes.getFraction(R$styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f12103O0Oo0O0Oo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.f12104O0OooO0Ooo = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.f12105O0o00O0o00 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxWidth, ViewCompat.MEASURED_SIZE_MASK);
            this.f12106O0o0OO0o0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxHeight, ViewCompat.MEASURED_SIZE_MASK);
            this.f12107O0o0oO0o0o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O0OooūO0Oooېū */
        public int mo10182O0OooO0Ooo() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public int mo10183O0o00O0o00() {
            return this.f12101O0O0oO0O0o;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O0oO0űO0oO0ƙű */
        public float mo10184O0oO0O0oO0() {
            return this.f12100O00ooO00oo;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: OOOoźOOOoօź */
        public void mo10185OOOoOOOo(int i) {
            this.f12104O0OooO0Ooo = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo00oƀOo00oરƀ */
        public float mo10186Oo00oOo00o() {
            return this.f12099O000oO000o;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo0OOƂOo0OOஐƂ */
        public float mo10187Oo0OOOo0OO() {
            return this.f12102O0OOoO0OOo;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo0OoƃOo0Oo෦ƃ */
        public boolean mo10188Oo0OoOo0Oo() {
            return this.f12107O0o0oO0o0o;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo0oOƆOo0oOࡂƆ */
        public int mo10189Oo0oOOo0oO() {
            return this.f12105O0o00O0o00;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: OoO0OƌOoO0Oҏƌ */
        public int mo10190OoO0OOoO0O() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: OoOooƔOoOooғƔ */
        public int mo10191OoOooOoOoo() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Ooo00ƕOoo00ชƕ */
        public int mo10192Ooo00Ooo00() {
            return this.f12104O0OooO0Ooo;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Ooo0OƗOoo0OઘƗ */
        public int mo10193Ooo0OOoo0O() {
            return this.f12106O0o0OO0o0O;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f12108oOOoooOOoo;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: oOOooşoOOooವş */
        public int mo10194oOOoooOOoo() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo10195oOooooOooo() {
            return this.f12103O0Oo0O0Oo0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int i) {
            this.f12103O0Oo0O0Oo0 = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f12108oOOoooOOoo);
            parcel.writeFloat(this.f12099O000oO000o);
            parcel.writeFloat(this.f12100O00ooO00oo);
            parcel.writeInt(this.f12101O0O0oO0O0o);
            parcel.writeFloat(this.f12102O0OOoO0OOo);
            parcel.writeInt(this.f12103O0Oo0O0Oo0);
            parcel.writeInt(this.f12104O0OooO0Ooo);
            parcel.writeInt(this.f12105O0o00O0o00);
            parcel.writeInt(this.f12106O0o0OO0o0O);
            parcel.writeByte(this.f12107O0o0oO0o0o ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f12108oOOoooOOoo = 1;
            this.f12099O000oO000o = 0.0f;
            this.f12100O00ooO00oo = 1.0f;
            this.f12101O0O0oO0O0o = -1;
            this.f12102O0OOoO0OOo = -1.0f;
            this.f12103O0Oo0O0Oo0 = -1;
            this.f12104O0OooO0Ooo = -1;
            this.f12105O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
            this.f12106O0o0OO0o0O = ViewCompat.MEASURED_SIZE_MASK;
            this.f12108oOOoooOOoo = layoutParams.f12108oOOoooOOoo;
            this.f12099O000oO000o = layoutParams.f12099O000oO000o;
            this.f12100O00ooO00oo = layoutParams.f12100O00ooO00oo;
            this.f12101O0O0oO0O0o = layoutParams.f12101O0O0oO0O0o;
            this.f12102O0OOoO0OOo = layoutParams.f12102O0OOoO0OOo;
            this.f12103O0Oo0O0Oo0 = layoutParams.f12103O0Oo0O0Oo0;
            this.f12104O0OooO0Ooo = layoutParams.f12104O0OooO0Ooo;
            this.f12105O0o00O0o00 = layoutParams.f12105O0o00O0o00;
            this.f12106O0o0OO0o0O = layoutParams.f12106O0o0OO0o0O;
            this.f12107O0o0oO0o0o = layoutParams.f12107O0o0oO0o0o;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f12108oOOoooOOoo = 1;
            this.f12099O000oO000o = 0.0f;
            this.f12100O00ooO00oo = 1.0f;
            this.f12101O0O0oO0O0o = -1;
            this.f12102O0OOoO0OOo = -1.0f;
            this.f12103O0Oo0O0Oo0 = -1;
            this.f12104O0OooO0Ooo = -1;
            this.f12105O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
            this.f12106O0o0OO0o0O = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f12108oOOoooOOoo = 1;
            this.f12099O000oO000o = 0.0f;
            this.f12100O00ooO00oo = 1.0f;
            this.f12101O0O0oO0O0o = -1;
            this.f12102O0OOoO0OOo = -1.0f;
            this.f12103O0Oo0O0Oo0 = -1;
            this.f12104O0OooO0Ooo = -1;
            this.f12105O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
            this.f12106O0o0OO0o0O = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f12108oOOoooOOoo = 1;
            this.f12099O000oO000o = 0.0f;
            this.f12100O00ooO00oo = 1.0f;
            this.f12101O0O0oO0O0o = -1;
            this.f12102O0OOoO0OOo = -1.0f;
            this.f12103O0Oo0O0Oo0 = -1;
            this.f12104O0OooO0Ooo = -1;
            this.f12105O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
            this.f12106O0o0OO0o0O = ViewCompat.MEASURED_SIZE_MASK;
            this.f12108oOOoooOOoo = parcel.readInt();
            this.f12099O000oO000o = parcel.readFloat();
            this.f12100O00ooO00oo = parcel.readFloat();
            this.f12101O0O0oO0O0o = parcel.readInt();
            this.f12102O0OOoO0OOo = parcel.readFloat();
            this.f12103O0Oo0O0Oo0 = parcel.readInt();
            this.f12104O0OooO0Ooo = parcel.readInt();
            this.f12105O0o00O0o00 = parcel.readInt();
            this.f12106O0o0OO0o0O = parcel.readInt();
            this.f12107O0o0oO0o0o = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
