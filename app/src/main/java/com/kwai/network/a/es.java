package com.kwai.network.a;

import java.util.HashMap;

/* loaded from: classes6.dex */
public class es extends mj {
    public static final HashMap<String, Boolean> c = new HashMap<>();
    public static final nj d = new a();
    public final String b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 40;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("BlockPostEntrance.") || str.length() <= 18) {
                return null;
            }
            return new es(str, str.substring(18));
        }
    }

    public es(String str, String str2) {
        super(str);
        this.b = str2;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return Integer.valueOf(Boolean.TRUE.equals(c.get(this.b)) ? 1 : 0);
    }

    @Override // com.kwai.network.a.mj
    public void b(aj ajVar, Object obj) {
        c.put(this.b, Boolean.valueOf(aa.i(obj)));
    }
}
