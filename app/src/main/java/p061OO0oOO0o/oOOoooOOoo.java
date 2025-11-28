package p061OO0oOO0o;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.camera.view.AbstractC1783O0oooO0ooo;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p039O0ooOO0ooO.oOoOoOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.O0OOoO0OOo;

/* renamed from: OO0oȽOO0oݨȽ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final ArrayDeque f1640O0O0oO0O0o = new ArrayDeque();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Object f1641O0OOoO0OOo = new Object();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0OOoO0OOo f1642O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f1643O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AtomicReference f1644oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Handler f1645oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final MediaCodec f1646oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final HandlerThread f1647oOooooOooo;

    /* renamed from: OO0oȽOO0oݨȽ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends Handler {
        public oOooOoOooO(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws MediaCodec.CryptoException {
            oOOoooOOoo.this.m1306O00ooO00oo(message);
        }
    }

    /* renamed from: OO0oȽOO0oݨȽ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1051oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public long f1649O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f1650O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final MediaCodec.CryptoInfo f1651oOOoooOOoo = new MediaCodec.CryptoInfo();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f1652oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f1653oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f1654oOooooOooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m1318oOooOoOooO(int i, int i2, int i3, long j, int i4) {
            this.f1653oOooOoOooO = i;
            this.f1654oOooooOooo = i2;
            this.f1652oOoOoOoO = i3;
            this.f1649O000oO000o = j;
            this.f1650O00ooO00oo = i4;
        }
    }

    public oOOoooOOoo(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new O0OOoO0OOo());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int[] m1300O000oO000o(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static C1051oOooooOooo m1301O0o00O0o00() {
        ArrayDeque arrayDeque = f1640O0O0oO0O0o;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new C1051oOooooOooo();
                }
                return (C1051oOooooOooo) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static void m1302O0oOOO0oOO(C1051oOooooOooo c1051oOooooOooo) {
        ArrayDeque arrayDeque = f1640O0O0oO0O0o;
        synchronized (arrayDeque) {
            arrayDeque.add(c1051oOooooOooo);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static byte[] m1303oOOoooOOoo(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m1304oOoOoOoO(oOoOoOoO oooooooo, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = oooooooo.f1014O00ooO00oo;
        cryptoInfo.numBytesOfClearData = m1300O000oO000o(oooooooo.f1019oOOoooOOoo, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m1300O000oO000o(oooooooo.f1013O000oO000o, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(m1303oOOoooOOoo(oooooooo.f1022oOooooOooo, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(m1303oOOoooOOoo(oooooooo.f1021oOooOoOooO, cryptoInfo.iv));
        cryptoInfo.mode = oooooooo.f1020oOoOoOoO;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(oooooooo.f1015O0O0oO0O0o, oooooooo.f1016O0OOoO0OOo));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1306O00ooO00oo(android.os.Message r9) throws android.media.MediaCodec.CryptoException {
        /*
            r8 = this;
            int r2 = r9.what
            if (r2 == 0) goto L37
            r3 = 1
            if (r2 == r3) goto L22
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L1c
            java.util.concurrent.atomic.AtomicReference r2 = r8.f1644oOOoooOOoo
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            int r1 = r9.what
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r3.<init>(r1)
            androidx.camera.view.AbstractC1783O0oooO0ooo.m4742oOooOoOooO(r2, r4, r3)
            goto L4b
        L1c:
            o0ooɜo0ooșɜ.O0OOoŨO0OOoચŨ r1 = r8.f1642O000oO000o
            r1.m17372O00ooO00oo()
            goto L4b
        L22:
            java.lang.Object r1 = r9.obj
            r7 = r1
            OO0oȽOO0oݨȽ.oOOooşoOOooವş$oOoooĚoOoooюĚ r7 = (p061OO0oOO0o.oOOoooOOoo.C1051oOooooOooo) r7
            int r1 = r7.f1653oOooOoOooO
            int r2 = r7.f1654oOooooOooo
            android.media.MediaCodec$CryptoInfo r3 = r7.f1651oOOoooOOoo
            long r4 = r7.f1649O000oO000o
            int r6 = r7.f1650O00ooO00oo
            r0 = r8
            r0.m1308O0OOoO0OOo(r1, r2, r3, r4, r6)
        L35:
            r4 = r7
            goto L4b
        L37:
            java.lang.Object r0 = r9.obj
            r7 = r0
            OO0oȽOO0oݨȽ.oOOooşoOOooವş$oOoooĚoOoooюĚ r7 = (p061OO0oOO0o.oOOoooOOoo.C1051oOooooOooo) r7
            int r1 = r7.f1653oOooOoOooO
            int r2 = r7.f1654oOooooOooo
            int r3 = r7.f1652oOoOoOoO
            long r4 = r7.f1649O000oO000o
            int r6 = r7.f1650O00ooO00oo
            r0 = r8
            r0.m1307O0O0oO0O0o(r1, r2, r3, r4, r6)
            goto L35
        L4b:
            if (r4 == 0) goto L50
            m1302O0oOOO0oOO(r4)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p061OO0oOO0o.oOOoooOOoo.m1306O00ooO00oo(android.os.Message):void");
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m1307O0O0oO0O0o(int i, int i2, int i3, long j, int i4) throws MediaCodec.CryptoException {
        try {
            this.f1646oOooOoOooO.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f1644oOOoooOOoo, null, e);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m1308O0OOoO0OOo(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            synchronized (f1641O0OOoO0OOo) {
                this.f1646oOooOoOooO.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f1644oOOoooOOoo, null, e);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m1309O0Oo0O0Oo0() {
        if (this.f1643O00ooO00oo) {
            try {
                m1310O0OooO0Ooo();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m1310O0OooO0Ooo() {
        ((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1645oOoOoOoO)).removeCallbacksAndMessages(null);
        m1317oOooooOooo();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m1311O0o0OO0o0O() {
        RuntimeException runtimeException = (RuntimeException) this.f1644oOOoooOOoo.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m1312O0o0oO0o0o(int i, int i2, int i3, long j, int i4) {
        m1311O0o0OO0o0O();
        C1051oOooooOooo c1051oOooooOoooM1301O0o00O0o00 = m1301O0o00O0o00();
        c1051oOooooOoooM1301O0o00O0o00.m1318oOooOoOooO(i, i2, i3, j, i4);
        ((Handler) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1645oOoOoOoO)).obtainMessage(0, c1051oOooooOoooM1301O0o00O0o00).sendToTarget();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m1313O0oO0O0oO0(int i, int i2, oOoOoOoO oooooooo, long j, int i3) {
        m1311O0o0OO0o0O();
        C1051oOooooOooo c1051oOooooOoooM1301O0o00O0o00 = m1301O0o00O0o00();
        c1051oOooooOoooM1301O0o00O0o00.m1318oOooOoOooO(i, i2, 0, j, i3);
        m1304oOoOoOoO(oooooooo, c1051oOooooOoooM1301O0o00O0o00.f1651oOOoooOOoo);
        ((Handler) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1645oOoOoOoO)).obtainMessage(1, c1051oOooooOoooM1301O0o00O0o00).sendToTarget();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void m1314O0oOoO0oOo() {
        if (this.f1643O00ooO00oo) {
            m1309O0Oo0O0Oo0();
            this.f1647oOooooOooo.quit();
        }
        this.f1643O00ooO00oo = false;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m1315O0oo0O0oo0() {
        if (this.f1643O00ooO00oo) {
            return;
        }
        this.f1647oOooooOooo.start();
        this.f1645oOoOoOoO = new oOooOoOooO(this.f1647oOooooOooo.getLooper());
        this.f1643O00ooO00oo = true;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m1316O0ooO0oo() {
        m1317oOooooOooo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m1317oOooooOooo() {
        this.f1642O000oO000o.m17373oOOoooOOoo();
        ((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1645oOoOoOoO)).obtainMessage(2).sendToTarget();
        this.f1642O000oO000o.m17375oOooOoOooO();
    }

    public oOOoooOOoo(MediaCodec mediaCodec, HandlerThread handlerThread, O0OOoO0OOo o0OOoO0OOo) {
        this.f1646oOooOoOooO = mediaCodec;
        this.f1647oOooooOooo = handlerThread;
        this.f1642O000oO000o = o0OOoO0OOo;
        this.f1644oOOoooOOoo = new AtomicReference();
    }
}
