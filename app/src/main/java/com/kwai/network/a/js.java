package com.kwai.network.a;

/* loaded from: classes6.dex */
public class js extends mj {
    public static final nj b = new a();

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 31;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("Permission.") || str.length() <= 11) {
                return null;
            }
            return new js(str, str.substring(11));
        }
    }

    public js(String str, String str2) {
        super(str);
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return null;
    }
}
