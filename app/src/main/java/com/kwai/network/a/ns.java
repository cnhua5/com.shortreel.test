package com.kwai.network.a;

/* loaded from: classes6.dex */
public class ns extends mj {
    public static final nj c = new a();
    public final String b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 22;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (str.startsWith("EventBus.")) {
                return new ns(str, str.substring(9));
            }
            return null;
        }
    }

    public ns(String str, String str2) {
        super(str);
        this.b = str2;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return 0;
    }
}
