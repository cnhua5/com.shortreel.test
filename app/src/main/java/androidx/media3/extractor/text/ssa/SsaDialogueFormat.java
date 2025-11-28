package androidx.media3.extractor.text.ssa;

/* loaded from: classes3.dex */
final class SsaDialogueFormat {
    public final int endTimeIndex;
    public final int layerIndex;
    public final int length;
    public final int startTimeIndex;
    public final int styleIndex;
    public final int textIndex;

    private SsaDialogueFormat(int i, int i2, int i3, int i4, int i5, int i6) {
        this.layerIndex = i;
        this.startTimeIndex = i2;
        this.endTimeIndex = i3;
        this.styleIndex = i4;
        this.textIndex = i5;
        this.length = i6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.extractor.text.ssa.SsaDialogueFormat fromFormatLine(java.lang.String r10) {
        /*
            java.lang.String r0 = "Format:"
            boolean r0 = r10.startsWith(r0)
            androidx.media3.common.util.Assertions.checkArgument(r0)
            r0 = 7
            java.lang.String r10 = r10.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r10 = android.text.TextUtils.split(r10, r0)
            r0 = -1
            r1 = 0
            r4 = r0
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r7
            r2 = r1
        L1c:
            int r3 = r10.length
            if (r2 >= r3) goto L7b
            r3 = r10[r2]
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = com.google.common.base.AbstractC5168oOoOoOoO.m10735O000oO000o(r3)
            r3.getClass()
            int r9 = r3.hashCode()
            switch(r9) {
                case 100571: goto L61;
                case 3556653: goto L56;
                case 102749521: goto L4b;
                case 109757538: goto L40;
                case 109780401: goto L35;
                default: goto L33;
            }
        L33:
            r3 = r0
            goto L6b
        L35:
            java.lang.String r9 = "style"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L3e
            goto L33
        L3e:
            r3 = 4
            goto L6b
        L40:
            java.lang.String r9 = "start"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L49
            goto L33
        L49:
            r3 = 3
            goto L6b
        L4b:
            java.lang.String r9 = "layer"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L54
            goto L33
        L54:
            r3 = 2
            goto L6b
        L56:
            java.lang.String r9 = "text"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L5f
            goto L33
        L5f:
            r3 = 1
            goto L6b
        L61:
            java.lang.String r9 = "end"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L6a
            goto L33
        L6a:
            r3 = r1
        L6b:
            switch(r3) {
                case 0: goto L77;
                case 1: goto L75;
                case 2: goto L73;
                case 3: goto L71;
                case 4: goto L6f;
                default: goto L6e;
            }
        L6e:
            goto L78
        L6f:
            r7 = r2
            goto L78
        L71:
            r5 = r2
            goto L78
        L73:
            r4 = r2
            goto L78
        L75:
            r8 = r2
            goto L78
        L77:
            r6 = r2
        L78:
            int r2 = r2 + 1
            goto L1c
        L7b:
            if (r5 == r0) goto L88
            if (r6 == r0) goto L88
            if (r8 == r0) goto L88
            androidx.media3.extractor.text.ssa.SsaDialogueFormat r3 = new androidx.media3.extractor.text.ssa.SsaDialogueFormat
            int r9 = r10.length
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
        L88:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ssa.SsaDialogueFormat.fromFormatLine(java.lang.String):androidx.media3.extractor.text.ssa.SsaDialogueFormat");
    }
}
