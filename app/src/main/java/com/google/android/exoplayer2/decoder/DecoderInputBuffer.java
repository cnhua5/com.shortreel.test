package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.AbstractC4853o0Oooo0Ooo;
import java.nio.ByteBuffer;
import p039O0ooOO0ooO.AbstractC0971oOooOoOooO;
import p039O0ooOO0ooO.oOoOoOoO;

/* loaded from: classes4.dex */
public class DecoderInputBuffer extends AbstractC0971oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOoOoOoO f10332O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public ByteBuffer f10333O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f10334O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f10335O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public ByteBuffer f10336O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int f10337O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final int f10338O0o00O0o00;

    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public InsufficientCapacityException(int i, int i2) {
            super("Buffer too small (" + i + " < " + i2 + ")");
            this.currentCapacity = i;
            this.requiredCapacity = i2;
        }
    }

    static {
        AbstractC4853o0Oooo0Ooo.m9197oOooOoOooO("goog.exo.decoder");
    }

    public DecoderInputBuffer(int i) {
        this(i, 0);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static DecoderInputBuffer m8566O0oOoO0oOo() {
        return new DecoderInputBuffer(0);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final ByteBuffer m8567O0o0OO0o0O(int i) {
        int i2 = this.f10337O0OooO0Ooo;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f10333O00ooO00oo;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m8568O0o0oO0o0o(int i) {
        int i2 = i + this.f10338O0o00O0o00;
        ByteBuffer byteBuffer = this.f10333O00ooO00oo;
        if (byteBuffer == null) {
            this.f10333O00ooO00oo = m8567O0o0OO0o0O(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.f10333O00ooO00oo = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM8567O0o0OO0o0O = m8567O0o0OO0o0O(i3);
        byteBufferM8567O0o0OO0o0O.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM8567O0o0OO0o0O.put(byteBuffer);
        }
        this.f10333O00ooO00oo = byteBufferM8567O0o0OO0o0O;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m8569O0oO0O0oO0() {
        ByteBuffer byteBuffer = this.f10333O00ooO00oo;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f10336O0Oo0O0Oo0;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final boolean m8570O0oOOO0oOO() {
        return m818oOOoooOOoo(1073741824);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m8571O0oo0O0oo0(int i) {
        ByteBuffer byteBuffer = this.f10336O0Oo0O0Oo0;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f10336O0Oo0O0Oo0 = ByteBuffer.allocate(i);
        } else {
            this.f10336O0Oo0O0Oo0.clear();
        }
    }

    @Override // p039O0ooOO0ooO.AbstractC0971oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo821oOooooOooo() {
        super.mo821oOooooOooo();
        ByteBuffer byteBuffer = this.f10333O00ooO00oo;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f10336O0Oo0O0Oo0;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f10334O0O0oO0O0o = false;
    }

    public DecoderInputBuffer(int i, int i2) {
        this.f10332O000oO000o = new oOoOoOoO();
        this.f10337O0OooO0Ooo = i;
        this.f10338O0o00O0o00 = i2;
    }
}
