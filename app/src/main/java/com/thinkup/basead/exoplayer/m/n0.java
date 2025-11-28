package com.thinkup.basead.exoplayer.m;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m.m0;
import com.thinkup.basead.exoplayer.m.mm;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.oom;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class n0 implements m0 {
    public static boolean m = false;
    private static final int m0 = -2;
    private static final int mm = 1;
    private static final int mn = 1;
    private static final int mo = 0;
    public static boolean n = false;

    @SuppressLint({"InlinedApi"})
    private static final int n0 = 1;
    private static final int nm = 0;
    private static final int nn = 1;
    private static final String no = "AudioTrack";
    private static final long o0 = 250000;
    private static final int o00 = 2;
    private static final long om = 250000;
    private static final int on = 4;
    private static final long oo = 750000;
    private int m00;
    private int m0m;
    private int m0n;
    private int m0o;

    @Nullable
    private oom mm0;
    private long mmm;
    private long mmn;
    private oom mmo;

    @Nullable
    private ByteBuffer mn0;
    private int mnm;
    private long mnn;
    private int mno;
    private com.thinkup.basead.exoplayer.m.m mo0;
    private boolean mom;
    private int mon;
    private boolean moo;
    private long n00;
    private long n0m;
    private long n0n;
    private int n0o;
    private com.thinkup.basead.exoplayer.m.om[] nm0;

    @Nullable
    private ByteBuffer nmm;

    @Nullable
    private ByteBuffer nmn;
    private ByteBuffer[] nmo;
    private byte[] nn0;
    private int nnm;
    private boolean nnn;
    private int nno;
    private int no0;
    private long nom;
    private float non;
    private int noo;
    private boolean o000;
    private boolean o00m;
    private long o00n;
    private int o00o;
    private final o o0m;
    private final boolean o0n;

    @Nullable
    private final com.thinkup.basead.exoplayer.m.n o0o;
    private final ConditionVariable om0;
    private final ArrayDeque<o0> omm;

    @Nullable
    private m0.n omn;
    private final mm omo;

    @Nullable
    private AudioTrack on0;
    private boolean onm;
    private boolean onn;
    private AudioTrack ono;
    private final mn oo0;
    private final com.thinkup.basead.exoplayer.m.om[] oom;
    private final com.thinkup.basead.exoplayer.m.om[] oon;
    private final ooo ooo;

    public static class m implements o {
        private final o0o m;
        private final oo0 n;
        private final com.thinkup.basead.exoplayer.m.om[] o;

        public m(com.thinkup.basead.exoplayer.m.om... omVarArr) {
            com.thinkup.basead.exoplayer.m.om[] omVarArr2 = (com.thinkup.basead.exoplayer.m.om[]) Arrays.copyOf(omVarArr, omVarArr.length + 2);
            this.o = omVarArr2;
            o0o o0oVar = new o0o();
            this.m = o0oVar;
            oo0 oo0Var = new oo0();
            this.n = oo0Var;
            omVarArr2[omVarArr.length] = o0oVar;
            omVarArr2[omVarArr.length + 1] = oo0Var;
        }

        @Override // com.thinkup.basead.exoplayer.m.n0.o
        public final long m() {
            return this.m.mm();
        }

        @Override // com.thinkup.basead.exoplayer.m.n0.o
        public final com.thinkup.basead.exoplayer.m.om[] o() {
            return this.o;
        }

        @Override // com.thinkup.basead.exoplayer.m.n0.o
        public final oom o(oom oomVar) {
            this.m.o(oomVar.o0);
            return new oom(this.n.o(oomVar.m), this.n.m(oomVar.n), oomVar.o0);
        }

        @Override // com.thinkup.basead.exoplayer.m.n0.o
        public final long o(long j) {
            return this.n.o(j);
        }
    }

    public static final class n extends RuntimeException {
        public /* synthetic */ n(String str, byte b) {
            this(str);
        }

        private n(String str) {
            super(str);
        }
    }

    public interface o {
        long m();

        long o(long j);

        oom o(oom oomVar);

        com.thinkup.basead.exoplayer.m.om[] o();
    }

    public static final class o0 {
        private final long m;
        private final long n;
        private final oom o;

        public /* synthetic */ o0(oom oomVar, long j, long j2, byte b) {
            this(oomVar, j, j2);
        }

        private o0(oom oomVar, long j, long j2) {
            this.o = oomVar;
            this.m = j;
            this.n = j2;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface om {
    }

    public final class oo implements mm.o {
        private oo() {
        }

        @Override // com.thinkup.basead.exoplayer.m.mm.o
        public final void m(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + n0.this.o0m() + ", " + n0.this.o0n();
            if (n0.n) {
                throw new n(str, (byte) 0);
            }
            Log.w(n0.no, str);
        }

        @Override // com.thinkup.basead.exoplayer.m.mm.o
        public final void o(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + n0.this.o0m() + ", " + n0.this.o0n();
            if (n0.n) {
                throw new n(str, (byte) 0);
            }
            Log.w(n0.no, str);
        }

        public /* synthetic */ oo(n0 n0Var, byte b) {
            this();
        }

        @Override // com.thinkup.basead.exoplayer.m.mm.o
        public final void o(long j) {
            Log.w(n0.no, "Ignoring impossibly large audio latency: ".concat(String.valueOf(j)));
        }

        @Override // com.thinkup.basead.exoplayer.m.mm.o
        public final void o(int i, long j) {
            if (n0.this.omn != null) {
                n0.this.omn.o(i, j, SystemClock.elapsedRealtime() - n0.this.o00n);
            }
        }
    }

    public n0(@Nullable com.thinkup.basead.exoplayer.m.n nVar, com.thinkup.basead.exoplayer.m.om[] omVarArr) {
        this(nVar, omVarArr, (byte) 0);
    }

    private void mn() {
        ArrayList arrayList = new ArrayList();
        for (com.thinkup.basead.exoplayer.m.om omVar : oom()) {
            if (omVar.o()) {
                arrayList.add(omVar);
            } else {
                omVar.m0();
            }
        }
        int size = arrayList.size();
        this.nm0 = (com.thinkup.basead.exoplayer.m.om[]) arrayList.toArray(new com.thinkup.basead.exoplayer.m.om[size]);
        this.nmo = new ByteBuffer[size];
        n0();
    }

    private void n0() {
        int i = 0;
        while (true) {
            com.thinkup.basead.exoplayer.m.om[] omVarArr = this.nm0;
            if (i >= omVarArr.length) {
                return;
            }
            com.thinkup.basead.exoplayer.m.om omVar = omVarArr[i];
            omVar.m0();
            this.nmo[i] = omVar.om();
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean nm() throws com.thinkup.basead.exoplayer.m.m0.o0 {
        /*
            r9 = this;
            int r0 = r9.nnm
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L14
            boolean r0 = r9.moo
            if (r0 == 0) goto Ld
            r0 = r2
            goto L10
        Ld:
            com.thinkup.basead.exoplayer.m.om[] r0 = r9.nm0
            int r0 = r0.length
        L10:
            r9.nnm = r0
        L12:
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            int r4 = r9.nnm
            com.thinkup.basead.exoplayer.m.om[] r5 = r9.nm0
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L38
            r4 = r5[r4]
            if (r0 == 0) goto L28
            r4.oo()
        L28:
            r9.o(r7)
            boolean r0 = r4.on()
            if (r0 != 0) goto L32
            return r2
        L32:
            int r0 = r9.nnm
            int r0 = r0 + r1
            r9.nnm = r0
            goto L12
        L38:
            java.nio.ByteBuffer r0 = r9.nmn
            if (r0 == 0) goto L44
            r9.m(r0, r7)
            java.nio.ByteBuffer r0 = r9.nmn
            if (r0 == 0) goto L44
            return r2
        L44:
            r9.nnm = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m.n0.nm():boolean");
    }

    private void nn() {
        if (o0o()) {
            if (m00.o >= 21) {
                this.ono.setVolume(this.non);
                return;
            }
            AudioTrack audioTrack = this.ono;
            float f = this.non;
            audioTrack.setStereoVolume(f, f);
        }
    }

    private void no() throws m0.m {
        this.om0.block();
        AudioTrack audioTrackOo0 = oo0();
        this.ono = audioTrackOo0;
        int audioSessionId = audioTrackOo0.getAudioSessionId();
        if (m && m00.o < 21) {
            AudioTrack audioTrack = this.on0;
            if (audioTrack != null && audioSessionId != audioTrack.getAudioSessionId()) {
                o00();
            }
            if (this.on0 == null) {
                this.on0 = new AudioTrack(3, 4000, 4, 2, 2, 0, audioSessionId);
            }
        }
        if (this.o00o != audioSessionId) {
            this.o00o = audioSessionId;
            m0.n nVar = this.omn;
            if (nVar != null) {
                nVar.o(audioSessionId);
            }
        }
        this.mmo = this.mom ? this.o0m.o(this.mmo) : oom.o;
        mn();
        this.omo.o(this.ono, this.m0n, this.n0o, this.mon);
        nn();
    }

    private void o00() {
        final AudioTrack audioTrack = this.on0;
        if (audioTrack == null) {
            return;
        }
        this.on0 = null;
        new Thread() { // from class: com.thinkup.basead.exoplayer.m.n0.2
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                audioTrack.release();
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long o0m() {
        return this.onm ? this.mnn / this.mnm : this.n00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long o0n() {
        return this.onm ? this.n0m / this.n0o : this.n0n;
    }

    private boolean o0o() {
        return this.ono != null;
    }

    private AudioTrack oo0() throws m0.m {
        AudioTrack audioTrack;
        if (m00.o >= 21) {
            AudioAttributes audioAttributesBuild = this.o00m ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : this.mo0.o();
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.m0m).setEncoding(this.m0n).setSampleRate(this.m0o).build();
            int i = this.o00o;
            if (i == 0) {
                i = 0;
            }
            audioTrack = new AudioTrack(audioAttributesBuild, audioFormatBuild, this.mon, 1, i);
        } else {
            int iOm = m00.om(this.mo0.o0);
            audioTrack = this.o00o == 0 ? new AudioTrack(iOm, this.m0o, this.m0m, this.m0n, this.mon, 1) : new AudioTrack(iOm, this.m0o, this.m0m, this.m0n, this.mon, 1, this.o00o);
        }
        int state = audioTrack.getState();
        if (state == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        } catch (Exception unused) {
        }
        throw new m0.m(state, this.m0o, this.m0m, this.mon);
    }

    private com.thinkup.basead.exoplayer.m.om[] oom() {
        return this.onn ? this.oon : this.oom;
    }

    @TargetApi(21)
    private AudioTrack ooo() {
        AudioAttributes audioAttributesBuild = this.o00m ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : this.mo0.o();
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.m0m).setEncoding(this.m0n).setSampleRate(this.m0o).build();
        int i = this.o00o;
        if (i == 0) {
            i = 0;
        }
        return new AudioTrack(audioAttributesBuild, audioFormatBuild, this.mon, 1, i);
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void m0() throws IllegalStateException {
        this.o000 = false;
        if (o0o() && this.omo.n()) {
            this.ono.pause();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void mm() throws IllegalStateException {
        mo();
        o00();
        for (com.thinkup.basead.exoplayer.m.om omVar : this.oom) {
            omVar.mo();
        }
        for (com.thinkup.basead.exoplayer.m.om omVar2 : this.oon) {
            omVar2.mo();
        }
        this.o00o = 0;
        this.o000 = false;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void mo() throws IllegalStateException {
        if (o0o()) {
            this.mnn = 0L;
            this.n00 = 0L;
            this.n0m = 0L;
            this.n0n = 0L;
            this.no0 = 0;
            oom oomVar = this.mm0;
            if (oomVar != null) {
                this.mmo = oomVar;
                this.mm0 = null;
            } else if (!this.omm.isEmpty()) {
                this.mmo = this.omm.getLast().o;
            }
            this.omm.clear();
            this.mmm = 0L;
            this.mmn = 0L;
            this.nmm = null;
            this.nmn = null;
            n0();
            this.nnn = false;
            this.nnm = -1;
            this.mn0 = null;
            this.mno = 0;
            this.noo = 0;
            if (this.omo.m()) {
                this.ono.pause();
            }
            final AudioTrack audioTrack = this.ono;
            this.ono = null;
            this.omo.o0();
            this.om0.close();
            new Thread() { // from class: com.thinkup.basead.exoplayer.m.n0.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                    } finally {
                        n0.this.om0.open();
                    }
                }
            }.start();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final oom om() {
        return this.mmo;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void on() throws IllegalStateException {
        if (this.o00m) {
            this.o00m = false;
            this.o00o = 0;
            mo();
        }
    }

    private n0(@Nullable com.thinkup.basead.exoplayer.m.n nVar, com.thinkup.basead.exoplayer.m.om[] omVarArr, byte b) {
        this(nVar, new m(omVarArr));
    }

    private long om(long j) {
        return (j * this.m0o) / 1000000;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void m() {
        if (this.noo == 1) {
            this.noo = 2;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void n() throws IllegalStateException {
        if (!this.nnn && o0o() && nm()) {
            this.omo.o0(o0n());
            this.ono.stop();
            this.mno = 0;
            this.nnn = true;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void o(m0.n nVar) {
        this.omn = nVar;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final boolean o0() {
        if (o0o()) {
            return this.nnn && !oo();
        }
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final boolean oo() {
        return o0o() && this.omo.oo(o0n());
    }

    private n0(@Nullable com.thinkup.basead.exoplayer.m.n nVar, o oVar) {
        this.o0o = nVar;
        this.o0m = (o) com.thinkup.basead.exoplayer.mn.o.o(oVar);
        this.o0n = false;
        this.om0 = new ConditionVariable(true);
        this.omo = new mm(new oo(this, (byte) 0));
        mn mnVar = new mn();
        this.oo0 = mnVar;
        ooo oooVar = new ooo();
        this.ooo = oooVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new o00(), mnVar, oooVar);
        Collections.addAll(arrayList, oVar.o());
        this.oom = (com.thinkup.basead.exoplayer.m.om[]) arrayList.toArray(new com.thinkup.basead.exoplayer.m.om[arrayList.size()]);
        this.oon = new com.thinkup.basead.exoplayer.m.om[]{new nm()};
        this.non = 1.0f;
        this.noo = 0;
        this.mo0 = com.thinkup.basead.exoplayer.m.m.o;
        this.o00o = 0;
        this.mmo = oom.o;
        this.nnm = -1;
        this.nm0 = new com.thinkup.basead.exoplayer.m.om[0];
        this.nmo = new ByteBuffer[0];
        this.omm = new ArrayDeque<>();
    }

    private long o0(long j) {
        return (j * 1000000) / this.m00;
    }

    private long oo(long j) {
        return (j * 1000000) / this.m0o;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final boolean o(int i) {
        if (m00.m(i)) {
            return i != 4 || m00.o >= 21;
        }
        com.thinkup.basead.exoplayer.m.n nVar = this.o0o;
        return nVar != null && nVar.o(i);
    }

    private void m(ByteBuffer byteBuffer, long j) throws m0.o0 {
        n0 n0Var;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.nmn;
            int iWrite = 0;
            if (byteBuffer2 != null) {
                com.thinkup.basead.exoplayer.mn.o.o(byteBuffer2 == byteBuffer);
            } else {
                this.nmn = byteBuffer;
                if (m00.o < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.nn0;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.nn0 = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.nn0, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.nno = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (m00.o < 21) {
                int iM = this.omo.m(this.n0m);
                if (iM > 0) {
                    iWrite = this.ono.write(this.nn0, this.nno, Math.min(iRemaining2, iM));
                    if (iWrite > 0) {
                        this.nno += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                }
                n0Var = this;
            } else if (this.o00m) {
                com.thinkup.basead.exoplayer.mn.o.m(j != -9223372036854775807L);
                n0Var = this;
                iWrite = n0Var.o(this.ono, byteBuffer, iRemaining2, j);
            } else {
                n0Var = this;
                iWrite = n0Var.ono.write(byteBuffer, iRemaining2, 1);
            }
            n0Var.o00n = SystemClock.elapsedRealtime();
            if (iWrite >= 0) {
                boolean z = n0Var.onm;
                if (z) {
                    n0Var.n0m += iWrite;
                }
                if (iWrite == iRemaining2) {
                    if (!z) {
                        n0Var.n0n += n0Var.no0;
                    }
                    n0Var.nmn = null;
                    return;
                }
                return;
            }
            throw new m0.o0(iWrite);
        }
    }

    private static AudioTrack o0(int i) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i);
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final long o(boolean z) {
        long j;
        long jO;
        long j2;
        if (!o0o() || this.noo == 0) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.omo.o(z), oo(o0n()));
        long j3 = this.nom;
        o0 o0VarRemove = null;
        while (!this.omm.isEmpty() && jMin >= this.omm.getFirst().n) {
            o0VarRemove = this.omm.remove();
        }
        if (o0VarRemove != null) {
            this.mmo = o0VarRemove.o;
            this.mmn = o0VarRemove.n;
            this.mmm = o0VarRemove.m - this.nom;
        }
        if (this.mmo.m == 1.0f) {
            j2 = (jMin + this.mmm) - this.mmn;
        } else {
            if (this.omm.isEmpty()) {
                j = this.mmm;
                jO = this.o0m.o(jMin - this.mmn);
            } else {
                j = this.mmm;
                jO = m00.o(jMin - this.mmn, this.mmo.m);
            }
            j2 = jO + j;
        }
        return j3 + j2 + oo(this.o0m.m());
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void n(int i) throws IllegalStateException {
        com.thinkup.basead.exoplayer.mn.o.m(m00.o >= 21);
        if (this.o00m && this.o00o == i) {
            return;
        }
        this.o00m = true;
        this.o00o = i;
        mo();
    }

    private long n(long j) {
        return j + oo(this.o0m.m());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015c  */
    @Override // com.thinkup.basead.exoplayer.m.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r18, int r19, int r20, @androidx.annotation.Nullable int[] r21, int r22, int r23) throws java.lang.IllegalStateException, com.thinkup.basead.exoplayer.m.m0.o {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m.n0.o(int, int, int, int[], int, int):void");
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void m(int i) throws IllegalStateException {
        if (this.o00o != i) {
            this.o00o = i;
            mo();
        }
    }

    private long m(long j) {
        long j2;
        long jO;
        o0 o0VarRemove = null;
        while (!this.omm.isEmpty() && j >= this.omm.getFirst().n) {
            o0VarRemove = this.omm.remove();
        }
        if (o0VarRemove != null) {
            this.mmo = o0VarRemove.o;
            this.mmn = o0VarRemove.n;
            this.mmm = o0VarRemove.m - this.nom;
        }
        if (this.mmo.m == 1.0f) {
            return (j + this.mmm) - this.mmn;
        }
        if (this.omm.isEmpty()) {
            j2 = this.mmm;
            jO = this.o0m.o(j - this.mmn);
        } else {
            j2 = this.mmm;
            jO = m00.o(j - this.mmn, this.mmo.m);
        }
        return j2 + jO;
    }

    private static void m(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void o() throws IllegalStateException {
        this.o000 = true;
        if (o0o()) {
            this.omo.o();
            this.ono.play();
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final boolean o(ByteBuffer byteBuffer, long j) throws m0.o0, IllegalStateException, m0.m {
        boolean z;
        int iO;
        oom oomVarO;
        ByteBuffer byteBuffer2 = this.nmm;
        com.thinkup.basead.exoplayer.mn.o.o(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!o0o()) {
            this.om0.block();
            AudioTrack audioTrackOo0 = oo0();
            this.ono = audioTrackOo0;
            int audioSessionId = audioTrackOo0.getAudioSessionId();
            if (m && m00.o < 21) {
                AudioTrack audioTrack = this.on0;
                if (audioTrack != null && audioSessionId != audioTrack.getAudioSessionId()) {
                    o00();
                }
                if (this.on0 == null) {
                    this.on0 = new AudioTrack(3, 4000, 4, 2, 2, 0, audioSessionId);
                }
            }
            if (this.o00o != audioSessionId) {
                this.o00o = audioSessionId;
                m0.n nVar = this.omn;
                if (nVar != null) {
                    nVar.o(audioSessionId);
                }
            }
            if (this.mom) {
                oomVarO = this.o0m.o(this.mmo);
            } else {
                oomVarO = oom.o;
            }
            this.mmo = oomVarO;
            mn();
            this.omo.o(this.ono, this.m0n, this.n0o, this.mon);
            nn();
            if (this.o000) {
                o();
            }
        }
        if (!this.omo.o(o0n())) {
            return false;
        }
        if (this.nmm != null) {
            z = false;
        } else {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.onm && this.no0 == 0) {
                int i = this.m0n;
                if (i == 7 || i == 8) {
                    iO = no.o(byteBuffer);
                } else if (i == 5) {
                    iO = com.thinkup.basead.exoplayer.m.o.o();
                } else if (i == 6) {
                    iO = com.thinkup.basead.exoplayer.m.o.o(byteBuffer);
                } else if (i == 14) {
                    int iM = com.thinkup.basead.exoplayer.m.o.m(byteBuffer);
                    iO = iM == -1 ? 0 : com.thinkup.basead.exoplayer.m.o.o(byteBuffer, iM) * 16;
                } else {
                    throw new IllegalStateException("Unexpected audio encoding: ".concat(String.valueOf(i)));
                }
                this.no0 = iO;
                if (iO == 0) {
                    return true;
                }
            }
            if (this.mm0 == null) {
                z = false;
            } else {
                if (!nm()) {
                    return false;
                }
                oom oomVar = this.mm0;
                this.mm0 = null;
                z = false;
                this.omm.add(new o0(this.o0m.o(oomVar), Math.max(0L, j), oo(o0n()), (byte) 0));
                mn();
            }
            if (this.noo == 0) {
                this.nom = Math.max(0L, j);
                this.noo = 1;
            } else {
                long jO0m = this.nom + ((o0m() * 1000000) / this.m00);
                if (this.noo == 1 && Math.abs(jO0m - j) > 200000) {
                    Log.e(no, "Discontinuity detected [expected " + jO0m + ", got " + j + "]");
                    this.noo = 2;
                }
                if (this.noo == 2) {
                    this.nom += j - jO0m;
                    this.noo = 1;
                    m0.n nVar2 = this.omn;
                    if (nVar2 != null) {
                        nVar2.o();
                    }
                }
            }
            if (this.onm) {
                this.mnn += byteBuffer.remaining();
            } else {
                this.n00 += this.no0;
            }
            this.nmm = byteBuffer;
        }
        if (this.moo) {
            o(j);
        } else {
            m(this.nmm, j);
        }
        if (!this.nmm.hasRemaining()) {
            this.nmm = null;
            return true;
        }
        if (!this.omo.n(o0n())) {
            return z;
        }
        Log.w(no, "Resetting stalled audio track");
        mo();
        return true;
    }

    private void o(long j) throws m0.o0 {
        ByteBuffer byteBuffer;
        int length = this.nm0.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.nmo[i - 1];
            } else {
                byteBuffer = this.nmm;
                if (byteBuffer == null) {
                    byteBuffer = com.thinkup.basead.exoplayer.m.om.o;
                }
            }
            if (i == length) {
                m(byteBuffer, j);
            } else {
                com.thinkup.basead.exoplayer.m.om omVar = this.nm0[i];
                omVar.o(byteBuffer);
                ByteBuffer byteBufferOm = omVar.om();
                this.nmo[i] = byteBufferOm;
                if (byteBufferOm.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final oom o(oom oomVar) {
        if (o0o() && !this.mom) {
            oom oomVar2 = oom.o;
            this.mmo = oomVar2;
            return oomVar2;
        }
        oom oomVar3 = this.mm0;
        if (oomVar3 == null) {
            if (!this.omm.isEmpty()) {
                oomVar3 = this.omm.getLast().o;
            } else {
                oomVar3 = this.mmo;
            }
        }
        if (!oomVar.equals(oomVar3)) {
            if (o0o()) {
                this.mm0 = oomVar;
            } else {
                this.mmo = this.o0m.o(oomVar);
            }
        }
        return this.mmo;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void o(com.thinkup.basead.exoplayer.m.m mVar) throws IllegalStateException {
        if (this.mo0.equals(mVar)) {
            return;
        }
        this.mo0 = mVar;
        if (this.o00m) {
            return;
        }
        mo();
        this.o00o = 0;
    }

    @Override // com.thinkup.basead.exoplayer.m.m0
    public final void o(float f) {
        if (this.non != f) {
            this.non = f;
            nn();
        }
    }

    private static int o(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return no.o(byteBuffer);
        }
        if (i == 5) {
            return com.thinkup.basead.exoplayer.m.o.o();
        }
        if (i == 6) {
            return com.thinkup.basead.exoplayer.m.o.o(byteBuffer);
        }
        if (i == 14) {
            int iM = com.thinkup.basead.exoplayer.m.o.m(byteBuffer);
            if (iM == -1) {
                return 0;
            }
            return com.thinkup.basead.exoplayer.m.o.o(byteBuffer, iM) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: ".concat(String.valueOf(i)));
    }

    @TargetApi(21)
    private static int o(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    private int o(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.mn0 == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.mn0 = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.mn0.putInt(1431633921);
        }
        if (this.mno == 0) {
            this.mn0.putInt(4, i);
            this.mn0.putLong(8, j * 1000);
            this.mn0.position(0);
            this.mno = i;
        }
        int iRemaining = this.mn0.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.mn0, iRemaining, 1);
            if (iWrite < 0) {
                this.mno = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iWrite2 = audioTrack.write(byteBuffer, i, 1);
        if (iWrite2 < 0) {
            this.mno = 0;
            return iWrite2;
        }
        this.mno -= iWrite2;
        return iWrite2;
    }

    @TargetApi(21)
    private static void o(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }
}
