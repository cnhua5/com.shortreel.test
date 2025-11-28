package p061OO0oOO0o;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OO0oȽOO0oݨȽ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o extends DecoderInputBuffer {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public long f1625O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f1626O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public int f1627O0oO0O0oO0;

    public O0O0oO0O0o() {
        super(2);
        this.f1627O0oO0O0oO0 = 32;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final boolean m1284O0oooO0ooo(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!m1289Oo00oOo00o()) {
            return true;
        }
        if (this.f1626O0o0oO0o0o >= this.f1627O0oO0O0oO0 || decoderInputBuffer.m812O00ooO00oo() != m812O00ooO00oo()) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f10333O00ooO00oo;
        return byteBuffer2 == null || (byteBuffer = this.f10333O00ooO00oo) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean m1285O0ooO0oo(DecoderInputBuffer decoderInputBuffer) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!decoderInputBuffer.m8570O0oOOO0oOO());
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!decoderInputBuffer.m811O000oO000o());
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!decoderInputBuffer.m813O0O0oO0O0o());
        if (!m1284O0oooO0ooo(decoderInputBuffer)) {
            return false;
        }
        int i = this.f1626O0o0oO0o0o;
        this.f1626O0o0oO0o0o = i + 1;
        if (i == 0) {
            this.f10335O0OOoO0OOo = decoderInputBuffer.f10335O0OOoO0OOo;
            if (decoderInputBuffer.m815O0Oo0O0Oo0()) {
                m817O0o00O0o00(1);
            }
        }
        if (decoderInputBuffer.m812O00ooO00oo()) {
            m817O0o00O0o00(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f10333O00ooO00oo;
        if (byteBuffer != null) {
            m8568O0o0oO0o0o(byteBuffer.remaining());
            this.f10333O00ooO00oo.put(byteBuffer);
        }
        this.f1625O0o0OO0o0O = decoderInputBuffer.f10335O0OOoO0OOo;
        return true;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public long m1286OOOoOOOo() {
        return this.f10335O0OOoO0OOo;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public long m1287OOo0OOo0() {
        return this.f1625O0o0OO0o0O;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int m1288OOoOOOoO() {
        return this.f1626O0o0oO0o0o;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean m1289Oo00oOo00o() {
        return this.f1626O0o0oO0o0o > 0;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m1290Oo0OOOo0OO(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i > 0);
        this.f1627O0oO0O0oO0 = i;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer, p039O0ooOO0ooO.AbstractC0971oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo821oOooooOooo() {
        super.mo821oOooooOooo();
        this.f1626O0o0oO0o0o = 0;
    }
}
