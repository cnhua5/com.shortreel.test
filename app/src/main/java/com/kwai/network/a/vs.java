package com.kwai.network.a;

/* loaded from: classes6.dex */
public class vs extends us {
    public final String c;
    public final String d;

    public vs(String str, bj bjVar, bj bjVar2) {
        super(bjVar, bjVar2);
        this.c = str;
        this.d = "EventBus." + str;
    }

    @Override // com.kwai.network.a.us
    public String a() {
        return this.d;
    }
}
