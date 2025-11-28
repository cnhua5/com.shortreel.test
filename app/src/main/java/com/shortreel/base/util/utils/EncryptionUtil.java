package com.shortreel.base.util.utils;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/shortreel/base/util/utils/EncryptionUtil;", "", "<init>", "()V", "", "oOooOęoOooOၑę", "()Ljava/lang/String;", "getIvString$annotations", "ivString", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EncryptionUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final EncryptionUtil f13857oOooOoOooO = new EncryptionUtil();

    private EncryptionUtil() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String m12228oOooOoOooO() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 8; i++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62)));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
