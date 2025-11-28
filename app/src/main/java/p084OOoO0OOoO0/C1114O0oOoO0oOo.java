package p084OOoO0OOoO0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.O0OOoO0OOo;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.collect.Oo00oOo00o;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: OOoO0ɊOOoO0ͼɊ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1114O0oOoO0oOo extends O0OOoO0OOo implements Handler.Callback {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final Handler f2273O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final O0o00O0o00 f2274O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final InterfaceC1113O0oOOO0oOO f2275O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final C4856o0o0Oo0o0O f2276OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public boolean f2277OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public boolean f2278OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean f2279Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public int f2280Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public C4857o0o0o0o0 f2281Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public InterfaceC1109O0OooO0Ooo f2282Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public C1111O0o0oO0o0o f2283Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public int f2284OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public AbstractC1112O0oO0O0oO0 f2285OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public AbstractC1112O0oO0O0oO0 f2286OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public long f2287OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public long f2288OoOoOOoOoO;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public long f2289OoOoOoOo;

    public C1114O0oOoO0oOo(InterfaceC1113O0oOOO0oOO interfaceC1113O0oOOO0oOO, Looper looper) {
        this(interfaceC1113O0oOOO0oOO, looper, O0o00O0o00.f2258oOooOoOooO);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    private long m1766Oo0oOOo0oO(long j) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(j != -9223372036854775807L);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f2289OoOoOoOo != -9223372036854775807L);
        return j - this.f2289OoOoOoOo;
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void mo1767O0oO0O0oO0() {
        this.f2281Oo0OoOo0Oo = null;
        this.f2287OoOO0OoOO0 = -9223372036854775807L;
        m1770Oo0OOOo0OO();
        this.f2289OoOoOoOo = -9223372036854775807L;
        this.f2288OoOoOOoOoO = -9223372036854775807L;
        m1779OoOoOoOo();
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void mo1768O0oOoO0oOo(long j, boolean z) {
        this.f2288OoOoOOoOoO = j;
        m1770Oo0OOOo0OO();
        this.f2277OOo0OOo0 = false;
        this.f2278OOoOOOoO = false;
        this.f2287OoOO0OoOO0 = -9223372036854775807L;
        if (this.f2280Oo0OOOo0OO != 0) {
            m1777OoOoOOoOoO();
        } else {
            m1776OoOO0OoOO0();
            ((InterfaceC1109O0OooO0Ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2282Oo0o0Oo0o0)).flush();
        }
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void mo1769OOOoOOOo(C4857o0o0o0o0[] c4857o0o0o0o0Arr, long j, long j2) {
        this.f2289OoOoOoOo = j2;
        this.f2281Oo0OoOo0Oo = c4857o0o0o0o0Arr[0];
        if (this.f2282Oo0o0Oo0o0 != null) {
            this.f2280Oo0OOOo0OO = 1;
        } else {
            m1774OoO0oOoO0o();
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m1770Oo0OOOo0OO() {
        m1780Ooo00Ooo00(new O00ooO00oo(Oo00oOo00o.m10882O0oooO0ooo(), m1766Oo0oOOo0oO(this.f2288OoOoOOoOoO)));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final long m1771Oo0OoOo0Oo(long j) {
        int nextEventTimeIndex = this.f2286OoO0OoO0.getNextEventTimeIndex(j);
        if (nextEventTimeIndex == 0 || this.f2286OoO0OoO0.getEventTimeCount() == 0) {
            return this.f2286OoO0OoO0.f992O000oO000o;
        }
        if (nextEventTimeIndex != -1) {
            return this.f2286OoO0OoO0.getEventTime(nextEventTimeIndex - 1);
        }
        return this.f2286OoO0OoO0.getEventTime(r2.getEventTimeCount() - 1);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final long m1772Oo0o0Oo0o0() {
        if (this.f2284OoO0OOoO0O == -1) {
            return Long.MAX_VALUE;
        }
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2286OoO0OoO0);
        if (this.f2284OoO0OOoO0O >= this.f2286OoO0OoO0.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f2286OoO0OoO0.getEventTime(this.f2284OoO0OOoO0O);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final void m1773OoO0OOoO0O(O00ooO00oo o00ooO00oo) {
        this.f2275O0ooO0oo.onCues(o00ooO00oo.f2247oOOoooOOoo);
        this.f2275O0ooO0oo.onCues(o00ooO00oo);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m1774OoO0oOoO0o() {
        this.f2279Oo00oOo00o = true;
        this.f2282Oo0o0Oo0o0 = this.f2274O0oooO0ooo.mo1760oOooooOooo((C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2281Oo0OoOo0Oo));
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m1775OoO0OoO0(SubtitleDecoderException subtitleDecoderException) {
        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f2281Oo0OoOo0Oo, subtitleDecoderException);
        m1770Oo0OOOo0OO();
        m1777OoOoOOoOoO();
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m1776OoOO0OoOO0() {
        this.f2283Oo0oOOo0oO = null;
        this.f2284OoO0OOoO0O = -1;
        AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0 = this.f2286OoO0OoO0;
        if (abstractC1112O0oO0O0oO0 != null) {
            abstractC1112O0oO0O0oO0.mo787O0o0OO0o0O();
            this.f2286OoO0OoO0 = null;
        }
        AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO02 = this.f2285OoO0oOoO0o;
        if (abstractC1112O0oO0O0oO02 != null) {
            abstractC1112O0oO0O0oO02.mo787O0o0OO0o0O();
            this.f2285OoO0oOoO0o = null;
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final void m1777OoOoOOoOoO() {
        m1779OoOoOoOo();
        m1774OoO0oOoO0o();
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public void m1778OoOooOoOoo(long j) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(isCurrentStreamFinal());
        this.f2287OoOO0OoOO0 = j;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m1779OoOoOoOo() {
        m1776OoOO0OoOO0();
        ((InterfaceC1109O0OooO0Ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2282Oo0o0Oo0o0)).release();
        this.f2282Oo0o0Oo0o0 = null;
        this.f2280Oo0OOOo0OO = 0;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final void m1780Ooo00Ooo00(O00ooO00oo o00ooO00oo) {
        Handler handler = this.f2273O0oo0O0oo0;
        if (handler != null) {
            handler.obtainMessage(0, o00ooO00oo).sendToTarget();
        } else {
            m1773OoO0OOoO0O(o00ooO00oo);
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o, com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m1773OoO0OOoO0O((O00ooO00oo) message.obj);
        return true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isEnded() {
        return this.f2278OOoOOOoO;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int mo1781oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) {
        if (this.f2274O0oooO0ooo.mo1759oOooOoOooO(c4857o0o0o0o0)) {
            return InterfaceC4922ooOo0ooOo0.create(c4857o0o0o0o0.f10941Ooo0OOoo0O == 0 ? 4 : 2);
        }
        return OOo0OOo0.m17430O0OooO0Ooo(c4857o0o0o0o0.f10920O0oOOO0oOO) ? InterfaceC4922ooOo0ooOo0.create(1) : InterfaceC4922ooOo0ooOo0.create(0);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public void render(long j, long j2) {
        boolean z;
        this.f2288OoOoOOoOoO = j;
        if (isCurrentStreamFinal()) {
            long j3 = this.f2287OoOO0OoOO0;
            if (j3 != -9223372036854775807L && j >= j3) {
                m1776OoOO0OoOO0();
                this.f2278OOoOOOoO = true;
            }
        }
        if (this.f2278OOoOOOoO) {
            return;
        }
        if (this.f2285OoO0oOoO0o == null) {
            ((InterfaceC1109O0OooO0Ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2282Oo0o0Oo0o0)).setPositionUs(j);
            try {
                this.f2285OoO0oOoO0o = (AbstractC1112O0oO0O0oO0) ((InterfaceC1109O0OooO0Ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2282Oo0o0Oo0o0)).dequeueOutputBuffer();
            } catch (SubtitleDecoderException e) {
                m1775OoO0OoO0(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f2286OoO0OoO0 != null) {
            long jM1772Oo0o0Oo0o0 = m1772Oo0o0Oo0o0();
            z = false;
            while (jM1772Oo0o0Oo0o0 <= j) {
                this.f2284OoO0OOoO0O++;
                jM1772Oo0o0Oo0o0 = m1772Oo0o0Oo0o0();
                z = true;
            }
        } else {
            z = false;
        }
        AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0 = this.f2285OoO0oOoO0o;
        if (abstractC1112O0oO0O0oO0 != null) {
            if (abstractC1112O0oO0O0oO0.m813O0O0oO0O0o()) {
                if (!z && m1772Oo0o0Oo0o0() == Long.MAX_VALUE) {
                    if (this.f2280Oo0OOOo0OO == 2) {
                        m1777OoOoOOoOoO();
                    } else {
                        m1776OoOO0OoOO0();
                        this.f2278OOoOOOoO = true;
                    }
                }
            } else if (abstractC1112O0oO0O0oO0.f992O000oO000o <= j) {
                AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO02 = this.f2286OoO0OoO0;
                if (abstractC1112O0oO0O0oO02 != null) {
                    abstractC1112O0oO0O0oO02.mo787O0o0OO0o0O();
                }
                this.f2284OoO0OOoO0O = abstractC1112O0oO0O0oO0.getNextEventTimeIndex(j);
                this.f2286OoO0OoO0 = abstractC1112O0oO0O0oO0;
                this.f2285OoO0oOoO0o = null;
                z = true;
            }
        }
        if (z) {
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2286OoO0OoO0);
            m1780Ooo00Ooo00(new O00ooO00oo(this.f2286OoO0OoO0.getCues(j), m1766Oo0oOOo0oO(m1771Oo0OoOo0Oo(j))));
        }
        if (this.f2280Oo0OOOo0OO == 2) {
            return;
        }
        while (!this.f2277OOo0OOo0) {
            try {
                C1111O0o0oO0o0o c1111O0o0oO0o0o = this.f2283Oo0oOOo0oO;
                if (c1111O0o0oO0o0o == null) {
                    c1111O0o0oO0o0o = (C1111O0o0oO0o0o) ((InterfaceC1109O0OooO0Ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2282Oo0o0Oo0o0)).dequeueInputBuffer();
                    if (c1111O0o0oO0o0o == null) {
                        return;
                    } else {
                        this.f2283Oo0oOOo0oO = c1111O0o0oO0o0o;
                    }
                }
                if (this.f2280Oo0OOOo0OO == 1) {
                    c1111O0o0oO0o0o.m817O0o00O0o00(4);
                    ((InterfaceC1109O0OooO0Ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2282Oo0o0Oo0o0)).queueInputBuffer(c1111O0o0oO0o0o);
                    this.f2283Oo0oOOo0oO = null;
                    this.f2280Oo0OOOo0OO = 2;
                    return;
                }
                int iM8290OOo0OOo0 = m8290OOo0OOo0(this.f2276OOOoOOOo, c1111O0o0oO0o0o, 0);
                if (iM8290OOo0OOo0 == -4) {
                    if (c1111O0o0oO0o0o.m813O0O0oO0O0o()) {
                        this.f2277OOo0OOo0 = true;
                        this.f2279Oo00oOo00o = false;
                    } else {
                        C4857o0o0o0o0 c4857o0o0o0o0 = this.f2276OOOoOOOo.f10875oOooooOooo;
                        if (c4857o0o0o0o0 == null) {
                            return;
                        }
                        c1111O0o0oO0o0o.f2270O0o0OO0o0O = c4857o0o0o0o0.f10923O0oooO0ooo;
                        c1111O0o0oO0o0o.m8569O0oO0O0oO0();
                        this.f2279Oo00oOo00o &= !c1111O0o0oO0o0o.m815O0Oo0O0Oo0();
                    }
                    if (!this.f2279Oo00oOo00o) {
                        ((InterfaceC1109O0OooO0Ooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2282Oo0o0Oo0o0)).queueInputBuffer(c1111O0o0oO0o0o);
                        this.f2283Oo0oOOo0oO = null;
                    }
                } else if (iM8290OOo0OOo0 == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                m1775OoO0OoO0(e2);
                return;
            }
        }
    }

    public C1114O0oOoO0oOo(InterfaceC1113O0oOOO0oOO interfaceC1113O0oOOO0oOO, Looper looper, O0o00O0o00 o0o00O0o00) {
        super(3);
        this.f2275O0ooO0oo = (InterfaceC1113O0oOOO0oOO) AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC1113O0oOOO0oOO);
        this.f2273O0oo0O0oo0 = looper == null ? null : AbstractC6462OooOoOooOo.m17599OOOoOOOo(looper, this);
        this.f2274O0oooO0ooo = o0o00O0o00;
        this.f2276OOOoOOOo = new C4856o0o0Oo0o0O();
        this.f2287OoOO0OoOO0 = -9223372036854775807L;
        this.f2289OoOoOoOo = -9223372036854775807L;
        this.f2288OoOoOOoOoO = -9223372036854775807L;
    }
}
