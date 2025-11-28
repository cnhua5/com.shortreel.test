package com.google.android.ump;

import androidx.annotation.RecentlyNonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes5.dex */
public class FormError {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f12346oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f12347oOooooOooo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int INTERNAL_ERROR = 1;
        public static final int INTERNET_ERROR = 2;
        public static final int INVALID_OPERATION = 3;
        public static final int TIME_OUT = 4;
    }

    public FormError(int i, @RecentlyNonNull String str) {
        this.f12346oOooOoOooO = i;
        this.f12347oOooooOooo = str;
    }

    public int getErrorCode() {
        return this.f12346oOooOoOooO;
    }

    @RecentlyNonNull
    public String getMessage() {
        return this.f12347oOooooOooo;
    }
}
