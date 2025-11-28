package com.shortreel.base.util.utils.span;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shortreel/base/util/utils/span/TextStyle;", "", "<init>", "(Ljava/lang/String;I)V", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TextStyle {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final /* synthetic */ TextStyle[] f13912O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f13913O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final TextStyle f13914oOOoooOOoo = new TextStyle("NORMAL", 0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final TextStyle f13909O000oO000o = new TextStyle("BOLD", 1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final TextStyle f13910O00ooO00oo = new TextStyle("ITALIC", 2);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final TextStyle f13911O0O0oO0O0o = new TextStyle("BOLD_ITALIC", 3);

    static {
        TextStyle[] textStyleArrM12303oOooOoOooO = m12303oOooOoOooO();
        f13912O0OOoO0OOo = textStyleArrM12303oOooOoOooO;
        f13913O0Oo0O0Oo0 = EnumEntriesKt.enumEntries(textStyleArrM12303oOooOoOooO);
    }

    public TextStyle(String str, int i) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ TextStyle[] m12303oOooOoOooO() {
        return new TextStyle[]{f13914oOOoooOOoo, f13909O000oO000o, f13910O00ooO00oo, f13911O0O0oO0O0o};
    }

    public static TextStyle valueOf(String str) {
        return (TextStyle) Enum.valueOf(TextStyle.class, str);
    }

    public static TextStyle[] values() {
        return (TextStyle[]) f13912O0OOoO0OOo.clone();
    }
}
