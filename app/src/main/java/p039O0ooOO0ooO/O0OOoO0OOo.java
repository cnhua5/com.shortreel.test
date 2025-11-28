package p039O0ooOO0ooO;

import androidx.media3.common.C;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.util.ArrayDeque;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: O0ooOȬO0ooOࡈȬ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0OOoO0OOo implements oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final DecoderInputBuffer[] f999O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final O00ooO00oo[] f1000O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f1001O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f1002O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public DecoderInputBuffer f1003O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public DecoderException f1004O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f1005O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f1006O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f1007O0o0oO0o0o;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Thread f1010oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object f1011oOooooOooo = new Object();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ArrayDeque f1009oOoOoOoO = new ArrayDeque();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ArrayDeque f1008oOOoooOOoo = new ArrayDeque();

    /* renamed from: O0ooOȬO0ooOࡈȬ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends Thread {
        public oOooOoOooO(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            O0OOoO0OOo.this.m801O0oOoO0oOo();
        }
    }

    public O0OOoO0OOo(DecoderInputBuffer[] decoderInputBufferArr, O00ooO00oo[] o00ooO00ooArr) {
        this.f999O000oO000o = decoderInputBufferArr;
        this.f1001O0O0oO0O0o = decoderInputBufferArr.length;
        for (int i = 0; i < this.f1001O0O0oO0O0o; i++) {
            this.f999O000oO000o[i] = mo804oOoOoOoO();
        }
        this.f1000O00ooO00oo = o00ooO00ooArr;
        this.f1002O0OOoO0OOo = o00ooO00ooArr.length;
        for (int i2 = 0; i2 < this.f1002O0OOoO0OOo; i2++) {
            this.f1000O00ooO00oo[i2] = mo803oOOoooOOoo();
        }
        oOooOoOooO oooooooooo = new oOooOoOooO("ExoPlayer:SimpleDecoder");
        this.f1010oOooOoOooO = oooooooooo;
        oooooooooo.start();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public abstract DecoderException mo790O000oO000o(Throwable th);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public abstract DecoderException mo791O00ooO00oo(DecoderInputBuffer decoderInputBuffer, O00ooO00oo o00ooO00oo, boolean z);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean m792O0O0oO0O0o() {
        DecoderException decoderExceptionMo790O000oO000o;
        synchronized (this.f1011oOooooOooo) {
            while (!this.f1006O0o0OO0o0O && !m805oOooooOooo()) {
                try {
                    this.f1011oOooooOooo.wait();
                } finally {
                }
            }
            if (this.f1006O0o0OO0o0O) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.f1009oOoOoOoO.removeFirst();
            O00ooO00oo[] o00ooO00ooArr = this.f1000O00ooO00oo;
            int i = this.f1002O0OOoO0OOo - 1;
            this.f1002O0OOoO0OOo = i;
            O00ooO00oo o00ooO00oo = o00ooO00ooArr[i];
            boolean z = this.f1005O0o00O0o00;
            this.f1005O0o00O0o00 = false;
            if (decoderInputBuffer.m813O0O0oO0O0o()) {
                o00ooO00oo.m820oOooOoOooO(4);
            } else {
                if (decoderInputBuffer.m812O00ooO00oo()) {
                    o00ooO00oo.m820oOooOoOooO(Integer.MIN_VALUE);
                }
                if (decoderInputBuffer.m814O0OOoO0OOo()) {
                    o00ooO00oo.m820oOooOoOooO(C.BUFFER_FLAG_FIRST_SAMPLE);
                }
                try {
                    decoderExceptionMo790O000oO000o = mo791O00ooO00oo(decoderInputBuffer, o00ooO00oo, z);
                } catch (OutOfMemoryError e) {
                    decoderExceptionMo790O000oO000o = mo790O000oO000o(e);
                } catch (RuntimeException e2) {
                    decoderExceptionMo790O000oO000o = mo790O000oO000o(e2);
                }
                if (decoderExceptionMo790O000oO000o != null) {
                    synchronized (this.f1011oOooooOooo) {
                        this.f1004O0OooO0Ooo = decoderExceptionMo790O000oO000o;
                    }
                    return false;
                }
            }
            synchronized (this.f1011oOooooOooo) {
                try {
                    if (this.f1005O0o00O0o00) {
                        o00ooO00oo.mo787O0o0OO0o0O();
                    } else if (o00ooO00oo.m812O00ooO00oo()) {
                        this.f1007O0o0oO0o0o++;
                        o00ooO00oo.mo787O0o0OO0o0O();
                    } else {
                        o00ooO00oo.f993O00ooO00oo = this.f1007O0o0oO0o0o;
                        this.f1007O0o0oO0o0o = 0;
                        this.f1008oOOoooOOoo.addLast(o00ooO00oo);
                    }
                    m798O0o0oO0o0o(decoderInputBuffer);
                } finally {
                }
            }
            return true;
        }
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final DecoderInputBuffer dequeueInputBuffer() {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.f1011oOooooOooo) {
            m796O0o00O0o00();
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f1003O0Oo0O0Oo0 == null);
            int i = this.f1001O0O0oO0O0o;
            if (i == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.f999O000oO000o;
                int i2 = i - 1;
                this.f1001O0O0oO0O0o = i2;
                decoderInputBuffer = decoderInputBufferArr[i2];
            }
            this.f1003O0Oo0O0Oo0 = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final O00ooO00oo dequeueOutputBuffer() {
        synchronized (this.f1011oOooooOooo) {
            try {
                m796O0o00O0o00();
                if (this.f1008oOOoooOOoo.isEmpty()) {
                    return null;
                }
                return (O00ooO00oo) this.f1008oOOoooOOoo.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m795O0OooO0Ooo() {
        if (m805oOooooOooo()) {
            this.f1011oOooooOooo.notify();
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m796O0o00O0o00() throws DecoderException {
        DecoderException decoderException = this.f1004O0OooO0Ooo;
        if (decoderException != null) {
            throw decoderException;
        }
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        synchronized (this.f1011oOooooOooo) {
            m796O0o00O0o00();
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(decoderInputBuffer == this.f1003O0Oo0O0Oo0);
            this.f1009oOoOoOoO.addLast(decoderInputBuffer);
            m795O0OooO0Ooo();
            this.f1003O0Oo0O0Oo0 = null;
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m798O0o0oO0o0o(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.mo821oOooooOooo();
        DecoderInputBuffer[] decoderInputBufferArr = this.f999O000oO000o;
        int i = this.f1001O0O0oO0O0o;
        this.f1001O0O0oO0O0o = i + 1;
        decoderInputBufferArr[i] = decoderInputBuffer;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m799O0oO0O0oO0(O00ooO00oo o00ooO00oo) {
        synchronized (this.f1011oOooooOooo) {
            m800O0oOOO0oOO(o00ooO00oo);
            m795O0OooO0Ooo();
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m800O0oOOO0oOO(O00ooO00oo o00ooO00oo) {
        o00ooO00oo.mo821oOooooOooo();
        O00ooO00oo[] o00ooO00ooArr = this.f1000O00ooO00oo;
        int i = this.f1002O0OOoO0OOo;
        this.f1002O0OOoO0OOo = i + 1;
        o00ooO00ooArr[i] = o00ooO00oo;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m801O0oOoO0oOo() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m792O0O0oO0O0o());
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m802O0oo0O0oo0(int i) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f1001O0O0oO0O0o == this.f999O000oO000o.length);
        for (DecoderInputBuffer decoderInputBuffer : this.f999O000oO000o) {
            decoderInputBuffer.m8568O0o0oO0o0o(i);
        }
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    public final void flush() {
        synchronized (this.f1011oOooooOooo) {
            try {
                this.f1005O0o00O0o00 = true;
                this.f1007O0o0oO0o0o = 0;
                DecoderInputBuffer decoderInputBuffer = this.f1003O0Oo0O0Oo0;
                if (decoderInputBuffer != null) {
                    m798O0o0oO0o0o(decoderInputBuffer);
                    this.f1003O0Oo0O0Oo0 = null;
                }
                while (!this.f1009oOoOoOoO.isEmpty()) {
                    m798O0o0oO0o0o((DecoderInputBuffer) this.f1009oOoOoOoO.removeFirst());
                }
                while (!this.f1008oOOoooOOoo.isEmpty()) {
                    ((O00ooO00oo) this.f1008oOOoooOOoo.removeFirst()).mo787O0o0OO0o0O();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract O00ooO00oo mo803oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract DecoderInputBuffer mo804oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m805oOooooOooo() {
        return !this.f1009oOoOoOoO.isEmpty() && this.f1002O0OOoO0OOo > 0;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    public void release() throws InterruptedException {
        synchronized (this.f1011oOooooOooo) {
            this.f1006O0o0OO0o0O = true;
            this.f1011oOooooOooo.notify();
        }
        try {
            this.f1010oOooOoOooO.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
