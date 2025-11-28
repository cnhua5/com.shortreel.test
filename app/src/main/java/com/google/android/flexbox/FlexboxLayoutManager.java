package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.oOoOoOoO;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements com.google.android.flexbox.oOooOoOooO, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static final Rect f12109OoO0OOoO0O = new Rect();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f12110O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f12111O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f12112O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f12113O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f12114O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f12115O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public List f12116O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final com.google.android.flexbox.oOoOoOoO f12117O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public RecyclerView.Recycler f12118O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public RecyclerView.State f12119O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public oOoOoOoO f12120O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public C4969oOooooOooo f12121O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public OrientationHelper f12122O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public SavedState f12123O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public OrientationHelper f12124O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f12125OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int f12126OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f12127OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int f12128Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public boolean f12129Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public SparseArray f12130Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final Context f12131Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public View f12132Oo0oOOo0oO;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public oOoOoOoO.C4970oOooooOooo f12133OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public int f12134OoO0OoO0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f12135oOOoooOOoo;

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f12147O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f12148O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int f12149O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public int f12150O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f12151O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public boolean f12152O0OooO0Ooo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f12153oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f12154oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f12155oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean f12156oOooooOooo;

        public oOoOoOoO() {
            this.f12150O0OOoO0OOo = 1;
            this.f12151O0Oo0O0Oo0 = 1;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static /* synthetic */ int m10295O0Oo0O0Oo0(oOoOoOoO oooooooo, int i) {
            int i2 = oooooooo.f12155oOooOoOooO - i;
            oooooooo.f12155oOooOoOooO = i2;
            return i2;
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public static /* synthetic */ int m10298O0o0OO0o0O(oOoOoOoO oooooooo) {
            int i = oooooooo.f12154oOoOoOoO;
            oooooooo.f12154oOoOoOoO = i + 1;
            return i;
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public static /* synthetic */ int m10299O0o0oO0o0o(oOoOoOoO oooooooo) {
            int i = oooooooo.f12154oOoOoOoO;
            oooooooo.f12154oOoOoOoO = i - 1;
            return i;
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public static /* synthetic */ int m10300O0oO0O0oO0(oOoOoOoO oooooooo, int i) {
            int i2 = oooooooo.f12154oOoOoOoO + i;
            oooooooo.f12154oOoOoOoO = i2;
            return i2;
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
        public static /* synthetic */ int m10303O0oo0O0oo0(oOoOoOoO oooooooo, int i) {
            int i2 = oooooooo.f12148O00ooO00oo + i;
            oooooooo.f12148O00ooO00oo = i2;
            return i2;
        }

        /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
        public static /* synthetic */ int m10307OOo0OOo0(oOoOoOoO oooooooo, int i) {
            int i2 = oooooooo.f12153oOOoooOOoo + i;
            oooooooo.f12153oOOoooOOoo = i2;
            return i2;
        }

        /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
        public static /* synthetic */ int m10308OOoOOOoO(oOoOoOoO oooooooo, int i) {
            int i2 = oooooooo.f12153oOOoooOOoo - i;
            oooooooo.f12153oOOoooOOoo = i2;
            return i2;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static /* synthetic */ int m10316oOOoooOOoo(oOoOoOoO oooooooo, int i) {
            int i2 = oooooooo.f12147O000oO000o - i;
            oooooooo.f12147O000oO000o = i2;
            return i2;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static /* synthetic */ int m10317oOoOoOoO(oOoOoOoO oooooooo, int i) {
            int i2 = oooooooo.f12147O000oO000o + i;
            oooooooo.f12147O000oO000o = i2;
            return i2;
        }

        /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
        public final boolean m10320OoO0OOoO0O(RecyclerView.State state, List list) {
            int i;
            int i2 = this.f12153oOOoooOOoo;
            return i2 >= 0 && i2 < state.getItemCount() && (i = this.f12154oOoOoOoO) >= 0 && i < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f12155oOooOoOooO + ", mFlexLinePosition=" + this.f12154oOoOoOoO + ", mPosition=" + this.f12153oOOoooOOoo + ", mOffset=" + this.f12147O000oO000o + ", mScrollingOffset=" + this.f12148O00ooO00oo + ", mLastScrollDelta=" + this.f12149O0O0oO0O0o + ", mItemDirection=" + this.f12150O0OOoO0OOo + ", mLayoutDirection=" + this.f12151O0Oo0O0Oo0 + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C4969oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f12157O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public boolean f12158O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public boolean f12159O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f12161oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f12162oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f12163oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f12164oOooooOooo;

        public C4969oOooooOooo() {
            this.f12161oOOoooOOoo = 0;
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public static /* synthetic */ int m10328O0o0OO0o0O(C4969oOooooOooo c4969oOooooOooo, int i) {
            int i2 = c4969oOooooOooo.f12161oOOoooOOoo + i;
            c4969oOooooOooo.f12161oOOoooOOoo = i2;
            return i2;
        }

        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
        public final void m10338O0oooO0ooo(View view) {
            OrientationHelper orientationHelper = FlexboxLayoutManager.this.f12110O000oO000o == 0 ? FlexboxLayoutManager.this.f12124O0ooO0oo : FlexboxLayoutManager.this.f12122O0oo0O0oo0;
            if (FlexboxLayoutManager.this.mo10208O0OooO0Ooo() || !FlexboxLayoutManager.this.f12114O0Oo0O0Oo0) {
                if (this.f12157O000oO000o) {
                    this.f12162oOoOoOoO = orientationHelper.getDecoratedEnd(view) + orientationHelper.getTotalSpaceChange();
                } else {
                    this.f12162oOoOoOoO = orientationHelper.getDecoratedStart(view);
                }
            } else if (this.f12157O000oO000o) {
                this.f12162oOoOoOoO = orientationHelper.getDecoratedStart(view) + orientationHelper.getTotalSpaceChange();
            } else {
                this.f12162oOoOoOoO = orientationHelper.getDecoratedEnd(view);
            }
            this.f12163oOooOoOooO = FlexboxLayoutManager.this.getPosition(view);
            this.f12159O0O0oO0O0o = false;
            int[] iArr = FlexboxLayoutManager.this.f12117O0o0OO0o0O.f12167oOoOoOoO;
            int i = this.f12163oOooOoOooO;
            if (i == -1) {
                i = 0;
            }
            int i2 = iArr[i];
            this.f12164oOooooOooo = i2 != -1 ? i2 : 0;
            if (FlexboxLayoutManager.this.f12116O0o00O0o00.size() > this.f12164oOooooOooo) {
                this.f12163oOooOoOooO = ((C4971oOooooOooo) FlexboxLayoutManager.this.f12116O0o00O0o00.get(this.f12164oOooooOooo)).f12184O0oOOO0oOO;
            }
        }

        /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
        public final void m10339O0ooO0oo() {
            if (FlexboxLayoutManager.this.mo10208O0OooO0Ooo() || !FlexboxLayoutManager.this.f12114O0Oo0O0Oo0) {
                this.f12162oOoOoOoO = this.f12157O000oO000o ? FlexboxLayoutManager.this.f12122O0oo0O0oo0.getEndAfterPadding() : FlexboxLayoutManager.this.f12122O0oo0O0oo0.getStartAfterPadding();
            } else {
                this.f12162oOoOoOoO = this.f12157O000oO000o ? FlexboxLayoutManager.this.f12122O0oo0O0oo0.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f12122O0oo0O0oo0.getStartAfterPadding();
            }
        }

        /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
        public final void m10340OOOoOOOo() {
            this.f12163oOooOoOooO = -1;
            this.f12164oOooooOooo = -1;
            this.f12162oOoOoOoO = Integer.MIN_VALUE;
            this.f12158O00ooO00oo = false;
            this.f12159O0O0oO0O0o = false;
            if (FlexboxLayoutManager.this.mo10208O0OooO0Ooo()) {
                if (FlexboxLayoutManager.this.f12110O000oO000o == 0) {
                    this.f12157O000oO000o = FlexboxLayoutManager.this.f12135oOOoooOOoo == 1;
                    return;
                } else {
                    this.f12157O000oO000o = FlexboxLayoutManager.this.f12110O000oO000o == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f12110O000oO000o == 0) {
                this.f12157O000oO000o = FlexboxLayoutManager.this.f12135oOOoooOOoo == 3;
            } else {
                this.f12157O000oO000o = FlexboxLayoutManager.this.f12110O000oO000o == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f12163oOooOoOooO + ", mFlexLinePosition=" + this.f12164oOooooOooo + ", mCoordinate=" + this.f12162oOoOoOoO + ", mPerpendicularCoordinate=" + this.f12161oOOoooOOoo + ", mLayoutFromEnd=" + this.f12157O000oO000o + ", mValid=" + this.f12158O00ooO00oo + ", mAssignedFromSavedState=" + this.f12159O0O0oO0O0o + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    private void ensureLayoutState() {
        if (this.f12120O0oOOO0oOO == null) {
            this.f12120O0oOOO0oOO = new oOoOoOoO();
        }
    }

    public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š */
    public View mo10203O000oO000o(int i) {
        return mo10229oOooooOooo(i);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O00ooťO00ooӂť */
    public int mo10204O00ooO00oo(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo10208O0OooO0Ooo()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int mo10205O0O0oO0O0o(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo10206O0OOoO0OOo(C4971oOooooOooo c4971oOooooOooo) {
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo10207O0Oo0O0Oo0(int i, View view) {
        this.f12130Oo0OoOo0Oo.put(i, view);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: O0OooūO0Oooېū */
    public boolean mo10208O0OooO0Ooo() {
        int i = this.f12135oOOoooOOoo;
        return i == 0 || i == 1;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final boolean m10239O0oooO0ooo(View view, int i) {
        return (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) ? this.f12122O0oo0O0oo0.getDecoratedEnd(view) <= i : this.f12122O0oo0O0oo0.getEnd() - this.f12122O0oo0O0oo0.getDecoratedStart(view) <= i;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final boolean m10240O0ooO0oo(View view, int i) {
        return (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) ? this.f12122O0oo0O0oo0.getDecoratedStart(view) >= this.f12122O0oo0O0oo0.getEnd() - i : this.f12122O0oo0O0oo0.getDecoratedEnd(view) <= i;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m10241OOOoOOOo() {
        this.f12116O0o00O0o00.clear();
        this.f12121O0oOoO0oOo.m10340OOOoOOOo();
        this.f12121O0oOoO0oOo.f12161oOOoooOOoo = 0;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m10242OOo0OOo0() {
        if (this.f12122O0oo0O0oo0 != null) {
            return;
        }
        if (mo10208O0OooO0Ooo()) {
            if (this.f12110O000oO000o == 0) {
                this.f12122O0oo0O0oo0 = OrientationHelper.createHorizontalHelper(this);
                this.f12124O0ooO0oo = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f12122O0oo0O0oo0 = OrientationHelper.createVerticalHelper(this);
                this.f12124O0ooO0oo = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.f12110O000oO000o == 0) {
            this.f12122O0oo0O0oo0 = OrientationHelper.createVerticalHelper(this);
            this.f12124O0ooO0oo = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f12122O0oo0O0oo0 = OrientationHelper.createHorizontalHelper(this);
            this.f12124O0ooO0oo = OrientationHelper.createVerticalHelper(this);
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final int m10243OOoOOOoO(RecyclerView.Recycler recycler, RecyclerView.State state, oOoOoOoO oooooooo) {
        if (oooooooo.f12148O00ooO00oo != Integer.MIN_VALUE) {
            if (oooooooo.f12155oOooOoOooO < 0) {
                oOoOoOoO.m10303O0oo0O0oo0(oooooooo, oooooooo.f12155oOooOoOooO);
            }
            m10262OooooOoooo(recycler, oooooooo);
        }
        int i = oooooooo.f12155oOooOoOooO;
        int iM10397oOooOoOooO = oooooooo.f12155oOooOoOooO;
        boolean zMo10208O0OooO0Ooo = mo10208O0OooO0Ooo();
        int iM10259OooOoOooOo = 0;
        while (true) {
            if ((iM10397oOooOoOooO <= 0 && !this.f12120O0oOOO0oOO.f12156oOooooOooo) || !oooooooo.m10320OoO0OOoO0O(state, this.f12116O0o00O0o00)) {
                break;
            }
            C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(oooooooo.f12154oOoOoOoO);
            oooooooo.f12153oOOoooOOoo = c4971oOooooOooo.f12184O0oOOO0oOO;
            iM10259OooOoOooOo += m10259OooOoOooOo(c4971oOooooOooo, oooooooo);
            if (zMo10208O0OooO0Ooo || !this.f12114O0Oo0O0Oo0) {
                oOoOoOoO.m10317oOoOoOoO(oooooooo, c4971oOooooOooo.m10397oOooOoOooO() * oooooooo.f12151O0Oo0O0Oo0);
            } else {
                oOoOoOoO.m10316oOOoooOOoo(oooooooo, c4971oOooooOooo.m10397oOooOoOooO() * oooooooo.f12151O0Oo0O0Oo0);
            }
            iM10397oOooOoOooO -= c4971oOooooOooo.m10397oOooOoOooO();
        }
        oOoOoOoO.m10295O0Oo0O0Oo0(oooooooo, iM10259OooOoOooOo);
        if (oooooooo.f12148O00ooO00oo != Integer.MIN_VALUE) {
            oOoOoOoO.m10303O0oo0O0oo0(oooooooo, iM10259OooOoOooOo);
            if (oooooooo.f12155oOooOoOooO < 0) {
                oOoOoOoO.m10303O0oo0O0oo0(oooooooo, oooooooo.f12155oOooOoOooO);
            }
            m10262OooooOoooo(recycler, oooooooo);
        }
        return i - oooooooo.f12155oOooOoOooO;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final View m10244Oo00oOo00o(int i) {
        View viewM10251OoO0OoO0 = m10251OoO0OoO0(0, getChildCount(), i);
        if (viewM10251OoO0OoO0 == null) {
            return null;
        }
        int i2 = this.f12117O0o0OO0o0O.f12167oOoOoOoO[getPosition(viewM10251OoO0OoO0)];
        if (i2 == -1) {
            return null;
        }
        return m10245Oo0OOOo0OO(viewM10251OoO0OoO0, (C4971oOooooOooo) this.f12116O0o00O0o00.get(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m10245Oo0OOOo0OO(android.view.View r6, com.google.android.flexbox.C4971oOooooOooo r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo10208O0OooO0Ooo()
            int r7 = r7.f12177O0OOoO0OOo
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f12114O0Oo0O0Oo0
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f12122O0oo0O0oo0
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f12122O0oo0O0oo0
            int r4 = r4.getDecoratedEnd(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f12122O0oo0O0oo0
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f12122O0oo0O0oo0
            int r4 = r4.getDecoratedStart(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m10245Oo0OOOo0OO(android.view.View, com.google.android.flexbox.oOoooĚoOoooюĚ):android.view.View");
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final View m10246Oo0OoOo0Oo(int i) {
        View viewM10251OoO0OoO0 = m10251OoO0OoO0(getChildCount() - 1, -1, i);
        if (viewM10251OoO0OoO0 == null) {
            return null;
        }
        return m10247Oo0o0Oo0o0(viewM10251OoO0OoO0, (C4971oOooooOooo) this.f12116O0o00O0o00.get(this.f12117O0o0OO0o0O.f12167oOoOoOoO[getPosition(viewM10251OoO0OoO0)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m10247Oo0o0Oo0o0(android.view.View r6, com.google.android.flexbox.C4971oOooooOooo r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo10208O0OooO0Ooo()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f12177O0OOoO0OOo
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f12114O0Oo0O0Oo0
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f12122O0oo0O0oo0
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f12122O0oo0O0oo0
            int r4 = r4.getDecoratedStart(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f12122O0oo0O0oo0
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f12122O0oo0O0oo0
            int r4 = r4.getDecoratedEnd(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m10247Oo0o0Oo0o0(android.view.View, com.google.android.flexbox.oOoooĚoOoooюĚ):android.view.View");
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final View m10248Oo0oOOo0oO(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (m10258Ooo0oOoo0o(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final int m10249OoO0OOoO0O(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final int m10250OoO0oOoO0o(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final View m10251OoO0OoO0(int i, int i2, int i3) {
        int position;
        m10242OOo0OOo0();
        ensureLayoutState();
        int startAfterPadding = this.f12122O0oo0O0oo0.getStartAfterPadding();
        int endAfterPadding = this.f12122O0oo0O0oo0.getEndAfterPadding();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f12122O0oo0O0oo0.getDecoratedStart(childAt) >= startAfterPadding && this.f12122O0oo0O0oo0.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final int m10252OoOO0OoOO0(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public List m10253OoOoOOoOoO() {
        ArrayList arrayList = new ArrayList(this.f12116O0o00O0o00.size());
        int size = this.f12116O0o00O0o00.size();
        for (int i = 0; i < size; i++) {
            C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(i);
            if (c4971oOooooOooo.m10398oOooooOooo() != 0) {
                arrayList.add(c4971oOooooOooo);
            }
        }
        return arrayList;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public int m10254OoOooOoOoo(int i) {
        return this.f12117O0o0OO0o0O.f12167oOoOoOoO[i];
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final int m10255OoOoOoOo(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final int m10256Ooo00Ooo00(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m10242OOo0OOo0();
        int i2 = 1;
        this.f12120O0oOOO0oOO.f12152O0OooO0Ooo = true;
        boolean z = !mo10208O0OooO0Ooo() && this.f12114O0Oo0O0Oo0;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        m10275o0O0oo0O0o(i2, iAbs);
        int iM10243OOoOOOoO = this.f12120O0oOOO0oOO.f12148O00ooO00oo + m10243OOoOOOoO(recycler, state, this.f12120O0oOOO0oOO);
        if (iM10243OOoOOOoO < 0) {
            return 0;
        }
        if (z) {
            if (iAbs > iM10243OOoOOOoO) {
                i = (-i2) * iM10243OOoOOOoO;
            }
        } else if (iAbs > iM10243OOoOOOoO) {
            i = i2 * iM10243OOoOOOoO;
        }
        this.f12122O0oo0O0oo0.offsetChildren(-i);
        this.f12120O0oOOO0oOO.f12149O0O0oO0O0o = i;
        return i;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final int m10257Ooo0OOoo0O(int i) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        m10242OOo0OOo0();
        boolean zMo10208O0OooO0Ooo = mo10208O0OooO0Ooo();
        View view = this.f12132Oo0oOOo0oO;
        int width = zMo10208O0OooO0Ooo ? view.getWidth() : view.getHeight();
        int width2 = zMo10208O0OooO0Ooo ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((width2 + this.f12121O0oOoO0oOo.f12161oOOoooOOoo) - width, iAbs);
            }
            if (this.f12121O0oOoO0oOo.f12161oOOoooOOoo + i > 0) {
                return -this.f12121O0oOoO0oOo.f12161oOOoooOOoo;
            }
        } else {
            if (i > 0) {
                return Math.min((width2 - this.f12121O0oOoO0oOo.f12161oOOoooOOoo) - width, i);
            }
            if (this.f12121O0oOoO0oOo.f12161oOOoooOOoo + i < 0) {
                return -this.f12121O0oOoO0oOo.f12161oOOoooOOoo;
            }
        }
        return i;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final boolean m10258Ooo0oOoo0o(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iM10249OoO0OOoO0O = m10249OoO0OOoO0O(view);
        int iM10255OoOoOoOo = m10255OoOoOoOo(view);
        int iM10252OoOO0OoOO0 = m10252OoOO0OoOO0(view);
        int iM10250OoO0oOoO0o = m10250OoO0oOoO0o(view);
        return z ? (paddingLeft <= iM10249OoO0OOoO0O && width >= iM10252OoOO0OoOO0) && (paddingTop <= iM10255OoOoOoOo && height >= iM10250OoO0oOoO0o) : (iM10249OoO0OOoO0O >= width || iM10252OoOO0OoOO0 >= paddingLeft) && (iM10255OoOoOoOo >= height || iM10250OoO0oOoO0o >= paddingTop);
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public final int m10259OooOoOooOo(C4971oOooooOooo c4971oOooooOooo, oOoOoOoO oooooooo) {
        return mo10208O0OooO0Ooo() ? m10260Oooo0Oooo0(c4971oOooooOooo, oooooooo) : m10263OoooOooo(c4971oOooooOooo, oooooooo);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m10260Oooo0Oooo0(com.google.android.flexbox.C4971oOooooOooo r18, com.google.android.flexbox.FlexboxLayoutManager.oOoOoOoO r19) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m10260Oooo0Oooo0(com.google.android.flexbox.oOoooĚoOoooюĚ, com.google.android.flexbox.FlexboxLayoutManager$oOoOŞoOoO๓Ş):int");
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final void m10261OoooOOoooO(RecyclerView.Recycler recycler, oOoOoOoO oooooooo) {
        int childCount;
        int i;
        View childAt;
        int i2;
        if (oooooooo.f12148O00ooO00oo < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(childCount - 1)) == null || (i2 = this.f12117O0o0OO0o0O.f12167oOoOoOoO[getPosition(childAt)]) == -1) {
            return;
        }
        C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(i2);
        int i3 = i;
        while (true) {
            if (i3 < 0) {
                break;
            }
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!m10240O0ooO0oo(childAt2, oooooooo.f12148O00ooO00oo)) {
                    break;
                }
                if (c4971oOooooOooo.f12184O0oOOO0oOO != getPosition(childAt2)) {
                    continue;
                } else if (i2 <= 0) {
                    childCount = i3;
                    break;
                } else {
                    i2 += oooooooo.f12151O0Oo0O0Oo0;
                    c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(i2);
                    childCount = i3;
                }
            }
            i3--;
        }
        recycleChildren(recycler, childCount, i);
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final void m10262OooooOoooo(RecyclerView.Recycler recycler, oOoOoOoO oooooooo) {
        if (oooooooo.f12152O0OooO0Ooo) {
            if (oooooooo.f12151O0Oo0O0Oo0 == -1) {
                m10261OoooOOoooO(recycler, oooooooo);
            } else {
                m10264o0000o0000(recycler, oooooooo);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m10263OoooOooo(com.google.android.flexbox.C4971oOooooOooo r21, com.google.android.flexbox.FlexboxLayoutManager.oOoOoOoO r22) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m10263OoooOooo(com.google.android.flexbox.oOoooĚoOoooюĚ, com.google.android.flexbox.FlexboxLayoutManager$oOoOŞoOoO๓Ş):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.f12110O000oO000o == 0) {
            return mo10208O0OooO0Ooo();
        }
        if (!mo10208O0OooO0Ooo()) {
            return true;
        }
        int width = getWidth();
        View view = this.f12132Oo0oOOo0oO;
        return width > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.f12110O000oO000o == 0) {
            return !mo10208O0OooO0Ooo();
        }
        if (!mo10208O0OooO0Ooo()) {
            int height = getHeight();
            View view = this.f12132Oo0oOOo0oO;
            if (height <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        m10242OOo0OOo0();
        View viewM10244Oo00oOo00o = m10244Oo00oOo00o(itemCount);
        View viewM10246Oo0OoOo0Oo = m10246Oo0OoOo0Oo(itemCount);
        if (state.getItemCount() == 0 || viewM10244Oo00oOo00o == null || viewM10246Oo0OoOo0Oo == null) {
            return 0;
        }
        return Math.min(this.f12122O0oo0O0oo0.getTotalSpace(), this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10246Oo0OoOo0Oo) - this.f12122O0oo0O0oo0.getDecoratedStart(viewM10244Oo00oOo00o));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM10244Oo00oOo00o = m10244Oo00oOo00o(itemCount);
        View viewM10246Oo0OoOo0Oo = m10246Oo0OoOo0Oo(itemCount);
        if (state.getItemCount() != 0 && viewM10244Oo00oOo00o != null && viewM10246Oo0OoOo0Oo != null) {
            int position = getPosition(viewM10244Oo00oOo00o);
            int position2 = getPosition(viewM10246Oo0OoOo0Oo);
            int iAbs = Math.abs(this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10246Oo0OoOo0Oo) - this.f12122O0oo0O0oo0.getDecoratedStart(viewM10244Oo00oOo00o));
            int i = this.f12117O0o0OO0o0O.f12167oOoOoOoO[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((r4[position2] - i) + 1))) + (this.f12122O0oo0O0oo0.getStartAfterPadding() - this.f12122O0oo0O0oo0.getDecoratedStart(viewM10244Oo00oOo00o)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM10244Oo00oOo00o = m10244Oo00oOo00o(itemCount);
        View viewM10246Oo0OoOo0Oo = m10246Oo0OoOo0Oo(itemCount);
        if (state.getItemCount() == 0 || viewM10244Oo00oOo00o == null || viewM10246Oo0OoOo0Oo == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10246Oo0OoOo0Oo) - this.f12122O0oo0O0oo0.getDecoratedStart(viewM10244Oo00oOo00o)) / ((findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i2 = i < getPosition(childAt) ? -1 : 1;
        return mo10208O0OooO0Ooo() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public int findFirstVisibleItemPosition() {
        View viewM10248Oo0oOOo0oO = m10248Oo0oOOo0oO(0, getChildCount(), false);
        if (viewM10248Oo0oOOo0oO == null) {
            return -1;
        }
        return getPosition(viewM10248Oo0oOOo0oO);
    }

    public int findLastVisibleItemPosition() {
        View viewM10248Oo0oOOo0oO = m10248Oo0oOOo0oO(getChildCount() - 1, -1, false);
        if (viewM10248Oo0oOOo0oO == null) {
            return -1;
        }
        return getPosition(viewM10248Oo0oOOo0oO);
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iM10256Ooo00Ooo00;
        int endAfterPadding;
        if (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) {
            int endAfterPadding2 = this.f12122O0oo0O0oo0.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iM10256Ooo00Ooo00 = -m10256Ooo00Ooo00(-endAfterPadding2, recycler, state);
        } else {
            int startAfterPadding = i - this.f12122O0oo0O0oo0.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iM10256Ooo00Ooo00 = m10256Ooo00Ooo00(startAfterPadding, recycler, state);
        }
        int i2 = i + iM10256Ooo00Ooo00;
        if (!z || (endAfterPadding = this.f12122O0oo0O0oo0.getEndAfterPadding() - i2) <= 0) {
            return iM10256Ooo00Ooo00;
        }
        this.f12122O0oo0O0oo0.offsetChildren(endAfterPadding);
        return endAfterPadding + iM10256Ooo00Ooo00;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iM10256Ooo00Ooo00;
        int startAfterPadding;
        if (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) {
            int startAfterPadding2 = i - this.f12122O0oo0O0oo0.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iM10256Ooo00Ooo00 = -m10256Ooo00Ooo00(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.f12122O0oo0O0oo0.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iM10256Ooo00Ooo00 = m10256Ooo00Ooo00(-endAfterPadding, recycler, state);
        }
        int i2 = i + iM10256Ooo00Ooo00;
        if (!z || (startAfterPadding = i2 - this.f12122O0oo0O0oo0.getStartAfterPadding()) <= 0) {
            return iM10256Ooo00Ooo00;
        }
        this.f12122O0oo0O0oo0.offsetChildren(-startAfterPadding);
        return iM10256Ooo00Ooo00 - startAfterPadding;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getAlignItems() {
        return this.f12112O0O0oO0O0o;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getFlexDirection() {
        return this.f12135oOOoooOOoo;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getFlexItemCount() {
        return this.f12119O0oO0O0oO0.getItemCount();
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public List getFlexLinesInternal() {
        return this.f12116O0o00O0o00;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getFlexWrap() {
        return this.f12110O000oO000o;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getLargestMainSize() {
        if (this.f12116O0o00O0o00.size() == 0) {
            return 0;
        }
        int size = this.f12116O0o00O0o00.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, ((C4971oOooooOooo) this.f12116O0o00O0o00.get(i)).f12174O000oO000o);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getMaxLine() {
        return this.f12113O0OOoO0OOo;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public int getSumOfCrossSize() {
        int size = this.f12116O0o00O0o00.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((C4971oOooooOooo) this.f12116O0o00O0o00.get(i2)).f12176O0O0oO0O0o;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRtl() {
        return this.f12114O0Oo0O0Oo0;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m10264o0000o0000(RecyclerView.Recycler recycler, oOoOoOoO oooooooo) {
        int childCount;
        View childAt;
        if (oooooooo.f12148O00ooO00oo < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i = this.f12117O0o0OO0o0O.f12167oOoOoOoO[getPosition(childAt)];
        int i2 = -1;
        if (i == -1) {
            return;
        }
        C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(i);
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                break;
            }
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!m10239O0oooO0ooo(childAt2, oooooooo.f12148O00ooO00oo)) {
                    break;
                }
                if (c4971oOooooOooo.f12185O0oOoO0oOo != getPosition(childAt2)) {
                    continue;
                } else if (i >= this.f12116O0o00O0o00.size() - 1) {
                    i2 = i3;
                    break;
                } else {
                    i += oooooooo.f12151O0Oo0O0Oo0;
                    c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(i);
                    i2 = i3;
                }
            }
            i3++;
        }
        recycleChildren(recycler, 0, i2);
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final void m10265o000Oo000O() {
        int layoutDirection = getLayoutDirection();
        int i = this.f12135oOOoooOOoo;
        if (i == 0) {
            this.f12114O0Oo0O0Oo0 = layoutDirection == 1;
            this.f12115O0OooO0Ooo = this.f12110O000oO000o == 2;
            return;
        }
        if (i == 1) {
            this.f12114O0Oo0O0Oo0 = layoutDirection != 1;
            this.f12115O0OooO0Ooo = this.f12110O000oO000o == 2;
            return;
        }
        if (i == 2) {
            boolean z = layoutDirection == 1;
            this.f12114O0Oo0O0Oo0 = z;
            if (this.f12110O000oO000o == 2) {
                this.f12114O0Oo0O0Oo0 = !z;
            }
            this.f12115O0OooO0Ooo = false;
            return;
        }
        if (i != 3) {
            this.f12114O0Oo0O0Oo0 = false;
            this.f12115O0OooO0Ooo = false;
            return;
        }
        boolean z2 = layoutDirection == 1;
        this.f12114O0Oo0O0Oo0 = z2;
        if (this.f12110O000oO000o == 2) {
            this.f12114O0Oo0O0Oo0 = !z2;
        }
        this.f12115O0OooO0Ooo = true;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public void m10266o000oo000o(int i) {
        int i2 = this.f12112O0O0oO0O0o;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                m10241OOOoOOOo();
            }
            this.f12112O0O0oO0O0o = i;
            requestLayout();
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final void m10267o000o000() {
        int heightMode = mo10208O0OooO0Ooo() ? getHeightMode() : getWidthMode();
        this.f12120O0oOOO0oOO.f12156oOooooOooo = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public void m10268o00O0o00O0(int i) {
        if (this.f12135oOOoooOOoo != i) {
            removeAllViews();
            this.f12135oOOoooOOoo = i;
            this.f12122O0oo0O0oo0 = null;
            this.f12124O0ooO0oo = null;
            m10241OOOoOOOo();
            requestLayout();
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public void m10269o00OOo00OO(int i) {
        if (this.f12111O00ooO00oo != i) {
            this.f12111O00ooO00oo = i;
            requestLayout();
        }
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public final boolean m10270o00Ooo00Oo(RecyclerView.State state, C4969oOooooOooo c4969oOooooOooo) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewM10246Oo0OoOo0Oo = c4969oOooooOooo.f12157O000oO000o ? m10246Oo0OoOo0Oo(state.getItemCount()) : m10244Oo00oOo00o(state.getItemCount());
        if (viewM10246Oo0OoOo0Oo == null) {
            return false;
        }
        c4969oOooooOooo.m10338O0oooO0ooo(viewM10246Oo0OoOo0Oo);
        if (state.isPreLayout() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.f12122O0oo0O0oo0.getDecoratedStart(viewM10246Oo0OoOo0Oo) < this.f12122O0oo0O0oo0.getEndAfterPadding() && this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10246Oo0OoOo0Oo) >= this.f12122O0oo0O0oo0.getStartAfterPadding()) {
            return true;
        }
        c4969oOooooOooo.f12162oOoOoOoO = c4969oOooooOooo.f12157O000oO000o ? this.f12122O0oo0O0oo0.getEndAfterPadding() : this.f12122O0oo0O0oo0.getStartAfterPadding();
        return true;
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public void m10271o00Oo00O(int i) {
        if (i == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i2 = this.f12110O000oO000o;
        if (i2 != i) {
            if (i2 == 0 || i == 0) {
                removeAllViews();
                m10241OOOoOOOo();
            }
            this.f12110O000oO000o = i;
            this.f12122O0oo0O0oo0 = null;
            this.f12124O0ooO0oo = null;
            requestLayout();
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public final boolean m10272o00o0o00o0(RecyclerView.State state, C4969oOooooOooo c4969oOooooOooo, SavedState savedState) {
        int i;
        View childAt;
        if (!state.isPreLayout() && (i = this.f12125OOOoOOOo) != -1) {
            if (i >= 0 && i < state.getItemCount()) {
                c4969oOooooOooo.f12163oOooOoOooO = this.f12125OOOoOOOo;
                c4969oOooooOooo.f12164oOooooOooo = this.f12117O0o0OO0o0O.f12167oOoOoOoO[c4969oOooooOooo.f12163oOooOoOooO];
                SavedState savedState2 = this.f12123O0oooO0ooo;
                if (savedState2 != null && savedState2.m10287O0o0OO0o0O(state.getItemCount())) {
                    c4969oOooooOooo.f12162oOoOoOoO = this.f12122O0oo0O0oo0.getStartAfterPadding() + savedState.f12145O000oO000o;
                    c4969oOooooOooo.f12159O0O0oO0O0o = true;
                    c4969oOooooOooo.f12164oOooooOooo = -1;
                    return true;
                }
                if (this.f12126OOo0OOo0 != Integer.MIN_VALUE) {
                    if (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) {
                        c4969oOooooOooo.f12162oOoOoOoO = this.f12122O0oo0O0oo0.getStartAfterPadding() + this.f12126OOo0OOo0;
                    } else {
                        c4969oOooooOooo.f12162oOoOoOoO = this.f12126OOo0OOo0 - this.f12122O0oo0O0oo0.getEndPadding();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.f12125OOOoOOOo);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                        c4969oOooooOooo.f12157O000oO000o = this.f12125OOOoOOOo < getPosition(childAt);
                    }
                    c4969oOooooOooo.m10339O0ooO0oo();
                } else {
                    if (this.f12122O0oo0O0oo0.getDecoratedMeasurement(viewFindViewByPosition) > this.f12122O0oo0O0oo0.getTotalSpace()) {
                        c4969oOooooOooo.m10339O0ooO0oo();
                        return true;
                    }
                    if (this.f12122O0oo0O0oo0.getDecoratedStart(viewFindViewByPosition) - this.f12122O0oo0O0oo0.getStartAfterPadding() < 0) {
                        c4969oOooooOooo.f12162oOoOoOoO = this.f12122O0oo0O0oo0.getStartAfterPadding();
                        c4969oOooooOooo.f12157O000oO000o = false;
                        return true;
                    }
                    if (this.f12122O0oo0O0oo0.getEndAfterPadding() - this.f12122O0oo0O0oo0.getDecoratedEnd(viewFindViewByPosition) < 0) {
                        c4969oOooooOooo.f12162oOoOoOoO = this.f12122O0oo0O0oo0.getEndAfterPadding();
                        c4969oOooooOooo.f12157O000oO000o = true;
                        return true;
                    }
                    c4969oOooooOooo.f12162oOoOoOoO = c4969oOooooOooo.f12157O000oO000o ? this.f12122O0oo0O0oo0.getDecoratedEnd(viewFindViewByPosition) + this.f12122O0oo0O0oo0.getTotalSpaceChange() : this.f12122O0oo0O0oo0.getDecoratedStart(viewFindViewByPosition);
                }
                return true;
            }
            this.f12125OOOoOOOo = -1;
            this.f12126OOo0OOo0 = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public final void m10273o00ooo00oo(RecyclerView.State state, C4969oOooooOooo c4969oOooooOooo) {
        if (m10272o00o0o00o0(state, c4969oOooooOooo, this.f12123O0oooO0ooo) || m10270o00Ooo00Oo(state, c4969oOooooOooo)) {
            return;
        }
        c4969oOooooOooo.m10339O0ooO0oo();
        c4969oOooooOooo.f12163oOooOoOooO = 0;
        c4969oOooooOooo.f12164oOooooOooo = 0;
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public final void m10274o0O0Oo0O0O(int i) {
        int i2;
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = false;
        if (mo10208O0OooO0Ooo()) {
            int i4 = this.f12127OOoOOOoO;
            if (i4 != Integer.MIN_VALUE && i4 != width) {
                z = true;
            }
            i2 = this.f12120O0oOOO0oOO.f12156oOooooOooo ? this.f12131Oo0o0Oo0o0.getResources().getDisplayMetrics().heightPixels : this.f12120O0oOOO0oOO.f12155oOooOoOooO;
        } else {
            int i5 = this.f12128Oo00oOo00o;
            if (i5 != Integer.MIN_VALUE && i5 != height) {
                z = true;
            }
            i2 = this.f12120O0oOOO0oOO.f12156oOooooOooo ? this.f12131Oo0o0Oo0o0.getResources().getDisplayMetrics().widthPixels : this.f12120O0oOOO0oOO.f12155oOooOoOooO;
        }
        int i6 = i2;
        this.f12127OOoOOOoO = width;
        this.f12128Oo00oOo00o = height;
        int i7 = this.f12134OoO0OoO0;
        if (i7 == -1 && (this.f12125OOOoOOOo != -1 || z)) {
            if (this.f12121O0oOoO0oOo.f12157O000oO000o) {
                return;
            }
            this.f12116O0o00O0o00.clear();
            this.f12133OoO0oOoO0o.m10394oOooOoOooO();
            if (mo10208O0OooO0Ooo()) {
                this.f12117O0o0OO0o0O.m10341O000oO000o(this.f12133OoO0oOoO0o, iMakeMeasureSpec, iMakeMeasureSpec2, i6, this.f12121O0oOoO0oOo.f12163oOooOoOooO, this.f12116O0o00O0o00);
            } else {
                this.f12117O0o0OO0o0O.m10344O0OOoO0OOo(this.f12133OoO0oOoO0o, iMakeMeasureSpec, iMakeMeasureSpec2, i6, this.f12121O0oOoO0oOo.f12163oOooOoOooO, this.f12116O0o00O0o00);
            }
            this.f12116O0o00O0o00 = this.f12133OoO0oOoO0o.f12172oOooOoOooO;
            this.f12117O0o0OO0o0O.m10352O0oOoO0oOo(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f12117O0o0OO0o0O.m10385o00Ooo00Oo();
            C4969oOooooOooo c4969oOooooOooo = this.f12121O0oOoO0oOo;
            c4969oOooooOooo.f12164oOooooOooo = this.f12117O0o0OO0o0O.f12167oOoOoOoO[c4969oOooooOooo.f12163oOooOoOooO];
            this.f12120O0oOOO0oOO.f12154oOoOoOoO = this.f12121O0oOoO0oOo.f12164oOooooOooo;
            return;
        }
        int iMin = i7 != -1 ? Math.min(i7, this.f12121O0oOoO0oOo.f12163oOooOoOooO) : this.f12121O0oOoO0oOo.f12163oOooOoOooO;
        this.f12133OoO0oOoO0o.m10394oOooOoOooO();
        if (!mo10208O0OooO0Ooo()) {
            i3 = iMin;
            if (this.f12116O0o00O0o00.size() > 0) {
                this.f12117O0o0OO0o0O.m10346O0OooO0Ooo(this.f12116O0o00O0o00, i3);
                iMin = i3;
                this.f12117O0o0OO0o0O.m10392oOooooOooo(this.f12133OoO0oOoO0o, iMakeMeasureSpec2, iMakeMeasureSpec, i6, iMin, this.f12121O0oOoO0oOo.f12163oOooOoOooO, this.f12116O0o00O0o00);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i3 = iMin;
            } else {
                this.f12117O0o0OO0o0O.m10354O0oooO0ooo(i);
                this.f12117O0o0OO0o0O.m10343O0O0oO0O0o(this.f12133OoO0oOoO0o, iMakeMeasureSpec, iMakeMeasureSpec2, i6, 0, this.f12116O0o00O0o00);
            }
        } else if (this.f12116O0o00O0o00.size() > 0) {
            this.f12117O0o0OO0o0O.m10346O0OooO0Ooo(this.f12116O0o00O0o00, iMin);
            this.f12117O0o0OO0o0O.m10392oOooooOooo(this.f12133OoO0oOoO0o, iMakeMeasureSpec, iMakeMeasureSpec2, i6, iMin, this.f12121O0oOoO0oOo.f12163oOooOoOooO, this.f12116O0o00O0o00);
            i3 = iMin;
        } else {
            i3 = iMin;
            this.f12117O0o0OO0o0O.m10354O0oooO0ooo(i);
            this.f12117O0o0OO0o0O.m10389oOOoooOOoo(this.f12133OoO0oOoO0o, iMakeMeasureSpec, iMakeMeasureSpec2, i6, 0, this.f12116O0o00O0o00);
        }
        this.f12116O0o00O0o00 = this.f12133OoO0oOoO0o.f12172oOooOoOooO;
        this.f12117O0o0OO0o0O.m10353O0oo0O0oo0(iMakeMeasureSpec, iMakeMeasureSpec2, i3);
        this.f12117O0o0OO0o0O.m10387o00o0o00o0(i3);
    }

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public final void m10275o0O0oo0O0o(int i, int i2) {
        this.f12120O0oOOO0oOO.f12151O0Oo0O0Oo0 = i;
        boolean zMo10208O0OooO0Ooo = mo10208O0OooO0Ooo();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z = !zMo10208O0OooO0Ooo && this.f12114O0Oo0O0Oo0;
        if (i == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.f12120O0oOOO0oOO.f12147O000oO000o = this.f12122O0oo0O0oo0.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View viewM10247Oo0o0Oo0o0 = m10247Oo0o0Oo0o0(childAt, (C4971oOooooOooo) this.f12116O0o00O0o00.get(this.f12117O0o0OO0o0O.f12167oOoOoOoO[position]));
            this.f12120O0oOOO0oOO.f12150O0OOoO0OOo = 1;
            oOoOoOoO oooooooo = this.f12120O0oOOO0oOO;
            oooooooo.f12153oOOoooOOoo = position + oooooooo.f12150O0OOoO0OOo;
            if (this.f12117O0o0OO0o0O.f12167oOoOoOoO.length <= this.f12120O0oOOO0oOO.f12153oOOoooOOoo) {
                this.f12120O0oOOO0oOO.f12154oOoOoOoO = -1;
            } else {
                oOoOoOoO oooooooo2 = this.f12120O0oOOO0oOO;
                oooooooo2.f12154oOoOoOoO = this.f12117O0o0OO0o0O.f12167oOoOoOoO[oooooooo2.f12153oOOoooOOoo];
            }
            if (z) {
                this.f12120O0oOOO0oOO.f12147O000oO000o = this.f12122O0oo0O0oo0.getDecoratedStart(viewM10247Oo0o0Oo0o0);
                this.f12120O0oOOO0oOO.f12148O00ooO00oo = (-this.f12122O0oo0O0oo0.getDecoratedStart(viewM10247Oo0o0Oo0o0)) + this.f12122O0oo0O0oo0.getStartAfterPadding();
                oOoOoOoO oooooooo3 = this.f12120O0oOOO0oOO;
                oooooooo3.f12148O00ooO00oo = Math.max(oooooooo3.f12148O00ooO00oo, 0);
            } else {
                this.f12120O0oOOO0oOO.f12147O000oO000o = this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10247Oo0o0Oo0o0);
                this.f12120O0oOOO0oOO.f12148O00ooO00oo = this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10247Oo0o0Oo0o0) - this.f12122O0oo0O0oo0.getEndAfterPadding();
            }
            if ((this.f12120O0oOOO0oOO.f12154oOoOoOoO == -1 || this.f12120O0oOOO0oOO.f12154oOoOoOoO > this.f12116O0o00O0o00.size() - 1) && this.f12120O0oOOO0oOO.f12153oOOoooOOoo <= getFlexItemCount()) {
                int i3 = i2 - this.f12120O0oOOO0oOO.f12148O00ooO00oo;
                this.f12133OoO0oOoO0o.m10394oOooOoOooO();
                if (i3 > 0) {
                    if (zMo10208O0OooO0Ooo) {
                        this.f12117O0o0OO0o0O.m10389oOOoooOOoo(this.f12133OoO0oOoO0o, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.f12120O0oOOO0oOO.f12153oOOoooOOoo, this.f12116O0o00O0o00);
                    } else {
                        this.f12117O0o0OO0o0O.m10343O0O0oO0O0o(this.f12133OoO0oOoO0o, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.f12120O0oOOO0oOO.f12153oOOoooOOoo, this.f12116O0o00O0o00);
                    }
                    this.f12117O0o0OO0o0O.m10353O0oo0O0oo0(iMakeMeasureSpec, iMakeMeasureSpec2, this.f12120O0oOOO0oOO.f12153oOOoooOOoo);
                    this.f12117O0o0OO0o0O.m10387o00o0o00o0(this.f12120O0oOOO0oOO.f12153oOOoooOOoo);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.f12120O0oOOO0oOO.f12147O000oO000o = this.f12122O0oo0O0oo0.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View viewM10245Oo0OOOo0OO = m10245Oo0OOOo0OO(childAt2, (C4971oOooooOooo) this.f12116O0o00O0o00.get(this.f12117O0o0OO0o0O.f12167oOoOoOoO[position2]));
            this.f12120O0oOOO0oOO.f12150O0OOoO0OOo = 1;
            int i4 = this.f12117O0o0OO0o0O.f12167oOoOoOoO[position2];
            if (i4 == -1) {
                i4 = 0;
            }
            if (i4 > 0) {
                this.f12120O0oOOO0oOO.f12153oOOoooOOoo = position2 - ((C4971oOooooOooo) this.f12116O0o00O0o00.get(i4 - 1)).m10398oOooooOooo();
            } else {
                this.f12120O0oOOO0oOO.f12153oOOoooOOoo = -1;
            }
            this.f12120O0oOOO0oOO.f12154oOoOoOoO = i4 > 0 ? i4 - 1 : 0;
            if (z) {
                this.f12120O0oOOO0oOO.f12147O000oO000o = this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10245Oo0OOOo0OO);
                this.f12120O0oOOO0oOO.f12148O00ooO00oo = this.f12122O0oo0O0oo0.getDecoratedEnd(viewM10245Oo0OOOo0OO) - this.f12122O0oo0O0oo0.getEndAfterPadding();
                oOoOoOoO oooooooo4 = this.f12120O0oOOO0oOO;
                oooooooo4.f12148O00ooO00oo = Math.max(oooooooo4.f12148O00ooO00oo, 0);
            } else {
                this.f12120O0oOOO0oOO.f12147O000oO000o = this.f12122O0oo0O0oo0.getDecoratedStart(viewM10245Oo0OOOo0OO);
                this.f12120O0oOOO0oOO.f12148O00ooO00oo = (-this.f12122O0oo0O0oo0.getDecoratedStart(viewM10245Oo0OOOo0OO)) + this.f12122O0oo0O0oo0.getStartAfterPadding();
            }
        }
        oOoOoOoO oooooooo5 = this.f12120O0oOOO0oOO;
        oooooooo5.f12155oOooOoOooO = i2 - oooooooo5.f12148O00ooO00oo;
    }

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public final void m10276o0OO0o0OO0(C4969oOooooOooo c4969oOooooOooo, boolean z, boolean z2) {
        if (z2) {
            m10267o000o000();
        } else {
            this.f12120O0oOOO0oOO.f12156oOooooOooo = false;
        }
        if (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) {
            this.f12120O0oOOO0oOO.f12155oOooOoOooO = this.f12122O0oo0O0oo0.getEndAfterPadding() - c4969oOooooOooo.f12162oOoOoOoO;
        } else {
            this.f12120O0oOOO0oOO.f12155oOooOoOooO = c4969oOooooOooo.f12162oOoOoOoO - getPaddingRight();
        }
        this.f12120O0oOOO0oOO.f12153oOOoooOOoo = c4969oOooooOooo.f12163oOooOoOooO;
        this.f12120O0oOOO0oOO.f12150O0OOoO0OOo = 1;
        this.f12120O0oOOO0oOO.f12151O0Oo0O0Oo0 = 1;
        this.f12120O0oOOO0oOO.f12147O000oO000o = c4969oOooooOooo.f12162oOoOoOoO;
        this.f12120O0oOOO0oOO.f12148O00ooO00oo = Integer.MIN_VALUE;
        this.f12120O0oOOO0oOO.f12154oOoOoOoO = c4969oOooooOooo.f12164oOooooOooo;
        if (!z || this.f12116O0o00O0o00.size() <= 1 || c4969oOooooOooo.f12164oOooooOooo < 0 || c4969oOooooOooo.f12164oOooooOooo >= this.f12116O0o00O0o00.size() - 1) {
            return;
        }
        C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(c4969oOooooOooo.f12164oOooooOooo);
        oOoOoOoO.m10298O0o0OO0o0O(this.f12120O0oOOO0oOO);
        oOoOoOoO.m10307OOo0OOo0(this.f12120O0oOOO0oOO, c4971oOooooOooo.m10398oOooooOooo());
    }

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public final void m10277o0OOo0OO(C4969oOooooOooo c4969oOooooOooo, boolean z, boolean z2) {
        if (z2) {
            m10267o000o000();
        } else {
            this.f12120O0oOOO0oOO.f12156oOooooOooo = false;
        }
        if (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) {
            this.f12120O0oOOO0oOO.f12155oOooOoOooO = c4969oOooooOooo.f12162oOoOoOoO - this.f12122O0oo0O0oo0.getStartAfterPadding();
        } else {
            this.f12120O0oOOO0oOO.f12155oOooOoOooO = (this.f12132Oo0oOOo0oO.getWidth() - c4969oOooooOooo.f12162oOoOoOoO) - this.f12122O0oo0O0oo0.getStartAfterPadding();
        }
        this.f12120O0oOOO0oOO.f12153oOOoooOOoo = c4969oOooooOooo.f12163oOooOoOooO;
        this.f12120O0oOOO0oOO.f12150O0OOoO0OOo = 1;
        this.f12120O0oOOO0oOO.f12151O0Oo0O0Oo0 = -1;
        this.f12120O0oOOO0oOO.f12147O000oO000o = c4969oOooooOooo.f12162oOoOoOoO;
        this.f12120O0oOOO0oOO.f12148O00ooO00oo = Integer.MIN_VALUE;
        this.f12120O0oOOO0oOO.f12154oOoOoOoO = c4969oOooooOooo.f12164oOooooOooo;
        if (!z || c4969oOooooOooo.f12164oOooooOooo <= 0 || this.f12116O0o00O0o00.size() <= c4969oOooooOooo.f12164oOooooOooo) {
            return;
        }
        C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) this.f12116O0o00O0o00.get(c4969oOooooOooo.f12164oOooooOooo);
        oOoOoOoO.m10299O0o0oO0o0o(this.f12120O0oOOO0oOO);
        oOoOoOoO.m10308OOoOOOoO(this.f12120O0oOOO0oOO, c4971oOooooOooo.m10398oOooooOooo());
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public int mo10226oOOoooOOoo(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo10208O0OooO0Ooo()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo10227oOoOoOoO(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo10228oOooOoOooO(View view, int i, int i2, C4971oOooooOooo c4971oOooooOooo) {
        calculateItemDecorationsForChild(view, f12109OoO0OOoO0O);
        if (mo10208O0OooO0Ooo()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            c4971oOooooOooo.f12174O000oO000o += leftDecorationWidth;
            c4971oOooooOooo.f12175O00ooO00oo += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            c4971oOooooOooo.f12174O000oO000o += topDecorationHeight;
            c4971oOooooOooo.f12175O00ooO00oo += topDecorationHeight;
        }
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public View mo10229oOooooOooo(int i) {
        View view = (View) this.f12130Oo0OoOo0Oo.get(i);
        return view != null ? view : this.f12118O0o0oO0o0o.getViewForPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f12132Oo0oOOo0oO = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f12129Oo0OOOo0OO) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        m10278oo000oo000(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        m10278oo000oo000(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        m10278oo000oo000(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        m10278oo000oo000(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        this.f12118O0o0oO0o0o = recycler;
        this.f12119O0oO0O0oO0 = state;
        int itemCount = state.getItemCount();
        if (itemCount == 0 && state.isPreLayout()) {
            return;
        }
        m10265o000Oo000O();
        m10242OOo0OOo0();
        ensureLayoutState();
        this.f12117O0o0OO0o0O.m10356OOOoOOOo(itemCount);
        this.f12117O0o0OO0o0O.m10357OOo0OOo0(itemCount);
        this.f12117O0o0OO0o0O.m10354O0oooO0ooo(itemCount);
        this.f12120O0oOOO0oOO.f12152O0OooO0Ooo = false;
        SavedState savedState = this.f12123O0oooO0ooo;
        if (savedState != null && savedState.m10287O0o0OO0o0O(itemCount)) {
            this.f12125OOOoOOOo = this.f12123O0oooO0ooo.f12146oOOoooOOoo;
        }
        if (!this.f12121O0oOoO0oOo.f12158O00ooO00oo || this.f12125OOOoOOOo != -1 || this.f12123O0oooO0ooo != null) {
            this.f12121O0oOoO0oOo.m10340OOOoOOOo();
            m10273o00ooo00oo(state, this.f12121O0oOoO0oOo);
            this.f12121O0oOoO0oOo.f12158O00ooO00oo = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f12121O0oOoO0oOo.f12157O000oO000o) {
            m10277o0OOo0OO(this.f12121O0oOoO0oOo, false, true);
        } else {
            m10276o0OO0o0OO0(this.f12121O0oOoO0oOo, false, true);
        }
        m10274o0O0Oo0O0O(itemCount);
        m10243OOoOOOoO(recycler, state, this.f12120O0oOOO0oOO);
        if (this.f12121O0oOoO0oOo.f12157O000oO000o) {
            i2 = this.f12120O0oOOO0oOO.f12147O000oO000o;
            m10276o0OO0o0OO0(this.f12121O0oOoO0oOo, true, false);
            m10243OOoOOOoO(recycler, state, this.f12120O0oOOO0oOO);
            i = this.f12120O0oOOO0oOO.f12147O000oO000o;
        } else {
            i = this.f12120O0oOOO0oOO.f12147O000oO000o;
            m10277o0OOo0OO(this.f12121O0oOoO0oOo, true, false);
            m10243OOoOOOoO(recycler, state, this.f12120O0oOOO0oOO);
            i2 = this.f12120O0oOOO0oOO.f12147O000oO000o;
        }
        if (getChildCount() > 0) {
            if (this.f12121O0oOoO0oOo.f12157O000oO000o) {
                fixLayoutStartGap(i2 + fixLayoutEndGap(i, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i + fixLayoutStartGap(i2, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f12123O0oooO0ooo = null;
        this.f12125OOOoOOOo = -1;
        this.f12126OOo0OOo0 = Integer.MIN_VALUE;
        this.f12134OoO0OoO0 = -1;
        this.f12121O0oOoO0oOo.m10340OOOoOOOo();
        this.f12130Oo0OoOo0Oo.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f12123O0oooO0ooo = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.f12123O0oooO0ooo != null) {
            return new SavedState(this.f12123O0oooO0ooo);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.m10288O0o0oO0o0o();
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.f12146oOOoooOOoo = getPosition(childClosestToStart);
        savedState.f12145O000oO000o = this.f12122O0oo0O0oo0.getDecoratedStart(childClosestToStart) - this.f12122O0oo0O0oo0.getStartAfterPadding();
        return savedState;
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public final void m10278oo000oo000(int i) {
        if (i >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.f12117O0o0OO0o0O.m10356OOOoOOOo(childCount);
        this.f12117O0o0OO0o0O.m10357OOo0OOo0(childCount);
        this.f12117O0o0OO0o0O.m10354O0oooO0ooo(childCount);
        if (i >= this.f12117O0o0OO0o0O.f12167oOoOoOoO.length) {
            return;
        }
        this.f12134OoO0OoO0 = i;
        View childClosestToStart = getChildClosestToStart();
        if (childClosestToStart == null) {
            return;
        }
        this.f12125OOOoOOOo = getPosition(childClosestToStart);
        if (mo10208O0OooO0Ooo() || !this.f12114O0Oo0O0Oo0) {
            this.f12126OOo0OOo0 = this.f12122O0oo0O0oo0.getDecoratedStart(childClosestToStart) - this.f12122O0oo0O0oo0.getStartAfterPadding();
        } else {
            this.f12126OOo0OOo0 = this.f12122O0oo0O0oo0.getDecoratedEnd(childClosestToStart) + this.f12122O0oo0O0oo0.getEndPadding();
        }
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, recycler);
            i2--;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!mo10208O0OooO0Ooo() || this.f12110O000oO000o == 0) {
            int iM10256Ooo00Ooo00 = m10256Ooo00Ooo00(i, recycler, state);
            this.f12130Oo0OoOo0Oo.clear();
            return iM10256Ooo00Ooo00;
        }
        int iM10257Ooo0OOoo0O = m10257Ooo0OOoo0O(i);
        C4969oOooooOooo.m10328O0o0OO0o0O(this.f12121O0oOoO0oOo, iM10257Ooo0OOoo0O);
        this.f12124O0ooO0oo.offsetChildren(-iM10257Ooo0OOoo0O);
        return iM10257Ooo0OOoo0O;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.f12125OOOoOOOo = i;
        this.f12126OOo0OOo0 = Integer.MIN_VALUE;
        SavedState savedState = this.f12123O0oooO0ooo;
        if (savedState != null) {
            savedState.m10288O0o0oO0o0o();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (mo10208O0OooO0Ooo() || (this.f12110O000oO000o == 0 && !mo10208O0OooO0Ooo())) {
            int iM10256Ooo00Ooo00 = m10256Ooo00Ooo00(i, recycler, state);
            this.f12130Oo0OoOo0Oo.clear();
            return iM10256Ooo00Ooo00;
        }
        int iM10257Ooo0OOoo0O = m10257Ooo0OOoo0O(i);
        C4969oOooooOooo.m10328O0o0OO0o0O(this.f12121O0oOoO0oOo, iM10257Ooo0OOoo0O);
        this.f12124O0ooO0oo.offsetChildren(-iM10257Ooo0OOoo0O);
        return iM10257Ooo0OOoo0O;
    }

    @Override // com.google.android.flexbox.oOooOoOooO
    public void setFlexLines(List list) {
        this.f12116O0o00O0o00 = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new oOooOoOooO();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f12145O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f12146oOOoooOOoo;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$SavedState$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public final boolean m10287O0o0OO0o0O(int i) {
            int i2 = this.f12146oOOoooOOoo;
            return i2 >= 0 && i2 < i;
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public final void m10288O0o0oO0o0o() {
            this.f12146oOOoooOOoo = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f12146oOOoooOOoo + ", mAnchorOffset=" + this.f12145O000oO000o + AbstractJsonLexerKt.END_OBJ;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f12146oOOoooOOoo);
            parcel.writeInt(this.f12145O000oO000o);
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.f12146oOOoooOOoo = parcel.readInt();
            this.f12145O000oO000o = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.f12146oOOoooOOoo = savedState.f12146oOOoooOOoo;
            this.f12145O000oO000o = savedState.f12145O000oO000o;
        }
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.f12113O0OOoO0OOo = -1;
        this.f12116O0o00O0o00 = new ArrayList();
        this.f12117O0o0OO0o0O = new com.google.android.flexbox.oOoOoOoO(this);
        this.f12121O0oOoO0oOo = new C4969oOooooOooo();
        this.f12125OOOoOOOo = -1;
        this.f12126OOo0OOo0 = Integer.MIN_VALUE;
        this.f12127OOoOOOoO = Integer.MIN_VALUE;
        this.f12128Oo00oOo00o = Integer.MIN_VALUE;
        this.f12130Oo0OoOo0Oo = new SparseArray();
        this.f12134OoO0OoO0 = -1;
        this.f12133OoO0oOoO0o = new oOoOoOoO.C4970oOooooOooo();
        m10268o00O0o00O0(i);
        m10271o00Oo00O(i2);
        m10266o000oo000o(4);
        this.f12131Oo0o0Oo0o0 = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        m10278oo000oo000(i);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new oOooOoOooO();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public float f12136O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f12137O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public float f12138O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public int f12139O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f12140O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public int f12141O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public int f12142O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public boolean f12143O0o0OO0o0O;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public float f12144oOOoooOOoo;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$LayoutParams$oOooOęoOooOၑę, reason: invalid class name */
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
            this.f12144oOOoooOOoo = 0.0f;
            this.f12136O000oO000o = 1.0f;
            this.f12137O00ooO00oo = -1;
            this.f12138O0O0oO0O0o = -1.0f;
            this.f12141O0OooO0Ooo = ViewCompat.MEASURED_SIZE_MASK;
            this.f12142O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O0OooūO0Oooېū */
        public int mo10182O0OooO0Ooo() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public int mo10183O0o00O0o00() {
            return this.f12137O00ooO00oo;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O0oO0űO0oO0ƙű */
        public float mo10184O0oO0O0oO0() {
            return this.f12136O000oO000o;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: OOOoźOOOoօź */
        public void mo10185OOOoOOOo(int i) {
            this.f12140O0Oo0O0Oo0 = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo00oƀOo00oરƀ */
        public float mo10186Oo00oOo00o() {
            return this.f12144oOOoooOOoo;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo0OOƂOo0OOஐƂ */
        public float mo10187Oo0OOOo0OO() {
            return this.f12138O0O0oO0O0o;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo0OoƃOo0Oo෦ƃ */
        public boolean mo10188Oo0OoOo0Oo() {
            return this.f12143O0o0OO0o0O;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Oo0oOƆOo0oOࡂƆ */
        public int mo10189Oo0oOOo0oO() {
            return this.f12141O0OooO0Ooo;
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
            return this.f12140O0Oo0O0Oo0;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Ooo0OƗOoo0OઘƗ */
        public int mo10193Ooo0OOoo0O() {
            return this.f12142O0o00O0o00;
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
            return 1;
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
            return this.f12139O0OOoO0OOo;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int i) {
            this.f12139O0OOoO0OOo = i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f12144oOOoooOOoo);
            parcel.writeFloat(this.f12136O000oO000o);
            parcel.writeInt(this.f12137O00ooO00oo);
            parcel.writeFloat(this.f12138O0O0oO0O0o);
            parcel.writeInt(this.f12139O0OOoO0OOo);
            parcel.writeInt(this.f12140O0Oo0O0Oo0);
            parcel.writeInt(this.f12141O0OooO0Ooo);
            parcel.writeInt(this.f12142O0o00O0o00);
            parcel.writeByte(this.f12143O0o0OO0o0O ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f12144oOOoooOOoo = 0.0f;
            this.f12136O000oO000o = 1.0f;
            this.f12137O00ooO00oo = -1;
            this.f12138O0O0oO0O0o = -1.0f;
            this.f12141O0OooO0Ooo = ViewCompat.MEASURED_SIZE_MASK;
            this.f12142O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f12144oOOoooOOoo = 0.0f;
            this.f12136O000oO000o = 1.0f;
            this.f12137O00ooO00oo = -1;
            this.f12138O0O0oO0O0o = -1.0f;
            this.f12141O0OooO0Ooo = ViewCompat.MEASURED_SIZE_MASK;
            this.f12142O0o00O0o00 = ViewCompat.MEASURED_SIZE_MASK;
            this.f12144oOOoooOOoo = parcel.readFloat();
            this.f12136O000oO000o = parcel.readFloat();
            this.f12137O00ooO00oo = parcel.readInt();
            this.f12138O0O0oO0O0o = parcel.readFloat();
            this.f12139O0OOoO0OOo = parcel.readInt();
            this.f12140O0Oo0O0Oo0 = parcel.readInt();
            this.f12141O0OooO0Ooo = parcel.readInt();
            this.f12142O0o00O0o00 = parcel.readInt();
            this.f12143O0o0OO0o0O = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f12113O0OOoO0OOo = -1;
        this.f12116O0o00O0o00 = new ArrayList();
        this.f12117O0o0OO0o0O = new com.google.android.flexbox.oOoOoOoO(this);
        this.f12121O0oOoO0oOo = new C4969oOooooOooo();
        this.f12125OOOoOOOo = -1;
        this.f12126OOo0OOo0 = Integer.MIN_VALUE;
        this.f12127OOoOOOoO = Integer.MIN_VALUE;
        this.f12128Oo00oOo00o = Integer.MIN_VALUE;
        this.f12130Oo0OoOo0Oo = new SparseArray();
        this.f12134OoO0OoO0 = -1;
        this.f12133OoO0oOoO0o = new oOoOoOoO.C4970oOooooOooo();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    m10268o00O0o00O0(3);
                } else {
                    m10268o00O0o00O0(2);
                }
            }
        } else if (properties.reverseLayout) {
            m10268o00O0o00O0(1);
        } else {
            m10268o00O0o00O0(0);
        }
        m10271o00Oo00O(1);
        m10266o000oo000o(4);
        this.f12131Oo0o0Oo0o0 = context;
    }
}
