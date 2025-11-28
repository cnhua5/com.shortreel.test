package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.android.exoplayer2.O0oO0o;
import com.google.common.base.O0Oo0O0Oo0;
import com.google.common.collect.Oo00oOo00o;
import com.google.common.primitives.AbstractC5237oOooOoOooO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p120Oo0oOo0o.OoOoOOoOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6464oOOoooOOoo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.O0oȥO0oࡐȥ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0oO0o implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final O0oO0o f10064O000oO000o = new O0oO0o(Oo00oOo00o.m10882O0oooO0ooo());

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final String f10065O00ooO00oo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f10066O0O0oO0O0o = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.O0O0oȘO0O0oಌȘ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return O0oO0o.m8346oOooOoOooO(bundle);
        }
    };

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Oo00oOo00o f10067oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.O0oȥO0oࡐȥ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC4777O0OooO0Ooo {

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static final String f10068O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public static final String f10069O0OooO0Ooo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public static final String f10070O0o00O0o00 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(3);

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public static final String f10071O0o0OO0o0O = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(4);

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f10072O0o0oO0o0o = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.O0o0ȢO0o0ၭȢ
            @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
            public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
                return O0oO0o.oOooOoOooO.m8349oOooOoOooO(bundle);
            }
        };

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final OoOoOOoOoO f10073O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final boolean f10074O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int[] f10075O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final boolean[] f10076O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f10077oOOoooOOoo;

        public oOooOoOooO(OoOoOOoOoO ooOoOOoOoO, boolean z, int[] iArr, boolean[] zArr) {
            int i = ooOoOOoOoO.f3316oOOoooOOoo;
            this.f10077oOOoooOOoo = i;
            boolean z2 = false;
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(i == iArr.length && i == zArr.length);
            this.f10073O000oO000o = ooOoOOoOoO;
            if (z && i > 1) {
                z2 = true;
            }
            this.f10074O00ooO00oo = z2;
            this.f10075O0O0oO0O0o = (int[]) iArr.clone();
            this.f10076O0OOoO0OOo = (boolean[]) zArr.clone();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static /* synthetic */ oOooOoOooO m8349oOooOoOooO(Bundle bundle) {
            OoOoOOoOoO ooOoOOoOoO = (OoOoOOoOoO) OoOoOOoOoO.f3311O0o00O0o00.fromBundle((Bundle) AbstractC6466oOooOoOooO.m17693O000oO000o(bundle.getBundle(f10068O0Oo0O0Oo0)));
            return new oOooOoOooO(ooOoOOoOoO, bundle.getBoolean(f10071O0o0OO0o0O, false), (int[]) O0Oo0O0Oo0.m10667oOooOoOooO(bundle.getIntArray(f10069O0OooO0Ooo), new int[ooOoOOoOoO.f3316oOOoooOOoo]), (boolean[]) O0Oo0O0Oo0.m10667oOooOoOooO(bundle.getBooleanArray(f10070O0o00O0o00), new boolean[ooOoOOoOoO.f3316oOOoooOOoo]));
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean m8350O000oO000o(int i) {
            return this.f10076O0OOoO0OOo[i];
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && oOooOoOooO.class == obj.getClass()) {
                oOooOoOooO oooooooooo = (oOooOoOooO) obj;
                if (this.f10074O00ooO00oo == oooooooooo.f10074O00ooO00oo && this.f10073O000oO000o.equals(oooooooooo.f10073O000oO000o) && Arrays.equals(this.f10075O0O0oO0O0o, oooooooooo.f10075O0O0oO0O0o) && Arrays.equals(this.f10076O0OOoO0OOo, oooooooooo.f10076O0OOoO0OOo)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f10073O000oO000o.hashCode() * 31) + (this.f10074O00ooO00oo ? 1 : 0)) * 31) + Arrays.hashCode(this.f10075O0O0oO0O0o)) * 31) + Arrays.hashCode(this.f10076O0OOoO0OOo);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean m8351oOOoooOOoo() {
            return AbstractC5237oOooOoOooO.m11199oOooOoOooO(this.f10076O0OOoO0OOo, true);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int m8352oOoOoOoO() {
            return this.f10073O000oO000o.f3313O00ooO00oo;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C4857o0o0o0o0 m8353oOooooOooo(int i) {
            return this.f10073O000oO000o.m2670oOoOoOoO(i);
        }

        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f10068O0Oo0O0Oo0, this.f10073O000oO000o.toBundle());
            bundle.putIntArray(f10069O0OooO0Ooo, this.f10075O0O0oO0O0o);
            bundle.putBooleanArray(f10070O0o00O0o00, this.f10076O0OOoO0OOo);
            bundle.putBoolean(f10071O0o0OO0o0O, this.f10074O00ooO00oo);
            return bundle;
        }
    }

    public O0oO0o(List list) {
        this.f10067oOOoooOOoo = Oo00oOo00o.m10879O0oO0O0oO0(list);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ O0oO0o m8346oOooOoOooO(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f10065O00ooO00oo);
        return new O0oO0o(parcelableArrayList == null ? Oo00oOo00o.m10882O0oooO0ooo() : AbstractC6464oOOoooOOoo.m17688oOooooOooo(oOooOoOooO.f10072O0o0oO0o0o, parcelableArrayList));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O0oO0o.class != obj.getClass()) {
            return false;
        }
        return this.f10067oOOoooOOoo.equals(((O0oO0o) obj).f10067oOOoooOOoo);
    }

    public int hashCode() {
        return this.f10067oOOoooOOoo.hashCode();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m8347oOoOoOoO(int i) {
        for (int i2 = 0; i2 < this.f10067oOOoooOOoo.size(); i2++) {
            oOooOoOooO oooooooooo = (oOooOoOooO) this.f10067oOOoooOOoo.get(i2);
            if (oooooooooo.m8351oOOoooOOoo() && oooooooooo.m8352oOoOoOoO() == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Oo00oOo00o m8348oOooooOooo() {
        return this.f10067oOOoooOOoo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f10065O00ooO00oo, AbstractC6464oOOoooOOoo.m17685oOOoooOOoo(this.f10067oOOoooOOoo));
        return bundle;
    }
}
