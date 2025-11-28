package p081OOo0OOo0;

import androidx.core.os.TraceCompat;
import com.thinkup.core.common.n.mo;

/* renamed from: OOo0ŻOOo0૭Ż.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String[] f2162oOooOoOooO = new String[5];

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long[] f2163oOooooOooo = new long[5];

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f2161oOoOoOoO = 0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f2160oOOoooOOoo = 0;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m1629oOooOoOooO(String str) {
        int i = this.f2161oOoOoOoO;
        if (i == 5) {
            this.f2160oOOoooOOoo++;
            return;
        }
        this.f2162oOooOoOooO[i] = str;
        this.f2163oOooooOooo[i] = System.nanoTime();
        TraceCompat.beginSection(str);
        this.f2161oOoOoOoO++;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public float m1630oOooooOooo(String str) {
        int i = this.f2160oOOoooOOoo;
        if (i > 0) {
            this.f2160oOOoooOOoo = i - 1;
            return 0.0f;
        }
        int i2 = this.f2161oOoOoOoO - 1;
        this.f2161oOoOoOoO = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f2162oOooOoOooO[i2])) {
            TraceCompat.endSection();
            return (System.nanoTime() - this.f2163oOooooOooo[this.f2161oOoOoOoO]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f2162oOooOoOooO[this.f2161oOoOoOoO] + mo.on0);
    }
}
