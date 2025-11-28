package kotlin.collections;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u000b\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0010\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0015\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    /* renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m14468partitionnroSd4(long[] jArr, int i, int i2) {
        long jM14234getsVKNKU = ULongArray.m14234getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compare(ULongArray.m14234getsVKNKU(jArr, i) ^ Long.MIN_VALUE, jM14234getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i++;
            }
            while (Long.compare(ULongArray.m14234getsVKNKU(jArr, i2) ^ Long.MIN_VALUE, jM14234getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM14234getsVKNKU2 = ULongArray.m14234getsVKNKU(jArr, i);
                ULongArray.m14239setk8EXiF4(jArr, i, ULongArray.m14234getsVKNKU(jArr, i2));
                ULongArray.m14239setk8EXiF4(jArr, i2, jM14234getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m14469partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM14076getw2LRezQ = UByteArray.m14076getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM14076getw2LRezQ = UByteArray.m14076getw2LRezQ(bArr, i) & UByte.MAX_VALUE;
                i3 = bM14076getw2LRezQ & UByte.MAX_VALUE;
                if (Intrinsics.compare(iM14076getw2LRezQ, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m14076getw2LRezQ(bArr, i2) & UByte.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM14076getw2LRezQ2 = UByteArray.m14076getw2LRezQ(bArr, i);
                UByteArray.m14081setVurrAj0(bArr, i, UByteArray.m14076getw2LRezQ(bArr, i2));
                UByteArray.m14081setVurrAj0(bArr, i2, bM14076getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m14470partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM14339getMh2AYeg = UShortArray.m14339getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM14339getMh2AYeg = UShortArray.m14339getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM14339getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM14339getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m14339getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM14339getMh2AYeg2 = UShortArray.m14339getMh2AYeg(sArr, i);
                UShortArray.m14344set01HTLdE(sArr, i, UShortArray.m14339getMh2AYeg(sArr, i2));
                UShortArray.m14344set01HTLdE(sArr, i2, sM14339getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m14471partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM14155getpVg5ArA = UIntArray.m14155getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compare(UIntArray.m14155getpVg5ArA(iArr, i) ^ Integer.MIN_VALUE, iM14155getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i++;
            }
            while (Integer.compare(UIntArray.m14155getpVg5ArA(iArr, i2) ^ Integer.MIN_VALUE, iM14155getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM14155getpVg5ArA2 = UIntArray.m14155getpVg5ArA(iArr, i);
                UIntArray.m14160setVXSXFK8(iArr, i, UIntArray.m14155getpVg5ArA(iArr, i2));
                UIntArray.m14160setVXSXFK8(iArr, i2, iM14155getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m14472quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM14468partitionnroSd4 = m14468partitionnroSd4(jArr, i, i2);
        int i3 = iM14468partitionnroSd4 - 1;
        if (i < i3) {
            m14472quickSortnroSd4(jArr, i, i3);
        }
        if (iM14468partitionnroSd4 < i2) {
            m14472quickSortnroSd4(jArr, iM14468partitionnroSd4, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m14473quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM14469partition4UcCI2c = m14469partition4UcCI2c(bArr, i, i2);
        int i3 = iM14469partition4UcCI2c - 1;
        if (i < i3) {
            m14473quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM14469partition4UcCI2c < i2) {
            m14473quickSort4UcCI2c(bArr, iM14469partition4UcCI2c, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m14474quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM14470partitionAa5vz7o = m14470partitionAa5vz7o(sArr, i, i2);
        int i3 = iM14470partitionAa5vz7o - 1;
        if (i < i3) {
            m14474quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM14470partitionAa5vz7o < i2) {
            m14474quickSortAa5vz7o(sArr, iM14470partitionAa5vz7o, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m14475quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM14471partitionoBK06Vg = m14471partitionoBK06Vg(iArr, i, i2);
        int i3 = iM14471partitionoBK06Vg - 1;
        if (i < i3) {
            m14475quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM14471partitionoBK06Vg < i2) {
            m14475quickSortoBK06Vg(iArr, iM14471partitionoBK06Vg, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m14476sortArraynroSd4(@NotNull long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(jArr, "$v$c$kotlin-ULongArray$-array$0");
        m14472quickSortnroSd4(jArr, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m14477sortArray4UcCI2c(@NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "$v$c$kotlin-UByteArray$-array$0");
        m14473quickSort4UcCI2c(bArr, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m14478sortArrayAa5vz7o(@NotNull short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(sArr, "$v$c$kotlin-UShortArray$-array$0");
        m14474quickSortAa5vz7o(sArr, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m14479sortArrayoBK06Vg(@NotNull int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(iArr, "$v$c$kotlin-UIntArray$-array$0");
        m14475quickSortoBK06Vg(iArr, i, i2 - 1);
    }
}
