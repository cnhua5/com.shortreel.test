package p053OO00oOO00o;

import androidx.media3.extractor.avi.AviExtractor;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO00oȱOO00oԀȱ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO implements InterfaceC1032oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f1359oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f1360oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f1361oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1362oOooooOooo;

    public oOoOoOoO(int i, int i2, int i3, int i4) {
        this.f1361oOooOoOooO = i;
        this.f1362oOooooOooo = i2;
        this.f1360oOoOoOoO = i3;
        this.f1359oOOoooOOoo = i4;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOoOoOoO m1135oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(8);
        int iM17502OOo0OOo02 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        int iM17502OOo0OOo03 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        int iM17502OOo0OOo04 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(12);
        return new oOoOoOoO(iM17502OOo0OOo0, iM17502OOo0OOo02, iM17502OOo0OOo03, iM17502OOo0OOo04);
    }

    @Override // p053OO00oOO00o.InterfaceC1032oOooOoOooO
    public int getType() {
        return AviExtractor.FOURCC_avih;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m1136oOooOoOooO() {
        return (this.f1362oOooooOooo & 16) == 16;
    }
}
