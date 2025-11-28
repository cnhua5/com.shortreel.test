package com.google.android.exoplayer2;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.oo0oǷoo0oӑǷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4915oo0ooo0o extends AbstractC4895oOooOoOooO {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final int f11441O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final int f11442O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final int[] f11443O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final int[] f11444O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final AbstractC4930oooooooooo[] f11445O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final Object[] f11446O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final HashMap f11447O0ooO0oo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4915oo0ooo0o(Collection collection, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        super(false, interfaceC1209OoO0oOoO0o);
        int iMo2651OOOoOOOo = 0;
        int size = collection.size();
        this.f11443O0oO0O0oO0 = new int[size];
        this.f11444O0oOOO0oOO = new int[size];
        this.f11445O0oOoO0oOo = new AbstractC4930oooooooooo[size];
        this.f11446O0oo0O0oo0 = new Object[size];
        this.f11447O0ooO0oo = new HashMap();
        Iterator it = collection.iterator();
        int iMo2647O0o0oO0o0o = 0;
        int i = 0;
        while (it.hasNext()) {
            InterfaceC4876oO0oOoO0oO interfaceC4876oO0oOoO0oO = (InterfaceC4876oO0oOoO0oO) it.next();
            this.f11445O0oOoO0oOo[i] = interfaceC4876oO0oOoO0oO.getTimeline();
            this.f11444O0oOOO0oOO[i] = iMo2651OOOoOOOo;
            this.f11443O0oO0O0oO0[i] = iMo2647O0o0oO0o0o;
            iMo2651OOOoOOOo += this.f11445O0oOoO0oOo[i].mo2651OOOoOOOo();
            iMo2647O0o0oO0o0o += this.f11445O0oOoO0oOo[i].mo2647O0o0oO0o0o();
            this.f11446O0oo0O0oo0[i] = interfaceC4876oO0oOoO0oO.getUid();
            this.f11447O0ooO0oo.put(this.f11446O0oo0O0oo0[i], Integer.valueOf(i));
            i++;
        }
        this.f11441O0o0OO0o0O = iMo2651OOOoOOOo;
        this.f11442O0o0oO0o0o = iMo2647O0o0oO0o0o;
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: O0o0oůO0o0oͻů */
    public int mo2647O0o0oO0o0o() {
        return this.f11442O0o0oO0o0o;
    }

    @Override // com.google.android.exoplayer2.AbstractC4930oooooooooo
    /* renamed from: OOOoźOOOoօź */
    public int mo2651OOOoOOOo() {
        return this.f11441O0o0OO0o0O;
    }

    @Override // com.google.android.exoplayer2.AbstractC4895oOooOoOooO
    /* renamed from: Oo00oƀOo00oરƀ */
    public int mo9499Oo00oOo00o(Object obj) {
        Integer num = (Integer) this.f11447O0ooO0oo.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.AbstractC4895oOooOoOooO
    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public int mo9500Oo0OOOo0OO(int i) {
        return AbstractC6462OooOoOooOo.m17587O0OOoO0OOo(this.f11443O0oO0O0oO0, i + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC4895oOooOoOooO
    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public int mo9501Oo0OoOo0Oo(int i) {
        return AbstractC6462OooOoOooOo.m17587O0OOoO0OOo(this.f11444O0oOOO0oOO, i + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC4895oOooOoOooO
    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public int mo9502OoO0OOoO0O(int i) {
        return this.f11443O0oO0O0oO0[i];
    }

    @Override // com.google.android.exoplayer2.AbstractC4895oOooOoOooO
    /* renamed from: OoO0ƊOoO0јƊ */
    public Object mo9503OoO0OoO0(int i) {
        return this.f11446O0oo0O0oo0[i];
    }

    @Override // com.google.android.exoplayer2.AbstractC4895oOooOoOooO
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public int mo9504OoOO0OoOO0(int i) {
        return this.f11444O0oOOO0oOO[i];
    }

    @Override // com.google.android.exoplayer2.AbstractC4895oOooOoOooO
    /* renamed from: OoOooƔOoOooғƔ */
    public AbstractC4930oooooooooo mo9506OoOooOoOoo(int i) {
        return this.f11445O0oOoO0oOo[i];
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public List m9669Ooo00Ooo00() {
        return Arrays.asList(this.f11445O0oOoO0oOo);
    }
}
