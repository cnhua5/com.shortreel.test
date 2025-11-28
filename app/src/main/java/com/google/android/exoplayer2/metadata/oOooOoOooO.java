package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.O0OOoO0OOo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p071OOOOOOOO.InterfaceC1087oOooOoOooO;
import p071OOOOOOOO.InterfaceC1088oOooooOooo;
import p071OOOOOOOO.oOOoooOOoo;
import p071OOOOOOOO.oOoOoOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.metadata.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends O0OOoO0OOo implements Handler.Callback {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final InterfaceC1088oOooooOooo f10659O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final Handler f10660O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final oOOoooOOoo f10661O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final oOoOoOoO f10662OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final boolean f10663OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public InterfaceC1087oOooOoOooO f10664OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean f10665Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public boolean f10666Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public long f10667Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public Metadata f10668Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public long f10669Oo0oOOo0oO;

    public oOooOoOooO(oOOoooOOoo oooooooooo, Looper looper) {
        this(oooooooooo, looper, InterfaceC1088oOooooOooo.f2087oOooOoOooO);
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo1767O0oO0O0oO0() {
        this.f10668Oo0o0Oo0o0 = null;
        this.f10664OOoOOOoO = null;
        this.f10669Oo0oOOo0oO = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOoųO0oOoৈų */
    public void mo1768O0oOoO0oOo(long j, boolean z) {
        this.f10668Oo0o0Oo0o0 = null;
        this.f10665Oo00oOo00o = false;
        this.f10666Oo0OOOo0OO = false;
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: OOOoźOOOoօź */
    public void mo1769OOOoOOOo(C4857o0o0o0o0[] c4857o0o0o0o0Arr, long j, long j2) {
        this.f10664OOoOOOoO = this.f10659O0oo0O0oo0.mo1528oOooooOooo(c4857o0o0o0o0Arr[0]);
        Metadata metadata = this.f10668Oo0o0Oo0o0;
        if (metadata != null) {
            this.f10668Oo0o0Oo0o0 = metadata.m8874O000oO000o((metadata.f10573O000oO000o + this.f10669Oo0oOOo0oO) - j2);
        }
        this.f10669Oo0oOOo0oO = j2;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m8931Oo0OOOo0OO(Metadata metadata, List list) {
        for (int i = 0; i < metadata.m8876O0O0oO0O0o(); i++) {
            C4857o0o0o0o0 wrappedMetadataFormat = metadata.m8875O00ooO00oo(i).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.f10659O0oo0O0oo0.mo1527oOooOoOooO(wrappedMetadataFormat)) {
                list.add(metadata.m8875O00ooO00oo(i));
            } else {
                InterfaceC1087oOooOoOooO interfaceC1087oOooOoOooOMo1528oOooooOooo = this.f10659O0oo0O0oo0.mo1528oOooooOooo(wrappedMetadataFormat);
                byte[] bArr = (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(metadata.m8875O00ooO00oo(i).getWrappedMetadataBytes());
                this.f10662OOOoOOOo.mo821oOooooOooo();
                this.f10662OOOoOOOo.m8568O0o0oO0o0o(bArr.length);
                ((ByteBuffer) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10662OOOoOOOo.f10333O00ooO00oo)).put(bArr);
                this.f10662OOOoOOOo.m8569O0oO0O0oO0();
                Metadata metadataMo1526oOooOoOooO = interfaceC1087oOooOoOooOMo1528oOooooOooo.mo1526oOooOoOooO(this.f10662OOOoOOOo);
                if (metadataMo1526oOooOoOooO != null) {
                    m8931Oo0OOOo0OO(metadataMo1526oOooOoOooO, list);
                }
            }
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final long m8932Oo0OoOo0Oo(long j) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(j != -9223372036854775807L);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f10669Oo0oOOo0oO != -9223372036854775807L);
        return j - this.f10669Oo0oOOo0oO;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m8933Oo0o0Oo0o0(Metadata metadata) {
        Handler handler = this.f10660O0oooO0ooo;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m8934Oo0oOOo0oO(metadata);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m8934Oo0oOOo0oO(Metadata metadata) {
        this.f10661O0ooO0oo.onMetadata(metadata);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m8935OoO0oOoO0o() {
        if (this.f10665Oo00oOo00o || this.f10668Oo0o0Oo0o0 != null) {
            return;
        }
        this.f10662OOOoOOOo.mo821oOooooOooo();
        C4856o0o0Oo0o0O c4856o0o0Oo0o0OM8281O0Oo0O0Oo0 = m8281O0Oo0O0Oo0();
        int iM8290OOo0OOo0 = m8290OOo0OOo0(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0, this.f10662OOOoOOOo, 0);
        if (iM8290OOo0OOo0 != -4) {
            if (iM8290OOo0OOo0 == -5) {
                this.f10667Oo0OoOo0Oo = ((C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0.f10875oOooooOooo)).f10923O0oooO0ooo;
            }
        } else {
            if (this.f10662OOOoOOOo.m813O0O0oO0O0o()) {
                this.f10665Oo00oOo00o = true;
                return;
            }
            oOoOoOoO oooooooo = this.f10662OOOoOOOo;
            oooooooo.f2086O0o0OO0o0O = this.f10667Oo0OoOo0Oo;
            oooooooo.m8569O0oO0O0oO0();
            Metadata metadataMo1526oOooOoOooO = ((InterfaceC1087oOooOoOooO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10664OOoOOOoO)).mo1526oOooOoOooO(this.f10662OOOoOOOo);
            if (metadataMo1526oOooOoOooO != null) {
                ArrayList arrayList = new ArrayList(metadataMo1526oOooOoOooO.m8876O0O0oO0O0o());
                m8931Oo0OOOo0OO(metadataMo1526oOooOoOooO, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f10668Oo0o0Oo0o0 = new Metadata(m8932Oo0OoOo0Oo(this.f10662OOOoOOOo.f10335O0OOoO0OOo), arrayList);
            }
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final boolean m8936OoO0OoO0(long j) {
        boolean z;
        Metadata metadata = this.f10668Oo0o0Oo0o0;
        if (metadata == null || (!this.f10663OOo0OOo0 && metadata.f10573O000oO000o > m8932Oo0OoOo0Oo(j))) {
            z = false;
        } else {
            m8933Oo0o0Oo0o0(this.f10668Oo0o0Oo0o0);
            this.f10668Oo0o0Oo0o0 = null;
            z = true;
        }
        if (this.f10665Oo00oOo00o && this.f10668Oo0o0Oo0o0 == null) {
            this.f10666Oo0OOOo0OO = true;
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o, com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m8934Oo0oOOo0oO((Metadata) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isEnded() {
        return this.f10666Oo0OOOo0OO;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    /* renamed from: oOooOęoOooOၑę */
    public int mo1781oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) {
        if (this.f10659O0oo0O0oo0.mo1527oOooOoOooO(c4857o0o0o0o0)) {
            return InterfaceC4922ooOo0ooOo0.create(c4857o0o0o0o0.f10941Ooo0OOoo0O == 0 ? 4 : 2);
        }
        return InterfaceC4922ooOo0ooOo0.create(0);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public void render(long j, long j2) {
        boolean zM8936OoO0OoO0 = true;
        while (zM8936OoO0OoO0) {
            m8935OoO0oOoO0o();
            zM8936OoO0OoO0 = m8936OoO0OoO0(j);
        }
    }

    public oOooOoOooO(oOOoooOOoo oooooooooo, Looper looper, InterfaceC1088oOooooOooo interfaceC1088oOooooOooo) {
        this(oooooooooo, looper, interfaceC1088oOooooOooo, false);
    }

    public oOooOoOooO(oOOoooOOoo oooooooooo, Looper looper, InterfaceC1088oOooooOooo interfaceC1088oOooooOooo, boolean z) {
        super(5);
        this.f10661O0ooO0oo = (oOOoooOOoo) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo);
        this.f10660O0oooO0ooo = looper == null ? null : AbstractC6462OooOoOooOo.m17599OOOoOOOo(looper, this);
        this.f10659O0oo0O0oo0 = (InterfaceC1088oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC1088oOooooOooo);
        this.f10663OOo0OOo0 = z;
        this.f10662OOOoOOOo = new oOoOoOoO();
        this.f10669Oo0oOOo0oO = -9223372036854775807L;
    }
}
