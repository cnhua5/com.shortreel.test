package p093OOooOOoo;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;
import p071OOOOOOOO.O000oO000o;
import p071OOOOOOOO.oOoOoOoO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Oo0o0Oo0o0;
import p232o0ooo0oo.Ooo00Ooo00;

/* renamed from: OOooɅOOooӒɅ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Ooo00Ooo00 f2631oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f2632oOooOoOooO = new C6454Oo0oOOo0oO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Oo0o0Oo0o0 f2633oOooooOooo = new Oo0o0Oo0o0();

    @Override // p071OOOOOOOO.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ */
    public Metadata mo1513oOooooOooo(oOoOoOoO oooooooo, ByteBuffer byteBuffer) {
        Ooo00Ooo00 ooo00Ooo00 = this.f2631oOoOoOoO;
        if (ooo00Ooo00 == null || oooooooo.f2086O0o0OO0o0O != ooo00Ooo00.m17574O000oO000o()) {
            Ooo00Ooo00 ooo00Ooo002 = new Ooo00Ooo00(oooooooo.f10335O0OOoO0OOo);
            this.f2631oOoOoOoO = ooo00Ooo002;
            ooo00Ooo002.m17578oOooOoOooO(oooooooo.f10335O0OOoO0OOo - oooooooo.f2086O0o0OO0o0O);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f2632oOooOoOooO.m17525o000Oo000O(bArrArray, iLimit);
        this.f2633oOooooOooo.m17477O0oOOO0oOO(bArrArray, iLimit);
        this.f2633oOooooOooo.m17481O0ooO0oo(39);
        long jM17470O0OOoO0OOo = (this.f2633oOooooOooo.m17470O0OOoO0OOo(1) << 32) | this.f2633oOooooOooo.m17470O0OOoO0OOo(32);
        this.f2633oOooooOooo.m17481O0ooO0oo(20);
        int iM17470O0OOoO0OOo = this.f2633oOooooOooo.m17470O0OOoO0OOo(12);
        int iM17470O0OOoO0OOo2 = this.f2633oOooooOooo.m17470O0OOoO0OOo(8);
        this.f2632oOooOoOooO.m17530o00Oo00O(14);
        Metadata.Entry entryM8961oOooOoOooO = iM17470O0OOoO0OOo2 != 0 ? iM17470O0OOoO0OOo2 != 255 ? iM17470O0OOoO0OOo2 != 4 ? iM17470O0OOoO0OOo2 != 5 ? iM17470O0OOoO0OOo2 != 6 ? null : TimeSignalCommand.m8961oOooOoOooO(this.f2632oOooOoOooO, jM17470O0OOoO0OOo, this.f2631oOoOoOoO) : SpliceInsertCommand.m8940oOooOoOooO(this.f2632oOooOoOooO, jM17470O0OOoO0OOo, this.f2631oOoOoOoO) : SpliceScheduleCommand.m8947oOooOoOooO(this.f2632oOooOoOooO) : PrivateCommand.m8937oOooOoOooO(this.f2632oOooOoOooO, iM17470O0OOoO0OOo, jM17470O0OOoO0OOo) : new SpliceNullCommand();
        return entryM8961oOooOoOooO == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(entryM8961oOooOoOooO);
    }
}
