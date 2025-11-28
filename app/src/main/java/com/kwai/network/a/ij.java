package com.kwai.network.a;

/* loaded from: classes6.dex */
public class ij extends mj {
    public static final nj d = new a();
    public final String b;
    public final String c;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 11;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (str.startsWith("global.") && str.length() > 7) {
                String strSubstring = str.substring(7);
                int iIndexOf = strSubstring.indexOf(46);
                return iIndexOf < 0 ? new ij(str, strSubstring, null) : new ij(str, strSubstring.substring(0, iIndexOf), strSubstring.substring(iIndexOf + 1));
            }
            if (!str.startsWith("g_") || str.length() <= 2) {
                return null;
            }
            String strSubstring2 = str.substring(2);
            int iIndexOf2 = strSubstring2.indexOf(46);
            return iIndexOf2 < 0 ? new ij(str, strSubstring2, null) : new ij(str, strSubstring2.substring(0, iIndexOf2), strSubstring2.substring(iIndexOf2 + 1));
        }
    }

    public ij(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return aa.c(oj.a(this.b), this.c);
    }

    @Override // com.kwai.network.a.mj
    public void b(aj ajVar, Object obj) {
        if (this.c == null) {
            oj.a(this.b, obj);
        } else {
            aa.a(oj.a(this.b), this.c, obj);
        }
    }
}
