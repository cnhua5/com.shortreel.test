package androidx.media3.extractor.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.O0O0oO0O0o;
import com.google.common.collect.AbstractC5213OoooOooo;
import com.google.common.collect.Oo00oOo00o;

/* loaded from: classes3.dex */
final class CuesWithTimingSubtitle implements Subtitle {
    private static final AbstractC5213OoooOooo CUES_BY_START_TIME_ASCENDING = AbstractC5213OoooOooo.m11062oOoOoOoO().m11064oOOoooOOoo(new O0O0oO0O0o() { // from class: androidx.media3.extractor.text.oOoooĚoOoooюĚ
        @Override // com.google.common.base.O0O0oO0O0o
        public final Object apply(Object obj) {
            return Long.valueOf(CuesWithTimingSubtitle.normalizeUnsetStartTimeToZero(((CuesWithTiming) obj).startTimeUs));
        }
    });
    private static final String TAG = "CuesWithTimingSubtitle";
    private final Oo00oOo00o eventCues;
    private final long[] eventTimesUs;

    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CuesWithTimingSubtitle(java.util.List<androidx.media3.extractor.text.CuesWithTiming> r15) {
        /*
            r14 = this;
            r14.<init>()
            int r0 = r15.size()
            r1 = 2
            r2 = 0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 1
            if (r0 != r5) goto L4a
            java.lang.Object r15 = com.google.common.collect.AbstractC5197OoO0OoO0.m10986O0O0oO0O0o(r15)
            androidx.media3.extractor.text.CuesWithTiming r15 = (androidx.media3.extractor.text.CuesWithTiming) r15
            long r6 = r15.startTimeUs
            long r6 = normalizeUnsetStartTimeToZero(r6)
            long r8 = r15.durationUs
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 != 0) goto L32
            com.google.common.collect.Oo00oƀOo00oરƀ r15 = r15.cues
            com.google.common.collect.Oo00oƀOo00oરƀ r15 = com.google.common.collect.Oo00oOo00o.m10883OOOoOOOo(r15)
            r14.eventCues = r15
            long[] r15 = new long[r5]
            r15[r2] = r6
            r14.eventTimesUs = r15
            return
        L32:
            com.google.common.collect.Oo00oƀOo00oરƀ r0 = r15.cues
            com.google.common.collect.Oo00oƀOo00oરƀ r3 = com.google.common.collect.Oo00oOo00o.m10882O0oooO0ooo()
            com.google.common.collect.Oo00oƀOo00oરƀ r0 = com.google.common.collect.Oo00oOo00o.m10884OOo0OOo0(r0, r3)
            r14.eventCues = r0
            long r3 = r15.durationUs
            long r3 = r3 + r6
            long[] r15 = new long[r1]
            r15[r2] = r6
            r15[r5] = r3
            r14.eventTimesUs = r15
            return
        L4a:
            int r0 = r15.size()
            int r0 = r0 * r1
            long[] r0 = new long[r0]
            r14.eventTimesUs = r0
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.Arrays.fill(r0, r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.common.collect.OoooƝOoooैƝ r1 = androidx.media3.extractor.text.CuesWithTimingSubtitle.CUES_BY_START_TIME_ASCENDING
            com.google.common.collect.Oo00oƀOo00oરƀ r15 = com.google.common.collect.Oo00oOo00o.m10889Oo0o0Oo0o0(r1, r15)
            r1 = r2
        L67:
            int r5 = r15.size()
            if (r2 >= r5) goto Ld3
            java.lang.Object r5 = r15.get(r2)
            androidx.media3.extractor.text.CuesWithTiming r5 = (androidx.media3.extractor.text.CuesWithTiming) r5
            long r6 = r5.startTimeUs
            long r6 = normalizeUnsetStartTimeToZero(r6)
            long r8 = r5.durationUs
            long r8 = r8 + r6
            if (r1 == 0) goto Lb0
            long[] r10 = r14.eventTimesUs
            int r11 = r1 + (-1)
            r12 = r10[r11]
            int r10 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r10 >= 0) goto L89
            goto Lb0
        L89:
            int r10 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r10 != 0) goto L9f
            java.lang.Object r10 = r0.get(r11)
            com.google.common.collect.Oo00oƀOo00oરƀ r10 = (com.google.common.collect.Oo00oOo00o) r10
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L9f
            com.google.common.collect.Oo00oƀOo00oરƀ r6 = r5.cues
            r0.set(r11, r6)
            goto Lbc
        L9f:
            java.lang.String r10 = "CuesWithTimingSubtitle"
            java.lang.String r12 = "Truncating unsupported overlapping cues."
            androidx.media3.common.util.Log.w(r10, r12)
            long[] r10 = r14.eventTimesUs
            r10[r11] = r6
            com.google.common.collect.Oo00oƀOo00oરƀ r6 = r5.cues
            r0.set(r11, r6)
            goto Lbc
        Lb0:
            long[] r10 = r14.eventTimesUs
            int r11 = r1 + 1
            r10[r1] = r6
            com.google.common.collect.Oo00oƀOo00oરƀ r1 = r5.cues
            r0.add(r1)
            r1 = r11
        Lbc:
            long r5 = r5.durationUs
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto Ld0
            long[] r5 = r14.eventTimesUs
            int r6 = r1 + 1
            r5[r1] = r8
            com.google.common.collect.Oo00oƀOo00oરƀ r1 = com.google.common.collect.Oo00oOo00o.m10882O0oooO0ooo()
            r0.add(r1)
            r1 = r6
        Ld0:
            int r2 = r2 + 1
            goto L67
        Ld3:
            com.google.common.collect.Oo00oƀOo00oરƀ r15 = com.google.common.collect.Oo00oOo00o.m10879O0oO0O0oO0(r0)
            r14.eventCues = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.CuesWithTimingSubtitle.<init>(java.util.List):void");
    }

    private static long normalizeUnsetStartTimeToZero(long j) {
        if (j == -9223372036854775807L) {
            return 0L;
        }
        return j;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i) {
        Assertions.checkArgument(i < this.eventCues.size());
        return this.eventTimesUs[i];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return this.eventCues.size();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.eventTimesUs, j, false, false);
        if (iBinarySearchCeil < this.eventCues.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public Oo00oOo00o getCues(long j) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.eventTimesUs, j, true, false);
        return iBinarySearchFloor == -1 ? Oo00oOo00o.m10882O0oooO0ooo() : (Oo00oOo00o) this.eventCues.get(iBinarySearchFloor);
    }
}
