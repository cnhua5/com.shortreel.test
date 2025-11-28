package com.kwai.network.a;

/* loaded from: classes6.dex */
public class kj extends mj {
    public static final nj c = new a();
    public final String b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 6;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (str.startsWith("$")) {
                if (str.length() == 1) {
                    return new kj(str, null);
                }
                if (str.startsWith("$.")) {
                    return new kj(str, str.substring(2));
                }
            }
            return null;
        }
    }

    public kj(String str, String str2) {
        super(str);
        this.b = str2;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return aa.c(ajVar.a, this.b);
    }

    @Override // com.kwai.network.a.mj
    public void b(aj ajVar, Object obj) {
        aa.a(ajVar.a, this.b, obj);
    }
}
