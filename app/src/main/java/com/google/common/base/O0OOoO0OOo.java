package com.google.common.base;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: com.google.common.base.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f12354oOooOoOooO;

    public O0OOoO0OOo(String str) {
        this.f12354oOooOoOooO = (String) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(str);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static O0OOoO0OOo m10659O00ooO00oo(char c) {
        return new O0OOoO0OOo(String.valueOf(c));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static O0OOoO0OOo m10660O0O0oO0O0o(String str) {
        return new O0OOoO0OOo(str);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String m10661O000oO000o(Iterator it) {
        return m10664oOoOoOoO(new StringBuilder(), it).toString();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public CharSequence m10662O0OOoO0OOo(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String m10663oOOoooOOoo(Iterable iterable) {
        return m10661O000oO000o(iterable.iterator());
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final StringBuilder m10664oOoOoOoO(StringBuilder sb, Iterator it) {
        try {
            m10665oOooOoOooO(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Appendable m10665oOooOoOooO(Appendable appendable, Iterator it) throws IOException {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(appendable);
        if (it.hasNext()) {
            appendable.append(m10662O0OOoO0OOo(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f12354oOooOoOooO);
                appendable.append(m10662O0OOoO0OOo(it.next()));
            }
        }
        return appendable;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final StringBuilder m10666oOooooOooo(StringBuilder sb, Iterable iterable) {
        return m10664oOoOoOoO(sb, iterable.iterator());
    }
}
