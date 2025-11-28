package kotlin.internal;

import kotlin.AbstractC5968oOooooOooo;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.oOoOoOoO;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"differenceModulo", "Lkotlin/UInt;", "a", "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", "end", "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UProgressionUtilKt {
    /* renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m15235differenceModuloWZ9TVnA(int i, int i2, int i3) {
        int iM15274oOooOoOooO = AbstractC5968oOooooOooo.m15274oOooOoOooO(i, i3);
        int iM15274oOooOoOooO2 = AbstractC5968oOooooOooo.m15274oOooOoOooO(i2, i3);
        int iCompare = Integer.compare(iM15274oOooOoOooO ^ Integer.MIN_VALUE, iM15274oOooOoOooO2 ^ Integer.MIN_VALUE);
        int iM14095constructorimpl = UInt.m14095constructorimpl(iM15274oOooOoOooO - iM15274oOooOoOooO2);
        return iCompare >= 0 ? iM14095constructorimpl : UInt.m14095constructorimpl(iM14095constructorimpl + i3);
    }

    /* renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m15236differenceModulosambcqE(long j, long j2, long j3) {
        long jM15272oOooOoOooO = oOoOoOoO.m15272oOooOoOooO(j, j3);
        long jM15272oOooOoOooO2 = oOoOoOoO.m15272oOooOoOooO(j2, j3);
        int iCompare = Long.compare(jM15272oOooOoOooO ^ Long.MIN_VALUE, jM15272oOooOoOooO2 ^ Long.MIN_VALUE);
        long jM14174constructorimpl = ULong.m14174constructorimpl(jM15272oOooOoOooO - jM15272oOooOoOooO2);
        return iCompare >= 0 ? jM14174constructorimpl : ULong.m14174constructorimpl(jM14174constructorimpl + j3);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    /* renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m15237getProgressionLastElement7ftBX0g(long j, long j2, long j3) {
        if (j3 > 0) {
            return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) >= 0 ? j2 : ULong.m14174constructorimpl(j2 - m15236differenceModulosambcqE(j2, j, ULong.m14174constructorimpl(j3)));
        }
        if (j3 < 0) {
            return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) <= 0 ? j2 : ULong.m14174constructorimpl(j2 + m15236differenceModulosambcqE(j, j2, ULong.m14174constructorimpl(-j3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    /* renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m15238getProgressionLastElementNkh28Cs(int i, int i2, int i3) {
        if (i3 > 0) {
            if (Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) < 0) {
                return UInt.m14095constructorimpl(i2 - m15235differenceModuloWZ9TVnA(i2, i, UInt.m14095constructorimpl(i3)));
            }
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) > 0) {
                return UInt.m14095constructorimpl(i2 + m15235differenceModuloWZ9TVnA(i, i2, UInt.m14095constructorimpl(-i3)));
            }
        }
        return i2;
    }
}
