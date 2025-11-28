package com.kwai.network.a;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class rs extends mj {
    public static final nj c = new a();
    public static final ConcurrentHashMap<String, Object> d = new ConcurrentHashMap<>();
    public final String b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 14;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("pglobal.") || str.length() <= 8) {
                return null;
            }
            return new rs(str, str.substring(8));
        }
    }

    public rs(String str, String str2) {
        super(str);
        this.b = str2;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return aa.c(d, this.b);
    }

    @Override // com.kwai.network.a.mj
    public void b(aj ajVar, Object obj) {
        if (obj != null) {
            aa.a(d, this.b, obj);
            return;
        }
        String str = this.b;
        if (str != null) {
            d.remove(str);
        }
    }
}
