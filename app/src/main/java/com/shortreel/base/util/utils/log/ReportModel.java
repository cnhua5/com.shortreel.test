package com.shortreel.base.util.utils.log;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes6.dex */
public class ReportModel {
    public int error;
    public String message;

    public String toString() {
        return "ReportModel{error=" + this.error + ", message='" + this.message + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
