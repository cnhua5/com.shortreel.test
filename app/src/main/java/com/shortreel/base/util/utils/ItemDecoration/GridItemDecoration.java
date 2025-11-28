package com.shortreel.base.util.utils.ItemDecoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes6.dex */
public class GridItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f13862O000oO000o = 1;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f13863O00ooO00oo = -1;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f13864O0O0oO0O0o = 1;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f13865oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f13866oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f13867oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f13868oOooooOooo;

    public GridItemDecoration(int i, boolean z) {
        this.f13868oOooooOooo = i;
        this.f13866oOoOoOoO = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        boolean zIsFullSpan;
        int spanIndex;
        int i;
        int itemCount = state.getItemCount() - 1;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (this.f13865oOOoooOOoo > childAdapterPosition || childAdapterPosition > itemCount - this.f13862O000oO000o) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            int spanCount = gridLayoutManager.getSpanCount();
            int spanSize = spanSizeLookup.getSpanSize(childAdapterPosition);
            this.f13864O0O0oO0O0o = gridLayoutManager.getOrientation();
            this.f13867oOooOoOooO = spanCount / spanSize;
            int spanIndex2 = spanSizeLookup.getSpanIndex(childAdapterPosition, spanCount) / spanSize;
            int spanGroupIndex = spanSizeLookup.getSpanGroupIndex(childAdapterPosition, spanCount) - this.f13865oOOoooOOoo;
            spanIndex = spanIndex2;
            i = spanGroupIndex;
            zIsFullSpan = false;
        } else {
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
                this.f13864O0O0oO0O0o = staggeredGridLayoutManager.getOrientation();
                spanIndex = layoutParams.getSpanIndex();
                zIsFullSpan = layoutParams.isFullSpan();
                this.f13867oOooOoOooO = staggeredGridLayoutManager.getSpanCount();
            } else {
                zIsFullSpan = false;
                spanIndex = 0;
            }
            i = -1;
        }
        int i2 = childAdapterPosition - this.f13865oOOoooOOoo;
        if (this.f13866oOoOoOoO) {
            if (zIsFullSpan) {
                rect.left = 0;
                rect.right = 0;
            } else if (this.f13864O0O0oO0O0o == 1) {
                int i3 = this.f13868oOooooOooo;
                int i4 = this.f13867oOooOoOooO;
                rect.left = i3 - ((spanIndex * i3) / i4);
                rect.right = ((spanIndex + 1) * i3) / i4;
            } else {
                int i5 = this.f13868oOooooOooo;
                int i6 = this.f13867oOooOoOooO;
                rect.top = i5 - ((spanIndex * i5) / i6);
                rect.bottom = ((spanIndex + 1) * i5) / i6;
            }
            if (i <= -1) {
                if (this.f13863O00ooO00oo == -1 && i2 < this.f13867oOooOoOooO && zIsFullSpan) {
                    this.f13863O00ooO00oo = i2;
                }
                int i7 = this.f13863O00ooO00oo;
                if ((i7 == -1 || i2 < i7) && i2 < this.f13867oOooOoOooO) {
                    if (this.f13864O0O0oO0O0o == 1) {
                        rect.top = this.f13868oOooooOooo;
                    } else {
                        rect.left = this.f13868oOooooOooo;
                    }
                }
            } else if (i < 1 && i2 < this.f13867oOooOoOooO) {
                if (this.f13864O0O0oO0O0o == 1) {
                    rect.top = this.f13868oOooooOooo;
                } else {
                    rect.left = this.f13868oOooooOooo;
                }
            }
            if (this.f13864O0O0oO0O0o == 1) {
                rect.bottom = this.f13868oOooooOooo;
                return;
            } else {
                rect.right = this.f13868oOooooOooo;
                return;
            }
        }
        if (zIsFullSpan) {
            rect.left = 0;
            rect.right = 0;
        } else if (this.f13864O0O0oO0O0o == 1) {
            int i8 = this.f13868oOooooOooo;
            int i9 = this.f13867oOooOoOooO;
            rect.left = (spanIndex * i8) / i9;
            rect.right = i8 - (((spanIndex + 1) * i8) / i9);
        } else {
            int i10 = this.f13868oOooooOooo;
            int i11 = this.f13867oOooOoOooO;
            rect.top = (spanIndex * i10) / i11;
            rect.bottom = i10 - (((spanIndex + 1) * i10) / i11);
        }
        if (i > -1) {
            if (i >= 1) {
                if (this.f13864O0O0oO0O0o == 1) {
                    rect.top = this.f13868oOooooOooo;
                    return;
                } else {
                    rect.left = this.f13868oOooooOooo;
                    return;
                }
            }
            return;
        }
        if (this.f13863O00ooO00oo == -1 && i2 < this.f13867oOooOoOooO && zIsFullSpan) {
            this.f13863O00ooO00oo = i2;
        }
        if (i2 >= this.f13867oOooOoOooO || ((zIsFullSpan && i2 != 0) || !(this.f13863O00ooO00oo == -1 || i2 == 0))) {
            if (this.f13864O0O0oO0O0o == 1) {
                rect.top = this.f13868oOooooOooo;
            } else {
                rect.left = this.f13868oOooooOooo;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public GridItemDecoration m12237oOooOoOooO(int i, int i2) {
        this.f13865oOOoooOOoo = i;
        this.f13862O000oO000o = i2;
        return this;
    }
}
