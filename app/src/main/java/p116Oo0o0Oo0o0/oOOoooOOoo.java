package p116Oo0o0Oo0o0;

import android.util.Log;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.UByte;

/* renamed from: Oo0o0ƄOo0o0కƄ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO f3158oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public ByteBuffer f3160oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f3159oOooOoOooO = new byte[256];

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f3157oOOoooOOoo = 0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m2568O000oO000o() {
        this.f3158oOoOoOoO.f3170oOOoooOOoo.f3183oOooOoOooO = m2577O0oO0O0oO0();
        this.f3158oOoOoOoO.f3170oOOoooOOoo.f3184oOooooOooo = m2577O0oO0O0oO0();
        this.f3158oOoOoOoO.f3170oOOoooOOoo.f3182oOoOoOoO = m2577O0oO0O0oO0();
        this.f3158oOoOoOoO.f3170oOOoooOOoo.f3181oOOoooOOoo = m2577O0oO0O0oO0();
        int iM2582oOOoooOOoo = m2582oOOoooOOoo();
        boolean z = (iM2582oOOoooOOoo & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM2582oOOoooOOoo & 7) + 1);
        C1190oOooooOooo c1190oOooooOooo = this.f3158oOoOoOoO.f3170oOOoooOOoo;
        c1190oOooooOooo.f3174O000oO000o = (iM2582oOOoooOOoo & 64) != 0;
        if (z) {
            c1190oOooooOooo.f3180O0o00O0o00 = m2570O0O0oO0O0o(iPow);
        } else {
            c1190oOooooOooo.f3180O0o00O0o00 = null;
        }
        this.f3158oOoOoOoO.f3170oOOoooOOoo.f3179O0OooO0Ooo = this.f3160oOooooOooo.position();
        m2581O0ooO0oo();
        if (m2585oOooooOooo()) {
            return;
        }
        oOoOoOoO oooooooo = this.f3158oOoOoOoO;
        oooooooo.f3171oOoOoOoO++;
        oooooooo.f3161O000oO000o.add(oooooooo.f3170oOOoooOOoo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m2569O00ooO00oo() {
        int iM2582oOOoooOOoo = m2582oOOoooOOoo();
        this.f3157oOOoooOOoo = iM2582oOOoooOOoo;
        if (iM2582oOOoooOOoo <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.f3157oOOoooOOoo;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.f3160oOooooOooo.get(this.f3159oOooOoOooO, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f3157oOOoooOOoo, e);
                }
                this.f3158oOoOoOoO.f3173oOooooOooo = 1;
                return;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int[] m2570O0O0oO0O0o(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f3160oOooooOooo.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & UByte.MAX_VALUE;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & UByte.MAX_VALUE;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | ViewCompat.MEASURED_STATE_MASK | (bArr[i5] & UByte.MAX_VALUE);
                i2 = i7;
            }
            return iArr;
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f3158oOoOoOoO.f3173oOooooOooo = 1;
            return iArr;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m2571O0OOoO0OOo() {
        m2572O0Oo0O0Oo0(Integer.MAX_VALUE);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m2572O0Oo0O0Oo0(int i) {
        boolean z = false;
        while (!z && !m2585oOooooOooo() && this.f3158oOoOoOoO.f3171oOoOoOoO <= i) {
            int iM2582oOOoooOOoo = m2582oOOoooOOoo();
            if (iM2582oOOoooOOoo == 33) {
                int iM2582oOOoooOOoo2 = m2582oOOoooOOoo();
                if (iM2582oOOoooOOoo2 == 1) {
                    m2580O0oo0O0oo0();
                } else if (iM2582oOOoooOOoo2 == 249) {
                    this.f3158oOoOoOoO.f3170oOOoooOOoo = new C1190oOooooOooo();
                    m2573O0OooO0Ooo();
                } else if (iM2582oOOoooOOoo2 == 254) {
                    m2580O0oo0O0oo0();
                } else if (iM2582oOOoooOOoo2 != 255) {
                    m2580O0oo0O0oo0();
                } else {
                    m2569O00ooO00oo();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.f3159oOooOoOooO[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m2576O0o0oO0o0o();
                    } else {
                        m2580O0oo0O0oo0();
                    }
                }
            } else if (iM2582oOOoooOOoo == 44) {
                oOoOoOoO oooooooo = this.f3158oOoOoOoO;
                if (oooooooo.f3170oOOoooOOoo == null) {
                    oooooooo.f3170oOOoooOOoo = new C1190oOooooOooo();
                }
                m2568O000oO000o();
            } else if (iM2582oOOoooOOoo != 59) {
                this.f3158oOoOoOoO.f3173oOooooOooo = 1;
            } else {
                z = true;
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m2573O0OooO0Ooo() {
        m2582oOOoooOOoo();
        int iM2582oOOoooOOoo = m2582oOOoooOOoo();
        C1190oOooooOooo c1190oOooooOooo = this.f3158oOoOoOoO.f3170oOOoooOOoo;
        int i = (iM2582oOOoooOOoo & 28) >> 2;
        c1190oOooooOooo.f3176O0O0oO0O0o = i;
        if (i == 0) {
            c1190oOooooOooo.f3176O0O0oO0O0o = 1;
        }
        c1190oOooooOooo.f3175O00ooO00oo = (iM2582oOOoooOOoo & 1) != 0;
        int iM2577O0oO0O0oO0 = m2577O0oO0O0oO0();
        if (iM2577O0oO0O0oO0 < 2) {
            iM2577O0oO0O0oO0 = 10;
        }
        C1190oOooooOooo c1190oOooooOooo2 = this.f3158oOoOoOoO.f3170oOOoooOOoo;
        c1190oOooooOooo2.f3178O0Oo0O0Oo0 = iM2577O0oO0O0oO0 * 10;
        c1190oOooooOooo2.f3177O0OOoO0OOo = m2582oOOoooOOoo();
        m2582oOOoooOOoo();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m2574O0o00O0o00() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m2582oOOoooOOoo());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f3158oOoOoOoO.f3173oOooooOooo = 1;
            return;
        }
        m2575O0o0OO0o0O();
        if (!this.f3158oOoOoOoO.f3164O0OOoO0OOo || m2585oOooooOooo()) {
            return;
        }
        oOoOoOoO oooooooo = this.f3158oOoOoOoO;
        oooooooo.f3172oOooOoOooO = m2570O0O0oO0O0o(oooooooo.f3165O0Oo0O0Oo0);
        oOoOoOoO oooooooo2 = this.f3158oOoOoOoO;
        oooooooo2.f3168O0o0OO0o0O = oooooooo2.f3172oOooOoOooO[oooooooo2.f3166O0OooO0Ooo];
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m2575O0o0OO0o0O() {
        this.f3158oOoOoOoO.f3162O00ooO00oo = m2577O0oO0O0oO0();
        this.f3158oOoOoOoO.f3163O0O0oO0O0o = m2577O0oO0O0oO0();
        int iM2582oOOoooOOoo = m2582oOOoooOOoo();
        oOoOoOoO oooooooo = this.f3158oOoOoOoO;
        oooooooo.f3164O0OOoO0OOo = (iM2582oOOoooOOoo & 128) != 0;
        oooooooo.f3165O0Oo0O0Oo0 = (int) Math.pow(2.0d, (iM2582oOOoooOOoo & 7) + 1);
        this.f3158oOoOoOoO.f3166O0OooO0Ooo = m2582oOOoooOOoo();
        this.f3158oOoOoOoO.f3167O0o00O0o00 = m2582oOOoooOOoo();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m2576O0o0oO0o0o() {
        do {
            m2569O00ooO00oo();
            byte[] bArr = this.f3159oOooOoOooO;
            if (bArr[0] == 1) {
                this.f3158oOoOoOoO.f3169O0o0oO0o0o = ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[1] & UByte.MAX_VALUE);
            }
            if (this.f3157oOOoooOOoo <= 0) {
                return;
            }
        } while (!m2585oOooooOooo());
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final int m2577O0oO0O0oO0() {
        return this.f3160oOooooOooo.getShort();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m2578O0oOOO0oOO() {
        this.f3160oOooooOooo = null;
        Arrays.fill(this.f3159oOooOoOooO, (byte) 0);
        this.f3158oOoOoOoO = new oOoOoOoO();
        this.f3157oOOoooOOoo = 0;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public oOOoooOOoo m2579O0oOoO0oOo(ByteBuffer byteBuffer) {
        m2578O0oOOO0oOO();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f3160oOooooOooo = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f3160oOooooOooo.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m2580O0oo0O0oo0() {
        int iM2582oOOoooOOoo;
        do {
            iM2582oOOoooOOoo = m2582oOOoooOOoo();
            this.f3160oOooooOooo.position(Math.min(this.f3160oOooooOooo.position() + iM2582oOOoooOOoo, this.f3160oOooooOooo.limit()));
        } while (iM2582oOOoooOOoo > 0);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m2581O0ooO0oo() {
        m2582oOOoooOOoo();
        m2580O0oo0O0oo0();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int m2582oOOoooOOoo() {
        try {
            return this.f3160oOooooOooo.get() & UByte.MAX_VALUE;
        } catch (Exception unused) {
            this.f3158oOoOoOoO.f3173oOooooOooo = 1;
            return 0;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO m2583oOoOoOoO() {
        if (this.f3160oOooooOooo == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m2585oOooooOooo()) {
            return this.f3158oOoOoOoO;
        }
        m2574O0o00O0o00();
        if (!m2585oOooooOooo()) {
            m2571O0OOoO0OOo();
            oOoOoOoO oooooooo = this.f3158oOoOoOoO;
            if (oooooooo.f3171oOoOoOoO < 0) {
                oooooooo.f3173oOooooOooo = 1;
            }
        }
        return this.f3158oOoOoOoO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m2584oOooOoOooO() {
        this.f3160oOooooOooo = null;
        this.f3158oOoOoOoO = null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m2585oOooooOooo() {
        return this.f3158oOoOoOoO.f3173oOooooOooo != 0;
    }
}
