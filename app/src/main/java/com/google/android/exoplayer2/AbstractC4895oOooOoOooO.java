package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4895oOooOoOooO extends AbstractC4930oooooooooo {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int f11273O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final InterfaceC1209OoO0oOoO0o f11274O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean f11275O0o00O0o00;

    public AbstractC4895oOooOoOooO(boolean z, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        this.f11275O0o00O0o00 = z;
        this.f11274O0OooO0Ooo = interfaceC1209OoO0oOoO0o;
        this.f11273O0Oo0O0Oo0 = interfaceC1209OoO0oOoO0o.getLength();
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static Object m9495Oo0o0Oo0o0(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static Object m9496Oo0oOOo0oO(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static Object m9497OoO0oOoO0o(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O000oŠO000o͗Š */
    public int mo2642O000oO000o(boolean z) {
        if (this.f11273O0Oo0O0Oo0 == 0) {
            return -1;
        }
        if (this.f11275O0o00O0o00) {
            z = false;
        }
        int firstIndex = z ? this.f11274O0OooO0Ooo.getFirstIndex() : 0;
        while (mo9506OoOooOoOoo(firstIndex).m9723OOo0OOo0()) {
            firstIndex = m9507OoOoOoOo(firstIndex, z);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return mo9504OoOO0OoOO0(firstIndex) + mo9506OoOooOoOoo(firstIndex).mo2642O000oO000o(z);
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O00ooťO00ooӂť */
    public final int mo2643O00ooO00oo(Object obj) {
        int iMo2643O00ooO00oo;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM9496Oo0oOOo0oO = m9496Oo0oOOo0oO(obj);
        Object objM9495Oo0o0Oo0o0 = m9495Oo0o0Oo0o0(obj);
        int iMo9499Oo00oOo00o = mo9499Oo00oOo00o(objM9496Oo0oOOo0oO);
        if (iMo9499Oo00oOo00o == -1 || (iMo2643O00ooO00oo = mo9506OoOooOoOoo(iMo9499Oo00oOo00o).mo2643O00ooO00oo(objM9495Oo0o0Oo0o0)) == -1) {
            return -1;
        }
        return mo9502OoO0OOoO0O(iMo9499Oo00oOo00o) + iMo2643O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int mo2644O0O0oO0O0o(boolean z) {
        int i = this.f11273O0Oo0O0Oo0;
        if (i == 0) {
            return -1;
        }
        if (this.f11275O0o00O0o00) {
            z = false;
        }
        int lastIndex = z ? this.f11274O0OooO0Ooo.getLastIndex() : i - 1;
        while (mo9506OoOooOoOoo(lastIndex).m9723OOo0OOo0()) {
            lastIndex = m9505OoOoOOoOoO(lastIndex, z);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return mo9504OoOO0OoOO0(lastIndex) + mo9506OoOooOoOoo(lastIndex).mo2644O0O0oO0O0o(z);
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int mo2645O0Oo0O0Oo0(int i, int i2, boolean z) {
        if (this.f11275O0o00O0o00) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iMo9501Oo0OoOo0Oo = mo9501Oo0OoOo0Oo(i);
        int iMo9504OoOO0OoOO0 = mo9504OoOO0OoOO0(iMo9501Oo0OoOo0Oo);
        int iMo2645O0Oo0O0Oo0 = mo9506OoOooOoOoo(iMo9501Oo0OoOo0Oo).mo2645O0Oo0O0Oo0(i - iMo9504OoOO0OoOO0, i2 != 2 ? i2 : 0, z);
        if (iMo2645O0Oo0O0Oo0 != -1) {
            return iMo9504OoOO0OoOO0 + iMo2645O0Oo0O0Oo0;
        }
        int iM9507OoOoOoOo = m9507OoOoOoOo(iMo9501Oo0OoOo0Oo, z);
        while (iM9507OoOoOoOo != -1 && mo9506OoOooOoOoo(iM9507OoOoOoOo).m9723OOo0OOo0()) {
            iM9507OoOoOoOo = m9507OoOoOoOo(iM9507OoOoOoOo, z);
        }
        if (iM9507OoOoOoOo != -1) {
            return mo9504OoOO0OoOO0(iM9507OoOoOoOo) + mo9506OoOooOoOoo(iM9507OoOoOoOo).mo2642O000oO000o(z);
        }
        if (i2 == 2) {
            return mo2642O000oO000o(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final AbstractC4930oooooooooo.C4932oOooooOooo mo2646O0o00O0o00(int i, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo, boolean z) {
        int iMo9500Oo0OOOo0OO = mo9500Oo0OOOo0OO(i);
        int iMo9504OoOO0OoOO0 = mo9504OoOO0OoOO0(iMo9500Oo0OOOo0OO);
        mo9506OoOooOoOoo(iMo9500Oo0OOOo0OO).mo2646O0o00O0o00(i - mo9502OoO0OOoO0O(iMo9500Oo0OOOo0OO), c4932oOooooOooo, z);
        c4932oOooooOooo.f11544O00ooO00oo += iMo9504OoOO0OoOO0;
        if (z) {
            c4932oOooooOooo.f11543O000oO000o = m9497OoO0oOoO0o(mo9503OoO0OoO0(iMo9500Oo0OOOo0OO), AbstractC6466oOooOoOooO.m17693O000oO000o(c4932oOooooOooo.f11543O000oO000o));
        }
        return c4932oOooooOooo;
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.C4932oOooooOooo mo9498O0o0OO0o0O(Object obj, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo) {
        Object objM9496Oo0oOOo0oO = m9496Oo0oOOo0oO(obj);
        Object objM9495Oo0o0Oo0o0 = m9495Oo0o0Oo0o0(obj);
        int iMo9499Oo00oOo00o = mo9499Oo00oOo00o(objM9496Oo0oOOo0oO);
        int iMo9504OoOO0OoOO0 = mo9504OoOO0OoOO0(iMo9499Oo00oOo00o);
        mo9506OoOooOoOoo(iMo9499Oo00oOo00o).mo9498O0o0OO0o0O(objM9495Oo0o0Oo0o0, c4932oOooooOooo);
        c4932oOooooOooo.f11544O00ooO00oo += iMo9504OoOO0OoOO0;
        c4932oOooooOooo.f11543O000oO000o = obj;
        return c4932oOooooOooo;
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0oOoųO0oOoৈų */
    public int mo2648O0oOoO0oOo(int i, int i2, boolean z) {
        if (this.f11275O0o00O0o00) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iMo9501Oo0OoOo0Oo = mo9501Oo0OoOo0Oo(i);
        int iMo9504OoOO0OoOO0 = mo9504OoOO0OoOO0(iMo9501Oo0OoOo0Oo);
        int iMo2648O0oOoO0oOo = mo9506OoOooOoOoo(iMo9501Oo0OoOo0Oo).mo2648O0oOoO0oOo(i - iMo9504OoOO0OoOO0, i2 != 2 ? i2 : 0, z);
        if (iMo2648O0oOoO0oOo != -1) {
            return iMo9504OoOO0OoOO0 + iMo2648O0oOoO0oOo;
        }
        int iM9505OoOoOOoOoO = m9505OoOoOOoOoO(iMo9501Oo0OoOo0Oo, z);
        while (iM9505OoOoOOoOoO != -1 && mo9506OoOooOoOoo(iM9505OoOoOOoOoO).m9723OOo0OOo0()) {
            iM9505OoOoOOoOoO = m9505OoOoOOoOoO(iM9505OoOoOOoOoO, z);
        }
        if (iM9505OoOoOOoOoO != -1) {
            return mo9504OoOO0OoOO0(iM9505OoOoOOoOoO) + mo9506OoOooOoOoo(iM9505OoOoOOoOoO).mo2644O0O0oO0O0o(z);
        }
        if (i2 == 2) {
            return mo2644O0O0oO0O0o(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final Object mo2649O0oo0O0oo0(int i) {
        int iMo9500Oo0OOOo0OO = mo9500Oo0OOOo0OO(i);
        return m9497OoO0oOoO0o(mo9503OoO0OoO0(iMo9500Oo0OOOo0OO), mo9506OoOooOoOoo(iMo9500Oo0OOOo0OO).mo2649O0oo0O0oo0(i - mo9502OoO0OOoO0O(iMo9500Oo0OOOo0OO)));
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0oooŷO0oooـŷ */
    public final AbstractC4930oooooooooo.oOOoooOOoo mo2650O0oooO0ooo(int i, AbstractC4930oooooooooo.oOOoooOOoo oooooooooo, long j) {
        int iMo9501Oo0OoOo0Oo = mo9501Oo0OoOo0Oo(i);
        int iMo9504OoOO0OoOO0 = mo9504OoOO0OoOO0(iMo9501Oo0OoOo0Oo);
        int iMo9502OoO0OOoO0O = mo9502OoO0OOoO0O(iMo9501Oo0OoOo0Oo);
        mo9506OoOooOoOoo(iMo9501Oo0OoOo0Oo).mo2650O0oooO0ooo(i - iMo9504OoOO0OoOO0, oooooooooo, j);
        Object objMo9503OoO0OoO0 = mo9503OoO0OoO0(iMo9501Oo0OoOo0Oo);
        if (!AbstractC4930oooooooooo.oOOoooOOoo.f11499OOo0OOo0.equals(oooooooooo.f11532oOOoooOOoo)) {
            objMo9503OoO0OoO0 = m9497OoO0oOoO0o(objMo9503OoO0OoO0, oooooooooo.f11532oOOoooOOoo);
        }
        oooooooooo.f11532oOOoooOOoo = objMo9503OoO0OoO0;
        oooooooooo.f11530O0ooO0oo += iMo9502OoO0OOoO0O;
        oooooooooo.f11529O0oooO0ooo += iMo9502OoO0OOoO0O;
        return oooooooooo;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public abstract int mo9499Oo00oOo00o(Object obj);

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public abstract int mo9500Oo0OOOo0OO(int i);

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public abstract int mo9501Oo0OoOo0Oo(int i);

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public abstract int mo9502OoO0OOoO0O(int i);

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public abstract Object mo9503OoO0OoO0(int i);

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public abstract int mo9504OoOO0OoOO0(int i);

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final int m9505OoOoOOoOoO(int i, boolean z) {
        if (z) {
            return this.f11274O0OooO0Ooo.getPreviousIndex(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public abstract AbstractC4930oooooooooo mo9506OoOooOoOoo(int i);

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final int m9507OoOoOoOo(int i, boolean z) {
        if (z) {
            return this.f11274O0OooO0Ooo.getNextIndex(i);
        }
        if (i < this.f11273O0Oo0O0Oo0 - 1) {
            return i + 1;
        }
        return -1;
    }
}
