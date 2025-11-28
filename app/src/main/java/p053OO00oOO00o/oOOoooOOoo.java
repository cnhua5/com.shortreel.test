package p053OO00oOO00o;

import androidx.media3.extractor.avi.AviExtractor;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO00oȱOO00oԀȱ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo implements InterfaceC1032oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f1353O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f1354O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f1355oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f1356oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f1357oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1358oOooooOooo;

    public oOOoooOOoo(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f1357oOooOoOooO = i;
        this.f1358oOooooOooo = i2;
        this.f1356oOoOoOoO = i3;
        this.f1355oOOoooOOoo = i4;
        this.f1353O000oO000o = i5;
        this.f1354O00ooO00oo = i6;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOOoooOOoo m1132oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(12);
        int iM17502OOo0OOo02 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        int iM17502OOo0OOo03 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        int iM17502OOo0OOo04 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        int iM17502OOo0OOo05 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        int iM17502OOo0OOo06 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(8);
        return new oOOoooOOoo(iM17502OOo0OOo0, iM17502OOo0OOo02, iM17502OOo0OOo03, iM17502OOo0OOo04, iM17502OOo0OOo05, iM17502OOo0OOo06);
    }

    @Override // p053OO00oOO00o.InterfaceC1032oOooOoOooO
    public int getType() {
        return AviExtractor.FOURCC_strh;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long m1133oOooOoOooO() {
        return AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(this.f1353O000oO000o, this.f1356oOoOoOoO * 1000000, this.f1355oOOoooOOoo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m1134oOooooOooo() {
        int i = this.f1357oOooOoOooO;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f1357oOooOoOooO));
        return -1;
    }
}
