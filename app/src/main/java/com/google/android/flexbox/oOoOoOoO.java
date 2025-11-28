package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.widget.CompoundButtonCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.android.flexbox.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long[] f12165O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long[] f12166oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int[] f12167oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final com.google.android.flexbox.oOooOoOooO f12168oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean[] f12169oOooooOooo;

    /* renamed from: com.google.android.flexbox.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş, reason: invalid class name and collision with other inner class name */
    public static class C0280oOoOoOoO implements Comparable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f12170O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f12171oOOoooOOoo;

        public C0280oOoOoOoO() {
        }

        @Override // java.lang.Comparable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(C0280oOoOoOoO c0280oOoOoOoO) {
            int i = this.f12170O000oO000o;
            int i2 = c0280oOoOoOoO.f12170O000oO000o;
            return i != i2 ? i - i2 : this.f12171oOOoooOOoo - c0280oOoOoOoO.f12171oOOoooOOoo;
        }

        public String toString() {
            return "Order{order=" + this.f12170O000oO000o + ", index=" + this.f12171oOOoooOOoo + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* renamed from: com.google.android.flexbox.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C4970oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public List f12172oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f12173oOooooOooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m10394oOooOoOooO() {
            this.f12172oOooOoOooO = null;
            this.f12173oOooooOooo = 0;
        }
    }

    public oOoOoOoO(com.google.android.flexbox.oOooOoOooO oooooooooo) {
        this.f12168oOooOoOooO = oooooooooo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m10341O000oO000o(C4970oOooooOooo c4970oOooooOooo, int i, int i2, int i3, int i4, List list) {
        m10392oOooooOooo(c4970oOooooOooo, i, i2, i3, 0, i4, list);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m10342O00ooO00oo(C4970oOooooOooo c4970oOooooOooo, int i, int i2) {
        m10392oOooooOooo(c4970oOooooOooo, i2, i, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m10343O0O0oO0O0o(C4970oOooooOooo c4970oOooooOooo, int i, int i2, int i3, int i4, List list) {
        m10392oOooooOooo(c4970oOooooOooo, i2, i, i3, i4, -1, list);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m10344O0OOoO0OOo(C4970oOooooOooo c4970oOooooOooo, int i, int i2, int i3, int i4, List list) {
        m10392oOooooOooo(c4970oOooooOooo, i2, i, i3, 0, i4, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m10345O0Oo0O0Oo0(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.mo10195oOooooOooo()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.mo10195oOooooOooo()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.mo10189Oo0oOOo0oO()
            if (r1 <= r3) goto L26
            int r1 = r0.mo10189Oo0oOOo0oO()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.mo10192Ooo00Ooo00()
            if (r2 >= r5) goto L32
            int r2 = r0.mo10192Ooo00Ooo00()
            goto L3e
        L32:
            int r5 = r0.mo10193Ooo0OOoo0O()
            if (r2 <= r5) goto L3d
            int r2 = r0.mo10193Ooo0OOoo0O()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.m10388o00ooo00oo(r8, r1, r0, r7)
            com.google.android.flexbox.oOooOęoOooOၑę r0 = r6.f12168oOooOoOooO
            r0.mo10207O0Oo0O0Oo0(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.oOoOoOoO.m10345O0Oo0O0Oo0(android.view.View, int):void");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m10346O0OooO0Ooo(List list, int i) {
        int i2 = this.f12167oOoOoOoO[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = this.f12167oOoOoOoO;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.f12166oOOoooOOoo;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final List m10347O0o00O0o00(List list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        C4971oOooooOooo c4971oOooooOooo = new C4971oOooooOooo();
        c4971oOooooOooo.f12176O0O0oO0O0o = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(c4971oOooooOooo);
            }
            arrayList.add((C4971oOooooOooo) list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(c4971oOooooOooo);
            }
        }
        return arrayList;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final List m10348O0o0OO0o0O(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            FlexItem flexItem = (FlexItem) this.f12168oOooOoOooO.mo10229oOooooOooo(i2).getLayoutParams();
            C0280oOoOoOoO c0280oOoOoOoO = new C0280oOoOoOoO();
            c0280oOoOoOoO.f12170O000oO000o = flexItem.getOrder();
            c0280oOoOoOoO.f12171oOOoooOOoo = i2;
            arrayList.add(c0280oOoOoOoO);
        }
        return arrayList;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int[] m10349O0o0oO0o0o(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f12168oOooOoOooO.getFlexItemCount();
        return m10383o00O0o00O0(flexItemCount, m10348O0o0OO0o0O(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public int[] m10350O0oO0O0oO0(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f12168oOooOoOooO.getFlexItemCount();
        List listM10348O0o0OO0o0O = m10348O0o0OO0o0O(flexItemCount);
        C0280oOoOoOoO c0280oOoOoOoO = new C0280oOoOoOoO();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            c0280oOoOoOoO.f12170O000oO000o = 1;
        } else {
            c0280oOoOoOoO.f12170O000oO000o = ((FlexItem) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= this.f12168oOooOoOooO.getFlexItemCount()) {
            c0280oOoOoOoO.f12171oOOoooOOoo = flexItemCount;
        } else {
            c0280oOoOoOoO.f12171oOOoooOOoo = i;
            while (i < flexItemCount) {
                ((C0280oOoOoOoO) listM10348O0o0OO0o0O.get(i)).f12171oOOoooOOoo++;
                i++;
            }
        }
        listM10348O0o0OO0o0O.add(c0280oOoOoOoO);
        return m10383o00O0o00O0(flexItemCount + 1, listM10348O0o0OO0o0O, sparseIntArray);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m10351O0oOOO0oOO(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.f12168oOooOoOooO.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        }
        List<C4971oOooooOooo> flexLinesInternal = this.f12168oOooOoOooO.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f12168oOooOoOooO.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                ((C4971oOooooOooo) flexLinesInternal.get(0)).f12176O0O0oO0O0o = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f12168oOooOoOooO.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    C4971oOooooOooo c4971oOooooOooo = new C4971oOooooOooo();
                    c4971oOooooOooo.f12176O0O0oO0O0o = i5;
                    flexLinesInternal.add(0, c4971oOooooOooo);
                    return;
                }
                if (alignContent == 2) {
                    this.f12168oOooOoOooO.setFlexLines(m10347O0o00O0o00(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f = 0.0f;
                    while (i4 < size4) {
                        arrayList.add((C4971oOooooOooo) flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            C4971oOooooOooo c4971oOooooOooo2 = new C4971oOooooOooo();
                            if (i4 == flexLinesInternal.size() - 2) {
                                c4971oOooooOooo2.f12176O0O0oO0O0o = Math.round(f + size3);
                                f = 0.0f;
                            } else {
                                c4971oOooooOooo2.f12176O0O0oO0O0o = Math.round(size3);
                            }
                            int i6 = c4971oOooooOooo2.f12176O0O0oO0O0o;
                            f += size3 - i6;
                            if (f > 1.0f) {
                                c4971oOooooOooo2.f12176O0O0oO0O0o = i6 + 1;
                                f -= 1.0f;
                            } else if (f < -1.0f) {
                                c4971oOooooOooo2.f12176O0O0oO0O0o = i6 - 1;
                                f += 1.0f;
                            }
                            arrayList.add(c4971oOooooOooo2);
                        }
                        i4++;
                    }
                    this.f12168oOooOoOooO.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f12168oOooOoOooO.setFlexLines(m10347O0o00O0o00(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    C4971oOooooOooo c4971oOooooOooo3 = new C4971oOooooOooo();
                    c4971oOooooOooo3.f12176O0O0oO0O0o = size5;
                    for (C4971oOooooOooo c4971oOooooOooo4 : flexLinesInternal) {
                        arrayList2.add(c4971oOooooOooo3);
                        arrayList2.add(c4971oOooooOooo4);
                        arrayList2.add(c4971oOooooOooo3);
                    }
                    this.f12168oOooOoOooO.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        C4971oOooooOooo c4971oOooooOooo5 = (C4971oOooooOooo) flexLinesInternal.get(i4);
                        float f3 = c4971oOooooOooo5.f12176O0O0oO0O0o + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        c4971oOooooOooo5.f12176O0O0oO0O0o = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void m10352O0oOoO0oOo(int i, int i2) {
        m10353O0oo0O0oo0(i, i2, 0);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m10353O0oo0O0oo0(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int i5;
        m10355O0ooO0oo(this.f12168oOooOoOooO.getFlexItemCount());
        if (i3 >= this.f12168oOooOoOooO.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f12168oOooOoOooO.getFlexDirection();
        int flexDirection2 = this.f12168oOooOoOooO.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.f12168oOooOoOooO.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f12168oOooOoOooO.getPaddingLeft();
            paddingRight = this.f12168oOooOoOooO.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.f12168oOooOoOooO.getLargestMainSize();
            }
            paddingLeft = this.f12168oOooOoOooO.getPaddingTop();
            paddingRight = this.f12168oOooOoOooO.getPaddingBottom();
        }
        int i6 = paddingLeft + paddingRight;
        int i7 = size;
        int[] iArr = this.f12167oOoOoOoO;
        int i8 = iArr != null ? iArr[i3] : 0;
        List flexLinesInternal = this.f12168oOooOoOooO.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            C4971oOooooOooo c4971oOooooOooo = (C4971oOooooOooo) flexLinesInternal.get(i8);
            int i9 = c4971oOooooOooo.f12174O000oO000o;
            if (i9 >= i7 || !c4971oOooooOooo.f12186O0oo0O0oo0) {
                i4 = i;
                i5 = i2;
                if (i9 > i7 && c4971oOooooOooo.f12187O0ooO0oo) {
                    m10381o000oo000o(i4, i5, c4971oOooooOooo, i7, i6, false);
                }
            } else {
                i4 = i;
                i5 = i2;
                m10359Oo00oOo00o(i4, i5, c4971oOooooOooo, i7, i6, false);
            }
            i8++;
            i = i4;
            i2 = i5;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m10354O0oooO0ooo(int i) {
        int[] iArr = this.f12167oOoOoOoO;
        if (iArr == null) {
            this.f12167oOoOoOoO = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.f12167oOoOoOoO = Arrays.copyOf(this.f12167oOoOoOoO, Math.max(iArr.length * 2, i));
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m10355O0ooO0oo(int i) {
        boolean[] zArr = this.f12169oOooooOooo;
        if (zArr == null) {
            this.f12169oOooooOooo = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.f12169oOooooOooo = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m10356OOOoOOOo(int i) {
        long[] jArr = this.f12166oOOoooOOoo;
        if (jArr == null) {
            this.f12166oOOoooOOoo = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.f12166oOOoooOOoo = Arrays.copyOf(this.f12166oOOoooOOoo, Math.max(jArr.length * 2, i));
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m10357OOo0OOo0(int i) {
        long[] jArr = this.f12165O000oO000o;
        if (jArr == null) {
            this.f12165O000oO000o = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.f12165O000oO000o = Arrays.copyOf(this.f12165O000oO000o, Math.max(jArr.length * 2, i));
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m10358OOoOOOoO(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int iMo10195oOooooOooo = flexItem.mo10195oOooooOooo();
        int iMo10192Ooo00Ooo00 = flexItem.mo10192Ooo00Ooo00();
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(compoundButton);
        int minimumWidth = buttonDrawable == null ? 0 : buttonDrawable.getMinimumWidth();
        int minimumHeight = buttonDrawable != null ? buttonDrawable.getMinimumHeight() : 0;
        if (iMo10195oOooooOooo == -1) {
            iMo10195oOooooOooo = minimumWidth;
        }
        flexItem.setMinWidth(iMo10195oOooooOooo);
        if (iMo10192Ooo00Ooo00 == -1) {
            iMo10192Ooo00Ooo00 = minimumHeight;
        }
        flexItem.mo10185OOOoOOOo(iMo10192Ooo00Ooo00);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m10359Oo00oOo00o(int i, int i2, C4971oOooooOooo c4971oOooooOooo, int i3, int i4, boolean z) {
        int i5;
        float f;
        float f2;
        int iMax;
        double d;
        double d2;
        float f3 = c4971oOooooOooo.f12179O0OooO0Ooo;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 < (i5 = c4971oOooooOooo.f12174O000oO000o)) {
            return;
        }
        float f5 = (i3 - i5) / f3;
        c4971oOooooOooo.f12174O000oO000o = i4 + c4971oOooooOooo.f12175O00ooO00oo;
        if (!z) {
            c4971oOooooOooo.f12176O0O0oO0O0o = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < c4971oOooooOooo.f12177O0OOoO0OOo) {
            int i8 = c4971oOooooOooo.f12184O0oOOO0oOO + i6;
            View viewMo10203O000oO000o = this.f12168oOooOoOooO.mo10203O000oO000o(i8);
            if (viewMo10203O000oO000o == null || viewMo10203O000oO000o.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                FlexItem flexItem = (FlexItem) viewMo10203O000oO000o.getLayoutParams();
                int flexDirection = this.f12168oOooOoOooO.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    f2 = f5;
                    boolean z3 = z2;
                    int measuredWidth = viewMo10203O000oO000o.getMeasuredWidth();
                    long[] jArr = this.f12165O000oO000o;
                    if (jArr != null) {
                        measuredWidth = m10361Oo0OoOo0Oo(jArr[i8]);
                    }
                    int measuredHeight = viewMo10203O000oO000o.getMeasuredHeight();
                    long[] jArr2 = this.f12165O000oO000o;
                    if (jArr2 != null) {
                        measuredHeight = m10360Oo0OOOo0OO(jArr2[i8]);
                    }
                    if (this.f12169oOooooOooo[i8] || flexItem.mo10186Oo00oOo00o() <= f) {
                        z2 = z3;
                    } else {
                        float fMo10186Oo00oOo00o = measuredWidth + (flexItem.mo10186Oo00oOo00o() * f2);
                        if (i6 == c4971oOooooOooo.f12177O0OOoO0OOo - 1) {
                            fMo10186Oo00oOo00o += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fMo10186Oo00oOo00o);
                        if (iRound > flexItem.mo10189Oo0oOOo0oO()) {
                            iRound = flexItem.mo10189Oo0oOOo0oO();
                            this.f12169oOooooOooo[i8] = true;
                            c4971oOooooOooo.f12179O0OooO0Ooo -= flexItem.mo10186Oo00oOo00o();
                            z2 = true;
                        } else {
                            f6 += fMo10186Oo00oOo00o - iRound;
                            double d3 = f6;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    iRound--;
                                    d = d3 + 1.0d;
                                }
                                z2 = z3;
                            }
                            f6 = (float) d;
                            z2 = z3;
                        }
                        int iM10362Oo0o0Oo0o0 = m10362Oo0o0Oo0o0(i2, flexItem, c4971oOooooOooo.f12182O0o0oO0o0o);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo10203O000oO000o.measure(iMakeMeasureSpec, iM10362Oo0o0Oo0o0);
                        int measuredWidth2 = viewMo10203O000oO000o.getMeasuredWidth();
                        int measuredHeight2 = viewMo10203O000oO000o.getMeasuredHeight();
                        m10388o00ooo00oo(i8, iMakeMeasureSpec, iM10362Oo0o0Oo0o0, viewMo10203O000oO000o);
                        this.f12168oOooOoOooO.mo10207O0Oo0O0Oo0(i8, viewMo10203O000oO000o);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, measuredHeight + flexItem.mo10194oOOoooOOoo() + flexItem.mo10182O0OooO0Ooo() + this.f12168oOooOoOooO.mo10226oOOoooOOoo(viewMo10203O000oO000o));
                    c4971oOooooOooo.f12174O000oO000o += measuredWidth + flexItem.mo10190OoO0OOoO0O() + flexItem.mo10191OoOooOoOoo();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo10203O000oO000o.getMeasuredHeight();
                    long[] jArr3 = this.f12165O000oO000o;
                    if (jArr3 != null) {
                        measuredHeight3 = m10360Oo0OOOo0OO(jArr3[i8]);
                    }
                    int measuredWidth3 = viewMo10203O000oO000o.getMeasuredWidth();
                    long[] jArr4 = this.f12165O000oO000o;
                    f2 = f5;
                    boolean z4 = z2;
                    if (jArr4 != null) {
                        measuredWidth3 = m10361Oo0OoOo0Oo(jArr4[i8]);
                    }
                    if (this.f12169oOooooOooo[i8] || flexItem.mo10186Oo00oOo00o() <= f) {
                        z2 = z4;
                    } else {
                        float fMo10186Oo00oOo00o2 = measuredHeight3 + (flexItem.mo10186Oo00oOo00o() * f2);
                        if (i6 == c4971oOooooOooo.f12177O0OOoO0OOo - 1) {
                            fMo10186Oo00oOo00o2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fMo10186Oo00oOo00o2);
                        if (iRound2 > flexItem.mo10193Ooo0OOoo0O()) {
                            iRound2 = flexItem.mo10193Ooo0OOoo0O();
                            this.f12169oOooooOooo[i8] = true;
                            c4971oOooooOooo.f12179O0OooO0Ooo -= flexItem.mo10186Oo00oOo00o();
                            z2 = true;
                        } else {
                            f6 += fMo10186Oo00oOo00o2 - iRound2;
                            double d4 = f6;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d2 = d4 + 1.0d;
                                }
                                z2 = z4;
                            }
                            f6 = (float) d2;
                            z2 = z4;
                        }
                        int iM10363Oo0oOOo0oO = m10363Oo0oOOo0oO(i, flexItem, c4971oOooooOooo.f12182O0o0oO0o0o);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo10203O000oO000o.measure(iM10363Oo0oOOo0oO, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo10203O000oO000o.getMeasuredWidth();
                        int measuredHeight4 = viewMo10203O000oO000o.getMeasuredHeight();
                        m10388o00ooo00oo(i8, iM10363Oo0oOOo0oO, iMakeMeasureSpec2, viewMo10203O000oO000o);
                        this.f12168oOooOoOooO.mo10207O0Oo0O0Oo0(i8, viewMo10203O000oO000o);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, measuredWidth3 + flexItem.mo10190OoO0OOoO0O() + flexItem.mo10191OoOooOoOoo() + this.f12168oOooOoOooO.mo10226oOOoooOOoo(viewMo10203O000oO000o));
                    c4971oOooooOooo.f12174O000oO000o += measuredHeight3 + flexItem.mo10194oOOoooOOoo() + flexItem.mo10182O0OooO0Ooo();
                }
                c4971oOooooOooo.f12176O0O0oO0O0o = Math.max(c4971oOooooOooo.f12176O0O0oO0O0o, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == c4971oOooooOooo.f12174O000oO000o) {
            return;
        }
        m10359Oo00oOo00o(i, i2, c4971oOooooOooo, i3, i4, true);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public int m10360Oo0OOOo0OO(long j) {
        return (int) (j >> 32);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public int m10361Oo0OoOo0Oo(long j) {
        return (int) j;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final int m10362Oo0o0Oo0o0(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.oOooOoOooO oooooooooo = this.f12168oOooOoOooO;
        int iMo10227oOoOoOoO = oooooooooo.mo10227oOoOoOoO(i, oooooooooo.getPaddingTop() + this.f12168oOooOoOooO.getPaddingBottom() + flexItem.mo10194oOOoooOOoo() + flexItem.mo10182O0OooO0Ooo() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iMo10227oOoOoOoO);
        return size > flexItem.mo10193Ooo0OOoo0O() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo10193Ooo0OOoo0O(), View.MeasureSpec.getMode(iMo10227oOoOoOoO)) : size < flexItem.mo10192Ooo00Ooo00() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo10192Ooo00Ooo00(), View.MeasureSpec.getMode(iMo10227oOoOoOoO)) : iMo10227oOoOoOoO;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final int m10363Oo0oOOo0oO(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.oOooOoOooO oooooooooo = this.f12168oOooOoOooO;
        int iMo10205O0O0oO0O0o = oooooooooo.mo10205O0O0oO0O0o(i, oooooooooo.getPaddingLeft() + this.f12168oOooOoOooO.getPaddingRight() + flexItem.mo10190OoO0OOoO0O() + flexItem.mo10191OoOooOoOoo() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iMo10205O0O0oO0O0o);
        return size > flexItem.mo10189Oo0oOOo0oO() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo10189Oo0oOOo0oO(), View.MeasureSpec.getMode(iMo10205O0O0oO0O0o)) : size < flexItem.mo10195oOooooOooo() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo10195oOooooOooo(), View.MeasureSpec.getMode(iMo10205O0O0oO0O0o)) : iMo10205O0O0oO0O0o;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final int m10364OoO0OOoO0O(FlexItem flexItem, boolean z) {
        return z ? flexItem.mo10194oOOoooOOoo() : flexItem.mo10190OoO0OOoO0O();
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final int m10365OoO0oOoO0o(FlexItem flexItem, boolean z) {
        return z ? flexItem.mo10191OoOooOoOoo() : flexItem.mo10182O0OooO0Ooo();
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final int m10366OoO0OoO0(FlexItem flexItem, boolean z) {
        return z ? flexItem.mo10182O0OooO0Ooo() : flexItem.mo10191OoOooOoOoo();
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final int m10367OoOO0OoOO0(FlexItem flexItem, boolean z) {
        return z ? flexItem.mo10190OoO0OOoO0O() : flexItem.mo10194oOOoooOOoo();
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final int m10368OoOoOOoOoO(FlexItem flexItem, boolean z) {
        return z ? flexItem.getWidth() : flexItem.getHeight();
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final int m10369OoOooOoOoo(boolean z) {
        return z ? this.f12168oOooOoOooO.getPaddingBottom() : this.f12168oOooOoOooO.getPaddingEnd();
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final int m10370OoOoOoOo(FlexItem flexItem, boolean z) {
        return z ? flexItem.getHeight() : flexItem.getWidth();
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final int m10371Ooo00Ooo00(boolean z) {
        return z ? this.f12168oOooOoOooO.getPaddingEnd() : this.f12168oOooOoOooO.getPaddingBottom();
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final int m10372Ooo0OOoo0O(boolean z) {
        return z ? this.f12168oOooOoOooO.getPaddingTop() : this.f12168oOooOoOooO.getPaddingStart();
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final int m10373Ooo0oOoo0o(boolean z) {
        return z ? this.f12168oOooOoOooO.getPaddingStart() : this.f12168oOooOoOooO.getPaddingTop();
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public final int m10374OooOoOooOo(View view, boolean z) {
        return z ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final int m10375Oooo0Oooo0(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final boolean m10376OoooOOoooO(View view, int i, int i2, int i3, int i4, FlexItem flexItem, int i5, int i6, int i7) {
        if (this.f12168oOooOoOooO.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.mo10188Oo0OoOo0Oo()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f12168oOooOoOooO.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iMo10204O00ooO00oo = this.f12168oOooOoOooO.mo10204O00ooO00oo(view, i5, i6);
        if (iMo10204O00ooO00oo > 0) {
            i4 += iMo10204O00ooO00oo;
        }
        return i2 < i3 + i4;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public boolean m10377OooooOoooo(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f12168oOooOoOooO.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewMo10229oOooooOooo = this.f12168oOooOoOooO.mo10229oOooooOooo(i);
            if (viewMo10229oOooooOooo != null && ((FlexItem) viewMo10229oOooooOooo.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final boolean m10378OoooOooo(int i, int i2, C4971oOooooOooo c4971oOooooOooo) {
        return i == i2 - 1 && c4971oOooooOooo.m10396oOoOoOoO() != 0;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public void m10379o0000o0000(View view, C4971oOooooOooo c4971oOooooOooo, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f12168oOooOoOooO.getAlignItems();
        if (flexItem.mo10183O0o00O0o00() != -1) {
            alignItems = flexItem.mo10183O0o00O0o00();
        }
        int i5 = c4971oOooooOooo.f12176O0O0oO0O0o;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f12168oOooOoOooO.getFlexWrap() == 2) {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.mo10194oOOoooOOoo(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.mo10194oOOoooOOoo());
                    return;
                } else {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - flexItem.mo10182O0OooO0Ooo(), i3, i6 - flexItem.mo10182O0OooO0Ooo());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.mo10194oOOoooOOoo()) - flexItem.mo10182O0OooO0Ooo()) / 2;
                if (this.f12168oOooOoOooO.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f12168oOooOoOooO.getFlexWrap() != 2) {
                    int iMax = Math.max(c4971oOooooOooo.f12181O0o0OO0o0O - view.getBaseline(), flexItem.mo10194oOOoooOOoo());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((c4971oOooooOooo.f12181O0o0OO0o0O - view.getMeasuredHeight()) + view.getBaseline(), flexItem.mo10182O0OooO0Ooo());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f12168oOooOoOooO.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.mo10194oOOoooOOoo(), i3, i4 + flexItem.mo10194oOOoooOOoo());
        } else {
            view.layout(i, i2 - flexItem.mo10182O0OooO0Ooo(), i3, i4 - flexItem.mo10182O0OooO0Ooo());
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public long m10380o000Oo000O(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final void m10381o000oo000o(int i, int i2, C4971oOooooOooo c4971oOooooOooo, int i3, int i4, boolean z) {
        float f;
        float f2;
        int iMax;
        int iMo10195oOooooOooo;
        int i5 = c4971oOooooOooo.f12174O000oO000o;
        float f3 = c4971oOooooOooo.f12180O0o00O0o00;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 > i5) {
            return;
        }
        float f5 = (i5 - i3) / f3;
        c4971oOooooOooo.f12174O000oO000o = i4 + c4971oOooooOooo.f12175O00ooO00oo;
        if (!z) {
            c4971oOooooOooo.f12176O0O0oO0O0o = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < c4971oOooooOooo.f12177O0OOoO0OOo) {
            int i8 = c4971oOooooOooo.f12184O0oOOO0oOO + i6;
            View viewMo10203O000oO000o = this.f12168oOooOoOooO.mo10203O000oO000o(i8);
            if (viewMo10203O000oO000o == null || viewMo10203O000oO000o.getVisibility() == 8) {
                f = f4;
                f2 = f5;
            } else {
                FlexItem flexItem = (FlexItem) viewMo10203O000oO000o.getLayoutParams();
                int flexDirection = this.f12168oOooOoOooO.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewMo10203O000oO000o.getMeasuredWidth();
                    long[] jArr = this.f12165O000oO000o;
                    if (jArr != null) {
                        measuredWidth = m10361Oo0OoOo0Oo(jArr[i8]);
                    }
                    int measuredHeight = viewMo10203O000oO000o.getMeasuredHeight();
                    long[] jArr2 = this.f12165O000oO000o;
                    f2 = f5;
                    if (jArr2 != null) {
                        measuredHeight = m10360Oo0OOOo0OO(jArr2[i8]);
                    }
                    if (!this.f12169oOooooOooo[i8] && flexItem.mo10184O0oO0O0oO0() > f) {
                        float fMo10184O0oO0O0oO0 = measuredWidth - (f2 * flexItem.mo10184O0oO0O0oO0());
                        if (i6 == c4971oOooooOooo.f12177O0OOoO0OOo - 1) {
                            fMo10184O0oO0O0oO0 += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fMo10184O0oO0O0oO0);
                        if (iRound < flexItem.mo10195oOooooOooo()) {
                            iMo10195oOooooOooo = flexItem.mo10195oOooooOooo();
                            this.f12169oOooooOooo[i8] = true;
                            c4971oOooooOooo.f12180O0o00O0o00 -= flexItem.mo10184O0oO0O0oO0();
                            z2 = true;
                        } else {
                            f6 += fMo10184O0oO0O0oO0 - iRound;
                            double d = f6;
                            if (d > 1.0d) {
                                iMo10195oOooooOooo = iRound + 1;
                                f6 -= 1.0f;
                            } else if (d < -1.0d) {
                                iMo10195oOooooOooo = iRound - 1;
                                f6 += 1.0f;
                            } else {
                                iMo10195oOooooOooo = iRound;
                            }
                        }
                        int iM10362Oo0o0Oo0o0 = m10362Oo0o0Oo0o0(i2, flexItem, c4971oOooooOooo.f12182O0o0oO0o0o);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMo10195oOooooOooo, 1073741824);
                        viewMo10203O000oO000o.measure(iMakeMeasureSpec, iM10362Oo0o0Oo0o0);
                        int measuredWidth2 = viewMo10203O000oO000o.getMeasuredWidth();
                        int measuredHeight2 = viewMo10203O000oO000o.getMeasuredHeight();
                        m10388o00ooo00oo(i8, iMakeMeasureSpec, iM10362Oo0o0Oo0o0, viewMo10203O000oO000o);
                        this.f12168oOooOoOooO.mo10207O0Oo0O0Oo0(i8, viewMo10203O000oO000o);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, measuredHeight + flexItem.mo10194oOOoooOOoo() + flexItem.mo10182O0OooO0Ooo() + this.f12168oOooOoOooO.mo10226oOOoooOOoo(viewMo10203O000oO000o));
                    c4971oOooooOooo.f12174O000oO000o += measuredWidth + flexItem.mo10190OoO0OOoO0O() + flexItem.mo10191OoOooOoOoo();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo10203O000oO000o.getMeasuredHeight();
                    long[] jArr3 = this.f12165O000oO000o;
                    if (jArr3 != null) {
                        measuredHeight3 = m10360Oo0OOOo0OO(jArr3[i8]);
                    }
                    int measuredWidth3 = viewMo10203O000oO000o.getMeasuredWidth();
                    long[] jArr4 = this.f12165O000oO000o;
                    if (jArr4 != null) {
                        measuredWidth3 = m10361Oo0OoOo0Oo(jArr4[i8]);
                    }
                    if (!this.f12169oOooooOooo[i8] && flexItem.mo10184O0oO0O0oO0() > f) {
                        float fMo10184O0oO0O0oO02 = measuredHeight3 - (flexItem.mo10184O0oO0O0oO0() * f5);
                        if (i6 == c4971oOooooOooo.f12177O0OOoO0OOo - 1) {
                            fMo10184O0oO0O0oO02 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fMo10184O0oO0O0oO02);
                        if (iRound2 < flexItem.mo10192Ooo00Ooo00()) {
                            iRound2 = flexItem.mo10192Ooo00Ooo00();
                            this.f12169oOooooOooo[i8] = true;
                            c4971oOooooOooo.f12180O0o00O0o00 -= flexItem.mo10184O0oO0O0oO0();
                            z2 = true;
                        } else {
                            f6 += fMo10184O0oO0O0oO02 - iRound2;
                            double d2 = f6;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f6 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f6 += 1.0f;
                            }
                        }
                        int iM10363Oo0oOOo0oO = m10363Oo0oOOo0oO(i, flexItem, c4971oOooooOooo.f12182O0o0oO0o0o);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo10203O000oO000o.measure(iM10363Oo0oOOo0oO, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo10203O000oO000o.getMeasuredWidth();
                        int measuredHeight4 = viewMo10203O000oO000o.getMeasuredHeight();
                        m10388o00ooo00oo(i8, iM10363Oo0oOOo0oO, iMakeMeasureSpec2, viewMo10203O000oO000o);
                        this.f12168oOooOoOooO.mo10207O0Oo0O0Oo0(i8, viewMo10203O000oO000o);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, measuredWidth3 + flexItem.mo10190OoO0OOoO0O() + flexItem.mo10191OoOooOoOoo() + this.f12168oOooOoOooO.mo10226oOOoooOOoo(viewMo10203O000oO000o));
                    c4971oOooooOooo.f12174O000oO000o += measuredHeight3 + flexItem.mo10194oOOoooOOoo() + flexItem.mo10182O0OooO0Ooo();
                    f2 = f5;
                }
                c4971oOooooOooo.f12176O0O0oO0O0o = Math.max(c4971oOooooOooo.f12176O0O0oO0O0o, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == c4971oOooooOooo.f12174O000oO000o) {
            return;
        }
        m10381o000oo000o(i, i2, c4971oOooooOooo, i3, i4, true);
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public void m10382o000o000(View view, C4971oOooooOooo c4971oOooooOooo, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f12168oOooOoOooO.getAlignItems();
        if (flexItem.mo10183O0o00O0o00() != -1) {
            alignItems = flexItem.mo10183O0o00O0o00();
        }
        int i5 = c4971oOooooOooo.f12176O0O0oO0O0o;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z) {
                    view.layout((i - i5) + view.getMeasuredWidth() + flexItem.mo10190OoO0OOoO0O(), i2, (i3 - i5) + view.getMeasuredWidth() + flexItem.mo10190OoO0OOoO0O(), i4);
                    return;
                } else {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.mo10191OoOooOoOoo(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.mo10191OoOooOoOoo(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                if (z) {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                } else {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i - flexItem.mo10191OoOooOoOoo(), i2, i3 - flexItem.mo10191OoOooOoOoo(), i4);
        } else {
            view.layout(i + flexItem.mo10190OoO0OOoO0O(), i2, i3 + flexItem.mo10190OoO0OOoO0O(), i4);
        }
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public final int[] m10383o00O0o00O0(int i, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C0280oOoOoOoO c0280oOoOoOoO = (C0280oOoOoOoO) it.next();
            int i3 = c0280oOoOoOoO.f12171oOOoooOOoo;
            iArr[i2] = i3;
            sparseIntArray.append(i3, c0280oOoOoOoO.f12170O000oO000o);
            i2++;
        }
        return iArr;
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public final void m10384o00OOo00OO(View view, int i, int i2) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.mo10194oOOoooOOoo()) - flexItem.mo10182O0OooO0Ooo()) - this.f12168oOooOoOooO.mo10226oOOoooOOoo(view), flexItem.mo10192Ooo00Ooo00()), flexItem.mo10193Ooo0OOoo0O());
        long[] jArr = this.f12165O000oO000o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m10361Oo0OoOo0Oo(jArr[i2]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m10388o00ooo00oo(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f12168oOooOoOooO.mo10207O0Oo0O0Oo0(i2, view);
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public void m10385o00Ooo00Oo() {
        m10387o00o0o00o0(0);
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public final void m10386o00Oo00O(View view, int i, int i2) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.mo10190OoO0OOoO0O()) - flexItem.mo10191OoOooOoOoo()) - this.f12168oOooOoOooO.mo10226oOOoooOOoo(view), flexItem.mo10195oOooooOooo()), flexItem.mo10189Oo0oOOo0oO());
        long[] jArr = this.f12165O000oO000o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m10360Oo0OOOo0OO(jArr[i2]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m10388o00ooo00oo(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f12168oOooOoOooO.mo10207O0Oo0O0Oo0(i2, view);
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public void m10387o00o0o00o0(int i) {
        View viewMo10203O000oO000o;
        if (i >= this.f12168oOooOoOooO.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f12168oOooOoOooO.getFlexDirection();
        if (this.f12168oOooOoOooO.getAlignItems() != 4) {
            for (C4971oOooooOooo c4971oOooooOooo : this.f12168oOooOoOooO.getFlexLinesInternal()) {
                for (Integer num : c4971oOooooOooo.f12183O0oO0O0oO0) {
                    View viewMo10203O000oO000o2 = this.f12168oOooOoOooO.mo10203O000oO000o(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m10384o00OOo00OO(viewMo10203O000oO000o2, c4971oOooooOooo.f12176O0O0oO0O0o, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        m10386o00Oo00O(viewMo10203O000oO000o2, c4971oOooooOooo.f12176O0O0oO0O0o, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f12167oOoOoOoO;
        List flexLinesInternal = this.f12168oOooOoOooO.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            C4971oOooooOooo c4971oOooooOooo2 = (C4971oOooooOooo) flexLinesInternal.get(i2);
            int i3 = c4971oOooooOooo2.f12177O0OOoO0OOo;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = c4971oOooooOooo2.f12184O0oOOO0oOO + i4;
                if (i4 < this.f12168oOooOoOooO.getFlexItemCount() && (viewMo10203O000oO000o = this.f12168oOooOoOooO.mo10203O000oO000o(i5)) != null && viewMo10203O000oO000o.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewMo10203O000oO000o.getLayoutParams();
                    if (flexItem.mo10183O0o00O0o00() == -1 || flexItem.mo10183O0o00O0o00() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m10384o00OOo00OO(viewMo10203O000oO000o, c4971oOooooOooo2.f12176O0O0oO0O0o, i5);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            m10386o00Oo00O(viewMo10203O000oO000o, c4971oOooooOooo2.f12176O0O0oO0O0o, i5);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public final void m10388o00ooo00oo(int i, int i2, int i3, View view) {
        long[] jArr = this.f12166oOOoooOOoo;
        if (jArr != null) {
            jArr[i] = m10380o000Oo000O(i2, i3);
        }
        long[] jArr2 = this.f12165O000oO000o;
        if (jArr2 != null) {
            jArr2[i] = m10380o000Oo000O(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m10389oOOoooOOoo(C4970oOooooOooo c4970oOooooOooo, int i, int i2, int i3, int i4, List list) {
        m10392oOooooOooo(c4970oOooooOooo, i, i2, i3, i4, -1, list);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m10390oOoOoOoO(C4970oOooooOooo c4970oOooooOooo, int i, int i2) {
        m10392oOooooOooo(c4970oOooooOooo, i, i2, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m10391oOooOoOooO(List list, C4971oOooooOooo c4971oOooooOooo, int i, int i2) {
        c4971oOooooOooo.f12182O0o0oO0o0o = i2;
        this.f12168oOooOoOooO.mo10206O0OOoO0OOo(c4971oOooooOooo);
        c4971oOooooOooo.f12185O0oOoO0oOo = i;
        list.add(c4971oOooooOooo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m10392oOooooOooo(C4970oOooooOooo c4970oOooooOooo, int i, int i2, int i3, int i4, int i5, List list) {
        int i6;
        C4970oOooooOooo c4970oOooooOooo2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iMo10205O0O0oO0O0o;
        int i12;
        int i13;
        int i14;
        C4971oOooooOooo c4971oOooooOooo;
        int i15;
        int i16;
        boolean z;
        int i17;
        boolean z2;
        int i18;
        int i19 = i;
        boolean zMo10208O0OooO0Ooo = this.f12168oOooOoOooO.mo10208O0OooO0Ooo();
        int mode = View.MeasureSpec.getMode(i19);
        int size = View.MeasureSpec.getSize(i19);
        List arrayList = list == null ? new ArrayList() : list;
        c4970oOooooOooo.f12172oOooOoOooO = arrayList;
        boolean z3 = i5 == -1;
        int iM10373Ooo0oOoo0o = m10373Ooo0oOoo0o(zMo10208O0OooO0Ooo);
        int iM10371Ooo00Ooo00 = m10371Ooo00Ooo00(zMo10208O0OooO0Ooo);
        int iM10372Ooo0OOoo0O = m10372Ooo0OOoo0O(zMo10208O0OooO0Ooo);
        int iM10369OoOooOoOoo = m10369OoOooOoOoo(zMo10208O0OooO0Ooo);
        C4971oOooooOooo c4971oOooooOooo2 = new C4971oOooooOooo();
        int i20 = i4;
        c4971oOooooOooo2.f12184O0oOOO0oOO = i20;
        int i21 = iM10373Ooo0oOoo0o + iM10371Ooo00Ooo00;
        c4971oOooooOooo2.f12174O000oO000o = i21;
        int flexItemCount = this.f12168oOooOoOooO.getFlexItemCount();
        boolean z4 = z3;
        C4971oOooooOooo c4971oOooooOooo3 = c4971oOooooOooo2;
        int i22 = Integer.MIN_VALUE;
        int i23 = 0;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (true) {
            if (i20 >= flexItemCount) {
                i6 = iCombineMeasuredStates;
                c4970oOooooOooo2 = c4970oOooooOooo;
                break;
            }
            View viewMo10203O000oO000o = this.f12168oOooOoOooO.mo10203O000oO000o(i20);
            if (viewMo10203O000oO000o == null) {
                if (m10378OoooOooo(i20, flexItemCount, c4971oOooooOooo3)) {
                    m10391oOooOoOooO(arrayList, c4971oOooooOooo3, i20, i23);
                }
                i7 = i21;
            } else {
                i7 = i21;
                if (viewMo10203O000oO000o.getVisibility() == 8) {
                    c4971oOooooOooo3.f12178O0Oo0O0Oo0++;
                    c4971oOooooOooo3.f12177O0OOoO0OOo++;
                    if (m10378OoooOooo(i20, flexItemCount, c4971oOooooOooo3)) {
                        m10391oOooOoOooO(arrayList, c4971oOooooOooo3, i20, i23);
                    }
                } else {
                    if (viewMo10203O000oO000o instanceof CompoundButton) {
                        m10358OOoOOOoO((CompoundButton) viewMo10203O000oO000o);
                    }
                    FlexItem flexItem = (FlexItem) viewMo10203O000oO000o.getLayoutParams();
                    int i25 = flexItemCount;
                    if (flexItem.mo10183O0o00O0o00() == 4) {
                        c4971oOooooOooo3.f12183O0oO0O0oO0.add(Integer.valueOf(i20));
                    }
                    int iM10368OoOoOOoOoO = m10368OoOoOOoOoO(flexItem, zMo10208O0OooO0Ooo);
                    if (flexItem.mo10187Oo0OOOo0OO() != -1.0f && mode == 1073741824) {
                        iM10368OoOoOOoOoO = Math.round(size * flexItem.mo10187Oo0OOOo0OO());
                    }
                    if (zMo10208O0OooO0Ooo) {
                        i9 = mode;
                        iMo10205O0O0oO0O0o = this.f12168oOooOoOooO.mo10205O0O0oO0O0o(i19, i7 + m10367OoOO0OoOO0(flexItem, true) + m10365OoO0oOoO0o(flexItem, true), iM10368OoOoOOoOoO);
                        i8 = size;
                        i10 = i23;
                        int iMo10227oOoOoOoO = this.f12168oOooOoOooO.mo10227oOoOoOoO(i2, iM10372Ooo0OOoo0O + iM10369OoOooOoOoo + m10364OoO0OOoO0O(flexItem, true) + m10366OoO0OoO0(flexItem, true) + i23, m10370OoOoOoOo(flexItem, true));
                        viewMo10203O000oO000o.measure(iMo10205O0O0oO0O0o, iMo10227oOoOoOoO);
                        m10388o00ooo00oo(i20, iMo10205O0O0oO0O0o, iMo10227oOoOoOoO, viewMo10203O000oO000o);
                        i11 = 0;
                    } else {
                        i8 = size;
                        i9 = mode;
                        i10 = i23;
                        i11 = 0;
                        int iMo10205O0O0oO0O0o2 = this.f12168oOooOoOooO.mo10205O0O0oO0O0o(i2, iM10372Ooo0OOoo0O + iM10369OoOooOoOoo + m10364OoO0OOoO0O(flexItem, false) + m10366OoO0OoO0(flexItem, false) + i10, m10370OoOoOoOo(flexItem, false));
                        int iMo10227oOoOoOoO2 = this.f12168oOooOoOooO.mo10227oOoOoOoO(i19, i7 + m10367OoOO0OoOO0(flexItem, false) + m10365OoO0oOoO0o(flexItem, false), iM10368OoOoOOoOoO);
                        viewMo10203O000oO000o.measure(iMo10205O0O0oO0O0o2, iMo10227oOoOoOoO2);
                        m10388o00ooo00oo(i20, iMo10205O0O0oO0O0o2, iMo10227oOoOoOoO2, viewMo10203O000oO000o);
                        iMo10205O0O0oO0O0o = iMo10227oOoOoOoO2;
                    }
                    this.f12168oOooOoOooO.mo10207O0Oo0O0Oo0(i20, viewMo10203O000oO000o);
                    m10345O0Oo0O0Oo0(viewMo10203O000oO000o, i20);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMo10203O000oO000o.getMeasuredState());
                    int i26 = i11;
                    i12 = i20;
                    int i27 = iMo10205O0O0oO0O0o;
                    C4971oOooooOooo c4971oOooooOooo4 = c4971oOooooOooo3;
                    int i28 = i24;
                    i13 = i7;
                    i14 = i10;
                    boolean z5 = zMo10208O0OooO0Ooo;
                    size = i8;
                    if (m10376OoooOOoooO(viewMo10203O000oO000o, i9, size, c4971oOooooOooo3.f12174O000oO000o, m10375Oooo0Oooo0(viewMo10203O000oO000o, zMo10208O0OooO0Ooo) + m10367OoOO0OoOO0(flexItem, zMo10208O0OooO0Ooo) + m10365OoO0oOoO0o(flexItem, zMo10208O0OooO0Ooo), flexItem, i12, i28, arrayList.size())) {
                        if (c4971oOooooOooo4.m10396oOoOoOoO() > 0) {
                            m10391oOooOoOooO(arrayList, c4971oOooooOooo4, i12 > 0 ? i12 - 1 : i26, i14);
                            i18 = i14 + c4971oOooooOooo4.f12176O0O0oO0O0o;
                        } else {
                            i18 = i14;
                        }
                        if (z5) {
                            if (flexItem.getHeight() == -1) {
                                com.google.android.flexbox.oOooOoOooO oooooooooo = this.f12168oOooOoOooO;
                                viewMo10203O000oO000o.measure(i27, oooooooooo.mo10227oOoOoOoO(i2, oooooooooo.getPaddingTop() + this.f12168oOooOoOooO.getPaddingBottom() + flexItem.mo10194oOOoooOOoo() + flexItem.mo10182O0OooO0Ooo() + i18, flexItem.getHeight()));
                                m10345O0Oo0O0Oo0(viewMo10203O000oO000o, i12);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            com.google.android.flexbox.oOooOoOooO oooooooooo2 = this.f12168oOooOoOooO;
                            viewMo10203O000oO000o.measure(oooooooooo2.mo10205O0O0oO0O0o(i2, oooooooooo2.getPaddingLeft() + this.f12168oOooOoOooO.getPaddingRight() + flexItem.mo10190OoO0OOoO0O() + flexItem.mo10191OoOooOoOoo() + i18, flexItem.getWidth()), i27);
                            m10345O0Oo0O0Oo0(viewMo10203O000oO000o, i12);
                        }
                        C4971oOooooOooo c4971oOooooOooo5 = new C4971oOooooOooo();
                        c4971oOooooOooo5.f12177O0OOoO0OOo = 1;
                        c4971oOooooOooo5.f12174O000oO000o = i13;
                        c4971oOooooOooo5.f12184O0oOOO0oOO = i12;
                        i14 = i18;
                        i15 = i26;
                        c4971oOooooOooo = c4971oOooooOooo5;
                        i16 = Integer.MIN_VALUE;
                    } else {
                        c4971oOooooOooo = c4971oOooooOooo4;
                        c4971oOooooOooo.f12177O0OOoO0OOo++;
                        i15 = i28 + 1;
                        i16 = i22;
                    }
                    c4971oOooooOooo.f12186O0oo0O0oo0 = (c4971oOooooOooo.f12186O0oo0O0oo0 ? 1 : 0) | (flexItem.mo10186Oo00oOo00o() != 0.0f ? 1 : i26);
                    c4971oOooooOooo.f12187O0ooO0oo = (c4971oOooooOooo.f12187O0ooO0oo ? 1 : 0) | (flexItem.mo10184O0oO0O0oO0() != 0.0f ? 1 : i26);
                    int[] iArr = this.f12167oOoOoOoO;
                    if (iArr != null) {
                        iArr[i12] = arrayList.size();
                    }
                    z = z5;
                    c4971oOooooOooo.f12174O000oO000o += m10375Oooo0Oooo0(viewMo10203O000oO000o, z) + m10367OoOO0OoOO0(flexItem, z) + m10365OoO0oOoO0o(flexItem, z);
                    c4971oOooooOooo.f12179O0OooO0Ooo += flexItem.mo10186Oo00oOo00o();
                    c4971oOooooOooo.f12180O0o00O0o00 += flexItem.mo10184O0oO0O0oO0();
                    this.f12168oOooOoOooO.mo10228oOooOoOooO(viewMo10203O000oO000o, i12, i15, c4971oOooooOooo);
                    int iMax = Math.max(i16, m10374OooOoOooOo(viewMo10203O000oO000o, z) + m10364OoO0OOoO0O(flexItem, z) + m10366OoO0OoO0(flexItem, z) + this.f12168oOooOoOooO.mo10226oOOoooOOoo(viewMo10203O000oO000o));
                    c4971oOooooOooo.f12176O0O0oO0O0o = Math.max(c4971oOooooOooo.f12176O0O0oO0O0o, iMax);
                    if (z) {
                        if (this.f12168oOooOoOooO.getFlexWrap() != 2) {
                            c4971oOooooOooo.f12181O0o0OO0o0O = Math.max(c4971oOooooOooo.f12181O0o0OO0o0O, viewMo10203O000oO000o.getBaseline() + flexItem.mo10194oOOoooOOoo());
                        } else {
                            c4971oOooooOooo.f12181O0o0OO0o0O = Math.max(c4971oOooooOooo.f12181O0o0OO0o0O, (viewMo10203O000oO000o.getMeasuredHeight() - viewMo10203O000oO000o.getBaseline()) + flexItem.mo10182O0OooO0Ooo());
                        }
                    }
                    i17 = i25;
                    if (m10378OoooOooo(i12, i17, c4971oOooooOooo)) {
                        m10391oOooOoOooO(arrayList, c4971oOooooOooo, i12, i14);
                        i14 += c4971oOooooOooo.f12176O0O0oO0O0o;
                    }
                    if (i5 != -1 && arrayList.size() > 0) {
                        if (((C4971oOooooOooo) arrayList.get(arrayList.size() - 1)).f12185O0oOoO0oOo >= i5 && i12 >= i5 && !z4) {
                            i14 = -c4971oOooooOooo.m10397oOooOoOooO();
                            z2 = true;
                        }
                        if (i14 <= i3 && z2) {
                            c4970oOooooOooo2 = c4970oOooooOooo;
                            i6 = iCombineMeasuredStates;
                            break;
                        }
                        i22 = iMax;
                        z4 = z2;
                        i24 = i15;
                        int i29 = i12 + 1;
                        zMo10208O0OooO0Ooo = z;
                        c4971oOooooOooo3 = c4971oOooooOooo;
                        i21 = i13;
                        i23 = i14;
                        i19 = i;
                        flexItemCount = i17;
                        i20 = i29;
                        mode = i9;
                    }
                    z2 = z4;
                    if (i14 <= i3) {
                    }
                    i22 = iMax;
                    z4 = z2;
                    i24 = i15;
                    int i292 = i12 + 1;
                    zMo10208O0OooO0Ooo = z;
                    c4971oOooooOooo3 = c4971oOooooOooo;
                    i21 = i13;
                    i23 = i14;
                    i19 = i;
                    flexItemCount = i17;
                    i20 = i292;
                    mode = i9;
                }
            }
            i12 = i20;
            i9 = mode;
            i17 = flexItemCount;
            i14 = i23;
            z = zMo10208O0OooO0Ooo;
            i13 = i7;
            c4971oOooooOooo = c4971oOooooOooo3;
            int i2922 = i12 + 1;
            zMo10208O0OooO0Ooo = z;
            c4971oOooooOooo3 = c4971oOooooOooo;
            i21 = i13;
            i23 = i14;
            i19 = i;
            flexItemCount = i17;
            i20 = i2922;
            mode = i9;
        }
        c4970oOooooOooo2.f12173oOooooOooo = i6;
    }
}
