package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p031O0oO0O0oO0.O0OOoO0OOo;
import p038O0oo0O0oo0.O000oO000o;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;

/* renamed from: com.airbnb.lottie.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2427O0OooO0Ooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float f6995O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Map f6996O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public List f6997O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public SparseArrayCompat f6998O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public LongSparseArray f6999O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public List f7000O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Rect f7001O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public float f7002O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public float f7003O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public float f7004O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f7005O0oOOO0oOO;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f7007O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f7008O0ooO0oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Map f7009oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Map f7010oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final o00O0o00O0 f7011oOooOoOooO = new o00O0o00O0();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final HashSet f7012oOooooOooo = new HashSet();

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f7006O0oOoO0oOo = 0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float m5945O000oO000o() {
        return this.f7003O0o0oO0o0o - this.f7002O0o0OO0o0O;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float m5946O00ooO00oo() {
        return this.f7003O0o0oO0o0o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Map m5947O0O0oO0O0o() {
        return this.f6996O00ooO00oo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float m5948O0OOoO0OOo(float f) {
        return AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(this.f7002O0o0OO0o0O, this.f7003O0o0oO0o0o, f);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float m5949O0Oo0O0Oo0() {
        return this.f7004O0oO0O0oO0;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Map m5950O0OooO0Ooo() {
        float fM1687O000oO000o = AbstractC1103O0o0oO0o0o.m1687O000oO000o();
        if (fM1687O000oO000o != this.f6995O000oO000o) {
            for (Map.Entry entry : this.f7009oOOoooOOoo.entrySet()) {
                this.f7009oOOoooOOoo.put((String) entry.getKey(), ((C2446Oooo0Oooo0) entry.getValue()).m6113oOooOoOooO(this.f6995O000oO000o / fM1687O000oO000o));
            }
        }
        this.f6995O000oO000o = fM1687O000oO000o;
        return this.f7009oOOoooOOoo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public List m5951O0o00O0o00() {
        return this.f7000O0OooO0Ooo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public O0OOoO0OOo m5952O0o0OO0o0O(String str) {
        int size = this.f6997O0O0oO0O0o.size();
        for (int i = 0; i < size; i++) {
            O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) this.f6997O0O0oO0O0o.get(i);
            if (o0OOoO0OOo.m537oOooOoOooO(str)) {
                return o0OOoO0OOo;
            }
        }
        return null;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int m5953O0o0oO0o0o() {
        return this.f7006O0oOoO0oOo;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public o00O0o00O0 m5954O0oO0O0oO0() {
        return this.f7011oOooOoOooO;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public List m5955O0oOOO0oOO(String str) {
        return (List) this.f7010oOoOoOoO.get(str);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public float m5956O0oOoO0oOo() {
        return this.f7002O0o0OO0o0O;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean m5957O0oo0O0oo0() {
        return this.f7005O0oOOO0oOO;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m5958O0oooO0ooo(Rect rect, float f, float f2, float f3, List list, LongSparseArray longSparseArray, Map map, Map map2, float f4, SparseArrayCompat sparseArrayCompat, Map map3, List list2, int i, int i2) {
        this.f7001O0o00O0o00 = rect;
        this.f7002O0o0OO0o0O = f;
        this.f7003O0o0oO0o0o = f2;
        this.f7004O0oO0O0oO0 = f3;
        this.f7000O0OooO0Ooo = list;
        this.f6999O0Oo0O0Oo0 = longSparseArray;
        this.f7010oOoOoOoO = map;
        this.f7009oOOoooOOoo = map2;
        this.f6995O000oO000o = f4;
        this.f6998O0OOoO0OOo = sparseArrayCompat;
        this.f6996O00ooO00oo = map3;
        this.f6997O0O0oO0O0o = list2;
        this.f7007O0oo0O0oo0 = i;
        this.f7008O0ooO0oo = i2;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m5959O0ooO0oo(int i) {
        this.f7006O0oOoO0oOo += i;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public O000oO000o m5960OOOoOOOo(long j) {
        return (O000oO000o) this.f6999O0Oo0O0Oo0.get(j);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m5961OOo0OOo0(boolean z) {
        this.f7005O0oOOO0oOO = z;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public void m5962OOoOOOoO(boolean z) {
        this.f7011oOooOoOooO.m6131oOooooOooo(z);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public float m5963oOOoooOOoo() {
        return (long) ((m5945O000oO000o() / this.f7004O0oO0O0oO0) * 1000.0f);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public SparseArrayCompat m5964oOoOoOoO() {
        return this.f6998O0OOoO0OOo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m5965oOooOoOooO(String str) {
        p081OOo0OOo0.O000oO000o.m1626oOoOoOoO(str);
        this.f7012oOooooOooo.add(str);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Rect m5966oOooooOooo() {
        return this.f7001O0o00O0o00;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f7000O0OooO0Ooo.iterator();
        while (it.hasNext()) {
            sb.append(((O000oO000o) it.next()).m718Oo0o0Oo0o0("\t"));
        }
        return sb.toString();
    }
}
