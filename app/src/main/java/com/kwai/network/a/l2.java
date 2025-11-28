package com.kwai.network.a;

import androidx.camera.video.AudioStats;

/* loaded from: classes6.dex */
public final class l2 extends e {
    public int a;
    public boolean b;
    public long c;
    public double d;
    public String e;

    public l2() {
        a();
    }

    public l2 a() {
        this.a = 0;
        this.b = false;
        this.c = 0L;
        this.d = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.e = "";
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3 || iG == 4) {
                    this.a = iG;
                }
            } else if (iJ == 16) {
                this.b = aVar.c();
            } else if (iJ == 24) {
                this.c = aVar.h();
            } else if (iJ == 33) {
                this.d = Double.longBitsToDouble(aVar.f());
            } else if (iJ == 42) {
                this.e = aVar.i();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
