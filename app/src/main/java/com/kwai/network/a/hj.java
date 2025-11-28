package com.kwai.network.a;

import java.util.HashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class hj extends mj {
    public static final nj c = new a();
    public static final hj d;
    public static final hj e;
    public static final hj f;
    public static final hj g;
    public static final HashMap<String, hj> h;
    public final Object b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 5;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            return hj.h.get(str);
        }
    }

    static {
        hj hjVar = new hj(AbstractJsonLexerKt.NULL, null);
        d = hjVar;
        hj hjVar2 = new hj("nil", null);
        e = hjVar2;
        hj hjVar3 = new hj("true", Boolean.TRUE);
        f = hjVar3;
        hj hjVar4 = new hj("false", Boolean.FALSE);
        g = hjVar4;
        h = new HashMap<>();
        a(hjVar);
        a(hjVar2);
        a(hjVar3);
        a(hjVar4);
    }

    public hj(String str, Object obj) {
        super(str);
        this.b = obj;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return this.b;
    }

    public static void a(hj hjVar) {
        h.put(hjVar.a, hjVar);
    }
}
