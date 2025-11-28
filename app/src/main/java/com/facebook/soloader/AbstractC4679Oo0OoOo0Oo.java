package com.facebook.soloader;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.facebook.soloader.Oo0OoƃOo0Oo෦ƃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4679Oo0OoOo0Oo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m7950oOooOoOooO(String str) {
        Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
        if (!matcher.find()) {
            return false;
        }
        AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "Library name is corrupted, contains non-ASCII characters " + matcher.group());
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Oo0OOOo0OO m7951oOooooOooo(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        Oo0OOOo0OO oo0OOOo0OO;
        if (unsatisfiedLinkError.getMessage() != null && unsatisfiedLinkError.getMessage().contains("ELF")) {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "Corrupted lib file detected");
            oo0OOOo0OO = new OOo0OOo0(str, unsatisfiedLinkError.toString());
        } else if (m7950oOooOoOooO(str)) {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "Corrupted lib name detected");
            oo0OOOo0OO = new C4678OOoOOOoO(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
        } else {
            oo0OOOo0OO = new Oo0OOOo0OO(str, unsatisfiedLinkError.toString());
        }
        oo0OOOo0OO.initCause(unsatisfiedLinkError);
        return oo0OOOo0OO;
    }
}
