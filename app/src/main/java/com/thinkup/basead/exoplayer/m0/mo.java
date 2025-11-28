package com.thinkup.basead.exoplayer.m0;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.omn;
import com.thinkup.basead.exoplayer.om0;
import com.thinkup.basead.exoplayer.onn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class mo extends com.thinkup.basead.exoplayer.m0.om<oo> implements om0.m {
    private static final int m = 1;
    private static final int n = 2;
    private static final int o = 0;
    private static final int o0 = 3;
    private static final int om = 5;
    private static final int on = 6;
    private static final int oo = 4;
    private final List<oo> m0;
    private final oo mm;
    private final Map<o0m, oo> mn;
    private final List<oo> mo;
    private final List<o0> n0;
    private final onn.m nm;
    private com.thinkup.basead.exoplayer.m0 nn;
    private final boolean no;
    private boolean o00;
    private int o0m;
    private int o0n;
    private omn o0o;

    public static final class m extends o00 {
        private static final Object n = new Object();
        private static final onn.o o0 = new onn.o();
        private static final n oo = new n(0);
        private final Object om;

        public m() {
            this(oo, null);
        }

        public final m o(com.thinkup.basead.exoplayer.onn onnVar) {
            return new m(onnVar, (this.om != null || onnVar.n() <= 0) ? this.om : onnVar.o(0, o0, true).m);
        }

        public final com.thinkup.basead.exoplayer.onn o0() {
            return this.m;
        }

        private m(com.thinkup.basead.exoplayer.onn onnVar, Object obj) {
            super(onnVar);
            this.om = obj;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
        public final onn.o o(int i, onn.o oVar, boolean z) {
            this.m.o(i, oVar, z);
            if (com.thinkup.basead.exoplayer.mn.m00.o(oVar.m, this.om)) {
                oVar.m = n;
            }
            return oVar;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
        public final int o(Object obj) {
            com.thinkup.basead.exoplayer.onn onnVar = this.m;
            if (n.equals(obj)) {
                obj = this.om;
            }
            return onnVar.o(obj);
        }
    }

    public static final class n extends com.thinkup.basead.exoplayer.onn {
        private n() {
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int m() {
            return 1;
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int n() {
            return 1;
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int o(Object obj) {
            return obj == null ? 0 : -1;
        }

        public /* synthetic */ n(byte b) {
            this();
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final onn.m o(int i, onn.m mVar, boolean z, long j) {
            return mVar.o(null, -9223372036854775807L, -9223372036854775807L, false, true, j > 0 ? -9223372036854775807L : 0L, -9223372036854775807L, 0L);
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final onn.o o(int i, onn.o oVar, boolean z) {
            return oVar.o(null, null, -9223372036854775807L, 0L);
        }
    }

    public static final class o extends com.thinkup.basead.exoplayer.m0.o {
        private final int m;
        private final HashMap<Object, Integer> m0;
        private final int n;
        private final int[] o0;
        private final com.thinkup.basead.exoplayer.onn[] om;
        private final Object[] on;
        private final int[] oo;

        public o(Collection<oo> collection, int i, int i2, omn omnVar, boolean z) {
            super(z, omnVar);
            this.m = i;
            this.n = i2;
            int size = collection.size();
            this.o0 = new int[size];
            this.oo = new int[size];
            this.om = new com.thinkup.basead.exoplayer.onn[size];
            this.on = new Object[size];
            this.m0 = new HashMap<>();
            int i3 = 0;
            for (oo ooVar : collection) {
                this.om[i3] = ooVar.n;
                this.o0[i3] = ooVar.om;
                this.oo[i3] = ooVar.oo;
                Object[] objArr = this.on;
                Object obj = ooVar.m;
                objArr[i3] = obj;
                this.m0.put(obj, Integer.valueOf(i3));
                i3++;
            }
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int m(int i) {
            return com.thinkup.basead.exoplayer.mn.m00.o(this.oo, i + 1);
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final com.thinkup.basead.exoplayer.onn n(int i) {
            return this.om[i];
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int o(int i) {
            return com.thinkup.basead.exoplayer.mn.m00.o(this.o0, i + 1);
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int o0(int i) {
            return this.o0[i];
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final Object om(int i) {
            return this.on[i];
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int oo(int i) {
            return this.oo[i];
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int m(Object obj) {
            Integer num = this.m0.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int n() {
            return this.n;
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int m() {
            return this.m;
        }
    }

    public static final class o0 {
        public final Runnable m;
        public final Handler o;

        public o0(Runnable runnable) {
            this.m = runnable;
            this.o = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        }

        private void o() {
            this.o.post(this.m);
        }
    }

    public static final class om<T> {
        public final T m;

        @Nullable
        public final o0 n;
        public final int o;

        public om(int i, T t, @Nullable Runnable runnable) {
            this.o = i;
            this.n = runnable != null ? new o0(runnable) : null;
            this.m = t;
        }
    }

    public mo() {
        this(false, (omn) new omn.o());
    }

    private o0n m(int i) {
        return this.m0.get(i).o;
    }

    private void n(int i) {
        oo ooVarRemove = this.mo.remove(i);
        m mVar = ooVarRemove.n;
        o(i, -1, -mVar.m(), -mVar.n());
        ooVarRemove.m0 = true;
        if (ooVarRemove.mo.isEmpty()) {
            o((mo) ooVarRemove);
        }
    }

    private int o0() {
        return this.m0.size();
    }

    private void om() {
        for (int size = this.mo.size() - 1; size >= 0; size--) {
            n(size);
        }
    }

    private void oo() {
        this.o00 = false;
        List arrayList = this.n0.isEmpty() ? Collections.EMPTY_LIST : new ArrayList(this.n0);
        this.n0.clear();
        o(new o(this.mo, this.o0m, this.o0n, this.o0o, this.no), (Object) null);
        if (arrayList.isEmpty()) {
            return;
        }
        this.nn.o((om0.m) this).o(6).o(arrayList).mo();
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    public final /* bridge */ /* synthetic */ int o(oo ooVar, int i) {
        return i + ooVar.oo;
    }

    private mo(boolean z) {
        this(z, new omn.o());
    }

    private void m(int i, Collection<oo> collection) {
        Iterator<oo> it = collection.iterator();
        while (it.hasNext()) {
            o(i, it.next());
            i++;
        }
    }

    private int o0(int i) {
        oo ooVar = this.mm;
        ooVar.om = i;
        int iBinarySearch = Collections.binarySearch(this.mo, ooVar);
        if (iBinarySearch < 0) {
            return (-iBinarySearch) - 2;
        }
        while (iBinarySearch < this.mo.size() - 1) {
            int i2 = iBinarySearch + 1;
            if (this.mo.get(i2).om != i) {
                break;
            }
            iBinarySearch = i2;
        }
        return iBinarySearch;
    }

    private mo(boolean z, omn omnVar) {
        this(z, omnVar, new o0n[0]);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    @Nullable
    public final /* synthetic */ o0n.o o(oo ooVar, o0n.o oVar) {
        oo ooVar2 = ooVar;
        for (int i = 0; i < ooVar2.mo.size(); i++) {
            if (ooVar2.mo.get(i).m.o0 == oVar.o0) {
                return oVar.o(oVar.o + ooVar2.om);
            }
        }
        return null;
    }

    private mo(o0n... o0nVarArr) {
        this(o0nVarArr, (byte) 0);
    }

    private void m(oo ooVar, com.thinkup.basead.exoplayer.onn onnVar) {
        if (ooVar != null) {
            m mVar = ooVar.n;
            if (mVar.o0() == onnVar) {
                return;
            }
            int iM = onnVar.m() - mVar.m();
            int iN = onnVar.n() - mVar.n();
            if (iM != 0 || iN != 0) {
                o(ooVar.o0 + 1, 0, iM, iN);
            }
            ooVar.n = mVar.o(onnVar);
            if (!ooVar.on && !onnVar.o()) {
                onnVar.o(0, this.nm, false);
                onn.m mVar2 = this.nm;
                long j = mVar2.mm + mVar2.m0;
                for (int i = 0; i < ooVar.mo.size(); i++) {
                    n0 n0Var = ooVar.mo.get(i);
                    n0Var.o0(j);
                    n0Var.om();
                }
                ooVar.on = true;
            }
            o((o0) null);
            return;
        }
        throw new IllegalArgumentException();
    }

    private mo(o0n[] o0nVarArr, byte b) {
        this(false, new omn.o(), o0nVarArr);
    }

    public static final class oo implements Comparable<oo> {
        public boolean m0;
        public final o0n o;
        public int o0;
        public int om;
        public boolean on;
        public int oo;
        public m n = new m();
        public List<n0> mo = new ArrayList();
        public final Object m = new Object();

        public oo(o0n o0nVar) {
            this.o = o0nVar;
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(@NonNull oo ooVar) {
            return this.om - ooVar.om;
        }

        public final void o(int i, int i2, int i3) {
            this.o0 = i;
            this.oo = i2;
            this.om = i3;
            this.on = false;
            this.m0 = false;
            this.mo.clear();
        }

        private int o(@NonNull oo ooVar) {
            return this.om - ooVar.om;
        }
    }

    private mo(boolean z, omn omnVar, o0n... o0nVarArr) {
        for (o0n o0nVar : o0nVarArr) {
            com.thinkup.basead.exoplayer.mn.o.o(o0nVar);
        }
        this.o0o = omnVar.o() > 0 ? omnVar.o0() : omnVar;
        this.mn = new IdentityHashMap();
        ArrayList arrayList = new ArrayList();
        this.m0 = arrayList;
        this.mo = new ArrayList();
        this.n0 = new ArrayList();
        this.mm = new oo(null);
        this.no = z;
        this.nm = new onn.m();
        o(arrayList.size(), Arrays.asList(o0nVarArr), (Runnable) null);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    public final /* synthetic */ void o(oo ooVar, o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        oo ooVar2 = ooVar;
        if (ooVar2 != null) {
            m mVar = ooVar2.n;
            if (mVar.o0() != onnVar) {
                int iM = onnVar.m() - mVar.m();
                int iN = onnVar.n() - mVar.n();
                if (iM != 0 || iN != 0) {
                    o(ooVar2.o0 + 1, 0, iM, iN);
                }
                ooVar2.n = mVar.o(onnVar);
                if (!ooVar2.on && !onnVar.o()) {
                    onnVar.o(0, this.nm, false);
                    onn.m mVar2 = this.nm;
                    long j = mVar2.mm + mVar2.m0;
                    for (int i = 0; i < ooVar2.mo.size(); i++) {
                        n0 n0Var = ooVar2.mo.get(i);
                        n0Var.o0(j);
                        n0Var.om();
                    }
                    ooVar2.on = true;
                }
                o((o0) null);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    private void n() {
        this.m0.clear();
        com.thinkup.basead.exoplayer.m0 m0Var = this.nn;
        if (m0Var != null) {
            m0Var.o((om0.m) this).o(4).o((Object) null).mo();
        }
    }

    private void m(int i, int i2) {
        int iMin = Math.min(i, i2);
        int iMax = Math.max(i, i2);
        int iM = this.mo.get(iMin).oo;
        int iN = this.mo.get(iMin).om;
        List<oo> list = this.mo;
        list.add(i2, list.remove(i));
        while (iMin <= iMax) {
            oo ooVar = this.mo.get(iMin);
            ooVar.oo = iM;
            ooVar.om = iN;
            iM += ooVar.n.m();
            iN += ooVar.n.n();
            iMin++;
        }
    }

    private void o(o0n o0nVar) {
        o(this.m0.size(), o0nVar, (Runnable) null);
    }

    private void o(o0n o0nVar, @Nullable Runnable runnable) {
        o(this.m0.size(), o0nVar, runnable);
    }

    private void o(int i, o0n o0nVar) {
        o(i, o0nVar, (Runnable) null);
    }

    private void o(int i, o0n o0nVar, @Nullable Runnable runnable) {
        com.thinkup.basead.exoplayer.mn.o.o(o0nVar);
        oo ooVar = new oo(o0nVar);
        this.m0.add(i, ooVar);
        com.thinkup.basead.exoplayer.m0 m0Var = this.nn;
        if (m0Var != null) {
            m0Var.o((om0.m) this).o(0).o(new om(i, ooVar, runnable)).mo();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    private void o(Collection<o0n> collection) {
        o(this.m0.size(), collection, (Runnable) null);
    }

    private void o(Collection<o0n> collection, @Nullable Runnable runnable) {
        o(this.m0.size(), collection, runnable);
    }

    private void o(int i, Collection<o0n> collection) {
        o(i, collection, (Runnable) null);
    }

    private void o(int i, Collection<o0n> collection, @Nullable Runnable runnable) {
        Iterator<o0n> it = collection.iterator();
        while (it.hasNext()) {
            com.thinkup.basead.exoplayer.mn.o.o(it.next());
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<o0n> it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new oo(it2.next()));
        }
        this.m0.addAll(i, arrayList);
        if (this.nn != null && !collection.isEmpty()) {
            this.nn.o((om0.m) this).o(1).o(new om(i, arrayList, runnable)).mo();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    private void o(int i, @Nullable Runnable runnable) {
        this.m0.remove(i);
        com.thinkup.basead.exoplayer.m0 m0Var = this.nn;
        if (m0Var != null) {
            m0Var.o((om0.m) this).o(2).o(new om(i, null, runnable)).mo();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    private void o(int i, int i2, @Nullable Runnable runnable) {
        if (i == i2) {
            return;
        }
        List<oo> list = this.m0;
        list.add(i2, list.remove(i));
        com.thinkup.basead.exoplayer.m0 m0Var = this.nn;
        if (m0Var != null) {
            m0Var.o((om0.m) this).o(3).o(new om(i, Integer.valueOf(i2), runnable)).mo();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    private void o(@Nullable Runnable runnable) {
        this.m0.clear();
        com.thinkup.basead.exoplayer.m0 m0Var = this.nn;
        if (m0Var != null) {
            m0Var.o((om0.m) this).o(4).o(runnable != null ? new o0(runnable) : null).mo();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        super.o(m0Var, z);
        this.nn = m0Var;
        if (this.m0.isEmpty()) {
            oo();
            return;
        }
        this.o0o = this.o0o.o(0, this.m0.size());
        m(0, this.m0);
        o((o0) null);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final o0m o(o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        int i;
        int i2 = oVar.o;
        oo ooVar = this.mm;
        ooVar.om = i2;
        int iBinarySearch = Collections.binarySearch(this.mo, ooVar);
        if (iBinarySearch < 0) {
            i = (-iBinarySearch) - 2;
        } else {
            while (iBinarySearch < this.mo.size() - 1) {
                int i3 = iBinarySearch + 1;
                if (this.mo.get(i3).om != i2) {
                    break;
                }
                iBinarySearch = i3;
            }
            i = iBinarySearch;
        }
        oo ooVar2 = this.mo.get(i);
        n0 n0Var = new n0(ooVar2.o, oVar.o(oVar.o - ooVar2.om), mVar);
        this.mn.put(n0Var, ooVar2);
        ooVar2.mo.add(n0Var);
        if (ooVar2.on) {
            n0Var.om();
        }
        return n0Var;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0m o0mVar) {
        oo ooVarRemove = this.mn.remove(o0mVar);
        ((n0) o0mVar).on();
        ooVarRemove.mo.remove(o0mVar);
        if (ooVarRemove.mo.isEmpty() && ooVarRemove.m0) {
            o((mo) ooVarRemove);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o() {
        super.o();
        this.mo.clear();
        this.nn = null;
        this.o0o = this.o0o.o0();
        this.o0m = 0;
        this.o0n = 0;
    }

    @Nullable
    /* renamed from: o, reason: avoid collision after fix types in other method */
    private static o0n.o o2(oo ooVar, o0n.o oVar) {
        for (int i = 0; i < ooVar.mo.size(); i++) {
            if (ooVar.mo.get(i).m.o0 == oVar.o0) {
                return oVar.o(oVar.o + ooVar.om);
            }
        }
        return null;
    }

    /* renamed from: o, reason: avoid collision after fix types in other method */
    private static int o2(oo ooVar, int i) {
        return i + ooVar.oo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.thinkup.basead.exoplayer.om0.m
    public final void o(int i, Object obj) {
        switch (i) {
            case 0:
                om omVar = (om) obj;
                this.o0o = this.o0o.o(omVar.o, 1);
                o(omVar.o, (oo) omVar.m);
                o(omVar.n);
                return;
            case 1:
                om omVar2 = (om) obj;
                this.o0o = this.o0o.o(omVar2.o, ((Collection) omVar2.m).size());
                m(omVar2.o, (Collection<oo>) omVar2.m);
                o(omVar2.n);
                return;
            case 2:
                om omVar3 = (om) obj;
                this.o0o = this.o0o.n(omVar3.o);
                n(omVar3.o);
                o(omVar3.n);
                return;
            case 3:
                om omVar4 = (om) obj;
                omn omnVarN = this.o0o.n(omVar4.o);
                this.o0o = omnVarN;
                this.o0o = omnVarN.o(((Integer) omVar4.m).intValue(), 1);
                int i2 = omVar4.o;
                int iIntValue = ((Integer) omVar4.m).intValue();
                int iMin = Math.min(i2, iIntValue);
                int iMax = Math.max(i2, iIntValue);
                int iM = this.mo.get(iMin).oo;
                int iN = this.mo.get(iMin).om;
                List<oo> list = this.mo;
                list.add(iIntValue, list.remove(i2));
                while (iMin <= iMax) {
                    oo ooVar = this.mo.get(iMin);
                    ooVar.oo = iM;
                    ooVar.om = iN;
                    iM += ooVar.n.m();
                    iN += ooVar.n.n();
                    iMin++;
                }
                o(omVar4.n);
                return;
            case 4:
                for (int size = this.mo.size() - 1; size >= 0; size--) {
                    n(size);
                }
                o((o0) obj);
                return;
            case 5:
                oo();
                return;
            case 6:
                List list2 = (List) obj;
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    o0 o0Var = (o0) list2.get(i3);
                    o0Var.o.post(o0Var.m);
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    private void o(@Nullable o0 o0Var) {
        if (!this.o00) {
            this.nn.o((om0.m) this).o(5).mo();
            this.o00 = true;
        }
        if (o0Var != null) {
            this.n0.add(o0Var);
        }
    }

    private void o(int i, oo ooVar) {
        if (i > 0) {
            oo ooVar2 = this.mo.get(i - 1);
            ooVar.o(i, ooVar2.oo + ooVar2.n.m(), ooVar2.om + ooVar2.n.n());
        } else {
            ooVar.o(i, 0, 0);
        }
        o(i, 1, ooVar.n.m(), ooVar.n.n());
        this.mo.add(i, ooVar);
        o((mo) ooVar, ooVar.o);
    }

    private void o(int i, int i2, int i3, int i4) {
        this.o0m += i3;
        this.o0n += i4;
        while (i < this.mo.size()) {
            this.mo.get(i).o0 += i2;
            this.mo.get(i).oo += i3;
            this.mo.get(i).om += i4;
            i++;
        }
    }

    private void o(int i) {
        this.m0.remove(i);
        com.thinkup.basead.exoplayer.m0 m0Var = this.nn;
        if (m0Var != null) {
            m0Var.o((om0.m) this).o(2).o(new om(i, null, null)).mo();
        }
    }

    private void o(int i, int i2) {
        if (i != i2) {
            List<oo> list = this.m0;
            list.add(i2, list.remove(i));
            com.thinkup.basead.exoplayer.m0 m0Var = this.nn;
            if (m0Var != null) {
                m0Var.o((om0.m) this).o(3).o(new om(i, Integer.valueOf(i2), null)).mo();
            }
        }
    }

    private void o(oo ooVar, com.thinkup.basead.exoplayer.onn onnVar) {
        if (ooVar != null) {
            m mVar = ooVar.n;
            if (mVar.o0() != onnVar) {
                int iM = onnVar.m() - mVar.m();
                int iN = onnVar.n() - mVar.n();
                if (iM != 0 || iN != 0) {
                    o(ooVar.o0 + 1, 0, iM, iN);
                }
                ooVar.n = mVar.o(onnVar);
                if (!ooVar.on && !onnVar.o()) {
                    onnVar.o(0, this.nm, false);
                    onn.m mVar2 = this.nm;
                    long j = mVar2.mm + mVar2.m0;
                    for (int i = 0; i < ooVar.mo.size(); i++) {
                        n0 n0Var = ooVar.mo.get(i);
                        n0Var.o0(j);
                        n0Var.om();
                    }
                    ooVar.on = true;
                }
                o((o0) null);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }
}
