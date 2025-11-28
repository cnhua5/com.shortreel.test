package p059OO0o0OO0o0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.O0o00O0o00;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO0o0ȵOO0o0ڰȵ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1041oOooOoOooO implements O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1467O000oO000o;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public MotionPhotoMetadata f1469O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public InterfaceC1313O0o0OO0o0O f1470O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public oOoOoOoO f1471O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public p092OOooOOoo.O0o00O0o00 f1472O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f1473oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f1474oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f1476oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1475oOooOoOooO = new C6454Oo0oOOo0oO(6);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f1468O00ooO00oo = -1;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static MotionPhotoMetadata m1194O00ooO00oo(String str, long j) {
        C1042oOooooOooo c1042oOooooOoooM1190oOooOoOooO;
        if (j == -1 || (c1042oOooooOoooM1190oOooOoOooO = O000oO000o.m1190oOooOoOooO(str)) == null) {
            return null;
        }
        return c1042oOooooOoooM1190oOooOoOooO.m1204oOooOoOooO(j);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m1195O000oO000o() {
        m1196O0O0oO0O0o(new Metadata.Entry[0]);
        ((InterfaceC1314O0o0oO0o0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1476oOooooOooo)).endTracks();
        this.f1476oOooooOooo.mo1193oOooooOooo(new Oo0o0Oo0o0.C1322oOooooOooo(-9223372036854775807L));
        this.f1474oOoOoOoO = 6;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m1196O0O0oO0O0o(Metadata.Entry... entryArr) {
        ((InterfaceC1314O0o0oO0o0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1476oOooooOooo)).track(1024, 4).mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9248Oooo0Oooo0("image/jpeg").m9261o00ooo00oo(new Metadata(entryArr)).m9242OoOoOOoOoO());
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m1197O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        this.f1475oOooOoOooO.m17524o0000o0000(2);
        interfaceC1313O0o0OO0o0O.peekFully(this.f1475oOooOoOooO.m17486O000oO000o(), 0, 2);
        return this.f1475oOooOoOooO.m17523OoooOooo();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m1198O0Oo0O0Oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        this.f1475oOooOoOooO.m17524o0000o0000(2);
        interfaceC1313O0o0OO0o0O.readFully(this.f1475oOooOoOooO.m17486O000oO000o(), 0, 2);
        int iM17523OoooOooo = this.f1475oOooOoOooO.m17523OoooOooo();
        this.f1473oOOoooOOoo = iM17523OoooOooo;
        if (iM17523OoooOooo == 65498) {
            if (this.f1468O00ooO00oo != -1) {
                this.f1474oOoOoOoO = 4;
                return;
            } else {
                m1195O000oO000o();
                return;
            }
        }
        if ((iM17523OoooOooo < 65488 || iM17523OoooOooo > 65497) && iM17523OoooOooo != 65281) {
            this.f1474oOoOoOoO = 1;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m1199O0OooO0Ooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        String strM17511OoO0OoO0;
        if (this.f1473oOOoooOOoo == 65505) {
            C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(this.f1467O000oO000o);
            interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, this.f1467O000oO000o);
            if (this.f1469O0O0oO0O0o == null && "http://ns.adobe.com/xap/1.0/".equals(c6454Oo0oOOo0oO.m17511OoO0OoO0()) && (strM17511OoO0OoO0 = c6454Oo0oOOo0oO.m17511OoO0OoO0()) != null) {
                MotionPhotoMetadata motionPhotoMetadataM1194O00ooO00oo = m1194O00ooO00oo(strM17511OoO0OoO0, interfaceC1313O0o0OO0o0O.getLength());
                this.f1469O0O0oO0O0o = motionPhotoMetadataM1194O00ooO00oo;
                if (motionPhotoMetadataM1194O00ooO00oo != null) {
                    this.f1468O00ooO00oo = motionPhotoMetadataM1194O00ooO00oo.f10649O0O0oO0O0o;
                }
            }
        } else {
            interfaceC1313O0o0OO0o0O.skipFully(this.f1467O000oO000o);
        }
        this.f1474oOoOoOoO = 0;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m1200O0o00O0o00(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        this.f1475oOooOoOooO.m17524o0000o0000(2);
        interfaceC1313O0o0OO0o0O.readFully(this.f1475oOooOoOooO.m17486O000oO000o(), 0, 2);
        this.f1467O000oO000o = this.f1475oOooOoOooO.m17523OoooOooo() - 2;
        this.f1474oOoOoOoO = 2;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m1201O0o0OO0o0O(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        if (!interfaceC1313O0o0OO0o0O.peekFully(this.f1475oOooOoOooO.m17486O000oO000o(), 0, 1, true)) {
            m1195O000oO000o();
            return;
        }
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        if (this.f1472O0OooO0Ooo == null) {
            this.f1472O0OooO0Ooo = new p092OOooOOoo.O0o00O0o00();
        }
        oOoOoOoO oooooooo = new oOoOoOoO(interfaceC1313O0o0OO0o0O, this.f1468O00ooO00oo);
        this.f1471O0Oo0O0Oo0 = oooooooo;
        if (!this.f1472O0OooO0Ooo.mo958oOooooOooo(oooooooo)) {
            m1195O000oO000o();
        } else {
            this.f1472O0OooO0Ooo.mo957oOooOoOooO(new oOOoooOOoo(this.f1468O00ooO00oo, (InterfaceC1314O0o0oO0o0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1476oOooooOooo)));
            m1202O0o0oO0o0o();
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m1202O0o0oO0o0o() {
        m1196O0O0oO0O0o((Metadata.Entry) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1469O0O0oO0O0o));
        this.f1474oOoOoOoO = 5;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m1203oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        this.f1475oOooOoOooO.m17524o0000o0000(2);
        interfaceC1313O0o0OO0o0O.peekFully(this.f1475oOooOoOooO.m17486O000oO000o(), 0, 2);
        interfaceC1313O0o0OO0o0O.advancePeekPosition(this.f1475oOooOoOooO.m17523OoooOooo() - 2);
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        int i = this.f1474oOoOoOoO;
        if (i == 0) {
            m1198O0Oo0O0Oo0(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i == 1) {
            m1200O0o00O0o00(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i == 2) {
            m1199O0OooO0Ooo(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i == 4) {
            long position = interfaceC1313O0o0OO0o0O.getPosition();
            long j = this.f1468O00ooO00oo;
            if (position != j) {
                c1321Oo0OoOo0Oo.f4095oOooOoOooO = j;
                return 1;
            }
            m1201O0o0OO0o0O(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i != 5) {
            if (i == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f1471O0Oo0O0Oo0 == null || interfaceC1313O0o0OO0o0O != this.f1470O0OOoO0OOo) {
            this.f1470O0OOoO0OOo = interfaceC1313O0o0OO0o0O;
            this.f1471O0Oo0O0Oo0 = new oOoOoOoO(interfaceC1313O0o0OO0o0O, this.f1468O00ooO00oo);
        }
        int iMo956oOoOoOoO = ((p092OOooOOoo.O0o00O0o00) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1472O0OooO0Ooo)).mo956oOoOoOoO(this.f1471O0Oo0O0Oo0, c1321Oo0OoOo0Oo);
        if (iMo956oOoOoOoO == 1) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO += this.f1468O00ooO00oo;
        }
        return iMo956oOoOoOoO;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f1476oOooooOooo = interfaceC1314O0o0oO0o0o;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo958oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        if (m1197O0OOoO0OOo(interfaceC1313O0o0OO0o0O) != 65496) {
            return false;
        }
        int iM1197O0OOoO0OOo = m1197O0OOoO0OOo(interfaceC1313O0o0OO0o0O);
        this.f1473oOOoooOOoo = iM1197O0OOoO0OOo;
        if (iM1197O0OOoO0OOo == 65504) {
            m1203oOOoooOOoo(interfaceC1313O0o0OO0o0O);
            this.f1473oOOoooOOoo = m1197O0OOoO0OOo(interfaceC1313O0o0OO0o0O);
        }
        if (this.f1473oOOoooOOoo != 65505) {
            return false;
        }
        interfaceC1313O0o0OO0o0O.advancePeekPosition(2);
        this.f1475oOooOoOooO.m17524o0000o0000(6);
        interfaceC1313O0o0OO0o0O.peekFully(this.f1475oOooOoOooO.m17486O000oO000o(), 0, 6);
        return this.f1475oOooOoOooO.m17517Ooo0OOoo0O() == 1165519206 && this.f1475oOooOoOooO.m17523OoooOooo() == 0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
        p092OOooOOoo.O0o00O0o00 o0o00O0o00 = this.f1472O0OooO0Ooo;
        if (o0o00O0o00 != null) {
            o0o00O0o00.release();
        }
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        if (j == 0) {
            this.f1474oOoOoOoO = 0;
            this.f1472O0OooO0Ooo = null;
        } else if (this.f1474oOoOoOoO == 5) {
            ((p092OOooOOoo.O0o00O0o00) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1472O0OooO0Ooo)).seek(j, j2);
        }
    }
}
