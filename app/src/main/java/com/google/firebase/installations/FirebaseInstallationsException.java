package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;

/* loaded from: classes5.dex */
public class FirebaseInstallationsException extends FirebaseException {

    @NonNull
    private final oOooOoOooO status;

    /* renamed from: com.google.firebase.installations.FirebaseInstallationsException$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public FirebaseInstallationsException(oOooOoOooO oooooooooo) {
        this.status = oooooooooo;
    }

    public FirebaseInstallationsException(String str, oOooOoOooO oooooooooo) {
        super(str);
        this.status = oooooooooo;
    }
}
