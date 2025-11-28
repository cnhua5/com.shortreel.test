package com.thinkup.basead.exoplayer.mm.o;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.m00;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
final class nm extends oo {
    private static final String on = ".v3.exo";
    private static final Pattern m0 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    private static final Pattern mo = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    private static final Pattern mm = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private nm(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    public static nm m(String str, long j) {
        return new nm(str, j, -1L, -9223372036854775807L, null);
    }

    public static File o(File file, int i, long j, long j2) {
        return new File(file, i + com.thinkup.core.common.n.mo.on0 + j + com.thinkup.core.common.n.mo.on0 + j2 + on);
    }

    @Nullable
    private static File m(File file, m0 m0Var) {
        String strGroup;
        String name = file.getName();
        Matcher matcher = mo.matcher(name);
        if (matcher.matches()) {
            strGroup = m00.m0(matcher.group(1));
            if (strGroup == null) {
                return null;
            }
        } else {
            matcher = m0.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            strGroup = matcher.group(1);
        }
        File fileO = o(file.getParentFile(), m0Var.n(strGroup), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (file.renameTo(fileO)) {
            return fileO;
        }
        return null;
    }

    public static nm o(String str, long j) {
        return new nm(str, j, -1L, -9223372036854775807L, null);
    }

    public static nm o(String str, long j, long j2) {
        return new nm(str, j, j2, -9223372036854775807L, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.basead.exoplayer.mm.o.nm o(java.io.File r16, com.thinkup.basead.exoplayer.mm.o.m0 r17) {
        /*
            r0 = r17
            java.lang.String r1 = r16.getName()
            java.lang.String r2 = ".v3.exo"
            boolean r2 = r1.endsWith(r2)
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 != 0) goto L6e
            java.lang.String r1 = r16.getName()
            java.util.regex.Pattern r2 = com.thinkup.basead.exoplayer.mm.o.nm.mo
            java.util.regex.Matcher r2 = r2.matcher(r1)
            boolean r7 = r2.matches()
            if (r7 == 0) goto L2e
            java.lang.String r1 = r2.group(r5)
            java.lang.String r1 = com.thinkup.basead.exoplayer.mn.m00.m0(r1)
            if (r1 != 0) goto L3f
        L2c:
            r1 = r6
            goto L64
        L2e:
            java.util.regex.Pattern r2 = com.thinkup.basead.exoplayer.mm.o.nm.m0
            java.util.regex.Matcher r2 = r2.matcher(r1)
            boolean r1 = r2.matches()
            if (r1 != 0) goto L3b
            goto L2c
        L3b:
            java.lang.String r1 = r2.group(r5)
        L3f:
            java.io.File r7 = r16.getParentFile()
            int r8 = r0.n(r1)
            java.lang.String r1 = r2.group(r4)
            long r9 = java.lang.Long.parseLong(r1)
            java.lang.String r1 = r2.group(r3)
            long r11 = java.lang.Long.parseLong(r1)
            java.io.File r1 = o(r7, r8, r9, r11)
            r2 = r16
            boolean r2 = r2.renameTo(r1)
            if (r2 != 0) goto L64
            goto L2c
        L64:
            if (r1 != 0) goto L67
            return r6
        L67:
            java.lang.String r2 = r1.getName()
            r15 = r1
            r1 = r2
            goto L71
        L6e:
            r2 = r16
            r15 = r2
        L71:
            java.util.regex.Pattern r2 = com.thinkup.basead.exoplayer.mm.o.nm.mm
            java.util.regex.Matcher r1 = r2.matcher(r1)
            boolean r2 = r1.matches()
            if (r2 != 0) goto L7e
            return r6
        L7e:
            long r11 = r15.length()
            java.lang.String r2 = r1.group(r5)
            int r2 = java.lang.Integer.parseInt(r2)
            java.lang.String r8 = r0.o(r2)
            if (r8 != 0) goto L91
            return r6
        L91:
            com.thinkup.basead.exoplayer.mm.o.nm r7 = new com.thinkup.basead.exoplayer.mm.o.nm
            java.lang.String r0 = r1.group(r4)
            long r9 = java.lang.Long.parseLong(r0)
            java.lang.String r0 = r1.group(r3)
            long r13 = java.lang.Long.parseLong(r0)
            r7.<init>(r8, r9, r11, r13, r15)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mm.o.nm.o(java.io.File, com.thinkup.basead.exoplayer.mm.o.m0):com.thinkup.basead.exoplayer.mm.o.nm");
    }

    public final nm o(int i) {
        com.thinkup.basead.exoplayer.mn.o.m(this.o0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new nm(this.o, this.m, this.n, jCurrentTimeMillis, o(this.oo.getParentFile(), i, this.m, jCurrentTimeMillis));
    }
}
