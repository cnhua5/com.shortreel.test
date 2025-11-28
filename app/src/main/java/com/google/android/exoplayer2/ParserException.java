package com.google.android.exoplayer2;

import java.io.IOException;

/* loaded from: classes4.dex */
public class ParserException extends IOException {
    public final boolean contentIsMalformed;
    public final int dataType;

    public ParserException(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.contentIsMalformed = z;
        this.dataType = i;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ParserException m8355oOoOoOoO(String str) {
        return new ParserException(str, null, false, 1);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ParserException m8356oOooOoOooO(String str, Throwable th) {
        return new ParserException(str, th, true, 1);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static ParserException m8357oOooooOooo(String str, Throwable th) {
        return new ParserException(str, th, true, 0);
    }
}
