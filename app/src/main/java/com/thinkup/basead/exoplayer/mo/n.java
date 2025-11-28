package com.thinkup.basead.exoplayer.mo;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import com.thinkup.basead.exoplayer.m0.m00;
import com.thinkup.basead.exoplayer.m0.onn;
import com.thinkup.basead.exoplayer.mo.o;
import com.thinkup.basead.exoplayer.mo.om;
import com.thinkup.basead.exoplayer.mo.oo;
import com.thinkup.basead.exoplayer.no;
import com.thinkup.basead.exoplayer.omn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes7.dex */
public final class n extends com.thinkup.basead.exoplayer.mo.oo {
    private static final int[] m = new int[0];
    private static final int n = 1000;
    private static final float o = 0.98f;

    @Nullable
    private final om.o o0;
    private final AtomicReference<C0470n> oo;

    public static final class m implements Comparable<m> {
        private final int m;
        private final int n;
        private final C0470n o;
        private final int o0;
        private final int om;
        private final int on;
        private final int oo;

        public m(no noVar, C0470n c0470n, int i) {
            this.o = c0470n;
            this.m = n.o(i, false) ? 1 : 0;
            this.n = n.o(noVar, c0470n.m) ? 1 : 0;
            this.o0 = (noVar.omm & 1) != 0 ? 1 : 0;
            this.oo = noVar.ooo;
            this.om = noVar.oom;
            this.on = noVar.o0;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && m.class == obj.getClass()) {
                m mVar = (m) obj;
                if (this.m == mVar.m && this.n == mVar.n && this.o0 == mVar.o0 && this.oo == mVar.oo && this.om == mVar.om && this.on == mVar.on) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (((((((((this.m * 31) + this.n) * 31) + this.o0) * 31) + this.oo) * 31) + this.om) * 31) + this.on;
        }

        @Override // java.lang.Comparable
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final int compareTo(m mVar) {
            int iO;
            int i = this.m;
            int i2 = mVar.m;
            if (i != i2) {
                return n.o(i, i2);
            }
            int i3 = this.n;
            int i4 = mVar.n;
            if (i3 != i4) {
                return n.o(i3, i4);
            }
            int i5 = this.o0;
            int i6 = mVar.o0;
            if (i5 != i6) {
                return n.o(i5, i6);
            }
            if (this.o.no) {
                return n.o(mVar.on, this.on);
            }
            int i7 = i != 1 ? -1 : 1;
            int i8 = this.oo;
            int i9 = mVar.oo;
            if (i8 != i9) {
                iO = n.o(i8, i9);
            } else {
                int i10 = this.om;
                int i11 = mVar.om;
                iO = i10 != i11 ? n.o(i10, i11) : n.o(this.on, mVar.on);
            }
            return i7 * iO;
        }
    }

    /* renamed from: com.thinkup.basead.exoplayer.mo.n$n, reason: collision with other inner class name */
    public static final class C0470n implements Parcelable {

        @Nullable
        public final String m;
        public final int m0;
        public final int mm;
        public final int mn;
        public final boolean mo;

        @Nullable
        public final String n;
        public final boolean n0;
        public final boolean nm;
        public final boolean nn;
        public final boolean no;
        public final boolean o0;
        public final boolean o00;
        private final SparseArray<Map<m00, oo>> o0m;
        private final SparseBooleanArray o0n;
        public final int o0o;
        public final int om;
        public final int on;
        public final int oo;
        public static final C0470n o = new C0470n();
        public static final Parcelable.Creator<C0470n> CREATOR = new Parcelable.Creator<C0470n>() { // from class: com.thinkup.basead.exoplayer.mo.n.n.1
            private static C0470n o(Parcel parcel) {
                return new C0470n(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ C0470n createFromParcel(Parcel parcel) {
                return new C0470n(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ C0470n[] newArray(int i) {
                return new C0470n[i];
            }

            private static C0470n[] o(int i) {
                return new C0470n[i];
            }
        };

        private C0470n() {
            this(new SparseArray(), new SparseBooleanArray(), null, null, false, 0, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true, 0);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0470n.class == obj.getClass()) {
                C0470n c0470n = (C0470n) obj;
                if (this.o0 == c0470n.o0 && this.oo == c0470n.oo && this.no == c0470n.no && this.nm == c0470n.nm && this.nn == c0470n.nn && this.om == c0470n.om && this.on == c0470n.on && this.mo == c0470n.mo && this.o00 == c0470n.o00 && this.n0 == c0470n.n0 && this.mm == c0470n.mm && this.mn == c0470n.mn && this.m0 == c0470n.m0 && this.o0o == c0470n.o0o && TextUtils.equals(this.m, c0470n.m) && TextUtils.equals(this.n, c0470n.n)) {
                    SparseBooleanArray sparseBooleanArray = this.o0n;
                    SparseBooleanArray sparseBooleanArray2 = c0470n.o0n;
                    int size = sparseBooleanArray.size();
                    if (sparseBooleanArray2.size() == size) {
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                SparseArray<Map<m00, oo>> sparseArray = this.o0m;
                                SparseArray<Map<m00, oo>> sparseArray2 = c0470n.o0m;
                                int size2 = sparseArray.size();
                                if (sparseArray2.size() == size2) {
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                        if (iIndexOfKey >= 0) {
                                            Map<m00, oo> mapValueAt = sparseArray.valueAt(i2);
                                            Map<m00, oo> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                                            if (mapValueAt2.size() == mapValueAt.size()) {
                                                for (Map.Entry<m00, oo> entry : mapValueAt.entrySet()) {
                                                    m00 key = entry.getKey();
                                                    if (!mapValueAt2.containsKey(key) || !com.thinkup.basead.exoplayer.mn.m00.o(entry.getValue(), mapValueAt2.get(key))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return true;
                                }
                            } else {
                                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                }
            }
            return false;
        }

        public final int hashCode() {
            int i = (((((((((((((((((((((((((((this.o0 ? 1 : 0) * 31) + this.oo) * 31) + (this.no ? 1 : 0)) * 31) + (this.nm ? 1 : 0)) * 31) + (this.nn ? 1 : 0)) * 31) + this.om) * 31) + this.on) * 31) + (this.mo ? 1 : 0)) * 31) + (this.o00 ? 1 : 0)) * 31) + (this.n0 ? 1 : 0)) * 31) + this.mm) * 31) + this.mn) * 31) + this.m0) * 31) + this.o0o) * 31;
            String str = this.m;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.n;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            SparseArray<Map<m00, oo>> sparseArray = this.o0m;
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = sparseArray.keyAt(i2);
                Map<m00, oo> mapValueAt = sparseArray.valueAt(i2);
                int size2 = mapValueAt.size();
                parcel.writeInt(iKeyAt);
                parcel.writeInt(size2);
                for (Map.Entry<m00, oo> entry : mapValueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
            parcel.writeSparseBooleanArray(this.o0n);
            parcel.writeString(this.m);
            parcel.writeString(this.n);
            com.thinkup.basead.exoplayer.mn.m00.o(parcel, this.o0);
            parcel.writeInt(this.oo);
            com.thinkup.basead.exoplayer.mn.m00.o(parcel, this.no);
            com.thinkup.basead.exoplayer.mn.m00.o(parcel, this.nm);
            com.thinkup.basead.exoplayer.mn.m00.o(parcel, this.nn);
            parcel.writeInt(this.om);
            parcel.writeInt(this.on);
            parcel.writeInt(this.m0);
            com.thinkup.basead.exoplayer.mn.m00.o(parcel, this.mo);
            com.thinkup.basead.exoplayer.mn.m00.o(parcel, this.o00);
            parcel.writeInt(this.mm);
            parcel.writeInt(this.mn);
            com.thinkup.basead.exoplayer.mn.m00.o(parcel, this.n0);
            parcel.writeInt(this.o0o);
        }

        public C0470n(SparseArray<Map<m00, oo>> sparseArray, SparseBooleanArray sparseBooleanArray, @Nullable String str, @Nullable String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, boolean z6, int i5, int i6, boolean z7, int i7) {
            this.o0m = sparseArray;
            this.o0n = sparseBooleanArray;
            this.m = com.thinkup.basead.exoplayer.mn.m00.m(str);
            this.n = com.thinkup.basead.exoplayer.mn.m00.m(str2);
            this.o0 = z;
            this.oo = i;
            this.no = z2;
            this.nm = z3;
            this.nn = z4;
            this.om = i2;
            this.on = i3;
            this.m0 = i4;
            this.mo = z5;
            this.o00 = z6;
            this.mm = i5;
            this.mn = i6;
            this.n0 = z7;
            this.o0o = i7;
        }

        @Nullable
        public final oo m(int i, m00 m00Var) {
            Map<m00, oo> map = this.o0m.get(i);
            if (map != null) {
                return map.get(m00Var);
            }
            return null;
        }

        public final boolean o(int i) {
            return this.o0n.get(i);
        }

        public final boolean o(int i, m00 m00Var) {
            Map<m00, oo> map = this.o0m.get(i);
            return map != null && map.containsKey(m00Var);
        }

        private o0 o() {
            return new o0(this, (byte) 0);
        }

        private static SparseArray<Map<m00, oo>> o(Parcel parcel) {
            int i = parcel.readInt();
            SparseArray<Map<m00, oo>> sparseArray = new SparseArray<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                HashMap map = new HashMap(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    map.put((m00) parcel.readParcelable(m00.class.getClassLoader()), (oo) parcel.readParcelable(oo.class.getClassLoader()));
                }
                sparseArray.put(i3, map);
            }
            return sparseArray;
        }

        private static void o(Parcel parcel, SparseArray<Map<m00, oo>> sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                Map<m00, oo> mapValueAt = sparseArray.valueAt(i);
                int size2 = mapValueAt.size();
                parcel.writeInt(iKeyAt);
                parcel.writeInt(size2);
                for (Map.Entry<m00, oo> entry : mapValueAt.entrySet()) {
                    parcel.writeParcelable(entry.getKey(), 0);
                    parcel.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        public C0470n(Parcel parcel) {
            this.o0m = o(parcel);
            this.o0n = parcel.readSparseBooleanArray();
            this.m = parcel.readString();
            this.n = parcel.readString();
            this.o0 = com.thinkup.basead.exoplayer.mn.m00.o(parcel);
            this.oo = parcel.readInt();
            this.no = com.thinkup.basead.exoplayer.mn.m00.o(parcel);
            this.nm = com.thinkup.basead.exoplayer.mn.m00.o(parcel);
            this.nn = com.thinkup.basead.exoplayer.mn.m00.o(parcel);
            this.om = parcel.readInt();
            this.on = parcel.readInt();
            this.m0 = parcel.readInt();
            this.mo = com.thinkup.basead.exoplayer.mn.m00.o(parcel);
            this.o00 = com.thinkup.basead.exoplayer.mn.m00.o(parcel);
            this.mm = parcel.readInt();
            this.mn = parcel.readInt();
            this.n0 = com.thinkup.basead.exoplayer.mn.m00.o(parcel);
            this.o0o = parcel.readInt();
        }

        private static boolean o(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean o(SparseArray<Map<m00, oo>> sparseArray, SparseArray<Map<m00, oo>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey >= 0) {
                    Map<m00, oo> mapValueAt = sparseArray.valueAt(i);
                    Map<m00, oo> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                    if (mapValueAt2.size() == mapValueAt.size()) {
                        for (Map.Entry<m00, oo> entry : mapValueAt.entrySet()) {
                            m00 key = entry.getKey();
                            if (!mapValueAt2.containsKey(key) || !com.thinkup.basead.exoplayer.mn.m00.o(entry.getValue(), mapValueAt2.get(key))) {
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }

        private static boolean o(Map<m00, oo> map, Map<m00, oo> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<m00, oo> entry : map.entrySet()) {
                m00 key = entry.getKey();
                if (!map2.containsKey(key) || !com.thinkup.basead.exoplayer.mn.m00.o(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static final class o {
        public final int m;

        @Nullable
        public final String n;
        public final int o;

        public o(int i, int i2, @Nullable String str) {
            this.o = i;
            this.m = i2;
            this.n = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && o.class == obj.getClass()) {
                o oVar = (o) obj;
                if (this.o == oVar.o && this.m == oVar.m && TextUtils.equals(this.n, oVar.n)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i = ((this.o * 31) + this.m) * 31;
            String str = this.n;
            return i + (str != null ? str.hashCode() : 0);
        }
    }

    public static final class o0 {
        private final SparseBooleanArray m;
        private boolean m0;
        private int mm;
        private int mn;
        private boolean mo;

        @Nullable
        private String n;
        private int n0;
        private boolean nm;
        private int nn;
        private boolean no;
        private final SparseArray<Map<m00, oo>> o;

        @Nullable
        private String o0;
        private int o00;
        private int o0m;
        private boolean o0o;
        private int om;
        private boolean on;
        private boolean oo;

        public /* synthetic */ o0(C0470n c0470n, byte b) {
            this(c0470n);
        }

        private o0 m(String str) {
            this.o0 = str;
            return this;
        }

        private o0 n(int i) {
            this.om = i;
            return this;
        }

        private o0 o(String str) {
            this.n = str;
            return this;
        }

        private o0 o0(boolean z) {
            this.mo = z;
            return this;
        }

        private o0 om(boolean z) {
            this.nm = z;
            return this;
        }

        private o0 oo(boolean z) {
            this.no = z;
            return this;
        }

        public o0() {
            this(C0470n.o);
        }

        private o0 m(boolean z) {
            this.on = z;
            return this;
        }

        private o0 n(boolean z) {
            this.m0 = z;
            return this;
        }

        private o0 o(boolean z) {
            this.oo = z;
            return this;
        }

        private o0 o0() {
            return o(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        private o0 oo() {
            return o(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        private o0(C0470n c0470n) {
            this.o = o((SparseArray<Map<m00, oo>>) c0470n.o0m);
            this.m = c0470n.o0n.clone();
            this.n = c0470n.m;
            this.o0 = c0470n.n;
            this.oo = c0470n.o0;
            this.om = c0470n.oo;
            this.on = c0470n.no;
            this.m0 = c0470n.nm;
            this.mo = c0470n.nn;
            this.mm = c0470n.om;
            this.mn = c0470n.on;
            this.n0 = c0470n.m0;
            this.no = c0470n.mo;
            this.nm = c0470n.o00;
            this.nn = c0470n.mm;
            this.o00 = c0470n.mn;
            this.o0o = c0470n.n0;
            this.o0m = c0470n.o0o;
        }

        private o0 n() {
            return o(AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, 719);
        }

        private o0 o(int i, int i2) {
            this.mm = i;
            this.mn = i2;
            return this;
        }

        private o0 o0(int i) {
            this.n0 = i;
            return this;
        }

        public final o0 m(int i) {
            if (this.o0m != i) {
                this.o0m = i;
            }
            return this;
        }

        private o0 o(Context context, boolean z) {
            Point pointO = com.thinkup.basead.exoplayer.mn.m00.o(context);
            return o(pointO.x, pointO.y, z);
        }

        public final C0470n m() {
            return new C0470n(this.o, this.m, this.n, this.o0, this.oo, this.om, this.on, this.m0, this.mo, this.mm, this.mn, this.n0, this.no, this.nm, this.nn, this.o00, this.o0o, this.o0m);
        }

        private o0 o(int i, int i2, boolean z) {
            this.nn = i;
            this.o00 = i2;
            this.o0o = z;
            return this;
        }

        public final o0 o(int i, boolean z) {
            if (this.m.get(i) == z) {
                return this;
            }
            if (z) {
                this.m.put(i, true);
                return this;
            }
            this.m.delete(i);
            return this;
        }

        public final o0 o(int i, m00 m00Var, oo ooVar) {
            Map<m00, oo> map = this.o.get(i);
            if (map == null) {
                map = new HashMap<>();
                this.o.put(i, map);
            }
            if (map.containsKey(m00Var) && com.thinkup.basead.exoplayer.mn.m00.o(map.get(m00Var), ooVar)) {
                return this;
            }
            map.put(m00Var, ooVar);
            return this;
        }

        public final o0 o(int i, m00 m00Var) {
            Map<m00, oo> map = this.o.get(i);
            if (map != null && map.containsKey(m00Var)) {
                map.remove(m00Var);
                if (map.isEmpty()) {
                    this.o.remove(i);
                }
            }
            return this;
        }

        public final o0 o(int i) {
            Map<m00, oo> map = this.o.get(i);
            if (map != null && !map.isEmpty()) {
                this.o.remove(i);
            }
            return this;
        }

        public final o0 o() {
            if (this.o.size() == 0) {
                return this;
            }
            this.o.clear();
            return this;
        }

        private static SparseArray<Map<m00, oo>> o(SparseArray<Map<m00, oo>> sparseArray) {
            SparseArray<Map<m00, oo>> sparseArray2 = new SparseArray<>();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }
    }

    public n() {
        this((om.o) null);
    }

    private static int m(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    private static int n(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public static /* synthetic */ int o(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    private o0 o0() {
        return new o0(n(), (byte) 0);
    }

    @Deprecated
    private void oo() {
        o(o0().o());
    }

    private n(com.thinkup.basead.exoplayer.mm.o0 o0Var) {
        this(new o.C0471o(o0Var));
    }

    @Deprecated
    private void m(int i, boolean z) {
        o(o0().o(i, z));
    }

    private C0470n n() {
        return this.oo.get();
    }

    public static boolean o(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    private n(@Nullable om.o oVar) {
        this.o0 = oVar;
        this.oo = new AtomicReference<>(C0470n.o);
    }

    @Nullable
    @Deprecated
    private oo m(int i, m00 m00Var) {
        return n().m(i, m00Var);
    }

    @Deprecated
    private void n(int i, m00 m00Var) {
        o(o0().o(i, m00Var));
    }

    private void o(C0470n c0470n) {
        com.thinkup.basead.exoplayer.mn.o.o(c0470n);
        if (this.oo.getAndSet(c0470n).equals(c0470n)) {
            return;
        }
        m();
    }

    @Deprecated
    private void m(int i) {
        o(o0().o(i));
    }

    @Deprecated
    private void n(int i) {
        o(o0().m(i));
    }

    public static final class oo implements Parcelable {
        public static final Parcelable.Creator<oo> CREATOR = new Parcelable.Creator<oo>() { // from class: com.thinkup.basead.exoplayer.mo.n.oo.1
            private static oo o(Parcel parcel) {
                return new oo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ oo createFromParcel(Parcel parcel) {
                return new oo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ oo[] newArray(int i) {
                return new oo[i];
            }

            private static oo[] o(int i) {
                return new oo[i];
            }
        };
        public final int[] m;
        public final int n;
        public final int o;

        private oo(int i, int... iArr) {
            this.o = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.m = iArrCopyOf;
            this.n = iArr.length;
            Arrays.sort(iArrCopyOf);
        }

        private boolean o(int i) {
            for (int i2 : this.m) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && oo.class == obj.getClass()) {
                oo ooVar = (oo) obj;
                if (this.o == ooVar.o && Arrays.equals(this.m, ooVar.m)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.o * 31) + Arrays.hashCode(this.m);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.o);
            parcel.writeInt(this.m.length);
            parcel.writeIntArray(this.m);
        }

        public oo(Parcel parcel) {
            this.o = parcel.readInt();
            int i = parcel.readByte();
            this.n = i;
            int[] iArr = new int[i];
            this.m = iArr;
            parcel.readIntArray(iArr);
        }
    }

    @Nullable
    private static om m(m00 m00Var, int[][] iArr, int i, C0470n c0470n, om.o oVar) {
        int[] iArrO;
        int i2;
        m00 m00Var2 = m00Var;
        int i3 = c0470n.nn ? 24 : 16;
        boolean z = c0470n.nm && (i & i3) != 0;
        int i4 = 0;
        while (i4 < m00Var2.m) {
            onn onnVarO = m00Var2.o(i4);
            String str = null;
            int[] iArr2 = iArr[i4];
            int i5 = c0470n.om;
            int i6 = c0470n.on;
            int i7 = c0470n.m0;
            int i8 = c0470n.mm;
            int i9 = c0470n.mn;
            boolean z2 = c0470n.n0;
            if (onnVarO.o < 2) {
                iArrO = m;
            } else {
                List<Integer> listO = o(onnVarO, i8, i9, z2);
                if (listO.size() < 2) {
                    iArrO = m;
                } else {
                    if (!z) {
                        HashSet hashSet = new HashSet();
                        String str2 = null;
                        int i10 = 0;
                        for (int i11 = 0; i11 < listO.size(); i11++) {
                            String str3 = onnVarO.o(listO.get(i11).intValue()).m0;
                            if (hashSet.add(str3)) {
                                i2 = i10;
                                int iO = o(onnVarO, iArr2, i3, str3, i5, i6, i7, listO);
                                if (iO > i2) {
                                    str2 = str3;
                                    i10 = iO;
                                }
                            } else {
                                i2 = i10;
                            }
                            i10 = i2;
                        }
                        str = str2;
                    }
                    m(onnVarO, iArr2, i3, str, i5, i6, i7, listO);
                    iArrO = listO.size() < 2 ? m : com.thinkup.basead.exoplayer.mn.m00.o(listO);
                }
            }
            if (iArrO.length > 0) {
                return ((om.o) com.thinkup.basead.exoplayer.mn.o.o(oVar)).o(onnVarO, iArrO);
            }
            i4++;
            m00Var2 = m00Var;
        }
        return null;
    }

    @Nullable
    private static om n(m00 m00Var, int[][] iArr, C0470n c0470n) {
        onn onnVar = null;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < m00Var.m; i3++) {
            onn onnVarO = m00Var.o(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < onnVarO.o; i4++) {
                if (o(iArr2[i4], c0470n.o00)) {
                    int i5 = (onnVarO.o(i4).omm & 1) != 0 ? 2 : 1;
                    if (o(iArr2[i4], false)) {
                        i5 += 1000;
                    }
                    if (i5 > i2) {
                        onnVar = onnVarO;
                        i = i4;
                        i2 = i5;
                    }
                }
            }
        }
        if (onnVar == null) {
            return null;
        }
        return new com.thinkup.basead.exoplayer.mo.o0(onnVar, i);
    }

    private void o(o0 o0Var) {
        C0470n c0470nM = o0Var.m();
        com.thinkup.basead.exoplayer.mn.o.o(c0470nM);
        if (this.oo.getAndSet(c0470nM).equals(c0470nM)) {
            return;
        }
        m();
    }

    @Deprecated
    private boolean o(int i) {
        return n().o(i);
    }

    @Deprecated
    private void o(int i, m00 m00Var, oo ooVar) {
        o(o0().o(i, m00Var, ooVar));
    }

    @Deprecated
    private boolean o(int i, m00 m00Var) {
        return n().o(i, m00Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fc A[LOOP:1: B:23:0x0054->B:53:0x00fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    @Override // com.thinkup.basead.exoplayer.mo.oo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<com.thinkup.basead.exoplayer.omn[], com.thinkup.basead.exoplayer.mo.om[]> o(com.thinkup.basead.exoplayer.mo.oo.o r32, int[][][] r33, int[] r34) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mo.n.o(com.thinkup.basead.exoplayer.mo.oo$o, int[][][], int[]):android.util.Pair");
    }

    private static void m(onn onnVar, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = list.get(size).intValue();
            if (!o(onnVar.o(iIntValue), str, iArr[iIntValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private static om m(m00 m00Var, int[][] iArr, C0470n c0470n) {
        int i = 0;
        int i2 = 0;
        onn onnVar = null;
        for (int i3 = 0; i3 < m00Var.m; i3++) {
            onn onnVarO = m00Var.o(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < onnVarO.o; i4++) {
                if (o(iArr2[i4], c0470n.o00)) {
                    no noVarO = onnVarO.o(i4);
                    int i5 = noVarO.omm & (~c0470n.oo);
                    int i6 = 1;
                    byte b = (i5 & 1) != 0;
                    byte b2 = (i5 & 2) != 0;
                    boolean zO = o(noVarO, c0470n.n);
                    if (zO || (c0470n.o0 && (TextUtils.isEmpty(noVarO.omn) || o(noVarO, "und")))) {
                        i6 = (b != false ? 8 : b2 == false ? 6 : 4) + (zO ? 1 : 0);
                    } else if (b == true) {
                        i6 = 3;
                    } else if (b2 != false) {
                        if (o(noVarO, c0470n.m)) {
                            i6 = 2;
                        }
                    }
                    if (o(iArr2[i4], false)) {
                        i6 += 1000;
                    }
                    if (i6 > i2) {
                        onnVar = onnVarO;
                        i = i4;
                        i2 = i6;
                    }
                }
            }
        }
        if (onnVar == null) {
            return null;
        }
        return new com.thinkup.basead.exoplayer.mo.o0(onnVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e8 A[LOOP:1: B:23:0x0042->B:53:0x00e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00dd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.thinkup.basead.exoplayer.mo.om[] o(com.thinkup.basead.exoplayer.mo.oo.o r29, int[][][] r30, int[] r31, com.thinkup.basead.exoplayer.mo.n.C0470n r32) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mo.n.o(com.thinkup.basead.exoplayer.mo.oo$o, int[][][], int[], com.thinkup.basead.exoplayer.mo.n$n):com.thinkup.basead.exoplayer.mo.om[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8 A[LOOP:0: B:17:0x0023->B:48:0x00b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad A[SYNTHETIC] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.thinkup.basead.exoplayer.mo.om o(com.thinkup.basead.exoplayer.m0.m00 r18, int[][] r19, int r20, com.thinkup.basead.exoplayer.mo.n.C0470n r21, @androidx.annotation.Nullable com.thinkup.basead.exoplayer.mo.om.o r22) {
        /*
            r0 = r18
            r1 = r19
            r2 = r21
            boolean r3 = r2.no
            if (r3 != 0) goto Lbe
            if (r22 == 0) goto Lbe
            boolean r3 = r2.nn
            if (r3 == 0) goto L14
            r3 = 24
        L12:
            r7 = r3
            goto L17
        L14:
            r3 = 16
            goto L12
        L17:
            boolean r3 = r2.nm
            if (r3 == 0) goto L21
            r3 = r20 & r7
            if (r3 == 0) goto L21
            r3 = 1
            goto L22
        L21:
            r3 = 0
        L22:
            r14 = 0
        L23:
            int r5 = r0.m
            if (r14 >= r5) goto Lbe
            com.thinkup.basead.exoplayer.m0.onn r5 = r0.o(r14)
            r6 = r1[r14]
            int r9 = r2.om
            int r10 = r2.on
            int r11 = r2.m0
            int r8 = r2.mm
            int r12 = r2.mn
            boolean r15 = r2.n0
            int r4 = r5.o
            r13 = 2
            if (r4 >= r13) goto L44
            int[] r4 = com.thinkup.basead.exoplayer.mo.n.m
        L40:
            r17 = r3
            goto Laa
        L44:
            java.util.List r12 = o(r5, r8, r12, r15)
            int r4 = r12.size()
            if (r4 >= r13) goto L51
            int[] r4 = com.thinkup.basead.exoplayer.mo.n.m
            goto L40
        L51:
            if (r3 != 0) goto L97
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r8 = 0
            r15 = 0
            r16 = 0
        L5c:
            int r13 = r12.size()
            if (r15 >= r13) goto L92
            java.lang.Object r13 = r12.get(r15)
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            com.thinkup.basead.exoplayer.no r13 = r5.o(r13)
            java.lang.String r13 = r13.m0
            boolean r17 = r4.add(r13)
            if (r17 == 0) goto L89
            r17 = r13
            r13 = r8
            r8 = r17
            r17 = r3
            int r3 = o(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 <= r13) goto L8c
            r16 = r8
            r8 = r3
            goto L8d
        L89:
            r17 = r3
            r13 = r8
        L8c:
            r8 = r13
        L8d:
            int r15 = r15 + 1
            r3 = r17
            goto L5c
        L92:
            r8 = r16
        L94:
            r17 = r3
            goto L99
        L97:
            r8 = 0
            goto L94
        L99:
            m(r5, r6, r7, r8, r9, r10, r11, r12)
            int r3 = r12.size()
            r4 = 2
            if (r3 >= r4) goto La6
            int[] r4 = com.thinkup.basead.exoplayer.mo.n.m
            goto Laa
        La6:
            int[] r4 = com.thinkup.basead.exoplayer.mn.m00.o(r12)
        Laa:
            int r3 = r4.length
            if (r3 <= 0) goto Lb8
            java.lang.Object r3 = com.thinkup.basead.exoplayer.mn.o.o(r22)
            com.thinkup.basead.exoplayer.mo.om$o r3 = (com.thinkup.basead.exoplayer.mo.om.o) r3
            com.thinkup.basead.exoplayer.mo.om r4 = r3.o(r5, r4)
            goto Lbf
        Lb8:
            int r14 = r14 + 1
            r3 = r17
            goto L23
        Lbe:
            r4 = 0
        Lbf:
            if (r4 != 0) goto Lc6
            com.thinkup.basead.exoplayer.mo.om r0 = o(r0, r1, r2)
            return r0
        Lc6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mo.n.o(com.thinkup.basead.exoplayer.m0.m00, int[][], int, com.thinkup.basead.exoplayer.mo.n$n, com.thinkup.basead.exoplayer.mo.om$o):com.thinkup.basead.exoplayer.mo.om");
    }

    private static int[] o(onn onnVar, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        int i7;
        int i8;
        int i9;
        String str;
        int i10;
        int i11;
        int i12;
        int[] iArr2;
        onn onnVar2;
        if (onnVar.o < 2) {
            return m;
        }
        List<Integer> listO = o(onnVar, i5, i6, z2);
        if (listO.size() < 2) {
            return m;
        }
        if (z) {
            i7 = i3;
            i8 = i2;
            i9 = i4;
            str = null;
        } else {
            HashSet hashSet = new HashSet();
            int i13 = 0;
            int i14 = 0;
            String str2 = null;
            while (i13 < listO.size()) {
                String str3 = onnVar.o(listO.get(i13).intValue()).m0;
                if (hashSet.add(str3)) {
                    int i15 = i4;
                    i12 = i3;
                    i10 = i2;
                    iArr2 = iArr;
                    onnVar2 = onnVar;
                    int iO = o(onnVar2, iArr2, i, str3, i10, i12, i15, listO);
                    i11 = i15;
                    if (iO > i14) {
                        i14 = iO;
                        str2 = str3;
                    }
                } else {
                    int i16 = i3;
                    i10 = i2;
                    i11 = i4;
                    i12 = i16;
                    iArr2 = iArr;
                    onnVar2 = onnVar;
                }
                i13++;
                int i17 = i12;
                i4 = i11;
                i2 = i10;
                i3 = i17;
                onnVar = onnVar2;
                iArr = iArr2;
            }
            i7 = i3;
            i8 = i2;
            i9 = i4;
            str = str2;
        }
        m(onnVar, iArr, i, str, i8, i7, i9, listO);
        return listO.size() < 2 ? m : com.thinkup.basead.exoplayer.mn.m00.o(listO);
    }

    private static int o(onn onnVar, int[] iArr, int i, @Nullable String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue = list.get(i6).intValue();
            if (o(onnVar.o(iIntValue), str, iArr[iIntValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    private static boolean o(no noVar, @Nullable String str, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        return o(i, false) && (i & i2) != 0 && (str == null || com.thinkup.basead.exoplayer.mn.m00.o((Object) noVar.m0, (Object) str)) && (((i6 = noVar.no) == -1 || i6 <= i3) && (((i7 = noVar.nm) == -1 || i7 <= i4) && ((i8 = noVar.o0) == -1 || i8 <= i5)));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.thinkup.basead.exoplayer.mo.om o(com.thinkup.basead.exoplayer.m0.m00 r19, int[][] r20, com.thinkup.basead.exoplayer.mo.n.C0470n r21) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mo.n.o(com.thinkup.basead.exoplayer.m0.m00, int[][], com.thinkup.basead.exoplayer.mo.n$n):com.thinkup.basead.exoplayer.mo.om");
    }

    @Nullable
    private static om o(m00 m00Var, int[][] iArr, C0470n c0470n, @Nullable om.o oVar) {
        int[] iArr2;
        int iO;
        int i = -1;
        int i2 = -1;
        m mVar = null;
        for (int i3 = 0; i3 < m00Var.m; i3++) {
            onn onnVarO = m00Var.o(i3);
            int[] iArr3 = iArr[i3];
            for (int i4 = 0; i4 < onnVarO.o; i4++) {
                if (o(iArr3[i4], c0470n.o00)) {
                    m mVar2 = new m(onnVarO.o(i4), c0470n, iArr3[i4]);
                    if (mVar == null || mVar2.compareTo(mVar) > 0) {
                        i = i3;
                        i2 = i4;
                        mVar = mVar2;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        onn onnVarO2 = m00Var.o(i);
        if (!c0470n.no && oVar != null) {
            int[] iArr4 = iArr[i];
            boolean z = c0470n.nm;
            HashSet hashSet = new HashSet();
            o oVar2 = null;
            int i5 = 0;
            for (int i6 = 0; i6 < onnVarO2.o; i6++) {
                no noVarO = onnVarO2.o(i6);
                o oVar3 = new o(noVarO.ooo, noVarO.oom, z ? null : noVarO.m0);
                if (hashSet.add(oVar3) && (iO = o(onnVarO2, iArr4, oVar3)) > i5) {
                    i5 = iO;
                    oVar2 = oVar3;
                }
            }
            if (i5 > 1) {
                iArr2 = new int[i5];
                int i7 = 0;
                for (int i8 = 0; i8 < onnVarO2.o; i8++) {
                    if (o(onnVarO2.o(i8), iArr4[i8], (o) com.thinkup.basead.exoplayer.mn.o.o(oVar2))) {
                        iArr2[i7] = i8;
                        i7++;
                    }
                }
            } else {
                iArr2 = m;
            }
            if (iArr2.length > 0) {
                return oVar.o(onnVarO2, iArr2);
            }
        }
        return new com.thinkup.basead.exoplayer.mo.o0(onnVarO2, i2);
    }

    private static int[] o(onn onnVar, int[] iArr, boolean z) {
        int iO;
        HashSet hashSet = new HashSet();
        int i = 0;
        o oVar = null;
        for (int i2 = 0; i2 < onnVar.o; i2++) {
            no noVarO = onnVar.o(i2);
            o oVar2 = new o(noVarO.ooo, noVarO.oom, z ? null : noVarO.m0);
            if (hashSet.add(oVar2) && (iO = o(onnVar, iArr, oVar2)) > i) {
                i = iO;
                oVar = oVar2;
            }
        }
        if (i > 1) {
            int[] iArr2 = new int[i];
            int i3 = 0;
            for (int i4 = 0; i4 < onnVar.o; i4++) {
                if (o(onnVar.o(i4), iArr[i4], (o) com.thinkup.basead.exoplayer.mn.o.o(oVar))) {
                    iArr2[i3] = i4;
                    i3++;
                }
            }
            return iArr2;
        }
        return m;
    }

    private static int o(onn onnVar, int[] iArr, o oVar) {
        int i = 0;
        for (int i2 = 0; i2 < onnVar.o; i2++) {
            if (o(onnVar.o(i2), iArr[i2], oVar)) {
                i++;
            }
        }
        return i;
    }

    private static boolean o(no noVar, int i, o oVar) {
        String str;
        return o(i, false) && noVar.ooo == oVar.o && noVar.oom == oVar.m && ((str = oVar.n) == null || TextUtils.equals(str, noVar.m0));
    }

    private static void o(oo.o oVar, int[][][] iArr, omn[] omnVarArr, om[] omVarArr, int i) {
        boolean z;
        if (i == 0) {
            return;
        }
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < oVar.o(); i4++) {
            int iO = oVar.o(i4);
            om omVar = omVarArr[i4];
            if ((iO == 1 || iO == 2) && omVar != null) {
                int[][] iArr2 = iArr[i4];
                int iO2 = oVar.m(i4).o(omVar.om());
                int i5 = 0;
                while (true) {
                    if (i5 < omVar.on()) {
                        if ((iArr2[iO2][omVar.m(i5)] & 32) != 32) {
                            break;
                        } else {
                            i5++;
                        }
                    } else if (iO == 1) {
                        if (i3 != -1) {
                            z = false;
                            break;
                        }
                        i3 = i4;
                    } else {
                        if (i2 != -1) {
                            z = false;
                            break;
                        }
                        i2 = i4;
                    }
                }
            }
        }
        z = true;
        if (i3 != -1 && i2 != -1) {
            z2 = true;
        }
        if (z && z2) {
            omn omnVar = new omn(i);
            omnVarArr[i3] = omnVar;
            omnVarArr[i2] = omnVar;
        }
    }

    private static boolean o(int[][] iArr, m00 m00Var, om omVar) {
        if (omVar == null) {
            return false;
        }
        int iO = m00Var.o(omVar.om());
        for (int i = 0; i < omVar.on(); i++) {
            if ((iArr[iO][omVar.m(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(no noVar) {
        return TextUtils.isEmpty(noVar.omn) || o(noVar, "und");
    }

    public static boolean o(no noVar, @Nullable String str) {
        return str != null && TextUtils.equals(str, com.thinkup.basead.exoplayer.mn.m00.m(noVar.omn));
    }

    private static List<Integer> o(onn onnVar, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(onnVar.o);
        for (int i4 = 0; i4 < onnVar.o; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < onnVar.o; i6++) {
                no noVarO = onnVar.o(i6);
                int i7 = noVarO.no;
                if (i7 > 0 && (i3 = noVarO.nm) > 0) {
                    Point pointO = o(z, i, i2, i7, i3);
                    int i8 = noVarO.no;
                    int i9 = noVarO.nm;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (pointO.x * o)) && i9 >= ((int) (pointO.y * o)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iO = onnVar.o(((Integer) arrayList.get(size)).intValue()).o();
                    if (iO == -1 || iO > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point o(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r3
        L9:
            if (r4 <= r5) goto Lc
            r3 = r0
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.thinkup.basead.exoplayer.mn.m00.o(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.thinkup.basead.exoplayer.mn.m00.o(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mo.n.o(boolean, int, int, int, int):android.graphics.Point");
    }
}
