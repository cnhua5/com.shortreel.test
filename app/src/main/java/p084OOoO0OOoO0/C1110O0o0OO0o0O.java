package p084OOoO0OOoO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.primitives.O00ooO00oo;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.O0o00O0o00;
import p140OoOoOoOo.Oo0OOOo0OO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOoO0ɊOOoO0ͼɊ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1110O0o0OO0o0O implements O0o00O0o00 {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f2261O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f2262O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f2263O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C4857o0o0o0o0 f2266oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1109O0OooO0Ooo f2268oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo f2269oOooooOooo = new oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f2267oOoOoOoO = new C6454Oo0oOOo0oO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final List f2259O000oO000o = new ArrayList();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final List f2260O00ooO00oo = new ArrayList();

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f2264O0OooO0Ooo = 0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f2265O0o00O0o00 = -9223372036854775807L;

    public C1110O0o0OO0o0O(InterfaceC1109O0OooO0Ooo interfaceC1109O0OooO0Ooo, C4857o0o0o0o0 c4857o0o0o0o0) {
        this.f2268oOooOoOooO = interfaceC1109O0OooO0Ooo;
        this.f2266oOOoooOOoo = c4857o0o0o0o0.m9209oOooooOooo().m9266o0OOoo0OOo("text/x-exoplayer-cues").m9246Ooo0oOoo0o(c4857o0o0o0o0.f10920O0oOOO0oOO).m9242OoOoOOoOoO();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m1761O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        int iM17534oOooooOooo = this.f2267oOoOoOoO.m17534oOooooOooo();
        int i = this.f2263O0Oo0O0Oo0;
        if (iM17534oOooooOooo == i) {
            this.f2267oOoOoOoO.m17532oOoOoOoO(i + 1024);
        }
        int i2 = interfaceC1313O0o0OO0o0O.read(this.f2267oOoOoOoO.m17486O000oO000o(), this.f2263O0Oo0O0Oo0, this.f2267oOoOoOoO.m17534oOooooOooo() - this.f2263O0Oo0O0Oo0);
        if (i2 != -1) {
            this.f2263O0Oo0O0Oo0 += i2;
        }
        long length = interfaceC1313O0o0OO0o0O.getLength();
        return (length != -1 && ((long) this.f2263O0Oo0O0Oo0) == length) || i2 == -1;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean m1762O00ooO00oo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        return interfaceC1313O0o0OO0o0O.skip((interfaceC1313O0o0OO0o0O.getLength() > (-1L) ? 1 : (interfaceC1313O0o0OO0o0O.getLength() == (-1L) ? 0 : -1)) != 0 ? O00ooO00oo.m11168O000oO000o(interfaceC1313O0o0OO0o0O.getLength()) : 1024) == -1;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m1763O0O0oO0O0o() {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f2262O0OOoO0OOo);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f2259O000oO000o.size() == this.f2260O00ooO00oo.size());
        long j = this.f2265O0o00O0o00;
        for (int iM17585O00ooO00oo = j == -9223372036854775807L ? 0 : AbstractC6462OooOoOooOo.m17585O00ooO00oo(this.f2259O000oO000o, Long.valueOf(j), true, true); iM17585O00ooO00oo < this.f2260O00ooO00oo.size(); iM17585O00ooO00oo++) {
            C6454Oo0oOOo0oO c6454Oo0oOOo0oO = (C6454Oo0oOOo0oO) this.f2260O00ooO00oo.get(iM17585O00ooO00oo);
            c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
            int length = c6454Oo0oOOo0oO.m17486O000oO000o().length;
            this.f2262O0OOoO0OOo.m3445oOooOoOooO(c6454Oo0oOOo0oO, length);
            this.f2262O0OOoO0OOo.mo3390oOOoooOOoo(((Long) this.f2259O000oO000o.get(iM17585O00ooO00oo)).longValue(), 1, length, 0, null);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m1764oOOoooOOoo() throws InterruptedException, ParserException, InterruptedIOException {
        try {
            C1111O0o0oO0o0o c1111O0o0oO0o0o = (C1111O0o0oO0o0o) this.f2268oOooOoOooO.dequeueInputBuffer();
            while (c1111O0o0oO0o0o == null) {
                Thread.sleep(5L);
                c1111O0o0oO0o0o = (C1111O0o0oO0o0o) this.f2268oOooOoOooO.dequeueInputBuffer();
            }
            c1111O0o0oO0o0o.m8568O0o0oO0o0o(this.f2263O0Oo0O0Oo0);
            c1111O0o0oO0o0o.f10333O00ooO00oo.put(this.f2267oOoOoOoO.m17486O000oO000o(), 0, this.f2263O0Oo0O0Oo0);
            c1111O0o0oO0o0o.f10333O00ooO00oo.limit(this.f2263O0Oo0O0Oo0);
            this.f2268oOooOoOooO.queueInputBuffer(c1111O0o0oO0o0o);
            AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0 = (AbstractC1112O0oO0O0oO0) this.f2268oOooOoOooO.dequeueOutputBuffer();
            while (abstractC1112O0oO0O0oO0 == null) {
                Thread.sleep(5L);
                abstractC1112O0oO0O0oO0 = (AbstractC1112O0oO0O0oO0) this.f2268oOooOoOooO.dequeueOutputBuffer();
            }
            for (int i = 0; i < abstractC1112O0oO0O0oO0.getEventTimeCount(); i++) {
                byte[] bArrM1782oOooOoOooO = this.f2269oOooooOooo.m1782oOooOoOooO(abstractC1112O0oO0O0oO0.getCues(abstractC1112O0oO0O0oO0.getEventTime(i)));
                this.f2259O000oO000o.add(Long.valueOf(abstractC1112O0oO0O0oO0.getEventTime(i)));
                this.f2260O00ooO00oo.add(new C6454Oo0oOOo0oO(bArrM1782oOooOoOooO));
            }
            abstractC1112O0oO0O0oO0.mo787O0o0OO0o0O();
        } catch (SubtitleDecoderException e) {
            throw ParserException.m8356oOooOoOooO("SubtitleDecoder failed.", e);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) throws InterruptedException, ParserException, InterruptedIOException {
        int i = this.f2264O0OooO0Ooo;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o((i == 0 || i == 5) ? false : true);
        if (this.f2264O0OooO0Ooo == 1) {
            this.f2267oOoOoOoO.m17524o0000o0000(interfaceC1313O0o0OO0o0O.getLength() != -1 ? O00ooO00oo.m11168O000oO000o(interfaceC1313O0o0OO0o0O.getLength()) : 1024);
            this.f2263O0Oo0O0Oo0 = 0;
            this.f2264O0OooO0Ooo = 2;
        }
        if (this.f2264O0OooO0Ooo == 2 && m1761O000oO000o(interfaceC1313O0o0OO0o0O)) {
            m1764oOOoooOOoo();
            m1763O0O0oO0O0o();
            this.f2264O0OooO0Ooo = 4;
        }
        if (this.f2264O0OooO0Ooo == 3 && m1762O00ooO00oo(interfaceC1313O0o0OO0o0O)) {
            m1763O0O0oO0O0o();
            this.f2264O0OooO0Ooo = 4;
        }
        return this.f2264O0OooO0Ooo == 4 ? -1 : 0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f2264O0OooO0Ooo == 0);
        this.f2261O0O0oO0O0o = interfaceC1314O0o0oO0o0o;
        this.f2262O0OOoO0OOo = interfaceC1314O0o0oO0o0o.track(0, 3);
        this.f2261O0O0oO0O0o.endTracks();
        this.f2261O0O0oO0O0o.mo1193oOooooOooo(new Oo0OOOo0OO(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f2262O0OOoO0OOo.mo3391oOoOoOoO(this.f2266oOOoooOOoo);
        this.f2264O0OooO0Ooo = 1;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo958oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        return true;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
        if (this.f2264O0OooO0Ooo == 5) {
            return;
        }
        this.f2268oOooOoOooO.release();
        this.f2264O0OooO0Ooo = 5;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        int i = this.f2264O0OooO0Ooo;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o((i == 0 || i == 5) ? false : true);
        this.f2265O0o00O0o00 = j2;
        if (this.f2264O0OooO0Ooo == 2) {
            this.f2264O0OooO0Ooo = 1;
        }
        if (this.f2264O0OooO0Ooo == 4) {
            this.f2264O0OooO0Ooo = 3;
        }
    }
}
