package com.kwai.network.a;

/* loaded from: classes6.dex */
public class av extends dv {
    public final /* synthetic */ yu c;
    public final /* synthetic */ cv d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(cv cvVar, String str, yu yuVar) {
        super(str);
        this.d = cvVar;
        this.c = yuVar;
    }

    @Override // com.kwai.network.a.dv
    public void a(int i, String str) {
        cv.a.add(this.c);
    }

    @Override // com.kwai.network.a.dv
    public void a() {
        xu<yu> xuVar = cv.a;
        if (xuVar.size() > 0) {
            cv.a(this.d, xuVar.remove(10));
        }
    }
}
