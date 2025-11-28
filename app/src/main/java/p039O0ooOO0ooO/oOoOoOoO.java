package p039O0ooOO0ooO;

import android.media.MediaCodec;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: O0ooOȬO0ooOࡈȬ.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public final class oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š */
    public int[] f1013O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public int f1014O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int f1015O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public int f1016O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final MediaCodec.CryptoInfo f1017O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final C0970oOooooOooo f1018O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş */
    public int[] f1019oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public int f1020oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public byte[] f1021oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public byte[] f1022oOooooOooo;

    /* renamed from: O0ooOȬO0ooOࡈȬ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
    public static final class C0970oOooooOooo {

        /* renamed from: oOooOęoOooOၑę */
        public final MediaCodec.CryptoInfo f1023oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final MediaCodec.CryptoInfo.Pattern f1024oOooooOooo;

        public /* synthetic */ C0970oOooooOooo(MediaCodec.CryptoInfo cryptoInfo, oOooOoOooO oooooooooo) {
            this(cryptoInfo);
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final void m810oOooooOooo(int i, int i2) {
            this.f1024oOooooOooo.set(i, i2);
            this.f1023oOooOoOooO.setPattern(this.f1024oOooooOooo);
        }

        public C0970oOooooOooo(MediaCodec.CryptoInfo cryptoInfo) {
            this.f1023oOooOoOooO = cryptoInfo;
            this.f1024oOooooOooo = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    public oOoOoOoO() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f1017O0Oo0O0Oo0 = cryptoInfo;
        this.f1018O0OooO0Ooo = AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24 ? new C0970oOooooOooo(cryptoInfo) : null;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void m806oOoOoOoO(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f1014O00ooO00oo = i;
        this.f1019oOOoooOOoo = iArr;
        this.f1013O000oO000o = iArr2;
        this.f1022oOooooOooo = bArr;
        this.f1021oOooOoOooO = bArr2;
        this.f1020oOoOoOoO = i2;
        this.f1015O0O0oO0O0o = i3;
        this.f1016O0OOoO0OOo = i4;
        MediaCodec.CryptoInfo cryptoInfo = this.f1017O0Oo0O0Oo0;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i2;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24) {
            ((C0970oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1018O0OooO0Ooo)).m810oOooooOooo(i3, i4);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public MediaCodec.CryptoInfo m807oOooOoOooO() {
        return this.f1017O0Oo0O0Oo0;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m808oOooooOooo(int i) {
        if (i == 0) {
            return;
        }
        if (this.f1019oOOoooOOoo == null) {
            int[] iArr = new int[1];
            this.f1019oOOoooOOoo = iArr;
            this.f1017O0Oo0O0Oo0.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f1019oOOoooOOoo;
        iArr2[0] = iArr2[0] + i;
    }
}
