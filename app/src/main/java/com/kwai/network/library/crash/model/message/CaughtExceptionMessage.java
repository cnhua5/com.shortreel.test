package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class CaughtExceptionMessage extends JavaExceptionMessage implements Serializable {
    @Keep
    public CaughtExceptionMessage() {
    }

    @Override // com.kwai.network.library.crash.model.message.JavaExceptionMessage, com.kwai.network.library.crash.model.message.ExceptionMessage
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo11895oOooooOooo() {
        return "CAUGHT_";
    }
}
