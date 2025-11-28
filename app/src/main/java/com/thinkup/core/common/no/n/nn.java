package com.thinkup.core.common.no.n;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;
import kotlin.UByte;

/* loaded from: classes7.dex */
public final class nn extends AbstractList<om> implements RandomAccess {
    final int[] m;
    final om[] o;

    private nn(om[] omVarArr, int[] iArr) {
        this.o = omVarArr;
        this.m = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x00a3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.core.common.no.n.nn o(com.thinkup.core.common.no.n.om... r10) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.List r0 = java.util.Arrays.asList(r10)
            r4.<init>(r0)
            java.util.Collections.sort(r4)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = 0
            r0 = r8
        L13:
            int r1 = r4.size()
            if (r0 >= r1) goto L24
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7.add(r1)
            int r0 = r0 + 1
            goto L13
        L24:
            r0 = r8
        L25:
            int r1 = r4.size()
            if (r0 >= r1) goto L3b
            r1 = r10[r0]
            int r1 = java.util.Collections.binarySearch(r4, r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r7.set(r1, r2)
            int r0 = r0 + 1
            goto L25
        L3b:
            java.lang.Object r0 = r4.get(r8)
            com.thinkup.core.common.no.n.om r0 = (com.thinkup.core.common.no.n.om) r0
            int r0 = r0.mm()
            if (r0 == 0) goto Lde
            r0 = r8
        L48:
            int r1 = r4.size()
            if (r0 >= r1) goto La5
            java.lang.Object r1 = r4.get(r0)
            com.thinkup.core.common.no.n.om r1 = (com.thinkup.core.common.no.n.om) r1
            int r2 = r0 + 1
            r3 = r2
        L57:
            int r5 = r4.size()
            if (r3 >= r5) goto La3
            java.lang.Object r5 = r4.get(r3)
            com.thinkup.core.common.no.n.om r5 = (com.thinkup.core.common.no.n.om) r5
            boolean r6 = r5.n(r1)
            if (r6 == 0) goto La3
            int r6 = r5.mm()
            int r9 = r1.mm()
            if (r6 == r9) goto L93
            java.lang.Object r5 = r7.get(r3)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            java.lang.Object r6 = r7.get(r0)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r5 <= r6) goto L90
            r4.remove(r3)
            r7.remove(r3)
            goto L57
        L90:
            int r3 = r3 + 1
            goto L57
        L93:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "duplicate option: "
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = r0.concat(r1)
            r10.<init>(r0)
            throw r10
        La3:
            r0 = r2
            goto L48
        La5:
            com.thinkup.core.common.no.n.n r2 = new com.thinkup.core.common.no.n.n
            r2.<init>()
            r5 = 0
            int r6 = r4.size()
            r0 = 0
            r3 = 0
            o(r0, r2, r3, r4, r5, r6, r7)
            int r0 = o(r2)
            int[] r1 = new int[r0]
        Lbb:
            if (r8 >= r0) goto Lc6
            int r3 = r2.no()
            r1[r8] = r3
            int r8 = r8 + 1
            goto Lbb
        Lc6:
            boolean r0 = r2.on()
            if (r0 == 0) goto Ld8
            com.thinkup.core.common.no.n.nn r0 = new com.thinkup.core.common.no.n.nn
            java.lang.Object r10 = r10.clone()
            com.thinkup.core.common.no.n.om[] r10 = (com.thinkup.core.common.no.n.om[]) r10
            r0.<init>(r10, r1)
            return r0
        Ld8:
            java.lang.AssertionError r10 = new java.lang.AssertionError
            r10.<init>()
            throw r10
        Lde:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "the empty byte string is not a supported option"
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.n.nn.o(com.thinkup.core.common.no.n.om[]):com.thinkup.core.common.no.n.nn");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return this.o[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o.length;
    }

    private static void o(long j, n nVar, int i, List<om> list, int i2, int i3, List<Integer> list2) {
        int i4;
        int i5;
        long j2;
        int i6;
        List<Integer> list3;
        long j3;
        int i7;
        List<om> list4 = list;
        List<Integer> list5 = list2;
        if (i2 < i3) {
            for (int i8 = i2; i8 < i3; i8++) {
                if (list4.get(i8).mm() < i) {
                    throw new AssertionError();
                }
            }
            om omVar = list.get(i2);
            om omVar2 = list4.get(i3 - 1);
            if (i == omVar.mm()) {
                int iIntValue = list5.get(i2).intValue();
                int i9 = i2 + 1;
                om omVar3 = list4.get(i9);
                i4 = i9;
                i5 = iIntValue;
                omVar = omVar3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            long j4 = 2;
            if (omVar.m(i) != omVar2.m(i)) {
                int i10 = 1;
                for (int i11 = i4 + 1; i11 < i3; i11++) {
                    if (list4.get(i11 - 1).m(i) != list4.get(i11).m(i)) {
                        i10++;
                    }
                }
                long jO = j + o(nVar) + 2 + (i10 * 2);
                nVar.mo(i10);
                nVar.mo(i5);
                for (int i12 = i4; i12 < i3; i12++) {
                    byte bM = list4.get(i12).m(i);
                    if (i12 == i4 || bM != list4.get(i12 - 1).m(i)) {
                        nVar.mo(bM & UByte.MAX_VALUE);
                    }
                }
                n nVar2 = new n();
                int i13 = i4;
                while (i13 < i3) {
                    byte bM2 = list4.get(i13).m(i);
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        if (i15 >= i3) {
                            i15 = i3;
                            break;
                        } else if (bM2 != list4.get(i15).m(i)) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                    if (i14 == i15 && i + 1 == list4.get(i13).mm()) {
                        nVar.mo(list5.get(i13).intValue());
                        list3 = list5;
                        j3 = jO;
                        i7 = i15;
                    } else {
                        nVar.mo((int) ((o(nVar2) + jO) * (-1)));
                        list3 = list5;
                        j3 = jO;
                        i7 = i15;
                        o(j3, nVar2, i + 1, list, i13, i7, list3);
                        list4 = list;
                    }
                    jO = j3;
                    i13 = i7;
                    list5 = list3;
                }
                nVar.o(nVar2, nVar2.n);
                return;
            }
            int iMin = Math.min(omVar.mm(), omVar2.mm());
            int i16 = 0;
            int i17 = i;
            while (true) {
                if (i17 >= iMin) {
                    j2 = j4;
                    break;
                }
                j2 = j4;
                if (omVar.m(i17) != omVar2.m(i17)) {
                    break;
                }
                i16++;
                i17++;
                j4 = j2;
            }
            long jO2 = j + o(nVar) + j2 + i16 + 1;
            nVar.mo(-i16);
            nVar.mo(i5);
            int i18 = i;
            while (true) {
                i6 = i + i16;
                if (i18 >= i6) {
                    break;
                }
                nVar.mo(omVar.m(i18) & UByte.MAX_VALUE);
                i18++;
            }
            if (i4 + 1 == i3) {
                if (i6 == list4.get(i4).mm()) {
                    nVar.mo(list5.get(i4).intValue());
                    return;
                }
                throw new AssertionError();
            }
            n nVar3 = new n();
            nVar.mo((int) ((o(nVar3) + jO2) * (-1)));
            o(jO2, nVar3, i6, list4, i4, i3, list5);
            nVar.o(nVar3, nVar3.n);
            return;
        }
        throw new AssertionError();
    }

    private om o(int i) {
        return this.o[i];
    }

    private static int o(n nVar) {
        return (int) (nVar.n / 4);
    }
}
