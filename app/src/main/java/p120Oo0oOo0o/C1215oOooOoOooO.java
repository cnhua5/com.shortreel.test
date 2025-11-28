package p120Oo0oOo0o;

import android.net.Uri;
import com.google.android.exoplayer2.source.InterfaceC4939O0o0OO0o0O;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import java.io.EOFException;
import java.util.Map;
import p044O0ooO0oo.O00ooO00oo;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.O000oO000o;
import p140OoOoOoOo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0oɈOo0oٰɈ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1215oOooOoOooO implements InterfaceC4939O0o0OO0o0O {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public InterfaceC1313O0o0OO0o0O f3324oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1317O0oOoO0oOo f3325oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0o00O0o00 f3326oOooooOooo;

    public C1215oOooOoOooO(InterfaceC1317O0oOoO0oOo interfaceC1317O0oOoO0oOo) {
        this.f3325oOooOoOooO = interfaceC1317O0oOoO0oOo;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4939O0o0OO0o0O
    public void disableSeekingOnMp3Streams() {
        O0o00O0o00 o0o00O0o00 = this.f3326oOooooOooo;
        if (o0o00O0o00 instanceof O00ooO00oo) {
            ((O00ooO00oo) o0o00O0o00).m950O0Oo0O0Oo0();
        }
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4939O0o0OO0o0O
    public long getCurrentInputPosition() {
        InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O = this.f3324oOoOoOoO;
        if (interfaceC1313O0o0OO0o0O != null) {
            return interfaceC1313O0o0OO0o0O.getPosition();
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4939O0o0OO0o0O
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int mo2676oOooOoOooO(C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        return ((O0o00O0o00) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3326oOooooOooo)).mo956oOoOoOoO((InterfaceC1313O0o0OO0o0O) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3324oOoOoOoO), c1321Oo0OoOo0Oo);
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4939O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo2677oOooooOooo(p211o0Ooo0Oo.O00ooO00oo o00ooO00oo, Uri uri, Map map, long j, long j2, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) throws UnrecognizedInputFormatException {
        O000oO000o o000oO000o = new O000oO000o(o00ooO00oo, j, j2);
        this.f3324oOoOoOoO = o000oO000o;
        if (this.f3326oOooooOooo != null) {
            return;
        }
        O0o00O0o00[] o0o00O0o00ArrCreateExtractors = this.f3325oOooOoOooO.createExtractors(uri, map);
        if (o0o00O0o00ArrCreateExtractors.length == 1) {
            this.f3326oOooooOooo = o0o00O0o00ArrCreateExtractors[0];
        } else {
            int length = o0o00O0o00ArrCreateExtractors.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                O0o00O0o00 o0o00O0o00 = o0o00O0o00ArrCreateExtractors[i];
                try {
                } catch (EOFException unused) {
                    if (this.f3326oOooooOooo != null || o000oO000o.getPosition() == j) {
                    }
                } catch (Throwable th) {
                    AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f3326oOooooOooo != null || o000oO000o.getPosition() == j);
                    o000oO000o.resetPeekPosition();
                    throw th;
                }
                if (o0o00O0o00.mo958oOooooOooo(o000oO000o)) {
                    this.f3326oOooooOooo = o0o00O0o00;
                    AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(true);
                    o000oO000o.resetPeekPosition();
                    break;
                } else {
                    boolean z = this.f3326oOooooOooo != null || o000oO000o.getPosition() == j;
                    AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(z);
                    o000oO000o.resetPeekPosition();
                    i++;
                }
            }
            if (this.f3326oOooooOooo == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + AbstractC6462OooOoOooOo.m17611OoOoOOoOoO(o0o00O0o00ArrCreateExtractors) + ") could read the stream.", (Uri) AbstractC6466oOooOoOooO.m17693O000oO000o(uri));
            }
        }
        this.f3326oOooooOooo.mo957oOooOoOooO(interfaceC1314O0o0oO0o0o);
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4939O0o0OO0o0O
    public void release() {
        O0o00O0o00 o0o00O0o00 = this.f3326oOooooOooo;
        if (o0o00O0o00 != null) {
            o0o00O0o00.release();
            this.f3326oOooooOooo = null;
        }
        this.f3324oOoOoOoO = null;
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4939O0o0OO0o0O
    public void seek(long j, long j2) {
        ((O0o00O0o00) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3326oOooooOooo)).seek(j, j2);
    }
}
