package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.flexbox.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4971oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f12174O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f12175O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f12176O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f12177O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f12178O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f12179O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float f12180O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f12181O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f12182O0o0oO0o0o;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f12184O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f12185O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f12186O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean f12187O0ooO0oo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f12190oOooOoOooO = Integer.MAX_VALUE;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f12191oOooooOooo = Integer.MAX_VALUE;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f12189oOoOoOoO = Integer.MIN_VALUE;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f12188oOOoooOOoo = Integer.MIN_VALUE;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public List f12183O0oO0O0oO0 = new ArrayList();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m10395oOOoooOOoo(View view, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f12190oOooOoOooO = Math.min(this.f12190oOooOoOooO, (view.getLeft() - flexItem.mo10190OoO0OOoO0O()) - i);
        this.f12191oOooooOooo = Math.min(this.f12191oOooooOooo, (view.getTop() - flexItem.mo10194oOOoooOOoo()) - i2);
        this.f12189oOoOoOoO = Math.max(this.f12189oOoOoOoO, view.getRight() + flexItem.mo10191OoOooOoOoo() + i3);
        this.f12188oOOoooOOoo = Math.max(this.f12188oOOoooOOoo, view.getBottom() + flexItem.mo10182O0OooO0Ooo() + i4);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m10396oOoOoOoO() {
        return this.f12177O0OOoO0OOo - this.f12178O0Oo0O0Oo0;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m10397oOooOoOooO() {
        return this.f12176O0O0oO0O0o;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m10398oOooooOooo() {
        return this.f12177O0OOoO0OOo;
    }
}
