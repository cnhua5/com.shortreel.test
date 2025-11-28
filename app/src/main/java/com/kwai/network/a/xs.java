package com.kwai.network.a;

/* loaded from: classes6.dex */
public class xs extends us {
    public final a c;
    public final String d;

    public enum a {
        onProcessBodyParams,
        onHttpStart,
        onHttpFail,
        onHttpSuccess,
        onHttpResponse,
        onHttpLog,
        unknown
    }

    public xs(a aVar, String str, bj bjVar, bj bjVar2) {
        super(bjVar, bjVar2);
        this.c = aVar;
        this.d = "onHttp." + aVar;
    }

    @Override // com.kwai.network.a.us
    public String a() {
        return this.d;
    }
}
