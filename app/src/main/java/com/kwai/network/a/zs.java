package com.kwai.network.a;

@Deprecated
/* loaded from: classes6.dex */
public class zs extends us {
    public final a c;
    public final String d;

    public enum a {
        clickEvent,
        showEvent,
        taskEvent,
        customEvent,
        shareEvent,
        videoStatEvent,
        unknown
    }

    public zs(a aVar, bj bjVar, bj bjVar2) {
        super(bjVar, bjVar2);
        this.c = aVar;
        this.d = "KSU." + aVar;
    }

    @Override // com.kwai.network.a.us
    public String a() {
        return this.d;
    }
}
