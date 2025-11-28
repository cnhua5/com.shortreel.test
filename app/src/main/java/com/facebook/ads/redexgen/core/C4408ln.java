package com.facebook.ads.redexgen.core;

import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.ln, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4408ln extends E5<C4408ln> implements Comparable<C4408ln> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A01(List<C4408ln> list, List<C4408ln> list2) {
        return list.get(0).compareTo(list2.get(0));
    }

    public C4408ln(int i, C4560oH c4560oH, int i2, AnonymousClass93 anonymousClass93, int i3, String str) {
        List<String> listA03;
        super(i, c4560oH, i2);
        int i4 = 0;
        this.A08 = AnonymousClass92.A0S(i3, false);
        int i5 = super.A02.A0H & (~((C4553oA) anonymousClass93).A00);
        this.A06 = (i5 & 1) != 0;
        this.A07 = (i5 & 2) != 0;
        int i6 = Integer.MAX_VALUE;
        int bestLanguageScore = 0;
        if (anonymousClass93.A0K.isEmpty()) {
            listA03 = MetaExoPlayerCustomizedCollections.A03("");
        } else {
            listA03 = anonymousClass93.A0K;
        }
        int bestLanguageIndex = 0;
        while (true) {
            if (bestLanguageIndex >= listA03.size()) {
                break;
            }
            int iA02 = AnonymousClass92.A02(super.A02, listA03.get(bestLanguageIndex), anonymousClass93.A0P);
            if (iA02 > 0) {
                i6 = bestLanguageIndex;
                bestLanguageScore = iA02;
                break;
            }
            bestLanguageIndex++;
        }
        this.A00 = i6;
        this.A01 = bestLanguageScore;
        this.A02 = AnonymousClass92.A00(super.A02.A0E, ((C4553oA) anonymousClass93).A0C);
        this.A05 = (super.A02.A0E & 1088) != 0;
        this.A03 = AnonymousClass92.A02(super.A02, str, AnonymousClass92.A0K(str) == null);
        boolean z = this.A01 > 0 || (anonymousClass93.A0K.isEmpty() && this.A02 > 0) || this.A06 || (this.A07 && this.A03 > 0);
        if (AnonymousClass92.A0S(i3, anonymousClass93.A0B) && z) {
            i4 = 1;
        }
        this.A04 = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C4408ln c4408ln) {
        AbstractC4425m4 abstractC4425m4A06 = AbstractC4425m4.A01().A09(this.A08, c4408ln.A08).A08(Integer.valueOf(this.A00), Integer.valueOf(c4408ln.A00), AbstractC4573oV.A03().A06()).A06(this.A01, c4408ln.A01).A06(this.A02, c4408ln.A02).A09(this.A06, c4408ln.A06).A08(Boolean.valueOf(this.A07), Boolean.valueOf(c4408ln.A07), this.A01 == 0 ? AbstractC4573oV.A03() : AbstractC4573oV.A03().A06()).A06(this.A03, c4408ln.A03);
        if (this.A02 == 0) {
            abstractC4425m4A06 = abstractC4425m4A06.A0A(this.A05, c4408ln.A05);
        }
        return abstractC4425m4A06.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TextTrackInfo> */
    public static AbstractC3061Am<C4408ln> A02(int i, C4560oH c4560oH, AnonymousClass93 anonymousClass93, int[] iArr, String str) {
        C28371h c28371hA01 = AbstractC3061Am.A01();
        for (int i2 = 0; i2 < c4560oH.A01; i2++) {
            c28371hA01.A04(new C4408ln(i, c4560oH, i2, anonymousClass93, iArr[i2], str));
        }
        return c28371hA01.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.E5
    /* renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final boolean A09(C4408ln c4408ln) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.E5
    public final int A08() {
        return this.A04;
    }
}
