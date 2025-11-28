package com.kwai.network.a;

import androidx.annotation.Nullable;
import com.kwai.network.a.ys;

/* loaded from: classes6.dex */
public class ps extends mj {
    public static final nj d = new a();
    public final ys.a b;

    @Nullable
    public final String c;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 23;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            String strSubstring = null;
            if (!str.startsWith("KLog.")) {
                return null;
            }
            String strSubstring2 = str.substring(5);
            int iIndexOf = strSubstring2.indexOf(46);
            if (iIndexOf >= 0) {
                String strSubstring3 = strSubstring2.substring(0, iIndexOf);
                strSubstring = strSubstring2.substring(iIndexOf + 1);
                strSubstring2 = strSubstring3;
            }
            try {
                return new ps(str, ys.a.valueOf(strSubstring2), strSubstring);
            } catch (IllegalArgumentException unused) {
                return new ps(str, ys.a.unknown, strSubstring);
            }
        }
    }

    public ps(String str, ys.a aVar, @Nullable String str2) {
        super(str);
        this.b = aVar;
        this.c = str2;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return 0;
    }
}
