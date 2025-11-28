package com.kwai.network.a;

/* loaded from: classes6.dex */
public class ts extends us {
    public final a c;
    public final String d;

    public enum a {
        onApplicationForeground,
        onApplicationBackground,
        onAdActivityCreate,
        onAdActivityStart,
        onAdActivityResume,
        onAdActivityPause,
        onAdActivityStop,
        onAdActivityDestroy,
        onNetworkChanged,
        unknown
    }

    public ts(a aVar, bj bjVar, bj bjVar2) {
        super(bjVar, bjVar2);
        this.c = aVar;
        this.d = "onAppEvent." + aVar;
    }

    @Override // com.kwai.network.a.us
    public String a() {
        return this.d;
    }
}
