package p165OoooOooo;

import android.text.TextUtils;
import com.google.common.base.AbstractC5168oOoOoOoO;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: OoooɖOoooෞɖ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f4755O00ooO00oo;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f4757O0OOoO0OOo;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public float f4764O0oOOO0oOO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f4769oOooOoOooO = "";

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String f4770oOooooOooo = "";

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Set f4768oOoOoOoO = Collections.EMPTY_SET;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String f4767oOOoooOOoo = "";

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f4754O000oO000o = null;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f4756O0O0oO0O0o = false;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f4758O0Oo0O0Oo0 = false;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f4759O0OooO0Ooo = -1;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f4760O0o00O0o00 = -1;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f4761O0o0OO0o0O = -1;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f4762O0o0oO0o0o = -1;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public int f4763O0oO0O0oO0 = -1;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f4765O0oOoO0oOo = -1;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f4766O0oo0O0oo0 = false;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static int m4137OoO0OoO0(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float m4138O000oO000o() {
        return this.f4764O0oOOO0oOO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m4139O00ooO00oo() {
        return this.f4763O0oO0O0oO0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m4140O0O0oO0O0o() {
        return this.f4765O0oOoO0oOo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int m4141O0OOoO0OOo(String str, String str2, Set set, String str3) {
        if (this.f4769oOooOoOooO.isEmpty() && this.f4770oOooooOooo.isEmpty() && this.f4768oOoOoOoO.isEmpty() && this.f4767oOOoooOOoo.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM4137OoO0OoO0 = m4137OoO0OoO0(m4137OoO0OoO0(m4137OoO0OoO0(0, this.f4769oOooOoOooO, str, 1073741824), this.f4770oOooooOooo, str2, 2), this.f4767oOOoooOOoo, str3, 4);
        if (iM4137OoO0OoO0 == -1 || !set.containsAll(this.f4768oOoOoOoO)) {
            return 0;
        }
        return iM4137OoO0OoO0 + (this.f4768oOoOoOoO.size() * 4);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int m4142O0Oo0O0Oo0() {
        int i = this.f4761O0o0OO0o0O;
        if (i == -1 && this.f4762O0o0oO0o0o == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.f4762O0o0oO0o0o == 1 ? 2 : 0);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean m4143O0OooO0Ooo() {
        return this.f4758O0Oo0O0Oo0;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m4144O0o00O0o00() {
        return this.f4756O0O0oO0O0o;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean m4145O0o0OO0o0O() {
        return this.f4759O0OooO0Ooo == 1;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean m4146O0o0oO0o0o() {
        return this.f4760O0o00O0o00 == 1;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public oOOoooOOoo m4147O0oO0O0oO0(int i) {
        this.f4757O0OOoO0OOo = i;
        this.f4758O0Oo0O0Oo0 = true;
        return this;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public oOOoooOOoo m4148O0oOOO0oOO(boolean z) {
        this.f4761O0o0OO0o0O = z ? 1 : 0;
        return this;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public oOOoooOOoo m4149O0oOoO0oOo(boolean z) {
        this.f4766O0oo0O0oo0 = z;
        return this;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public oOOoooOOoo m4150O0oo0O0oo0(int i) {
        this.f4755O00ooO00oo = i;
        this.f4756O0O0oO0O0o = true;
        return this;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public oOOoooOOoo m4151O0oooO0ooo(float f) {
        this.f4764O0oOOO0oOO = f;
        return this;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public oOOoooOOoo m4152O0ooO0oo(String str) {
        this.f4754O000oO000o = str == null ? null : AbstractC5168oOoOoOoO.m10735O000oO000o(str);
        return this;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public oOOoooOOoo m4153OOOoOOOo(int i) {
        this.f4763O0oO0O0oO0 = i;
        return this;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public oOOoooOOoo m4154OOo0OOo0(boolean z) {
        this.f4762O0o0oO0o0o = z ? 1 : 0;
        return this;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public oOOoooOOoo m4155OOoOOOoO(int i) {
        this.f4765O0oOoO0oOo = i;
        return this;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void m4156Oo00oOo00o(String[] strArr) {
        this.f4768oOoOoOoO = new HashSet(Arrays.asList(strArr));
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m4157Oo0OOOo0OO(String str) {
        this.f4769oOooOoOooO = str;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public void m4158Oo0OoOo0Oo(String str) {
        this.f4770oOooooOooo = str;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public void m4159Oo0o0Oo0o0(String str) {
        this.f4767oOOoooOOoo = str;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public oOOoooOOoo m4160Oo0oOOo0oO(boolean z) {
        this.f4760O0o00O0o00 = z ? 1 : 0;
        return this;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String m4161oOOoooOOoo() {
        return this.f4754O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m4162oOoOoOoO() {
        if (this.f4756O0O0oO0O0o) {
            return this.f4755O00ooO00oo;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m4163oOooOoOooO() {
        if (this.f4758O0Oo0O0Oo0) {
            return this.f4757O0OOoO0OOo;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m4164oOooooOooo() {
        return this.f4766O0oo0O0oo0;
    }
}
