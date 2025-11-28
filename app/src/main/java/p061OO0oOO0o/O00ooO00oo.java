package p061OO0oOO0o;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OO0oȽOO0oݨȽ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo extends MediaCodec.Callback {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public MediaFormat f1615O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public MediaFormat f1616O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public MediaCodec.CodecException f1617O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f1618O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f1619O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public IllegalStateException f1620O0o0oO0o0o;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Handler f1622oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final HandlerThread f1624oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f1623oOooOoOooO = new Object();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f1621oOOoooOOoo = new O0Oo0O0Oo0();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f1612O000oO000o = new O0Oo0O0Oo0();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ArrayDeque f1613O00ooO00oo = new ArrayDeque();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final ArrayDeque f1614O0O0oO0O0o = new ArrayDeque();

    public O00ooO00oo(HandlerThread handlerThread) {
        this.f1624oOooooOooo = handlerThread;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m1270O000oO000o() {
        synchronized (this.f1623oOooOoOooO) {
            this.f1618O0o00O0o00++;
            ((Handler) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1622oOoOoOoO)).post(new Runnable() { // from class: OO0oȽOO0oݨȽ.O000oŠO000o͗Š
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1611oOOoooOOoo.m1278O0o0oO0o0o();
                }
            });
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m1271O00ooO00oo() {
        if (!this.f1614O0O0oO0O0o.isEmpty()) {
            this.f1616O0Oo0O0Oo0 = (MediaFormat) this.f1614O0O0oO0O0o.getLast();
        }
        this.f1621oOOoooOOoo.m1299oOooooOooo();
        this.f1612O000oO000o.m1299oOooooOooo();
        this.f1613O00ooO00oo.clear();
        this.f1614O0O0oO0O0o.clear();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public MediaFormat m1272O0O0oO0O0o() {
        MediaFormat mediaFormat;
        synchronized (this.f1623oOooOoOooO) {
            try {
                mediaFormat = this.f1615O0OOoO0OOo;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m1273O0OOoO0OOo(MediaCodec mediaCodec) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f1622oOoOoOoO == null);
        this.f1624oOooooOooo.start();
        Handler handler = new Handler(this.f1624oOooooOooo.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f1622oOoOoOoO = handler;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean m1274O0Oo0O0Oo0() {
        return this.f1618O0o00O0o00 > 0 || this.f1619O0o0OO0o0O;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m1275O0OooO0Ooo() {
        m1276O0o00O0o00();
        m1277O0o0OO0o0O();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m1276O0o00O0o00() {
        IllegalStateException illegalStateException = this.f1620O0o0oO0o0o;
        if (illegalStateException == null) {
            return;
        }
        this.f1620O0o0oO0o0o = null;
        throw illegalStateException;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m1277O0o0OO0o0O() {
        MediaCodec.CodecException codecException = this.f1617O0OooO0Ooo;
        if (codecException == null) {
            return;
        }
        this.f1617O0OooO0Ooo = null;
        throw codecException;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m1278O0o0oO0o0o() {
        synchronized (this.f1623oOooOoOooO) {
            try {
                if (this.f1619O0o0OO0o0O) {
                    return;
                }
                long j = this.f1618O0o00O0o00 - 1;
                this.f1618O0o00O0o00 = j;
                if (j > 0) {
                    return;
                }
                if (j < 0) {
                    m1279O0oO0O0oO0(new IllegalStateException());
                } else {
                    m1271O00ooO00oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m1279O0oO0O0oO0(IllegalStateException illegalStateException) {
        synchronized (this.f1623oOooOoOooO) {
            this.f1620O0o0oO0o0o = illegalStateException;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m1280O0oOOO0oOO() {
        synchronized (this.f1623oOooOoOooO) {
            this.f1619O0o0OO0o0O = true;
            this.f1624oOooooOooo.quit();
            m1271O00ooO00oo();
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m1281oOOoooOOoo(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f1623oOooOoOooO) {
            try {
                if (m1274O0Oo0O0Oo0()) {
                    return -1;
                }
                m1275O0OooO0Ooo();
                if (this.f1612O000oO000o.m1296oOOoooOOoo()) {
                    return -1;
                }
                int iM1295O000oO000o = this.f1612O000oO000o.m1295O000oO000o();
                if (iM1295O000oO000o >= 0) {
                    AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1615O0OOoO0OOo);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f1613O00ooO00oo.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM1295O000oO000o == -2) {
                    this.f1615O0OOoO0OOo = (MediaFormat) this.f1614O0O0oO0O0o.remove();
                }
                return iM1295O000oO000o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m1282oOoOoOoO() {
        synchronized (this.f1623oOooOoOooO) {
            try {
                int iM1295O000oO000o = -1;
                if (m1274O0Oo0O0Oo0()) {
                    return -1;
                }
                m1275O0OooO0Ooo();
                if (!this.f1621oOOoooOOoo.m1296oOOoooOOoo()) {
                    iM1295O000oO000o = this.f1621oOOoooOOoo.m1295O000oO000o();
                }
                return iM1295O000oO000o;
            } finally {
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m1283oOooooOooo(MediaFormat mediaFormat) {
        this.f1612O000oO000o.m1298oOooOoOooO(-2);
        this.f1614O0O0oO0O0o.add(mediaFormat);
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f1623oOooOoOooO) {
            this.f1617O0OooO0Ooo = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f1623oOooOoOooO) {
            this.f1621oOOoooOOoo.m1298oOooOoOooO(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f1623oOooOoOooO) {
            try {
                MediaFormat mediaFormat = this.f1616O0Oo0O0Oo0;
                if (mediaFormat != null) {
                    m1283oOooooOooo(mediaFormat);
                    this.f1616O0Oo0O0Oo0 = null;
                }
                this.f1612O000oO000o.m1298oOooOoOooO(i);
                this.f1613O00ooO00oo.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f1623oOooOoOooO) {
            m1283oOooooOooo(mediaFormat);
            this.f1616O0Oo0O0Oo0 = null;
        }
    }
}
