package p061OO0oOO0o;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;
import kotlin.UByte;
import p048O0oO0o.OOo0OOo0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OO0oȽOO0oݨȽ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f1628oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long f1629oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long f1630oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long m1291oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0, DecoderInputBuffer decoderInputBuffer) {
        if (this.f1630oOooooOooo == 0) {
            this.f1629oOooOoOooO = decoderInputBuffer.f10335O0OOoO0OOo;
        }
        if (this.f1628oOoOoOoO) {
            return decoderInputBuffer.f10335O0OOoO0OOo;
        }
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC6466oOooOoOooO.m17693O000oO000o(decoderInputBuffer.f10333O00ooO00oo);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (byteBuffer.get(i2) & UByte.MAX_VALUE);
        }
        int iM1011O0o0oO0o0o = OOo0OOo0.m1011O0o0oO0o0o(i);
        if (iM1011O0o0oO0o0o != -1) {
            long jM1293oOooOoOooO = m1293oOooOoOooO(c4857o0o0o0o0.f10934OoO0oOoO0o);
            this.f1630oOooooOooo += iM1011O0o0oO0o0o;
            return jM1293oOooOoOooO;
        }
        this.f1628oOoOoOoO = true;
        this.f1630oOooooOooo = 0L;
        this.f1629oOooOoOooO = decoderInputBuffer.f10335O0OOoO0OOo;
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return decoderInputBuffer.f10335O0OOoO0OOo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m1292oOoOoOoO() {
        this.f1629oOooOoOooO = 0L;
        this.f1630oOooooOooo = 0L;
        this.f1628oOoOoOoO = false;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long m1293oOooOoOooO(long j) {
        return this.f1629oOooOoOooO + Math.max(0L, ((this.f1630oOooooOooo - 529) * 1000000) / j);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m1294oOooooOooo(C4857o0o0o0o0 c4857o0o0o0o0) {
        return m1293oOooOoOooO(c4857o0o0o0o0.f10934OoO0oOoO0o);
    }
}
