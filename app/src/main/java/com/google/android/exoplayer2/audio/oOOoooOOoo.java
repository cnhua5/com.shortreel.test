package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOOoooOOoo implements AudioProcessor {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10271O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public ByteBuffer f10272O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ByteBuffer f10273O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f10274O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10275oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10276oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO f10277oOooooOooo;

    public oOOoooOOoo() {
        ByteBuffer byteBuffer = AudioProcessor.f10108oOooOoOooO;
        this.f10272O00ooO00oo = byteBuffer;
        this.f10273O0O0oO0O0o = byteBuffer;
        AudioProcessor.oOooOoOooO oooooooooo = AudioProcessor.oOooOoOooO.f10109O000oO000o;
        this.f10275oOOoooOOoo = oooooooooo;
        this.f10271O000oO000o = oooooooooo;
        this.f10277oOooooOooo = oooooooooo;
        this.f10276oOoOoOoO = oooooooooo;
    }

    /* renamed from: O000oŠO000o͗Š */
    public void mo8490O000oO000o() {
    }

    /* renamed from: O00ooťO00ooӂť */
    public void mo8445O00ooO00oo() {
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final ByteBuffer m8508O0O0oO0O0o(int i) {
        if (this.f10272O00ooO00oo.capacity() < i) {
            this.f10272O00ooO00oo = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f10272O00ooO00oo.clear();
        }
        ByteBuffer byteBuffer = this.f10272O00ooO00oo;
        this.f10273O0O0oO0O0o = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        this.f10273O0O0oO0O0o = AudioProcessor.f10108oOooOoOooO;
        this.f10274O0OOoO0OOo = false;
        this.f10277oOooooOooo = this.f10275oOOoooOOoo;
        this.f10276oOoOoOoO = this.f10271O000oO000o;
        mo8447oOOoooOOoo();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f10273O0O0oO0O0o;
        this.f10273O0O0oO0O0o = AudioProcessor.f10108oOooOoOooO;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f10271O000oO000o != AudioProcessor.oOooOoOooO.f10109O000oO000o;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        return this.f10274O0OOoO0OOo && this.f10273O0O0oO0O0o == AudioProcessor.f10108oOooOoOooO;
    }

    /* renamed from: oOOooşoOOooವş */
    public void mo8447oOOoooOOoo() {
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract AudioProcessor.oOooOoOooO mo8448oOoOoOoO(AudioProcessor.oOooOoOooO oooooooooo);

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: oOooOęoOooOၑę */
    public final AudioProcessor.oOooOoOooO mo8361oOooOoOooO(AudioProcessor.oOooOoOooO oooooooooo) {
        this.f10275oOOoooOOoo = oooooooooo;
        this.f10271O000oO000o = mo8448oOoOoOoO(oooooooooo);
        return isActive() ? this.f10271O000oO000o : AudioProcessor.oOooOoOooO.f10109O000oO000o;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m8509oOooooOooo() {
        return this.f10273O0O0oO0O0o.hasRemaining();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void queueEndOfStream() {
        this.f10274O0OOoO0OOo = true;
        mo8490O000oO000o();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f10272O00ooO00oo = AudioProcessor.f10108oOooOoOooO;
        AudioProcessor.oOooOoOooO oooooooooo = AudioProcessor.oOooOoOooO.f10109O000oO000o;
        this.f10275oOOoooOOoo = oooooooooo;
        this.f10271O000oO000o = oooooooooo;
        this.f10277oOooooOooo = oooooooooo;
        this.f10276oOoOoOoO = oooooooooo;
        mo8445O00ooO00oo();
    }
}
