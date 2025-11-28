package com.kwai.network.a;

import java.util.HashMap;

/* loaded from: classes6.dex */
public class lj extends mj {
    public static final nj d = new a();
    public final String b;
    public final String c;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 10;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (str.startsWith("local.") && str.length() > 6) {
                String strSubstring = str.substring(6);
                int iIndexOf = strSubstring.indexOf(46);
                return iIndexOf < 0 ? new lj(str, strSubstring, null) : new lj(str, strSubstring.substring(0, iIndexOf), strSubstring.substring(iIndexOf + 1));
            }
            if (!str.startsWith("_") || str.length() <= 1) {
                return null;
            }
            String strSubstring2 = str.substring(1);
            int iIndexOf2 = strSubstring2.indexOf(46);
            return iIndexOf2 < 0 ? new lj(str, strSubstring2, null) : new lj(str, strSubstring2.substring(0, iIndexOf2), strSubstring2.substring(iIndexOf2 + 1));
        }
    }

    public lj(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return aa.c(ajVar.a(this.b), this.c);
    }

    @Override // com.kwai.network.a.mj
    public void b(aj ajVar, Object obj) {
        if (this.c != null) {
            aa.a(ajVar.a(this.b), this.c, obj);
            return;
        }
        String str = this.b;
        if (ajVar.b == null) {
            ajVar.b = new HashMap<>();
        }
        ajVar.b.put(str, obj);
    }
}
