package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p048O0oO0o.Oo00oOo00o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.audio.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0o00O0o00 implements AudioProcessor {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10249O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10250O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10251O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10252O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f10253O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Oo00oOo00o f10254O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public ByteBuffer f10255O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public ShortBuffer f10256O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public ByteBuffer f10257O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long f10258O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public long f10259O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f10260O0oOoO0oOo;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f10263oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public float f10262oOoOoOoO = 1.0f;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public float f10261oOOoooOOoo = 1.0f;

    public O0o00O0o00() {
        AudioProcessor.oOooOoOooO oooooooooo = AudioProcessor.oOooOoOooO.f10109O000oO000o;
        this.f10249O000oO000o = oooooooooo;
        this.f10250O00ooO00oo = oooooooooo;
        this.f10251O0O0oO0O0o = oooooooooo;
        this.f10252O0OOoO0OOo = oooooooooo;
        ByteBuffer byteBuffer = AudioProcessor.f10108oOooOoOooO;
        this.f10255O0o00O0o00 = byteBuffer;
        this.f10256O0o0OO0o0O = byteBuffer.asShortBuffer();
        this.f10257O0o0oO0o0o = byteBuffer;
        this.f10263oOooooOooo = -1;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            AudioProcessor.oOooOoOooO oooooooooo = this.f10249O000oO000o;
            this.f10251O0O0oO0O0o = oooooooooo;
            AudioProcessor.oOooOoOooO oooooooooo2 = this.f10250O00ooO00oo;
            this.f10252O0OOoO0OOo = oooooooooo2;
            if (this.f10253O0Oo0O0Oo0) {
                this.f10254O0OooO0Ooo = new Oo00oOo00o(oooooooooo.f10112oOooOoOooO, oooooooooo.f10113oOooooOooo, this.f10262oOoOoOoO, this.f10261oOOoooOOoo, oooooooooo2.f10112oOooOoOooO);
            } else {
                Oo00oOo00o oo00oOo00o = this.f10254O0OooO0Ooo;
                if (oo00oOo00o != null) {
                    oo00oOo00o.m1030O0Oo0O0Oo0();
                }
            }
        }
        this.f10257O0o0oO0o0o = AudioProcessor.f10108oOooOoOooO;
        this.f10258O0oO0O0oO0 = 0L;
        this.f10259O0oOOO0oOO = 0L;
        this.f10260O0oOoO0oOo = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int iM1032O0o00O0o00;
        Oo00oOo00o oo00oOo00o = this.f10254O0OooO0Ooo;
        if (oo00oOo00o != null && (iM1032O0o00O0o00 = oo00oOo00o.m1032O0o00O0o00()) > 0) {
            if (this.f10255O0o00O0o00.capacity() < iM1032O0o00O0o00) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM1032O0o00O0o00).order(ByteOrder.nativeOrder());
                this.f10255O0o00O0o00 = byteBufferOrder;
                this.f10256O0o0OO0o0O = byteBufferOrder.asShortBuffer();
            } else {
                this.f10255O0o00O0o00.clear();
                this.f10256O0o0OO0o0O.clear();
            }
            oo00oOo00o.m1031O0OooO0Ooo(this.f10256O0o0OO0o0O);
            this.f10259O0oOOO0oOO += iM1032O0o00O0o00;
            this.f10255O0o00O0o00.limit(iM1032O0o00O0o00);
            this.f10257O0o0oO0o0o = this.f10255O0o00O0o00;
        }
        ByteBuffer byteBuffer = this.f10257O0o0oO0o0o;
        this.f10257O0o0oO0o0o = AudioProcessor.f10108oOooOoOooO;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        if (this.f10250O00ooO00oo.f10112oOooOoOooO != -1) {
            return Math.abs(this.f10262oOoOoOoO - 1.0f) >= 1.0E-4f || Math.abs(this.f10261oOOoooOOoo - 1.0f) >= 1.0E-4f || this.f10250O00ooO00oo.f10112oOooOoOooO != this.f10249O000oO000o.f10112oOooOoOooO;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        if (!this.f10260O0oOoO0oOo) {
            return false;
        }
        Oo00oOo00o oo00oOo00o = this.f10254O0OooO0Ooo;
        return oo00oOo00o == null || oo00oOo00o.m1032O0o00O0o00() == 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m8502oOOoooOOoo(float f) {
        if (this.f10262oOoOoOoO != f) {
            this.f10262oOoOoOoO = f;
            this.f10253O0Oo0O0Oo0 = true;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m8503oOoOoOoO(float f) {
        if (this.f10261oOOoooOOoo != f) {
            this.f10261oOOoooOOoo = f;
            this.f10253O0Oo0O0Oo0 = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: oOooOęoOooOၑę */
    public AudioProcessor.oOooOoOooO mo8361oOooOoOooO(AudioProcessor.oOooOoOooO oooooooooo) throws AudioProcessor.UnhandledAudioFormatException {
        if (oooooooooo.f10111oOoOoOoO != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(oooooooooo);
        }
        int i = this.f10263oOooooOooo;
        if (i == -1) {
            i = oooooooooo.f10112oOooOoOooO;
        }
        this.f10249O000oO000o = oooooooooo;
        AudioProcessor.oOooOoOooO oooooooooo2 = new AudioProcessor.oOooOoOooO(i, oooooooooo.f10113oOooooOooo, 2);
        this.f10250O00ooO00oo = oooooooooo2;
        this.f10253O0Oo0O0Oo0 = true;
        return oooooooooo2;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m8504oOooooOooo(long j) {
        if (this.f10259O0oOOO0oOO < 1024) {
            return (long) (this.f10262oOoOoOoO * j);
        }
        long jM1033O0o0OO0o0O = this.f10258O0oO0O0oO0 - ((Oo00oOo00o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10254O0OooO0Ooo)).m1033O0o0OO0o0O();
        int i = this.f10252O0OOoO0OOo.f10112oOooOoOooO;
        int i2 = this.f10251O0O0oO0O0o.f10112oOooOoOooO;
        return i == i2 ? AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(j, jM1033O0o0OO0o0O, this.f10259O0oOOO0oOO) : AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(j, jM1033O0o0OO0o0O * i, this.f10259O0oOOO0oOO * i2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueEndOfStream() {
        Oo00oOo00o oo00oOo00o = this.f10254O0OooO0Ooo;
        if (oo00oOo00o != null) {
            oo00oOo00o.m1038O0oooO0ooo();
        }
        this.f10260O0oOoO0oOo = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Oo00oOo00o oo00oOo00o = (Oo00oOo00o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10254O0OooO0Ooo);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f10258O0oO0O0oO0 += iRemaining;
            oo00oOo00o.m1040OOOoOOOo(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.f10262oOoOoOoO = 1.0f;
        this.f10261oOOoooOOoo = 1.0f;
        AudioProcessor.oOooOoOooO oooooooooo = AudioProcessor.oOooOoOooO.f10109O000oO000o;
        this.f10249O000oO000o = oooooooooo;
        this.f10250O00ooO00oo = oooooooooo;
        this.f10251O0O0oO0O0o = oooooooooo;
        this.f10252O0OOoO0OOo = oooooooooo;
        ByteBuffer byteBuffer = AudioProcessor.f10108oOooOoOooO;
        this.f10255O0o00O0o00 = byteBuffer;
        this.f10256O0o0OO0o0O = byteBuffer.asShortBuffer();
        this.f10257O0o0oO0o0o = byteBuffer;
        this.f10263oOooooOooo = -1;
        this.f10253O0Oo0O0Oo0 = false;
        this.f10254O0OooO0Ooo = null;
        this.f10258O0oO0O0oO0 = 0L;
        this.f10259O0oOOO0oOO = 0L;
        this.f10260O0oOoO0oOo = false;
    }
}
