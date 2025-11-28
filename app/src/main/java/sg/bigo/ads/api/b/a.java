package sg.bigo.ads.api.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.p;
import sg.bigo.ads.api.core.q;

/* loaded from: classes8.dex */
public abstract class a<T extends Ad, U extends sg.bigo.ads.api.core.c> implements Ad, d<T> {

    @NonNull
    protected final sg.bigo.ads.api.b R;

    @NonNull
    protected sg.bigo.ads.common.v.a S;
    protected a U;
    public int O = 0;
    public int P = 0;
    public int Q = 0;
    protected int T = sg.bigo.ads.common.v.a.a;
    protected int V = 0;
    protected final p W = new p();

    /* renamed from: sg.bigo.ads.api.b.a$a */
    public interface InterfaceC0795a {
        void a(sg.bigo.ads.api.core.d dVar);

        void b();
    }

    public a(@NonNull sg.bigo.ads.api.b bVar) {
        this.R = bVar;
    }

    public final a I() {
        return this.U;
    }

    @Nullable
    public final q J() {
        sg.bigo.ads.api.core.c cVarF = f();
        if (cVarF != null) {
            return cVarF.Y();
        }
        return null;
    }

    public final int K() {
        return this.T;
    }

    @NonNull
    public final sg.bigo.ads.api.b L() {
        return this.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(Ad ad) {
        if (ad == null) {
            return 1;
        }
        return g() >= (ad instanceof a ? ((a) ad).g() : AudioStats.AUDIO_AMPLITUDE_NONE) ? 1 : -1;
    }

    public abstract void a(int i, int i2, String str);

    public abstract void b();

    public void b(int i) {
        this.Q = i;
    }

    public int b_() {
        int i = this.V + 1;
        this.V = i;
        return i;
    }

    public abstract void c();

    public void c(int i) {
        this.T = i;
    }

    public p c_() {
        return this.W;
    }

    public abstract String d();

    public abstract long e();

    @NonNull
    public abstract U f();

    public double g() {
        AdBid bid = getBid();
        return bid != null ? bid.getPrice() : (sg.bigo.ads.common.j.a.a(d(), e()) * 1.0d) / 1.0E8d;
    }

    public void a(int i) {
        this.P = i;
    }

    public void a(String str, String str2, int i) {
    }

    public void a(boolean z, boolean z2) {
        this.O = z2 ? 1 : !z ? 2 : 3;
    }
}
