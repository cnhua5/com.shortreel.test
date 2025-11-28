package com.thinkup.core.common.o0m.o;

import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes7.dex */
final class mn implements com.thinkup.core.common.o0m.o.o.m<Set<String>> {
    static final mn o = new mn();

    private mn() {
    }

    private static Set<String> m(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            om omVar = new om(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = omVar.m;
                if (i3 >= i4) {
                    break;
                }
                byte[] bArr2 = omVar.o;
                int i5 = i3 + 1;
                omVar.m = i5;
                int i6 = bArr2[i3];
                if ((i6 >> 7) != 0) {
                    int i7 = i3 + 2;
                    omVar.m = i7;
                    i6 = (i6 & 127) | (bArr2[i5] << 7);
                    if ((i6 >> 14) != 0) {
                        int i8 = i6 & 16383;
                        int i9 = i3 + 3;
                        omVar.m = i9;
                        int i10 = i8 | (bArr2[i7] << 14);
                        if ((i10 >> 21) == 0) {
                            i6 = i10;
                        } else {
                            int i11 = i3 + 4;
                            omVar.m = i11;
                            i6 = (bArr2[i9] << 21) | (i10 & 2097151);
                            if ((i6 >> 28) != 0) {
                                omVar.m = i3 + 5;
                                i6 = (268435455 & i6) | (bArr2[i11] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(omVar.o0(i6));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    @Override // com.thinkup.core.common.o0m.o.o.m
    public final /* synthetic */ byte[] o(Set<String> set) {
        Set<String> set2 = set;
        if (set2.isEmpty()) {
            return new byte[0];
        }
        int size = set2.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int i = 0;
        int i2 = 0;
        for (String str : set2) {
            if (str == null) {
                i += 5;
                iArr[i2] = -1;
            } else {
                int iM = om.m(str);
                strArr[i2] = str;
                iArr[i2] = iM;
                i += ((iM >> 7) == 0 ? 1 : (iM >> 14) == 0 ? 2 : (iM >> 21) == 0 ? 3 : (iM >> 28) == 0 ? 4 : 5) + iM;
            }
            i2++;
        }
        om omVar = new om(i);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            int i5 = omVar.m;
            int i6 = i4;
            while ((i6 & (-128)) != 0) {
                omVar.o[i5] = (byte) ((i6 & 127) | 128);
                i6 >>>= 7;
                i5++;
            }
            omVar.o[i5] = (byte) i6;
            omVar.m = i5 + 1;
            if (i4 >= 0) {
                omVar.o(strArr[i3]);
            }
        }
        return omVar.o;
    }

    @Override // com.thinkup.core.common.o0m.o.o.m
    public final String o() {
        return "StringSet";
    }

    /* renamed from: o, reason: avoid collision after fix types in other method */
    private static byte[] o2(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int i = 0;
        int i2 = 0;
        for (String str : set) {
            if (str == null) {
                i += 5;
                iArr[i2] = -1;
            } else {
                int iM = om.m(str);
                strArr[i2] = str;
                iArr[i2] = iM;
                i += ((iM >> 7) == 0 ? 1 : (iM >> 14) == 0 ? 2 : (iM >> 21) == 0 ? 3 : (iM >> 28) == 0 ? 4 : 5) + iM;
            }
            i2++;
        }
        om omVar = new om(i);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            int i5 = omVar.m;
            int i6 = i4;
            while ((i6 & (-128)) != 0) {
                omVar.o[i5] = (byte) ((i6 & 127) | 128);
                i6 >>>= 7;
                i5++;
            }
            omVar.o[i5] = (byte) i6;
            omVar.m = i5 + 1;
            if (i4 >= 0) {
                omVar.o(strArr[i3]);
            }
        }
        return omVar.o;
    }

    @Override // com.thinkup.core.common.o0m.o.o.m
    public final /* synthetic */ Set<String> o(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            om omVar = new om(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = omVar.m;
                if (i3 >= i4) {
                    break;
                }
                byte[] bArr2 = omVar.o;
                int i5 = i3 + 1;
                omVar.m = i5;
                int i6 = bArr2[i3];
                if ((i6 >> 7) != 0) {
                    int i7 = i3 + 2;
                    omVar.m = i7;
                    i6 = (i6 & 127) | (bArr2[i5] << 7);
                    if ((i6 >> 14) != 0) {
                        int i8 = i6 & 16383;
                        int i9 = i3 + 3;
                        omVar.m = i9;
                        int i10 = i8 | (bArr2[i7] << 14);
                        if ((i10 >> 21) == 0) {
                            i6 = i10;
                        } else {
                            int i11 = i3 + 4;
                            omVar.m = i11;
                            i6 = (bArr2[i9] << 21) | (i10 & 2097151);
                            if ((i6 >> 28) != 0) {
                                omVar.m = i3 + 5;
                                i6 = (268435455 & i6) | (bArr2[i11] << 28);
                            }
                        }
                    }
                }
                linkedHashSet.add(omVar.o0(i6));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }
}
