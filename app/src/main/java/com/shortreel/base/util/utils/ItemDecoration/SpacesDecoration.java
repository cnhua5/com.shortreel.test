package com.shortreel.base.util.utils.ItemDecoration;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public class SpacesDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final int[] f13869O0o00O0o00 = {R.attr.listDivider};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f13870O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f13871O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Paint f13872O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f13873O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f13874O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f13875O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f13876oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Rect f13877oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Context f13878oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Drawable f13879oOooooOooo;

    public SpacesDecoration(Context context, int i) {
        this(context, i, 0, 1);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public SpacesDecoration m12238O000oO000o(int i, int i2, float f, float f2) {
        Paint paint = new Paint(1);
        this.f13872O0O0oO0O0o = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f13872O0O0oO0O0o.setColor(ContextCompat.getColor(this.f13878oOooOoOooO, i));
        this.f13873O0OOoO0OOo = i2;
        this.f13874O0Oo0O0Oo0 = m12241oOooOoOooO(f);
        this.f13875O0OooO0Ooo = m12241oOooOoOooO(f2);
        this.f13879oOooooOooo = null;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.f13879oOooooOooo == null && this.f13872O0O0oO0O0o == null) {
            rect.set(0, 0, 0, 0);
            return;
        }
        int itemCount = state.getItemCount() - 1;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        boolean z = this.f13876oOOoooOOoo <= childAdapterPosition && childAdapterPosition <= itemCount - this.f13870O000oO000o;
        if (this.f13871O00ooO00oo == 1) {
            if (!z) {
                rect.set(0, 0, 0, 0);
                return;
            } else {
                Drawable drawable = this.f13879oOooooOooo;
                rect.set(0, 0, 0, drawable != null ? drawable.getIntrinsicHeight() : this.f13873O0OOoO0OOo);
                return;
            }
        }
        if (!z) {
            rect.set(0, 0, 0, 0);
        } else {
            Drawable drawable2 = this.f13879oOooooOooo;
            rect.set(0, 0, drawable2 != null ? drawable2.getIntrinsicWidth() : this.f13873O0OOoO0OOo, 0);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public SpacesDecoration m12239oOOoooOOoo(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.f13871O00ooO00oo = i;
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m12240oOoOoOoO(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int width;
        int i;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            int paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
            i = paddingLeft;
        } else {
            width = recyclerView.getWidth();
            i = 0;
        }
        int i2 = width;
        int childCount = recyclerView.getChildCount();
        int itemCount = state.getItemCount() - 1;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition >= this.f13876oOOoooOOoo && childAdapterPosition <= itemCount - this.f13870O000oO000o) {
                if (this.f13879oOooooOooo != null) {
                    recyclerView.getDecoratedBoundsWithMargins(childAt, this.f13877oOoOoOoO);
                    int iRound = this.f13877oOoOoOoO.bottom + Math.round(childAt.getTranslationY());
                    this.f13879oOooooOooo.setBounds(i, iRound - this.f13879oOooooOooo.getIntrinsicHeight(), i2, iRound);
                    this.f13879oOooooOooo.draw(canvas);
                }
                if (this.f13872O0O0oO0O0o != null) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                    int i4 = this.f13874O0Oo0O0Oo0 + i;
                    int i5 = i2 - this.f13875O0OooO0Ooo;
                    canvas.drawRect(i4, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, i5, this.f13873O0OOoO0OOo + r1, this.f13872O0O0oO0O0o);
                }
            }
        }
        canvas.restore();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m12241oOooOoOooO(float f) {
        return (int) ((f * this.f13878oOooOoOooO.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m12242oOooooOooo(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int height;
        int i;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            int paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
            i = paddingTop;
        } else {
            height = recyclerView.getHeight();
            i = 0;
        }
        int i2 = height;
        int childCount = recyclerView.getChildCount();
        int itemCount = state.getItemCount() - 1;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition >= this.f13876oOOoooOOoo && childAdapterPosition <= itemCount - this.f13870O000oO000o) {
                if (this.f13879oOooooOooo != null) {
                    recyclerView.getDecoratedBoundsWithMargins(childAt, this.f13877oOoOoOoO);
                    int iRound = this.f13877oOoOoOoO.right + Math.round(childAt.getTranslationX());
                    this.f13879oOooooOooo.setBounds(iRound - this.f13879oOooooOooo.getIntrinsicWidth(), i, iRound, i2);
                    this.f13879oOooooOooo.draw(canvas);
                }
                if (this.f13872O0O0oO0O0o != null) {
                    int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
                    canvas.drawRect(right, this.f13874O0Oo0O0Oo0 + i, this.f13873O0OOoO0OOo + right, i2 - this.f13875O0OooO0Ooo, this.f13872O0O0oO0O0o);
                }
            }
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getLayoutManager() != null) {
            if (this.f13879oOooooOooo == null && this.f13872O0O0oO0O0o == null) {
                return;
            }
            if (this.f13871O00ooO00oo == 1) {
                m12240oOoOoOoO(canvas, recyclerView, state);
            } else {
                m12242oOooooOooo(canvas, recyclerView, state);
            }
        }
    }

    public SpacesDecoration(Context context, int i, int i2, int i3) {
        this.f13877oOoOoOoO = new Rect();
        this.f13878oOooOoOooO = context;
        this.f13876oOOoooOOoo = i2;
        this.f13870O000oO000o = i3;
        m12239oOOoooOOoo(i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f13869O0o00O0o00);
        this.f13879oOooooOooo = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
