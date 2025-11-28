package com.kwai.network.a;

/* loaded from: classes6.dex */
public abstract class us {
    public final bj a;
    public final bj b;

    public us(bj bjVar, bj bjVar2) {
        this.a = bjVar;
        this.b = bjVar2;
    }

    public Object a(Object obj, String str) {
        aj ajVar = new aj();
        ajVar.a = obj;
        String str2 = "[" + str + "]" + a();
        if (aa.i(this.a.a(ajVar, str2))) {
            return this.b.a(ajVar, str2);
        }
        return null;
    }

    public abstract String a();
}
