package com.kwai.network.a;

import java.io.IOException;

/* loaded from: classes6.dex */
public class c extends IOException {
    public c(String str) {
        super(str);
    }

    public static c a() {
        return new c("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static c b() {
        return new c("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
