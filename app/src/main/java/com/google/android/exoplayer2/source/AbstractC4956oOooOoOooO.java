package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.source.oOooOęoOooOၑę */
/* loaded from: classes4.dex */
public abstract class AbstractC4956oOooOoOooO implements O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š */
    public Looper f11827O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public AbstractC4930oooooooooo f11828O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public C0933o0oO0o0oO0 f11829O0O0oO0O0o;

    /* renamed from: oOooOęoOooOၑę */
    public final ArrayList f11832oOooOoOooO = new ArrayList(1);

    /* renamed from: oOoooĚoOoooюĚ */
    public final HashSet f11833oOooooOooo = new HashSet(1);

    /* renamed from: oOoOŞoOoO๓Ş */
    public final InterfaceC4937O0OooO0Ooo.oOooOoOooO f11831oOoOoOoO = new InterfaceC4937O0OooO0Ooo.oOooOoOooO();

    /* renamed from: oOOooşoOOooವş */
    public final InterfaceC4823oOooooOooo.oOooOoOooO f11830oOOoooOOoo = new InterfaceC4823oOooooOooo.oOooOoOooO();

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť */
    public final void mo9813O00ooO00oo(O0Oo0O0Oo0.oOoOoOoO oooooooo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11827O000oO000o);
        boolean zIsEmpty = this.f11833oOooooOooo.isEmpty();
        this.f11833oOooooOooo.add(oooooooo);
        if (zIsEmpty) {
            mo10007O0oo0O0oo0();
        }
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final void mo9814O0O0oO0O0o(O0Oo0O0Oo0.oOoOoOoO oooooooo) {
        boolean zIsEmpty = this.f11833oOooooOooo.isEmpty();
        this.f11833oOooooOooo.remove(oooooooo);
        if (zIsEmpty || !this.f11833oOooooOooo.isEmpty()) {
            return;
        }
        mo10006O0oOoO0oOo();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final void mo9815O0Oo0O0Oo0(O0Oo0O0Oo0.oOoOoOoO oooooooo, InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f11827O000oO000o;
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(looper == null || looper == looperMyLooper);
        this.f11829O0O0oO0O0o = c0933o0oO0o0oO0;
        AbstractC4930oooooooooo abstractC4930oooooooooo = this.f11828O00ooO00oo;
        this.f11832oOooOoOooO.add(oooooooo);
        if (this.f11827O000oO000o == null) {
            this.f11827O000oO000o = looperMyLooper;
            this.f11833oOooooOooo.add(oooooooo);
            mo9778OOOoOOOo(interfaceC6373Oo0OoOo0Oo);
        } else if (abstractC4930oooooooooo != null) {
            mo9813O00ooO00oo(oooooooo);
            oooooooo.mo2678oOooOoOooO(this, abstractC4930oooooooooo);
        }
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: O0OooūO0Oooېū */
    public final void mo9816O0OooO0Ooo(Handler handler, InterfaceC4823oOooooOooo interfaceC4823oOooooOooo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(handler);
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC4823oOooooOooo);
        this.f11830oOOoooOOoo.m8702O0O0oO0O0o(handler, interfaceC4823oOooooOooo);
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void mo9817O0o00O0o00(InterfaceC4823oOooooOooo interfaceC4823oOooooOooo) {
        this.f11830oOOoooOOoo.m8709O0oO0O0oO0(interfaceC4823oOooooOooo);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final InterfaceC4823oOooooOooo.oOooOoOooO m10011O0o0OO0o0O(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        return this.f11830oOOoooOOoo.m8710O0oOOO0oOO(i, c4936oOooooOooo);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final InterfaceC4823oOooooOooo.oOooOoOooO m10012O0o0oO0o0o(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        return this.f11830oOOoooOOoo.m8710O0oOOO0oOO(0, c4936oOooooOooo);
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final InterfaceC4937O0OooO0Ooo.oOooOoOooO m10013O0oO0O0oO0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j) {
        return this.f11831oOoOoOoO.m9842O0oooO0ooo(i, c4936oOooooOooo, j);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final InterfaceC4937O0OooO0Ooo.oOooOoOooO m10014O0oOOO0oOO(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        return this.f11831oOoOoOoO.m9842O0oooO0ooo(0, c4936oOooooOooo, 0L);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public void mo10006O0oOoO0oOo() {
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo10007O0oo0O0oo0() {
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public final boolean m10015O0oooO0ooo() {
        return !this.f11833oOooooOooo.isEmpty();
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final C0933o0oO0o0oO0 m10016O0ooO0oo() {
        return (C0933o0oO0o0oO0) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f11829O0O0oO0O0o);
    }

    /* renamed from: OOOoźOOOoօź */
    public abstract void mo9778OOOoOOOo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo);

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final void m10017OOo0OOo0(AbstractC4930oooooooooo abstractC4930oooooooooo) {
        this.f11828O00ooO00oo = abstractC4930oooooooooo;
        Iterator it = this.f11832oOooOoOooO.iterator();
        while (it.hasNext()) {
            ((O0Oo0O0Oo0.oOoOoOoO) it.next()).mo2678oOooOoOooO(this, abstractC4930oooooooooo);
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public abstract void mo9773OOoOOOoO();

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: oOOooşoOOooವş */
    public final void mo9818oOOoooOOoo(Handler handler, InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(handler);
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC4937O0OooO0Ooo);
        this.f11831oOoOoOoO.m9830O00ooO00oo(handler, interfaceC4937O0OooO0Ooo);
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public final void mo9819oOooOoOooO(O0Oo0O0Oo0.oOoOoOoO oooooooo) {
        this.f11832oOooOoOooO.remove(oooooooo);
        if (!this.f11832oOooOoOooO.isEmpty()) {
            mo9814O0O0oO0O0o(oooooooo);
            return;
        }
        this.f11827O000oO000o = null;
        this.f11828O00ooO00oo = null;
        this.f11829O0O0oO0O0o = null;
        this.f11833oOooooOooo.clear();
        mo9773OOoOOOoO();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public final void mo9820oOooooOooo(InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo) {
        this.f11831oOoOoOoO.m9843O0ooO0oo(interfaceC4937O0OooO0Ooo);
    }
}
