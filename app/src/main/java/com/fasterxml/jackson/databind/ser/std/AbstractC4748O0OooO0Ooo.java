package com.fasterxml.jackson.databind.ser.std;

import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* renamed from: com.fasterxml.jackson.databind.ser.std.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4748O0OooO0Ooo {

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0OooūO0Oooېū$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends O0o00O0o00 {
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends O0o00O0o00 {
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0OooūO0Oooېū$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C4749oOooooOooo extends O0o00O0o00 {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Collection m8126oOooOoOooO() {
        HashMap map = new HashMap();
        map.put(URL.class, new C4753O0oOOO0oOO(URL.class));
        map.put(URI.class, new C4753O0oOOO0oOO(URI.class));
        map.put(Currency.class, new C4753O0oOOO0oOO(Currency.class));
        map.put(UUID.class, new O0ooO0oo());
        map.put(Pattern.class, new C4753O0oOOO0oOO(Pattern.class));
        map.put(Locale.class, new C4753O0oOOO0oOO(Locale.class));
        map.put(AtomicBoolean.class, oOooOoOooO.class);
        map.put(AtomicInteger.class, C4749oOooooOooo.class);
        map.put(AtomicLong.class, oOoOoOoO.class);
        map.put(File.class, O00ooO00oo.class);
        map.put(Class.class, com.fasterxml.jackson.databind.ser.std.oOoOoOoO.class);
        O0O0oO0O0o o0O0oO0O0o = O0O0oO0O0o.f9798O000oO000o;
        map.put(Void.class, o0O0oO0O0o);
        map.put(Void.TYPE, o0O0oO0O0o);
        return map.entrySet();
    }
}
