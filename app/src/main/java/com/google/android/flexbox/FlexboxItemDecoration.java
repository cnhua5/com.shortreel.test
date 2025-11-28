package com.google.android.flexbox;

import android.R;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes4.dex */
public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f12079oOoOoOoO = {R.attr.listDivider};

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Drawable f12080oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f12081oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m10196O000oO000o() {
        return (this.f12081oOooooOooo & 2) > 0;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m10197O00ooO00oo(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List list) {
        if (list.size() == 0 || flexboxLayoutManager.m10254OoOooOoOoo(i) == 0) {
            return;
        }
        if (flexboxLayoutManager.mo10208O0OooO0Ooo()) {
            if (m10199oOOoooOOoo()) {
                rect.top = this.f12080oOooOoOooO.getIntrinsicHeight();
                rect.bottom = 0;
                return;
            } else {
                rect.top = 0;
                rect.bottom = 0;
                return;
            }
        }
        if (m10196O000oO000o()) {
            if (flexboxLayoutManager.isLayoutRtl()) {
                rect.right = this.f12080oOooOoOooO.getIntrinsicWidth();
                rect.left = 0;
            } else {
                rect.left = this.f12080oOooOoOooO.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m10198O0O0oO0O0o(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List list, int i2) {
        if (m10200oOoOoOoO(i, list, flexboxLayoutManager)) {
            return;
        }
        if (flexboxLayoutManager.mo10208O0OooO0Ooo()) {
            if (!m10196O000oO000o()) {
                rect.left = 0;
                rect.right = 0;
                return;
            } else if (flexboxLayoutManager.isLayoutRtl()) {
                rect.right = this.f12080oOooOoOooO.getIntrinsicWidth();
                rect.left = 0;
                return;
            } else {
                rect.left = this.f12080oOooOoOooO.getIntrinsicWidth();
                rect.right = 0;
                return;
            }
        }
        if (!m10199oOOoooOOoo()) {
            rect.top = 0;
            rect.bottom = 0;
        } else if (i2 == 3) {
            rect.bottom = this.f12080oOooOoOooO.getIntrinsicHeight();
            rect.top = 0;
        } else {
            rect.top = this.f12080oOooOoOooO.getIntrinsicHeight();
            rect.bottom = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            return;
        }
        if (!m10199oOOoooOOoo() && !m10196O000oO000o()) {
            rect.set(0, 0, 0, 0);
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
        List listM10253OoOoOOoOoO = flexboxLayoutManager.m10253OoOoOOoOoO();
        m10198O0O0oO0O0o(rect, childAdapterPosition, flexboxLayoutManager, listM10253OoOoOOoOoO, flexboxLayoutManager.getFlexDirection());
        m10197O00ooO00oo(rect, childAdapterPosition, flexboxLayoutManager, listM10253OoOoOOoOoO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m10199oOOoooOOoo() {
        return (this.f12081oOooooOooo & 1) > 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m10200oOoOoOoO(int i, List list, FlexboxLayoutManager flexboxLayoutManager) {
        int iM10254OoOooOoOoo = flexboxLayoutManager.m10254OoOooOoOoo(i);
        if ((iM10254OoOooOoOoo == -1 || iM10254OoOooOoOoo >= flexboxLayoutManager.getFlexLinesInternal().size() || ((C4971oOooooOooo) flexboxLayoutManager.getFlexLinesInternal().get(iM10254OoOooOoOoo)).f12184O0oOOO0oOO != i) && i != 0) {
            return list.size() != 0 && ((C4971oOooooOooo) list.get(list.size() - 1)).f12185O0oOoO0oOo == i - 1;
        }
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m10201oOooOoOooO(Canvas canvas, RecyclerView recyclerView) {
        int top2;
        int intrinsicHeight;
        int left;
        int right;
        int i;
        int iMin;
        int left2;
        if (m10199oOOoooOOoo()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left3 = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right2 = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    intrinsicHeight = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    top2 = this.f12080oOooOoOooO.getIntrinsicHeight() + intrinsicHeight;
                } else {
                    top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    intrinsicHeight = top2 - this.f12080oOooOoOooO.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.mo10208O0OooO0Ooo()) {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    right = childAt.getRight();
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                } else if (flexboxLayoutManager.isLayoutRtl()) {
                    iMin = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + this.f12080oOooOoOooO.getIntrinsicWidth(), right2);
                    left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    this.f12080oOooOoOooO.setBounds(left2, intrinsicHeight, iMin, top2);
                    this.f12080oOooOoOooO.draw(canvas);
                } else {
                    left = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f12080oOooOoOooO.getIntrinsicWidth(), left3);
                    right = childAt.getRight();
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                }
                int i3 = left;
                iMin = right + i;
                left2 = i3;
                this.f12080oOooOoOooO.setBounds(left2, intrinsicHeight, iMin, top2);
                this.f12080oOooOoOooO.draw(canvas);
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m10202oOooooOooo(Canvas canvas, RecyclerView recyclerView) {
        int left;
        int intrinsicWidth;
        int iMax;
        int bottom;
        int i;
        int i2;
        if (m10196O000oO000o()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top2 = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = recyclerView.getChildAt(i3);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.isLayoutRtl()) {
                    intrinsicWidth = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    left = this.f12080oOooOoOooO.getIntrinsicWidth() + intrinsicWidth;
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    intrinsicWidth = left - this.f12080oOooOoOooO.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.mo10208O0OooO0Ooo()) {
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    bottom = childAt.getBottom();
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else if (flexDirection == 3) {
                    int iMin = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.f12080oOooOoOooO.getIntrinsicHeight(), bottom2);
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i2 = iMin;
                    this.f12080oOooOoOooO.setBounds(intrinsicWidth, iMax, left, i2);
                    this.f12080oOooOoOooO.draw(canvas);
                } else {
                    iMax = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f12080oOooOoOooO.getIntrinsicHeight(), top2);
                    bottom = childAt.getBottom();
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                i2 = bottom + i;
                this.f12080oOooOoOooO.setBounds(intrinsicWidth, iMax, left, i2);
                this.f12080oOooOoOooO.draw(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        m10201oOooOoOooO(canvas, recyclerView);
        m10202oOooooOooo(canvas, recyclerView);
    }
}
