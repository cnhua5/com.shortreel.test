package p314ooOOooOO;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p313ooOOoooOOo.O0O0oO0O0o;
import p317ooOo0ooOo0.C6673oOooooOooo;

/* renamed from: ooOOȀooOOǖȀ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6661oOooOoOooO implements O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final String f18982O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final Set f18983O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final C6661oOooOoOooO f18984O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final C6661oOooOoOooO f18985O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final String f18986oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final String f18987oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f18988oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f18989oOooooOooo;

    static {
        String strM18870oOooOoOooO = O000oO000o.m18870oOooOoOooO("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f18987oOoOoOoO = strM18870oOooOoOooO;
        String strM18870oOooOoOooO2 = O000oO000o.m18870oOooOoOooO("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f18986oOOoooOOoo = strM18870oOooOoOooO2;
        String strM18870oOooOoOooO3 = O000oO000o.m18870oOooOoOooO("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f18982O000oO000o = strM18870oOooOoOooO3;
        f18983O00ooO00oo = Collections.unmodifiableSet(new HashSet(Arrays.asList(C6673oOooooOooo.m18980oOooooOooo("proto"), C6673oOooooOooo.m18980oOooooOooo("json"))));
        f18984O0O0oO0O0o = new C6661oOooOoOooO(strM18870oOooOoOooO, null);
        f18985O0OOoO0OOo = new C6661oOooOoOooO(strM18870oOooOoOooO2, strM18870oOooOoOooO3);
    }

    public C6661oOooOoOooO(String str, String str2) {
        this.f18988oOooOoOooO = str;
        this.f18989oOooooOooo = str2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C6661oOooOoOooO m18887oOoOoOoO(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C6661oOooOoOooO(str2, str3);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String m18888O000oO000o() {
        return this.f18988oOooOoOooO;
    }

    @Override // p313ooOOoooOOo.O00ooO00oo
    public byte[] getExtras() {
        return m18890oOooooOooo();
    }

    @Override // p313ooOOoooOOo.O00ooO00oo
    public String getName() {
        return "cct";
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String m18889oOOoooOOoo() {
        return this.f18989oOooooOooo;
    }

    @Override // p313ooOOoooOOo.O0O0oO0O0o
    /* renamed from: oOooOęoOooOၑę */
    public Set mo18784oOooOoOooO() {
        return f18983O00ooO00oo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public byte[] m18890oOooooOooo() {
        String str = this.f18989oOooooOooo;
        if (str == null && this.f18988oOooOoOooO == null) {
            return null;
        }
        String str2 = this.f18988oOooOoOooO;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }
}
