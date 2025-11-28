package p127OoO0oOoO0o;

import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.File;
import java.util.List;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O000oO000o;
import p127OoO0oOoO0o.O00ooO00oo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p181o00Ooo00Oo.AbstractC6166oOooooOooo;

/* renamed from: OoO0oƋOoO0oǯƋ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1250OOoOOOoO implements O00ooO00oo, oOOoooOOoo.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0O0oO0O0o f3632O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f3633O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f3634O0O0oO0O0o = -1;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public O000oO000o f3635O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public List f3636O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f3637O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public volatile InterfaceC1288O0oO0O0oO0.oOooOoOooO f3638O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public File f3639O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public Oo00oOo00o f3640O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O00ooO00oo.oOooOoOooO f3641oOOoooOOoo;

    public C1250OOoOOOoO(O0O0oO0O0o o0O0oO0O0o, O00ooO00oo.oOooOoOooO oooooooooo) {
        this.f3632O000oO000o = o0O0oO0O0o;
        this.f3641oOOoooOOoo = oooooooooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    private boolean m3039oOooOoOooO() {
        return this.f3637O0OooO0Ooo < this.f3636O0Oo0O0Oo0.size();
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo3040O000oO000o(Exception exc) {
        this.f3641oOOoooOOoo.mo2906oOooOoOooO(this.f3640O0o0oO0o0o, exc, this.f3638O0o00O0o00.f3932oOoOoOoO, EnumC1195oOooOoOooO.RESOURCE_DISK_CACHE);
    }

    @Override // p127OoO0oOoO0o.O00ooO00oo
    public void cancel() {
        InterfaceC1288O0oO0O0oO0.oOooOoOooO oooooooooo = this.f3638O0o00O0o00;
        if (oooooooooo != null) {
            oooooooooo.f3932oOoOoOoO.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo.oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo3041oOOoooOOoo(Object obj) {
        this.f3641oOOoooOOoo.mo2904oOOoooOOoo(this.f3635O0OOoO0OOo, obj, this.f3638O0o00O0o00.f3932oOoOoOoO, EnumC1195oOooOoOooO.RESOURCE_DISK_CACHE, this.f3640O0o0oO0o0o);
    }

    @Override // p127OoO0oOoO0o.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo2903oOooooOooo() {
        AbstractC6166oOooooOooo.m16161oOooOoOooO("ResourceCacheGenerator.startNext");
        try {
            List listM2929oOoOoOoO = this.f3632O000oO000o.m2929oOoOoOoO();
            boolean z = false;
            if (listM2929oOoOoOoO.isEmpty()) {
                AbstractC6166oOooooOooo.m16157O000oO000o();
                return false;
            }
            List listM2915O0o0oO0o0o = this.f3632O000oO000o.m2915O0o0oO0o0o();
            if (listM2915O0o0oO0o0o.isEmpty()) {
                if (File.class.equals(this.f3632O000oO000o.m2921O0ooO0oo())) {
                    AbstractC6166oOooooOooo.m16157O000oO000o();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f3632O000oO000o.m2911O0Oo0O0Oo0() + " to " + this.f3632O000oO000o.m2921O0ooO0oo());
            }
            while (true) {
                if (this.f3636O0Oo0O0Oo0 != null && m3039oOooOoOooO()) {
                    this.f3638O0o00O0o00 = null;
                    while (!z && m3039oOooOoOooO()) {
                        List list = this.f3636O0Oo0O0Oo0;
                        int i = this.f3637O0OooO0Ooo;
                        this.f3637O0OooO0Ooo = i + 1;
                        this.f3638O0o00O0o00 = ((InterfaceC1288O0oO0O0oO0) list.get(i)).mo3243oOooOoOooO(this.f3639O0o0OO0o0O, this.f3632O000oO000o.m2922OOOoOOOo(), this.f3632O000oO000o.m2908O00ooO00oo(), this.f3632O000oO000o.m2913O0o00O0o00());
                        if (this.f3638O0o00O0o00 != null && this.f3632O000oO000o.m2923OOo0OOo0(this.f3638O0o00O0o00.f3932oOoOoOoO.mo3068oOooOoOooO())) {
                            this.f3638O0o00O0o00.f3932oOoOoOoO.mo3067oOoOoOoO(this.f3632O000oO000o.m2914O0o0OO0o0O(), this);
                            z = true;
                        }
                    }
                    AbstractC6166oOooooOooo.m16157O000oO000o();
                    return z;
                }
                int i2 = this.f3634O0O0oO0O0o + 1;
                this.f3634O0O0oO0O0o = i2;
                if (i2 >= listM2915O0o0oO0o0o.size()) {
                    int i3 = this.f3633O00ooO00oo + 1;
                    this.f3633O00ooO00oo = i3;
                    if (i3 >= listM2929oOoOoOoO.size()) {
                        AbstractC6166oOooooOooo.m16157O000oO000o();
                        return false;
                    }
                    this.f3634O0O0oO0O0o = 0;
                }
                O000oO000o o000oO000o = (O000oO000o) listM2929oOoOoOoO.get(this.f3633O00ooO00oo);
                Class cls = (Class) listM2915O0o0oO0o0o.get(this.f3634O0O0oO0O0o);
                this.f3640O0o0oO0o0o = new Oo00oOo00o(this.f3632O000oO000o.m2931oOooooOooo(), o000oO000o, this.f3632O000oO000o.m2918O0oOoO0oOo(), this.f3632O000oO000o.m2922OOOoOOOo(), this.f3632O000oO000o.m2908O00ooO00oo(), this.f3632O000oO000o.m2920O0oooO0ooo(cls), cls, this.f3632O000oO000o.m2913O0o00O0o00());
                File fileMo3087oOooooOooo = this.f3632O000oO000o.m2928oOOoooOOoo().mo3087oOooooOooo(this.f3640O0o0oO0o0o);
                this.f3639O0o0OO0o0O = fileMo3087oOooooOooo;
                if (fileMo3087oOooooOooo != null) {
                    this.f3635O0OOoO0OOo = o000oO000o;
                    this.f3636O0Oo0O0Oo0 = this.f3632O000oO000o.m2912O0OooO0Ooo(fileMo3087oOooooOooo);
                    this.f3637O0OooO0Ooo = 0;
                }
            }
        } catch (Throwable th) {
            AbstractC6166oOooooOooo.m16157O000oO000o();
            throw th;
        }
    }
}
