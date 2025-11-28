package com.kwai.network.a;

/* loaded from: classes6.dex */
public class ds extends mj {
    public static final nj d = new a();
    public static b e;
    public final String b;
    public final String c;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 30;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("AppEnv.") || str.length() <= 7) {
                return null;
            }
            String strSubstring = str.substring(7);
            int iIndexOf = strSubstring.indexOf(46);
            return iIndexOf < 0 ? new ds(str, strSubstring, null) : new ds(str, strSubstring.substring(0, iIndexOf), strSubstring.substring(iIndexOf + 1));
        }
    }

    public static class b {
        public String a;
        public long b;
    }

    public ds(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:401:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x02d4  */
    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    @android.annotation.SuppressLint({"MethodCyclomaticComplexity"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(com.kwai.network.a.aj r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 1686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ds.a(com.kwai.network.a.aj, java.lang.Object):java.lang.Object");
    }
}
